#!/usr/bin/env python3
from __future__ import annotations
"""
Генератор светлых безрамочных иконок для Android (adaptive background + foreground + legacy + Play Store 512x512).
Фон: чистое лазурное небо с мягкими белыми облаками (tools/icon_bg_sky.jpg), без рамок и границ.
Текст: чёткая белая надпись с мягкой тенью через macOS CoreText (или Linux Noto), поддержка всех 110 письменностей.
"""

import argparse
import io
import json
import os
import sys
from pathlib import Path
from PIL import Image, ImageDraw, ImageFilter, ImageFont

TEXT_COLOR = (255, 255, 255, 255)
SHADOW_COLOR = (12, 48, 92, 135)

HAS_APPKIT = False
if sys.platform == "darwin":
    try:
        import AppKit  # type: ignore
        import Foundation  # type: ignore
        HAS_APPKIT = True
    except Exception:
        HAS_APPKIT = False


def load_sky_background(size: int, adaptive_bleed: bool = False) -> Image.Image:
    """
    Загружает фон неба с облаками.
    Для adaptive_bleed=True (108dp слой background) слегка центрирует облака и солнце
    внутрь видимой безопасной области (72%), чтобы в круглой маске лаунчера было видно и солнце, и облака.
    """
    tools_dir = Path(__file__).resolve().parent
    bg_path = tools_dir / "icon_bg_sky.jpg"
    if bg_path.is_file():
        src = Image.open(bg_path).convert("RGBA")
        if not adaptive_bleed:
            return src.resize((size, size), Image.Resampling.LANCZOS)
        # Для 108dp background слегка поджимаем по вертикали в видимые 76%,
        # растягивая верхний край неба и нижний край облаков в зону вылета под маску
        inner_h = int(size * 0.78)
        top_pad = int(size * 0.11)
        scaled = src.resize((size, inner_h), Image.Resampling.LANCZOS)
        canvas = Image.new("RGBA", (size, size))
        # Верхний вылет (цвет верхнего края)
        top_strip = scaled.crop((0, 0, size, 1)).resize((size, top_pad))
        canvas.paste(top_strip, (0, 0))
        canvas.paste(scaled, (0, top_pad))
        # Нижний вылет (мягкие облака)
        rem = size - (top_pad + inner_h)
        if rem > 0:
            bot_strip = scaled.crop((0, inner_h - 1, size, inner_h)).resize((size, rem))
            canvas.paste(bot_strip, (0, top_pad + inner_h))
        return canvas

    # Программный градиентный fallback, если icon_bg_sky.jpg отсутствует
    img = Image.new("RGBA", (size, size))
    draw = ImageDraw.Draw(img)
    for y in range(size):
        t = y / max(1, size - 1)
        r = int(42 + (145 - 42) * t)
        g = int(134 + (205 - 134) * t)
        b = int(226 + (248 - 226) * t)
        draw.line([(0, y), (size, y)], fill=(r, g, b, 255))
    return img


def render_text_layer_macos(label: str, width: int, height: int, font_size: int) -> Image.Image:
    rep = AppKit.NSBitmapImageRep.alloc().initWithBitmapDataPlanes_pixelsWide_pixelsHigh_bitsPerSample_samplesPerPixel_hasAlpha_isPlanar_colorSpaceName_bytesPerRow_bitsPerPixel_(
        None, width, height, 8, 4, True, False, AppKit.NSCalibratedRGBColorSpace, 0, 0
    )
    ctx = AppKit.NSGraphicsContext.graphicsContextWithBitmapImageRep_(rep)
    AppKit.NSGraphicsContext.saveGraphicsState()
    AppKit.NSGraphicsContext.setCurrentContext_(ctx)

    AppKit.NSColor.clearColor().set()
    AppKit.NSRectFill(Foundation.NSMakeRect(0, 0, width, height))

    font = AppKit.NSFont.systemFontOfSize_weight_(float(font_size), AppKit.NSFontWeightBold)
    color = AppKit.NSColor.whiteColor()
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
    font = AppKit.NSFont.systemFontOfSize_weight_(float(font_size), AppKit.NSFontWeightBold)
    para = AppKit.NSMutableParagraphStyle.alloc().init()
    para.setAlignment_(AppKit.NSTextAlignmentCenter)
    attrs = {
        AppKit.NSFontAttributeName: font,
        AppKit.NSParagraphStyleAttributeName: para,
    }
    ns_str = Foundation.NSAttributedString.alloc().initWithString_attributes_(label, attrs)
    single = ns_str.boundingRectWithSize_options_(
        Foundation.NSMakeSize(max_w * 4.0, max_w * 2.0),
        AppKit.NSStringDrawingUsesLineFragmentOrigin | AppKit.NSStringDrawingUsesFontLeading,
    )
    return float(single.size.width), float(single.size.height)


