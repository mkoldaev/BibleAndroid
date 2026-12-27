#!/usr/bin/env python3
from __future__ import annotations
"""
Автоматическая выгрузка собранных .aab + графики + скриншотов + описаний из dist/<lang>/
в Google Play через официальный Google Play Developer API v3.

Зависимости:
  pip install google-api-python-client google-auth

Примеры:
  python3 tools/publish_play.py --lang ru --dry-run
  python3 tools/publish_play.py --lang ru --track production --upload-listing
  python3 tools/publish_play.py --all --track production --upload-listing
"""

import argparse
import json
import os
import sys
from pathlib import Path

PLAY_LOCALE_MAP = {
    "ru": "ru-RU",
    "en": "en-US",
    "uk": "uk",
    "be": "be",
    "de": "de-DE",
    "fr": "fr-FR",
    "es": "es-ES",
    "it": "it-IT",
    "pt": "pt-BR",
    "pl": "pl-PL",
    "lt": "lt",
    "lv": "lv",
    "et": "et",
    "fi": "fi-FI",
    "sv": "sv-SE",
    "no": "no-NO",
    "da": "da-DK",
    "cs": "cs-CZ",
    "sk": "sk",
    "hu": "hu-HU",
    "ro": "ro",
    "bg": "bg",
    "hr": "hr",
    "sr": "sr",
    "sl": "sl",
    "tr": "tr-TR",
    "gr": "el-GR",
    "du": "nl-NL",
    "af": "af",
    "ara": "ar",
    "heb": "iw-IL",
    "fa": "fa",
    "ur": "ur",
    "hin": "hi-IN",
    "bn": "bn-BD",
    "tam": "ta-IN",
    "te": "te-IN",
    "kn": "kn-IN",
    "ml": "ml-IN",
    "mr": "mr-IN",
    "gu": "gu",
    "pa": "pa",
    "zh": "zh-CN",
    "jap": "ja-JP",
    "ko": "ko-KR",
    "th": "th",
    "vi": "vi",
    "id": "id",
    "ms": "ms",
    "tl": "fil",
    "sw": "sw",
    "am": "am",
    "ka": "ka-GE",
    "hy": "hy-AM",
    "az": "az-AZ",
    "kk": "kk",
    "ky": "ky-KG",
    "uz": "uz",
    "sq": "sq",
    "mk": "mk-MK",
    "is": "is-IS",
}


def load_dotenv(env_path: Path) -> dict[str, str]:
    data: dict[str, str] = {}
    if not env_path.is_file():
        return data
    for raw in env_path.read_text(encoding="utf-8").splitlines():
        line = raw.strip()
        if not line or line.startswith("#") or "=" not in line:
            continue
        k, v = line.split("=", 1)
        data[k.strip()] = v.strip().strip('"').strip("'")
    return data


