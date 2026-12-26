#!/usr/bin/env python3
from __future__ import annotations
"""
Автоматически снимает 4 чистых скриншота для Google Play Store прямо с подключённого Android-устройства
или эмулятора для заданного языка:
  01_reader.png      — главный экран чтения
  02_books.png       — выбор книги/главы
  03_appearance.png  — настройки шрифта и темы (Aa)
  04_search.png      — полнотекстовый поиск
"""

import argparse
import json
import subprocess
import sys
import time
from pathlib import Path

ADB = "/opt/homebrew/share/android-commandlinetools/platform-tools/adb"


def adb(serial: str, *args: str) -> bytes:
    cmd = [ADB]
    if serial:
        cmd += ["-s", serial]
    cmd += list(args)
    return subprocess.check_output(cmd)


def get_screen_size(serial: str) -> tuple[int, int]:
    out = adb(serial, "shell", "wm", "size").decode()
    # Physical size: 720x1612
    for line in out.splitlines():
        if "x" in line:
            parts = line.strip().split()[-1].split("x")
            if len(parts) == 2 and parts[0].isdigit() and parts[1].isdigit():
                return int(parts[0]), int(parts[1])
    return 1080, 2400


def screencap(serial: str, out_file: Path) -> None:
    out_file.parent.mkdir(parents=True, exist_ok=True)
    data = adb(serial, "exec-out", "screencap", "-p")
    out_file.write_bytes(data)
    print(f"  Скриншот -> {out_file} ({len(data)//1024} КБ)")


def main() -> None:
    parser = argparse.ArgumentParser(description="Capture 4 Google Play phone screenshots via ADB")
    parser.add_argument("--lang", required=True)
    parser.add_argument("--serial", default="", help="Optional adb device serial")
    parser.add_argument("--out-dir", default="", help="Output directory (default: dist/<lang>/screenshots)")
    args = parser.parse_args()

    repo_root = Path(__file__).resolve().parent.parent
    langs = {x["code"]: x for x in json.loads((repo_root / "config" / "languages.json").read_text(encoding="utf-8"))}
    if args.lang not in langs:
        sys.exit(f"Язык '{args.lang}' не найден")

    entry = langs[args.lang]
    pkg = entry["applicationId"]
    is_rtl = bool(entry.get("isRtl", False))
    out_dir = Path(args.out_dir) if args.out_dir else (repo_root / "dist" / args.lang / "screenshots")

    w, h = get_screen_size(args.serial)
    top_y = int(h * 0.085)

    # Запуск чистого состояния на Главе 1
    adb(args.serial, "shell", "pm", "clear", pkg)
    adb(args.serial, "shell", "am", "start", "-n", f"{pkg}/in.dobro.bible.MainActivity")
    time.sleep(3.5)

    # 1. Главный экран чтения
    screencap(args.serial, out_dir / "01_reader.png")

    # 2. Выбор книги/главы (тап по заголовку книги)
    book_x = int(w * (0.78 if is_rtl else 0.22))
    adb(args.serial, "shell", "input", "tap", str(book_x), str(top_y))
    time.sleep(1.0)
    screencap(args.serial, out_dir / "02_books.png")
    adb(args.serial, "shell", "input", "keyevent", "4")  # Back
    time.sleep(0.8)

    # 3. Настройки шрифта и темы (Aa)
    aa_x = int(w * (0.19 if is_rtl else 0.81))
    adb(args.serial, "shell", "input", "tap", str(aa_x), str(top_y))
    time.sleep(1.0)
    screencap(args.serial, out_dir / "03_appearance.png")
    adb(args.serial, "shell", "input", "keyevent", "4")
    time.sleep(0.8)

    # 4. Полнотекстовый поиск
    search_x = int(w * (0.31 if is_rtl else 0.69))
    adb(args.serial, "shell", "input", "tap", str(search_x), str(top_y))
    time.sleep(1.0)
    screencap(args.serial, out_dir / "04_search.png")
    adb(args.serial, "shell", "input", "keyevent", "4")


if __name__ == "__main__":
    main()