def detect_script_fonts_linux(label: str) -> list[str]:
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


def render_foreground_text(label: str, size: int, safe_fraction: float) -> Image.Image:
    """Рендерит прозрачный слой с белым текстом и мягкой небесной тенью (без каких-либо рамок)."""
    work_size = max(512, size)
    box_w = int(work_size * safe_fraction)
    max_w = int(box_w * 0.90)
    max_h = int(box_w * 0.44)

    if HAS_APPKIT:
        chosen_size = max(14, box_w // 8)
        for fs in range(int(box_w * 0.36), 14, -2):
            tw, th = measure_text_macos(label, max_w, fs)
            if tw <= max_w and th <= max_h:
                chosen_size = fs
                break
        text_white = render_text_layer_macos(label, work_size, work_size, chosen_size)
    else:
        text_white = Image.new("RGBA", (work_size, work_size), (0, 0, 0, 0))
        draw = ImageDraw.Draw(text_white)
        chosen_font = load_linux_font(label, max(12, box_w // 6))
        for fs in range(int(box_w * 0.36), 12, -2):
            f = load_linux_font(label, fs)
            bbox = draw.textbbox((0, 0), label, font=f)
            tw, th = bbox[2] - bbox[0], bbox[3] - bbox[1]
            if tw <= max_w and th <= max_h:
                chosen_font = f
                break
        bbox = draw.textbbox((0, 0), label, font=chosen_font)
        tw, th = bbox[2] - bbox[0], bbox[3] - bbox[1]
        tx = (work_size - tw) / 2 - bbox[0]
        ty = (work_size - th) / 2 - bbox[1]
        draw.text((tx, ty), label, font=chosen_font, fill=TEXT_COLOR)

    # Мягкая тень под белыми буквами для идеальной читаемости на светлом небе
    alpha = text_white.split()[3]
    shadow = Image.new("RGBA", (work_size, work_size), SHADOW_COLOR)
    shadow.putalpha(alpha.point(lambda a: int(a * (SHADOW_COLOR[3] / 255.0))))
    shadow = shadow.filter(ImageFilter.GaussianBlur(radius=max(3, work_size // 55)))

    out = Image.new("RGBA", (work_size, work_size), (0, 0, 0, 0))
    dy = max(2, work_size // 96)
    out.alpha_composite(shadow, (0, dy))
    out.alpha_composite(text_white, (0, 0))

    if size != work_size:
        return out.resize((size, size), Image.Resampling.LANCZOS)
    return out


def render_legacy_icon(label: str, size: int) -> Image.Image:
    """Полная безрамочная иконка (небо + облака + белый текст с тенью) для Play Store и legacy."""
    work_size = max(512, size)
    bg = load_sky_background(work_size, adaptive_bleed=False)
    fg = render_foreground_text(label, work_size, safe_fraction=0.84)
    # Смещаем текст чуть выше середины, чтобы он парил в чистом голубом небе над облаками
    bg.alpha_composite(fg, (0, -int(work_size * 0.03)))
    if size != work_size:
        return bg.resize((size, size), Image.Resampling.LANCZOS)
    return bg


def main() -> None:
    parser = argparse.ArgumentParser(description="Generate frameless sky-and-clouds Android launcher icons")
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

    base_legacy = render_legacy_icon(label, 512)
    base_bg = load_sky_background(512, adaptive_bleed=True)
    # Для adaptive foreground безопасная зона — центральные 60% (текст чуть выше облаков)
    fg_raw = render_foreground_text(label, 512, safe_fraction=0.60)
    base_fg = Image.new("RGBA", (512, 512), (0, 0, 0, 0))
    base_fg.alpha_composite(fg_raw, (0, -14))

    for folder, (legacy_px, adaptive_px) in densities.items():
        out_dir = res_dir / folder
        out_dir.mkdir(parents=True, exist_ok=True)
        scaled_legacy = base_legacy.resize((legacy_px, legacy_px), Image.Resampling.LANCZOS)
        scaled_legacy.save(out_dir / "ic_launcher.png")
        scaled_legacy.save(out_dir / "ic_launcher_round.png")
        base_bg.resize((adaptive_px, adaptive_px), Image.Resampling.LANCZOS).save(out_dir / "ic_launcher_background.png")
        base_fg.resize((adaptive_px, adaptive_px), Image.Resampling.LANCZOS).save(out_dir / "ic_launcher_foreground.png")

    if args.play_icon:
        play_path = Path(args.play_icon)
        play_path.parent.mkdir(parents=True, exist_ok=True)
        base_legacy.save(play_path)

    engine = "macOS CoreText" if HAS_APPKIT else "Pillow"
    print(f"[{args.lang}] Сгенерированы небесные иконки ({engine}) с надписью '{label}'")


if __name__ == "__main__":
    main()