def build_listing_texts(entry: dict) -> tuple[str, str, str]:
    code = entry["code"]
    icon_label = entry.get("iconLabel") or entry["nativeName"]
    translation = entry.get("translationName") or entry["nativeName"]
    native = entry["nativeName"]

    if code == "ru":
        title = "Библия — Синодальный перевод"
        short_desc = "Офлайн-Библия (66 книг) с мгновенным поиском, жестами и настройкой шрифта."
        full_desc = (
            "Автономная Библия на русском языке (Синодальный перевод, все 66 книг Ветхого и Нового Завета).\n\n"
            "Возможности:\n"
            "• 100% офлайн — работает без интернета, рекламы и сторонних разрешений.\n"
            "• Мгновенный полнотекстовый поиск: слова, точные фразы в кавычках, префиксы, фильтр по Ветхому/Новому Завету и текущей книге.\n"
            "• Удобные жесты чтения: свайп одним пальцем — смена главы, двумя пальцами — смена книги, сведение/разведение пальцев — плавное изменение размера шрифта (14–40 pt).\n"
            "• Строгое книжное оформление: 4 темы (Авто, Бумага, Светлая, Тёмная), выбор шрифта и межстрочного интервала.\n"
            "• Закладки, копирование и отправка стихов, автоматическое сохранение точной позиции чтения и шрифта.\n\n"
            "Сайт проекта: https://theholybible.site"
        )
    else:
        title = f"{icon_label} ({native})"
        if len(title) > 30:
            # Убираем повторение/длинную приставку, чтобы не обрывать скобку
            short_native = native.split()[-1] if " " in native else native
            alt = f"{icon_label} ({short_native})"
            title = alt if len(alt) <= 30 else icon_label[:30]
        cand1 = f"Offline Holy Bible in {native} ({translation}). Instant search, no ads."
        cand2 = f"Offline Holy Bible in {native}. Instant full-text search, no ads."
        cand3 = f"Offline Holy Bible in {native}. Full-text search, no ads."
        if len(cand1) <= 80:
            short_desc = cand1
        elif len(cand2) <= 80:
            short_desc = cand2
        else:
            short_desc = cand3[:80]
        full_desc = (
            f"Complete offline Holy Bible in {native} — {translation} (all 66 books of the Old and New Testament).\n\n"
            "Features:\n"
            "• 100% offline — works without Internet, requires zero permissions, no ads, no tracking.\n"
            "• Instant full-text search across the entire Bible (exact phrases, prefixes, book/testament filter).\n"
            "• Natural reading gestures: 1-finger swipe for next/previous chapter, 2-finger swipe for next/previous book, pinch-to-zoom font size (14–40 pt).\n"
            "• Clean minimalist themes (Auto, Warm Paper, Light, Dark), bookmarks, copy & share verses, automatic reading position restore.\n\n"
            "Website: https://theholybible.site"
        )
    return title, short_desc, full_desc


def upload_one(
    service,
    entry: dict,
    dist_dir: Path,
    track: str,
    release_notes: str,
    upload_listing: bool,
    dry_run: bool,
) -> None:
    code = entry["code"]
    package_name = entry["applicationId"]
    aab_path = dist_dir / f"bible-{code}-release.aab"
    icon_path = dist_dir / "play_icon_512.png"
    fg_path = dist_dir / "feature_graphic_1024x500.png"
    shots = sorted((dist_dir / "screenshots").glob("*.png")) if (dist_dir / "screenshots").is_dir() else []
    play_lang = PLAY_LOCALE_MAP.get(code, "en-US")
    title, short_desc, full_desc = build_listing_texts(entry)

    if dry_run:
        print(
            f"[DRY-RUN] {package_name} | AAB={aab_path.name} | track={track} | "
            f"locale={play_lang} | title='{title}' | icon={icon_path.is_file()} | "
            f"featureGraphic={fg_path.is_file()} | screenshots={len(shots)}"
        )
        return

    from googleapiclient.http import MediaFileUpload

    edit = service.edits().insert(body={}, packageName=package_name).execute()
    edit_id = edit["id"]

    # 1. Загружаем AAB
    media = MediaFileUpload(str(aab_path), mimetype="application/octet-stream", resumable=True)
    bundle = service.edits().bundles().upload(
        packageName=package_name,
        editId=edit_id,
        media_body=media,
    ).execute()
    version_code = bundle["versionCode"]

    # 2. Обновляем трек
    release_body = {
        "releases": [
            {
                "versionCodes": [str(version_code)],
                "status": "completed",
                "releaseNotes": [{"language": "en-US", "text": release_notes}],
            }
        ]
    }
    service.edits().tracks().update(
        packageName=package_name,
        editId=edit_id,
        track=track,
        body=release_body,
    ).execute()

    # 3. Загружаем описание, иконку, Feature Graphic и скриншоты (если включено)
    if upload_listing:
        service.edits().listings().update(
            packageName=package_name,
            editId=edit_id,
            language=play_lang,
            body={
                "title": title,
                "shortDescription": short_desc,
                "fullDescription": full_desc,
            },
        ).execute()

        if icon_path.is_file():
            service.edits().images().upload(
                packageName=package_name,
                editId=edit_id,
                language=play_lang,
                imageType="icon",
                media_body=MediaFileUpload(str(icon_path), mimetype="image/png"),
            ).execute()

        if fg_path.is_file():
            service.edits().images().upload(
                packageName=package_name,
                editId=edit_id,
                language=play_lang,
                imageType="featureGraphic",
                media_body=MediaFileUpload(str(fg_path), mimetype="image/png"),
            ).execute()

        if shots:
            service.edits().images().deleteall(
                packageName=package_name,
                editId=edit_id,
                language=play_lang,
                imageType="phoneScreenshots",
            ).execute()
            for shot in shots[:8]:
                service.edits().images().upload(
                    packageName=package_name,
                    editId=edit_id,
                    language=play_lang,
                    imageType="phoneScreenshots",
                    media_body=MediaFileUpload(str(shot), mimetype="image/png"),
                ).execute()

    service.edits().commit(packageName=package_name, editId=edit_id).execute()
    print(f"[OK] Опубликовано {package_name} (versionCode={version_code}, track={track}, locale={play_lang})")


