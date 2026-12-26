#!/usr/bin/env python3
from __future__ import annotations
"""
Генератор строгих книжных иконок для Android (adaptive foreground + legacy + Play Store 512x512).
Стиль: тёплая бумага (#FAF7F0), тонкая архивная рамка (#7A5C38), благородная антиквенная надпись
на родном языке.
"""

import argparse
import json
import os
import sys
from pathlib import Path
from PIL import Image, ImageDraw, ImageFont

BG_COLOR = (250, 247, 240, 255)      # #FAF7F0 Warm Paper
BORDER_COLOR = (122, 92, 56, 255)    # #7A5C38 Archival Bronze
TEXT_COLOR = (28, 27, 26, 255)       # #1C1B1A Deep Ink
SUB_COLOR = (122, 92, 56, 200)

FONT_CANDIDATES = [
    "/System/Library/Fonts/Supplemental/Georgia Bold.ttf",
    "/System/Library/Fonts/Supplemental/Times New Roman Bold.ttf",
    "/System/Library/Fonts/Supplemental/Arial Unicode.ttf",
    "/System/Library/Fonts/Helvetica.ttc",
    "/usr/share/fonts/truetype/noto/NotoSerif-Bold.ttf",
    "/usr/share/fonts/truetype/dejavu/DejaVuSerif-Bold.ttf",
    "/usr/share/fonts/truetype/freefont/FreeSerifBold.ttf",
]


def load_font(size: int) -> ImageFont.FreeTypeFont | ImageFont.ImageFont:
    for path in FONT_CANDIDATES:
        if os.path.isfile(path):
            try:
                return ImageFont.truetype(path, size=size)
            except OSError:
                continue
    return ImageFont.load_default()


def render_icon(label: str, size: int, adaptive_foreground: bool = False) -> Image.Image:
    bg = (0, 0, 0, 0) if adaptive_foreground else BG_COLOR
    img = Image.new("RGBA", (size, size), bg)
    draw = ImageDraw.Draw(img)

    # Для adaptive foreground безопасная зона — центральные 66%
    pad = int(size * (0.20 if adaptive_foreground else 0.08))
    radius = int(size * 0.06)

    if not adaptive_foreground:
        draw.rounded_rectangle(
            [pad, pad, size - pad, size - pad],
            radius=radius,
            outline=BORDER_COLOR,
            width=max(2, size // 64),
        )
    else:
        draw.rounded_rectangle(
            [pad, pad, size - pad, size - pad],
            radius=radius,
            fill=BG_COLOR,
            outline=BORDER_COLOR,
            width=max(2, size // 64),
        )

    # Подбираем максимальный кегль, чтобы текст аккуратно вписался в 72% ширины рамки
    max_w = int((size - 2 * pad) * 0.80)
    max_h = int((size - 2 * pad) * 0.45)

    chosen_font = load_font(max(12, size // 6))
    for font_size in range(size // 4, 10, -2):
        f = load_font(font_size)
        bbox = draw.textbbox((0, 0), label, font=f)
        tw, th = bbox[2] - bbox[0], bbox[3] - bbox[1]
        if tw <= max_w and th <= max_h:
            chosen_font = f
            break

    bbox = draw.textbbox((0, 0), label, font=chosen_font)
    tw, th = bbox[2] - bbox[0], bbox[3] - bbox[1]
    tx = (size - tw) / 2 - bbox[0]
    ty = (size - th) / 2 - bbox[1]
    draw.text((tx, ty), label, font=chosen_font, fill=TEXT_COLOR)

    # Тонкая декоративная черта под названием
    line_y = int(size * (0.64 if adaptive_foreground else 0.68))
    line_half = int((size - 2 * pad) * 0.22)
    cx = size // 2
    draw.line(
        [(cx - line_half, line_y), (cx + line_half, line_y)],
        fill=SUB_COLOR,
        width=max(1, size // 128),
    )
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

    for folder, (legacy_px, fg_px) in densities.items():
        out_dir = res_dir / folder
        out_dir.mkdir(parents=True, exist_ok=True)
        render_icon(label, legacy_px, adaptive_foreground=False).save(out_dir / "ic_launcher.png")
        render_icon(label, legacy_px, adaptive_foreground=False).save(out_dir / "ic_launcher_round.png")
        render_icon(label, fg_px, adaptive_foreground=True).save(out_dir / "ic_launcher_foreground.png")

    if args.play_icon:
        play_path = Path(args.play_icon)
        play_path.parent.mkdir(parents=True, exist_ok=True)
        render_icon(label, 512, adaptive_foreground=False).save(play_path)

    print(f"[{args.lang}] Сгенерированы иконки с надписью '{label}'")


if __name__ == "__main__":
    main()
