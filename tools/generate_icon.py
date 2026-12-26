#!/usr/bin/env python3
from __future__ import annotations
"""
Генератор строгих книжных иконок для Android (adaptive foreground + legacy + Play Store 512x512)
с полноценной поддержкой всех 110 письменностей (RTL, арабская вязь, иврит, CJK, Hangul, деванагари и др.).

На macOS используется системный AppKit / CoreText (идеальный шейпинг и font fallback на все 110 языков).
На Linux используется Pillow с автоматическим подбором Noto-шрифтов по диапазону Unicode.
"""

import argparse
import io
import json
import os
import sys
from pathlib import Path
from PIL import Image, ImageDraw, ImageFont

BG_COLOR = (250, 247, 240, 255)      # #FAF7F0 Warm Paper
BORDER_COLOR = (122, 92, 56, 255)    # #7A5C38 Archival Bronze
TEXT_COLOR = (28, 27, 26, 255)       # #1C1B1A Deep Ink
SUB_COLOR = (122, 92, 56, 200)

HAS_APPKIT = False
if sys.platform == "darwin":
    try:
        import AppKit  # type: ignore
        import Foundation  # type: ignore
        HAS_APPKIT = True
    except Exception:
        HAS_APPKIT = False


def render_text_layer_macos(label: str, width: int, height: int, font_size: int) -> Image.Image:
    """Рендерит строку через macOS AppKit/CoreText с полным RTL/HarfBuzz шейпингом и font fallback."""
    rep = AppKit.NSBitmapImageRep.alloc().initWithBitmapDataPlanes_pixelsWide_pixelsHigh_bitsPerSample_samplesPerPixel_hasAlpha_isPlanar_colorSpaceName_bytesPerRow_bitsPerPixel_(
        None, width, height, 8, 4, True, False, AppKit.NSCalibratedRGBColorSpace, 0, 0
    )
    ctx = AppKit.NSGraphicsContext.graphicsContextWithBitmapImageRep_(rep)
    AppKit.NSGraphicsContext.saveGraphicsState()
    AppKit.NSGraphicsContext.setCurrentContext_(ctx)

    AppKit.NSColor.clearColor().set()
    AppKit.NSRectFill(Foundation.NSMakeRect(0, 0, width, height))

    font = AppKit.NSFont.systemFontOfSize_weight_(float(font_size), AppKit.NSFontWeightSemibold)
    color = AppKit.NSColor.colorWithCalibratedRed_green_blue_alpha_(
        TEXT_COLOR[0] / 255.0, TEXT_COLOR[1] / 255.0, TEXT_COLOR[2] / 255.0, 1.0
    )
    para = AppKit.NSMutableParagraphStyle.alloc().init()
    para.setAlignment_(AppKit.NSTextAlignmentCenter)
    para.setLineBreakMode_(AppKit.NSLineBreakByWordWrapping)

    attrs = {
        AppKit.NSFontAttributeName: font,
        AppKit.NSForegroundColorAttributeName: color,
        AppKit.NSParagraphStyleAttributeName: para,
    }
    ns_str = Foundation.NSAttributedString.alloc().initWithString_attributes_(label, attrs)
    bounds = ns_str.boundingRectWithSize_options_(
        Foundation.NSMakeSize(width, height),
        AppKit.NSStringDrawingUsesLineFragmentOrigin | AppKit.NSStringDrawingUsesFontLeading,
    )
    tw = bounds.size.width
    th = bounds.size.height
    x = (width - tw) / 2.0
    y = (height - th) / 2.0
    ns_str.drawWithRect_options_(
        Foundation.NSMakeRect(x, y, tw + 4.0, th + 4.0),
        AppKit.NSStringDrawingUsesLineFragmentOrigin | AppKit.NSStringDrawingUsesFontLeading,
    )

    AppKit.NSGraphicsContext.restoreGraphicsState()
    png_data = rep.representationUsingType_properties_(AppKit.NSBitmapImageFileTypePNG, {})
    return Image.open(io.BytesIO(bytes(png_data))).convert("RGBA")


