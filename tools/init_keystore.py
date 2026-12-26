#!/usr/bin/env python3
from __future__ import annotations
"""
Генерирует Google Play Upload Keystore (.jks) по параметрам из .env
и экспортирует публичный сертификат upload_certificate.pem (для Play Console / Play App Signing).
"""

import os
import subprocess
import sys
from pathlib import Path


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


def find_keytool() -> str:
    candidates = [
        "/opt/homebrew/opt/openjdk@17/libexec/openjdk.jdk/Contents/Home/bin/keytool",
        os.path.join(os.environ.get("JAVA_HOME", ""), "bin", "keytool"),
        "keytool",
    ]
    for c in candidates:
        if c == "keytool" or os.path.isfile(c):
            return c
    return "keytool"


def main() -> None:
    repo_root = Path(__file__).resolve().parent.parent
    env = load_dotenv(repo_root / ".env")

    ks_rel = os.environ.get("KEYSTORE_PATH") or env.get("KEYSTORE_PATH") or "keys/bible_upload.jks"
    ks_pass = os.environ.get("KEYSTORE_PASSWORD") or env.get("KEYSTORE_PASSWORD")
    key_alias = os.environ.get("KEY_ALIAS") or env.get("KEY_ALIAS") or "bible_upload"
    key_pass = os.environ.get("KEY_PASSWORD") or env.get("KEY_PASSWORD") or ks_pass

    if not ks_pass:
        sys.exit("Не задан KEYSTORE_PASSWORD в .env или переменных окружения.")

    ks_path = repo_root / ks_rel
    ks_path.parent.mkdir(parents=True, exist_ok=True)
    cert_path = ks_path.parent / "upload_certificate.pem"
    keytool = find_keytool()

    if ks_path.exists():
        print(f"Keystore уже существует: {ks_path}")
    else:
        subprocess.run(
            [
                keytool, "-genkeypair", "-v",
                "-keystore", str(ks_path),
                "-storetype", "PKCS12",
                "-alias", key_alias,
                "-keyalg", "RSA",
                "-keysize", "2048",
                "-validity", "10000",
                "-storepass", ks_pass,
                "-keypass", key_pass,
                "-dname", "CN=Maksim Koldaev, OU=BibleAndroid, O=Dobro, C=RU",
            ],
            check=True,
        )
        os.chmod(ks_path, 0o600)
        print(f"Создан upload keystore: {ks_path}")

    subprocess.run(
        [
            keytool, "-export", "-rfc",
            "-keystore", str(ks_path),
            "-alias", key_alias,
            "-storepass", ks_pass,
            "-file", str(cert_path),
        ],
        check=True,
    )
    print(f"Экспортирован публичный сертификат для Play Console: {cert_path}")


if __name__ == "__main__":
    main()
