#!/usr/bin/env python3
from __future__ import annotations
"""
Автоматическая выгрузка собранных .aab из dist/<lang>/ в Google Play
через официальный Google Play Developer API v3.

Зависимости:
  pip install google-api-python-client google-auth

Примеры:
  python3 tools/publish_play.py --service-account play-service-account.json --lang lt,zh,hin,it --dry-run
  python3 tools/publish_play.py --service-account play-service-account.json --lang lt --track production
"""

import argparse
import json
import sys
from pathlib import Path


def upload_one(service, package_name: str, aab_path: Path, track: str, release_notes: str, dry_run: bool) -> None:
    if dry_run:
        print(f"[DRY-RUN] {package_name} <- {aab_path.name} (track={track})")
        return

    from googleapiclient.http import MediaFileUpload

    edit = service.edits().insert(body={}, packageName=package_name).execute()
    edit_id = edit["id"]

    media = MediaFileUpload(str(aab_path), mimetype="application/octet-stream", resumable=True)
    bundle = service.edits().bundles().upload(
        packageName=package_name,
        editId=edit_id,
        media_body=media,
    ).execute()
    version_code = bundle["versionCode"]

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

    service.edits().commit(packageName=package_name, editId=edit_id).execute()
    print(f"[OK] Опубликовано {package_name} (versionCode={version_code}, track={track})")


def main() -> None:
    parser = argparse.ArgumentParser(description="Upload built AAB bundles to Google Play via Developer API")
    parser.add_argument("--service-account", required=True, help="Path to Google Play Service Account JSON")
    parser.add_argument("--lang", default="", help="Comma-separated language codes (e.g. lt,zh,hin,it)")
    parser.add_argument("--all", action="store_true", help="Publish all languages that have a built AAB in dist/")
    parser.add_argument("--track", default="production", choices=["internal", "alpha", "beta", "production"])
    parser.add_argument("--notes", default="Updated to latest Android API, added fast offline full-text search and typography settings.")
    parser.add_argument("--dry-run", action="store_true", help="Print actions without uploading")
    args = parser.parse_args()

    repo_root = Path(__file__).resolve().parent.parent
    langs = {x["code"]: x for x in json.loads((repo_root / "config" / "languages.json").read_text(encoding="utf-8"))}

    if args.all:
        targets = [c for c in langs if (repo_root / "dist" / c / f"bible-{c}-release.aab").is_file()]
    elif args.lang:
        targets = [x.strip() for x in args.lang.split(",") if x.strip()]
    else:
        sys.exit("Укажите --lang lt,zh или --all")

    service = None
    if not args.dry_run:
        from google.oauth2 import service_account
        from googleapiclient.discovery import build

        creds = service_account.Credentials.from_service_account_file(
            args.service_account,
            scopes=["https://www.googleapis.com/auth/androidpublisher"],
        )
        service = build("androidpublisher", "v3", credentials=creds)

    for code in targets:
        if code not in langs:
            sys.exit(f"Неизвестный язык: {code}")
        aab = repo_root / "dist" / code / f"bible-{code}-release.aab"
        if not aab.is_file():
            print(f"[SKIP] Нет файла {aab} — сначала соберите через tools/build_lang.py --lang {code} --aab")
            continue
        upload_one(
            service=service,
            package_name=langs[code]["applicationId"],
            aab_path=aab,
            track=args.track,
            release_notes=args.notes,
            dry_run=args.dry_run,
        )


if __name__ == "__main__":
    main()
