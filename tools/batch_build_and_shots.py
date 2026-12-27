#!/usr/bin/env python3
from __future__ import annotations
"""
Конвейерная сборка AAB + графика + 4 скриншота (headless-эмулятор) для всех языков BibleAndroid.
Исключает ru (уже опубликован) и af (исключён по авторским правам).
Использует прогретый Gradle-демон для ускорения сборки в 2-3 раза.
"""

import argparse
import json
import os
import shutil
import subprocess
import sys
import time
from pathlib import Path

EXCLUDED = {"af"}
PRIORITY = [
    "en", "uk", "be", "de", "fr", "es", "it", "pt", "pl", "lt",
    "zh", "ara", "heb", "hin", "ko", "jap", "tr", "id", "vi", "th",
]

EMU = "/opt/homebrew/share/android-commandlinetools/emulator/emulator"
ADB = "/opt/homebrew/share/android-commandlinetools/platform-tools/adb"
JAVA_HOME = "/opt/homebrew/opt/openjdk@17/libexec/openjdk.jdk/Contents/Home"


def is_ready(dist_dir: Path, code: str) -> bool:
    aab = dist_dir / f"bible-{code}-release.aab"
    icon = dist_dir / "play_icon_512.png"
    fg = dist_dir / "feature_graphic_1024x500.png"
    shots = [dist_dir / "screenshots" / f"{n}.png" for n in ("01_reader", "02_books", "03_appearance", "04_search")]
    return aab.is_file() and icon.is_file() and fg.is_file() and all(s.is_file() and s.stat().st_size > 20_000 for s in shots)


def find_emulator_serial() -> str:
    out = subprocess.check_output([ADB, "devices"]).decode()
    for line in out.splitlines()[1:]:
        parts = line.split()
        if len(parts) >= 2 and parts[0].startswith("emulator-") and parts[1] == "device":
            return parts[0]
    return ""


def ensure_emulator() -> str:
    serial = find_emulator_serial()
    if serial:
        return serial
    print("[EMU] Запускаю headless Pixel_Bible_API35...", flush=True)
    log_f = open("/tmp/emu_batch_shots.log", "wb")
    subprocess.Popen(
        [EMU, "-avd", "Pixel_Bible_API35", "-no-window", "-no-audio", "-no-snapshot-save", "-gpu", "swiftshader_indirect"],
        stdout=log_f,
        stderr=subprocess.STDOUT,
    )
    for _ in range(90):
        time.sleep(2)
        serial = find_emulator_serial()
        if serial:
            try:
                boot = subprocess.check_output([ADB, "-s", serial, "shell", "getprop", "sys.boot_completed"]).decode().strip()
                if boot == "1":
                    time.sleep(2)
                    print(f"[EMU] Готов: {serial}", flush=True)
                    return serial
            except Exception:
                pass
    raise RuntimeError("Не удалось дождаться загрузки эмулятора Pixel_Bible_API35")


