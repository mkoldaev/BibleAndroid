#!/usr/bin/env python3
from __future__ import annotations
"""
Сборка одного, нескольких или всех 110 языков BibleAndroid в готовые APK / AAB.

Примеры:
  python3 tools/build_lang.py --lang ru --apk --aab
  python3 tools/build_lang.py --lang lt,zh,hin,it --aab
  python3 tools/build_lang.py --all --aab --xml-dir ../BibleXML
"""

import argparse
import json
import os
import shutil
import subprocess
import sys
from pathlib import Path


def detect_java_home() -> str | None:
    if os.environ.get("JAVA_HOME"):
        return os.environ["JAVA_HOME"]
    brew_jdk = Path("/opt/homebrew/opt/openjdk@17/libexec/openjdk.jdk/Contents/Home")
    if brew_jdk.is_dir():
        return str(brew_jdk)
    return None


def build_one(
    repo_root: Path,
    lang: str,
    build_apk: bool,
    build_aab: bool,
    release: bool,
    xml_dir: str,
    version_code: int | None,
) -> None:
    db_out = repo_root / "app" / "src" / "main" / "assets" / "bible.db"
    res_dir = repo_root / "app" / "src" / "main" / "res"
    dist_dir = repo_root / "dist" / lang
    dist_dir.mkdir(parents=True, exist_ok=True)

    # 1. Генерируем SQLite FTS5 базу
    db_cmd = [sys.executable, str(repo_root / "tools" / "build_bible_db.py"), "--lang", lang, "--output", str(db_out)]
    if xml_dir:
        db_cmd += ["--xml-dir", xml_dir]
    subprocess.run(db_cmd, check=True)

    # 2. Генерируем иконки и Feature Graphic (1024x500) для Google Play
    icon_cmd = [
        sys.executable,
        str(repo_root / "tools" / "generate_icon.py"),
        "--lang", lang,
        "--res-dir", str(res_dir),
        "--play-icon", str(dist_dir / "play_icon_512.png"),
    ]
    subprocess.run(icon_cmd, check=True)

    fg_cmd = [
        sys.executable,
        str(repo_root / "tools" / "generate_feature_graphic.py"),
        "--lang", lang,
        "--output", str(dist_dir / "feature_graphic_1024x500.png"),
    ]
    subprocess.run(fg_cmd, check=True)

    # 3. Запускаем Gradle
    tasks = []
    variant = "Release" if release else "Debug"
    if build_apk:
        tasks.append(f"assemble{variant}")
    if build_aab:
        tasks.append(f"bundle{variant}")

    gradlew = str(repo_root / ("gradlew.bat" if os.name == "nt" else "gradlew"))
    gradle_cmd = [gradlew, *tasks, f"-PLANG={lang}", "--no-daemon"]
    if version_code is not None:
        gradle_cmd.append(f"-PVERSION_CODE={version_code}")

    env = dict(os.environ)
    java_home = detect_java_home()
    if java_home:
        env["JAVA_HOME"] = java_home
        env["PATH"] = f"{java_home}/bin:" + env.get("PATH", "")

    subprocess.run(gradle_cmd, cwd=str(repo_root), env=env, check=True)

    # 4. Копируем артефакты в dist/<lang>/
    v_lower = variant.lower()
    if build_apk:
        apk_dir = repo_root / "app" / "build" / "outputs" / "apk" / v_lower
        apks = sorted(apk_dir.glob("*.apk"))
        if apks:
            dst = dist_dir / f"bible-{lang}-{v_lower}.apk"
            shutil.copy2(apks[0], dst)
            print(f"[{lang}] APK -> {dst} ({dst.stat().st_size / (1024*1024):.2f} МБ)")

    if build_aab:
        aab_dir = repo_root / "app" / "build" / "outputs" / "bundle" / v_lower
        aabs = sorted(aab_dir.glob("*.aab"))
        if aabs:
            dst = dist_dir / f"bible-{lang}-{v_lower}.aab"
            shutil.copy2(aabs[0], dst)
            print(f"[{lang}] AAB -> {dst} ({dst.stat().st_size / (1024*1024):.2f} МБ)")


def main() -> None:
    parser = argparse.ArgumentParser(description="Build BibleAndroid APK/AAB for one, several, or all 110 languages")
    parser.add_argument("--lang", default="", help="Comma-separated language codes (e.g. ru,lt,ara,zh)")
    parser.add_argument("--all", action="store_true", help="Build all languages from config/languages.json")
    parser.add_argument("--apk", action="store_true", help="Build APK")
    parser.add_argument("--aab", action="store_true", help="Build Android App Bundle (for Google Play)")
    parser.add_argument("--debug", action="store_true", help="Build debug variant instead of release")
    parser.add_argument("--xml-dir", default="", help="Optional local path to mkoldaev/BibleXML clone")
    parser.add_argument("--version-code", type=int, default=None, help="Override versionCode")
    args = parser.parse_args()

    repo_root = Path(__file__).resolve().parent.parent
    langs_data = json.loads((repo_root / "config" / "languages.json").read_text(encoding="utf-8"))
    all_codes = [x["code"] for x in langs_data]

    if args.all:
        targets = all_codes
    elif args.lang:
        targets = [x.strip() for x in args.lang.split(",") if x.strip()]
    else:
        sys.exit("Укажите --lang ru,lt или --all")

    build_apk = args.apk or (not args.apk and not args.aab)
    build_aab = args.aab

    for code in targets:
        if code not in all_codes:
            sys.exit(f"Неизвестный код языка: {code}")
        build_one(
            repo_root=repo_root,
            lang=code,
            build_apk=build_apk,
            build_aab=build_aab,
            release=not args.debug,
            xml_dir=args.xml_dir,
            version_code=args.version_code,
        )


if __name__ == "__main__":
    main()