def measure_text_macos(label: str, max_w: int, font_size: int) -> tuple[float, float]:
    font = AppKit.NSFont.systemFontOfSize_weight_(float(font_size), AppKit.NSFontWeightSemibold)
    para = AppKit.NSMutableParagraphStyle.alloc().init()
    para.setAlignment_(AppKit.NSTextAlignmentCenter)
    attrs = {
        AppKit.NSFontAttributeName: font,
        AppKit.NSParagraphStyleAttributeName: para,
    }
    ns_str = Foundation.NSAttributedString.alloc().initWithString_attributes_(label, attrs)
    # Сначала проверяем в одну строку (большая ширина)
    single = ns_str.boundingRectWithSize_options_(
        Foundation.NSMakeSize(max_w * 4.0, max_w * 2.0),
        AppKit.NSStringDrawingUsesLineFragmentOrigin | AppKit.NSStringDrawingUsesFontLeading,
    )
    return float(single.size.width), float(single.size.height)


def detect_script_fonts_linux(label: str) -> list[str]:
    """Подбирает подходящие шрифты на Linux по символам строки."""
    ords = [ord(c) for c in label]
    candidates: list[str] = []
    if any(0x0590 <= o <= 0x05FF for o in ords):
        candidates += ["/usr/share/fonts/truetype/noto/NotoSansHebrew-Bold.ttf"]
    elif any(0x0600 <= o <= 0x06FF or 0x0750 <= o <= 0x077F for o in ords):
        candidates += ["/usr/share/fonts/truetype/noto/NotoSansArabic-Bold.ttf"]
    elif any(0xAC00 <= o <= 0xD7AF for o in ords):
        candidates += ["/usr/share/fonts/opentype/noto/NotoSansCJK-Bold.ttc"]
    elif any(0x4E00 <= o <= 0x9FFF or 0x3040 <= o <= 0x30FF for o in ords):
        candidates += ["/usr/share/fonts/opentype/noto/NotoSansCJK-Bold.ttc"]
    elif any(0x0900 <= o <= 0x097F for o in ords):
        candidates += ["/usr/share/fonts/truetype/noto/NotoSansDevanagari-Bold.ttf"]
    elif any(0x0E00 <= o <= 0x0E7F for o in ords):
        candidates += ["/usr/share/fonts/truetype/noto/NotoSansThai-Bold.ttf"]

    candidates += [
        "/usr/share/fonts/truetype/noto/NotoSans-Bold.ttf",
        "/usr/share/fonts/truetype/dejavu/DejaVuSans-Bold.ttf",
        "/usr/share/fonts/truetype/freefont/FreeSansBold.ttf",
        "/System/Library/Fonts/Supplemental/Arial Unicode.ttf",
    ]
    return candidates


def load_linux_font(label: str, size: int) -> ImageFont.FreeTypeFont | ImageFont.ImageFont:
    for path in detect_script_fonts_linux(label):
        if os.path.isfile(path):
            try:
                return ImageFont.truetype(path, size=size)
            except OSError:
                continue
    return ImageFont.load_default()


