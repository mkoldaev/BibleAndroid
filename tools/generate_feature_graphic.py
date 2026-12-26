#!/usr/bin/env python3
from __future__ import annotations
"""
Генератор Google Play Feature Graphic (1024x500 PNG) в едином светлом небесно-облачном стиле
для любого из 110 языков.
"""

import argparse
import io
import json
import sys
from pathlib import Path
from PIL import Image, ImageDraw, ImageFilter

from generate_icon import HAS_APPKIT, load_linux_font

W, H = 1024, 500
SHADOW_COLOR = (12, 48, 92, 130)

if HAS_APPKIT:
    import AppKit  # type: ignore
    import Foundation  # type: ignore


def render_macos_line(text: str, font_size: int, weight: float, width: int, height: int) -> Image.Image:
    rep = AppKit.NSBitmapImageRep.alloc().initWithBitmapDataPlanes_pixelsWide_pixelsHigh_bitsPerSample_samplesPerPixel_hasAlpha_isPlanar_colorSpaceName_bytesPerRow_bitsPerPixel_(
        None, width, height, 8, 4, True, False, AppKit.NSCalibratedRGBColorSpace, 0, 0
    )
    ctx = AppKit.NSGraphicsContext.graphicsContextWithBitmapImageRep_(rep)
    AppKit.NSGraphicsContext.saveGraphicsState()
    AppKit.NSGraphicsContext.setCurrentContext_(ctx)

    AppKit.NSColor.clearColor().set()
    AppKit.NSRectFill(Foundation.NSMakeRect(0, 0, width, height))

    font = AppKit.NSFont.systemFontOfSize_weight_(float(font_size), weight)
    para = AppKit.NSMutableParagraphStyle.alloc().init()
    para.setAlignment_(AppKit.NSTextAlignmentCenter)
    attrs = {
        AppKit.NSFontAttributeName: font,
        AppKit.NSForegroundColorAttributeName: AppKit.NSColor.whiteColor(),
        AppKit.NSParagraphStyleAttributeName: para,
    }
    ns_str = Foundation.NSAttributedString.alloc().initWithString_attributes_(text, attrs)
    bounds = ns_str.boundingRectWithSize_options_(
        Foundation.NSMakeSize(width, height),
        AppKit.NSStringDrawingUsesLineFragmentOrigin | AppKit.NSStringDrawingUsesFontLeading,
    )
    x = (width - bounds.size.width) / 2.0
    y = (height - bounds.size.height) / 2.0
    ns_str.drawWithRect_options_(
        Foundation.NSMakeRect(x, y, bounds.size.width + 6.0, bounds.size.height + 6.0),
        AppKit.NSStringDrawingUsesLineFragmentOrigin | AppKit.NSStringDrawingUsesFontLeading,
    )
    AppKit.NSGraphicsContext.restoreGraphicsState()
    png = rep.representationUsingType_properties_(AppKit.NSBitmapImageFileTypePNG, {})
    return Image.open(io.BytesIO(bytes(png))).convert("RGBA")


def composite_with_shadow(base: Image.Image, text_layer: Image.Image, dy_offset: int) -> None:
    alpha = text_layer.split()[3]
    shadow = Image.new("RGBA", text_layer.size, SHADOW_COLOR)
    shadow.putalpha(alpha.point(lambda a: int(a * (SHADOW_COLOR[3] / 255.0))))
    shadow = shadow.filter(ImageFilter.GaussianBlur(radius=6))
    base.alpha_composite(shadow, (0, dy_offset + 3))
    base.alpha_composite(text_layer, (0, dy_offset))


def build_feature_graphic(title: str, subtitle: str, out_path: Path) -> None:
    bg_path = Path(__file__).resolve().parent / "icon_bg_sky.jpg"
    src = Image.open(bg_path).convert("RGBA")
    # Берём широкий кадр из неба с солнцем сверху и облаками снизу
    bg = src.resize((W, H), Image.Resampling.LANCZOS)

    if HAS_APPKIT:
        title_size = 96 if len(title) <= 10 else (76 if len(title) <= 16 else 60)
        title_layer = render_macos_line(title, title_size, AppKit.NSFontWeightBold, W, 180)
        sub_layer = render_macos_line(subtitle, 30, AppKit.NSFontWeightMedium, W, 90)
        site_layer = render_macos_line("theholybible.site", 22, AppKit.NSFontWeightRegular, W, 60)
    else:
        title_layer = Image.new("RGBA", (W, 180), (0, 0, 0, 0))
        d1 = ImageDraw.Draw(title_layer)
        f1 = load_linux_font(title, 82 if len(title) <= 12 else 60)
        bb1 = d1.textbbox((0, 0), title, font=f1)
        d1.text(((W - (bb1[2] - bb1[0])) / 2, (180 - (bb1[3] - bb1[1])) / 2), title, font=f1, fill=(255, 255, 255, 255))

        sub_layer = Image.new("RGBA", (W, 90), (0, 0, 0, 0))
        d2 = ImageDraw.Draw(sub_layer)
        f2 = load_linux_font(subtitle, 28)
        bb2 = d2.textbbox((0, 0), subtitle, font=f2)
        d2.text(((W - (bb2[2] - bb2[0])) / 2, (90 - (bb2[3] - bb2[1])) / 2), subtitle, font=f2, fill=(255, 255, 255, 255))

        site_layer = Image.new("RGBA", (W, 60), (0, 0, 0, 0))
        d3 = ImageDraw.Draw(site_layer)
        f3 = load_linux_font("theholybible.site", 22)
        bb3 = d3.textbbox((0, 0), "theholybible.site", font=f3)
        d3.text(((W - (bb3[2] - bb3[0])) / 2, (60 - (bb3[3] - bb3[1])) / 2), "theholybible.site", font=f3, fill=(255, 255, 255, 235))

    composite_with_shadow(bg, title_layer, 115)
    composite_with_shadow(bg, sub_layer, 265)
    composite_with_shadow(bg, site_layer, 365)

    out_path.parent.mkdir(parents=True, exist_ok=True)
    bg.convert("RGB").save(out_path, "PNG", optimize=True)


def main() -> None:
    parser = argparse.ArgumentParser(description="Generate 1024x500 Google Play Feature Graphic")
    parser.add_argument("--lang", required=True)
    parser.add_argument("--output", required=True)
    args = parser.parse_args()

    repo_root = Path(__file__).resolve().parent.parent
    langs = {x["code"]: x for x in json.loads((repo_root / "config" / "languages.json").read_text(encoding="utf-8"))}
    if args.lang not in langs:
        sys.exit(f"Язык '{args.lang}' не найден")

    entry = langs[args.lang]
    title = entry.get("iconLabel") or entry["nativeName"]
    subtitle = entry.get("translationName") or entry["nativeName"]
    build_feature_graphic(title, subtitle, Path(args.output))
    print(f"[{args.lang}] Feature Graphic 1024x500 -> {args.output}")


if __name__ == "__main__":
    main()