def build_and_capture_one(repo_root: Path, xml_dir: Path, entry: dict, serial: str) -> None:
    code = entry["code"]
    pkg = entry["applicationId"]
    db_out = repo_root / "app" / "src" / "main" / "assets" / "bible.db"
    res_dir = repo_root / "app" / "src" / "main" / "res"
    dist_dir = repo_root / "dist" / code
    dist_dir.mkdir(parents=True, exist_ok=True)

    t0 = time.time()
    # 1. SQLite FTS5
    subprocess.run(
        [sys.executable, str(repo_root / "tools" / "build_bible_db.py"), "--lang", code, "--output", str(db_out), "--xml-dir", str(xml_dir)],
        check=True,
        stdout=subprocess.DEVNULL,
    )
    # 2. Иконки + Feature Graphic
    subprocess.run(
        [sys.executable, str(repo_root / "tools" / "generate_icon.py"), "--lang", code, "--res-dir", str(res_dir), "--play-icon", str(dist_dir / "play_icon_512.png")],
        check=True,
        stdout=subprocess.DEVNULL,
    )
    subprocess.run(
        [sys.executable, str(repo_root / "tools" / "generate_feature_graphic.py"), "--lang", code, "--output", str(dist_dir / "feature_graphic_1024x500.png")],
        check=True,
        stdout=subprocess.DEVNULL,
    )
    # 3. Gradle с прогретым демоном (без --no-daemon)
    env = dict(os.environ)
    env["JAVA_HOME"] = JAVA_HOME
    env["PATH"] = f"{JAVA_HOME}/bin:" + env.get("PATH", "")
    subprocess.run(
        [str(repo_root / "gradlew"), "assembleRelease", "bundleRelease", f"-PLANG={code}", "-q"],
        cwd=str(repo_root),
        env=env,
        check=True,
    )

    apk_src = sorted((repo_root / "app" / "build" / "outputs" / "apk" / "release").glob("*.apk"))[0]
    aab_src = sorted((repo_root / "app" / "build" / "outputs" / "bundle" / "release").glob("*.aab"))[0]
    aab_dst = dist_dir / f"bible-{code}-release.aab"
    shutil.copy2(aab_src, aab_dst)

    # 4. Установка APK и снятие 4 скриншотов
    subprocess.run([ADB, "-s", serial, "install", "-r", str(apk_src)], check=True, stdout=subprocess.DEVNULL)
    subprocess.run(
        [sys.executable, str(repo_root / "tools" / "capture_screenshots.py"), "--lang", code, "--serial", serial],
        check=True,
        stdout=subprocess.DEVNULL,
    )
    subprocess.run([ADB, "-s", serial, "uninstall", pkg], check=False, stdout=subprocess.DEVNULL, stderr=subprocess.DEVNULL)

    dt = time.time() - t0
    print(f"[OK] {code} ({pkg}) | AAB={aab_dst.stat().st_size/(1024*1024):.2f} MB | {dt:.1f}s", flush=True)


def main() -> None:
    parser = argparse.ArgumentParser()
    parser.add_argument("--xml-dir", default="/Users/max/work/bible/BibleXML")
    parser.add_argument("--limit", type=int, default=0)
    args = parser.parse_args()

    repo_root = Path(__file__).resolve().parent.parent
    xml_dir = Path(args.xml_dir)
    langs_list = json.loads((repo_root / "config" / "languages.json").read_text(encoding="utf-8"))
    by_code = {x["code"]: x for x in langs_list}

    ordered_codes = [c for c in PRIORITY if c in by_code and c not in EXCLUDED]
    ordered_codes += [x["code"] for x in langs_list if x["code"] not in ordered_codes and x["code"] not in EXCLUDED and x["code"] != "ru"]

    progress_file = repo_root / "dist" / "build_progress.json"
    progress = {"done": [], "failed": {}, "excluded": sorted(EXCLUDED)}
    if progress_file.is_file():
        try:
            progress = json.loads(progress_file.read_text(encoding="utf-8"))
        except Exception:
            pass

    serial = ensure_emulator()
    built_now = 0
    for idx, code in enumerate(ordered_codes, 1):
        dist_dir = repo_root / "dist" / code
        if is_ready(dist_dir, code):
            if code not in progress["done"]:
                progress["done"].append(code)
            continue
        try:
            serial = ensure_emulator()
            build_and_capture_one(repo_root, xml_dir, by_code[code], serial)
            if code not in progress["done"]:
                progress["done"].append(code)
            progress["failed"].pop(code, None)
            built_now += 1
        except Exception as e:
            print(f"[ERR] {code}: {e}", flush=True)
            progress["failed"][code] = str(e)
        progress_file.write_text(json.dumps(progress, ensure_ascii=False, indent=2), encoding="utf-8")
        if args.limit and built_now >= args.limit:
            break

    print(f"[DONE] Готово языков: {len(progress['done'])}/{len(ordered_codes)}, ошибок: {len(progress['failed'])}", flush=True)
    # Останавливаем эмулятор по завершении всех сборок
    if not args.limit:
        subprocess.run([ADB, "-s", serial, "emu", "kill"], check=False)


if __name__ == "__main__":
    main()