def render_icon(label: str, size: int, adaptive_foreground: bool = False) -> Image.Image:
    # Рендерим в 512px (или size, если больше) и аккуратно масштабируем вниз для идеальной чёткости
    work_size = max(512, size)
    bg = (0, 0, 0, 0) if adaptive_foreground else BG_COLOR
    img = Image.new("RGBA", (work_size, work_size), bg)
    draw = ImageDraw.Draw(img)

    # Для adaptive foreground безопасная зона — центральные 66%
    pad = int(work_size * (0.20 if adaptive_foreground else 0.08))
    radius = int(work_size * 0.06)

    draw.rounded_rectangle(
        [pad, pad, work_size - pad, work_size - pad],
        radius=radius,
        fill=BG_COLOR,
        outline=BORDER_COLOR,
        width=max(2, work_size // 64),
    )

    inner_w = work_size - 2 * pad
    max_w = int(inner_w * 0.80)
    max_h = int(inner_w * 0.42)

    if HAS_APPKIT:
        chosen_size = max(14, inner_w // 8)
        for fs in range(int(inner_w * 0.34), 14, -2):
            tw, th = measure_text_macos(label, max_w, fs)
            if tw <= max_w and th <= max_h:
                chosen_size = fs
                break
        text_layer = render_text_layer_macos(label, inner_w, inner_w, chosen_size)
        # Сдвигаем чуть выше центра, чтобы снизу гармонично смотрелась декоративная черта
        offset_y = int(pad - inner_w * 0.04)
        img.alpha_composite(text_layer, (pad, offset_y))
    else:
        chosen_font = load_linux_font(label, max(12, inner_w // 6))
        for fs in range(int(inner_w * 0.34), 12, -2):
            f = load_linux_font(label, fs)
            bbox = draw.textbbox((0, 0), label, font=f)
            tw, th = bbox[2] - bbox[0], bbox[3] - bbox[1]
            if tw <= max_w and th <= max_h:
                chosen_font = f
                break
        bbox = draw.textbbox((0, 0), label, font=chosen_font)
        tw, th = bbox[2] - bbox[0], bbox[3] - bbox[1]
        tx = (work_size - tw) / 2 - bbox[0]
        ty = (work_size - th) / 2 - bbox[1] - inner_w * 0.04
        draw.text((tx, ty), label, font=chosen_font, fill=TEXT_COLOR)

    # Тонкая декоративная черта под названием
    line_y = int(work_size * (0.64 if adaptive_foreground else 0.69))
    line_half = int(inner_w * 0.22)
    cx = work_size // 2
    draw.line(
        [(cx - line_half, line_y), (cx + line_half, line_y)],
        fill=SUB_COLOR,
        width=max(2, work_size // 128),
    )

    if size != work_size:
        return img.resize((size, size), Image.Resampling.LANCZOS)
    return img


def main() -> None:
    parser = argparse.ArgumentParser(description="Generate strict book-style Android launcher icons")
    parser.add_argument("--lang", required=True, help="Language code from config/languages.json")
    parser.add_argument("--res-dir", required=True, help="Android res directory")
    parser.add_argument("--play-icon", default="", help="Optional path for 512x512 Play Store icon")
    args = parser.parse_args()

    repo_root = Path(__file__).resolve().parent.parent
    langs = {x["code"]: x for x in json.loads((repo_root / "config" / "languages.json").read_text(encoding="utf-8"))}
    if args.lang not in langs:
        sys.exit(f"Язык '{args.lang}' не найден в config/languages.json")

    label = langs[args.lang].get("iconLabel") or langs[args.lang]["nativeName"]
    res_dir = Path(args.res_dir)

    densities = {
        "mipmap-mdpi": (48, 108),
        "mipmap-hdpi": (72, 162),
        "mipmap-xhdpi": (96, 216),
        "mipmap-xxhdpi": (144, 324),
        "mipmap-xxxhdpi": (192, 432),
    }

    # Рендерим базовые 512px иконки один раз и масштабируем в нужные плотности
    base_legacy = render_icon(label, 512, adaptive_foreground=False)
    base_fg = render_icon(label, 512, adaptive_foreground=True)

    for folder, (legacy_px, fg_px) in densities.items():
        out_dir = res_dir / folder
        out_dir.mkdir(parents=True, exist_ok=True)
        scaled_legacy = base_legacy.resize((legacy_px, legacy_px), Image.Resampling.LANCZOS)
        scaled_legacy.save(out_dir / "ic_launcher.png")
        scaled_legacy.save(out_dir / "ic_launcher_round.png")
        base_fg.resize((fg_px, fg_px), Image.Resampling.LANCZOS).save(out_dir / "ic_launcher_foreground.png")

    if args.play_icon:
        play_path = Path(args.play_icon)
        play_path.parent.mkdir(parents=True, exist_ok=True)
        base_legacy.save(play_path)

    engine = "macOS CoreText" if HAS_APPKIT else "Pillow"
    print(f"[{args.lang}] Сгенерированы иконки ({engine}) с надписью '{label}'")


if __name__ == "__main__":
    main()