def main() -> None:
    parser = argparse.ArgumentParser(description="Upload built AAB bundles and store listings to Google Play via API v3")
    parser.add_argument("--service-account", default="", help="Path to Google Play Service Account JSON (default from .env)")
    parser.add_argument("--lang", default="", help="Comma-separated language codes (e.g. ru,en,lt)")
    parser.add_argument("--all", action="store_true", help="Publish all languages that have a built AAB in dist/")
    parser.add_argument("--track", default="production", choices=["internal", "alpha", "beta", "production"])
    parser.add_argument("--upload-listing", action="store_true", help="Also upload title, descriptions, icon, feature graphic and screenshots")
    parser.add_argument("--notes", default="Offline Bible reader with instant full-text search, natural reading gestures, and Android 16 support.")
    parser.add_argument("--dry-run", action="store_true", help="Print actions without uploading")
    args = parser.parse_args()

    repo_root = Path(__file__).resolve().parent.parent
    dot_env = load_dotenv(repo_root / ".env")
    sa_path = args.service_account or os.environ.get("PLAY_SERVICE_ACCOUNT") or dot_env.get("PLAY_SERVICE_ACCOUNT") or "play-service-account.json"

    langs = {x["code"]: x for x in json.loads((repo_root / "config" / "languages.json").read_text(encoding="utf-8"))}

    if args.all:
        targets = [c for c in langs if (repo_root / "dist" / c / f"bible-{c}-release.aab").is_file()]
    elif args.lang:
        targets = [x.strip() for x in args.lang.split(",") if x.strip()]
    else:
        sys.exit("Укажите --lang ru,en или --all")

    service = None
    if not args.dry_run:
        from google.oauth2 import service_account
        from googleapiclient.discovery import build

        sa_file = repo_root / sa_path if not os.path.isabs(sa_path) else Path(sa_path)
        if not sa_file.is_file():
            sys.exit(f"Не найден Service Account JSON: {sa_file}")
        creds = service_account.Credentials.from_service_account_file(
            str(sa_file),
            scopes=["https://www.googleapis.com/auth/androidpublisher"],
        )
        service = build("androidpublisher", "v3", credentials=creds)

    for code in targets:
        if code not in langs:
            sys.exit(f"Неизвестный язык: {code}")
        dist_dir = repo_root / "dist" / code
        aab = dist_dir / f"bible-{code}-release.aab"
        if not aab.is_file():
            print(f"[SKIP] Нет файла {aab} — сначала соберите через tools/build_lang.py --lang {code} --aab")
            continue
        upload_one(
            service=service,
            entry=langs[code],
            dist_dir=dist_dir,
            track=args.track,
            release_notes=args.notes,
            upload_listing=args.upload_listing,
            dry_run=args.dry_run,
        )


if __name__ == "__main__":
    main()
