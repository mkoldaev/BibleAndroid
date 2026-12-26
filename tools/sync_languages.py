#!/usr/bin/env python3
from __future__ import annotations
"""
Генерирует config/languages.json со всеми 110 языками из mkoldaev/BibleXML.
Подхватывает дополнительные переводы UI из ../BibleFullSearch/i18n/langs/*.json,
если локально доступен соседний репозиторий.
"""

import json
import os
import re
import shutil
import subprocess
import sys
import urllib.request
from pathlib import Path

BIBLEXML_README_URL = "https://raw.githubusercontent.com/mkoldaev/BibleXML/main/README.md"

# Языки с письмом справа налево (RTL)
RTL_LANGS = {"ara", "fa", "heb", "ps", "sd", "syr", "ug", "ur"}

# Языки без пробелов между словами (используем FTS5 trigram)
TRIGRAM_LANGS = {"zh", "jap", "ko", "th", "km", "lo", "my"}

# Языки, где нормализуем ё/Ё -> е/е при индексации и поиске
YO_NORM_LANGS = {"ru", "be", "ba", "ce", "cv", "kk", "ky", "mn", "tg", "tt"}

# Короткие названия для строгой книжной иконки (fallback — первое слово/родное имя)
ICON_LABELS = {
    "ru": "Библия",
    "en": "Holy Bible",
    "lt": "Biblija",
    "it": "Bibbia",
    "es": "Biblia",
    "fr": "La Bible",
    "de": "Die Bibel",
    "pt": "Bíblia",
    "pl": "Biblia",
    "uk": "Біблія",
    "be": "Біблія",
    "bg": "Библия",
    "sr": "Библија",
    "hr": "Biblija",
    "bs": "Biblija",
    "sl": "Sveto pismo",
    "cs": "Bible",
    "sk": "Biblia",
    "ro": "Biblia",
    "hu": "Biblia",
    "fi": "Raamattu",
    "et": "Piibel",
    "lv": "Bībele",
    "da": "Bibelen",
    "no": "Bibelen",
    "sv": "Bibeln",
    "is": "Biblían",
    "du": "Bijbel",
    "af": "Bybel",
    "tr": "Kutsal Kitap",
    "az": "Müqəddəs Kitab",
    "kk": "Киелі кітап",
    "ky": "Ыйык Китеп",
    "uz": "Muqaddas Kitob",
    "el": "Αγία Γραφή",
    "gr": "Αγία Γραφή",
    "hy": "Աստվածաշունչ",
    "ka": "ბიბლია",
    "ara": "الكتاب المقدس",
    "heb": "תנ״ך",
    "fa": "کتاب مقدس",
    "ur": "بائبل",
    "hin": "पवित्र बाइबिल",
    "bn": "পবিত্র বাইবেল",
    "tam": "பரிசுத்த வேதாகமம்",
    "te": "పరిశుద్ధ గ్రంథము",
    "kn": "ಪವಿತ್ರ ಬೈಬಲ್",
    "ml": "സത്യവേദപുസ്തകം",
    "gu": "પવિત્ર બાઇબલ",
    "mr": "पवित्र शास्त्र",
    "pa": "ਪਵਿੱਤਰ ਬਾਈਬਲ",
    "zh": "圣经",
    "jap": "聖書",
    "ko": "성경",
    "th": "พระคัมภีร์",
    "vi": "Kinh Thánh",
    "id": "Alkitab",
    "ms": "Alkitab",
    "tl": "Ang Biblia",
    "sw": "Biblia",
    "am": "መጽሐፍ ቅዱስ",
    "la": "Biblia",
    "sq": "Bibla",
    "mk": "Библија",
    "as": "পবিত্ৰ বাইবেল",
    "ca": "La Bíblia",
    "cu": "Библїа",
    "cy": "Y Beibl",
    "eo": "La Biblio",
    "eu": "Biblia",
    "ga": "An Bíobla",
    "gd": "Am Bìoball",
    "gl": "A Biblia",
    "ha": "Baibul",
    "km": "ព្រះគម្ពីរ",
    "ln": "Biblia",
    "lo": "ພະຄຳພີ",
    "mi": "Te Paipera",
    "my": "သမ္မာကျမ်းစာ",
    "ne": "पवित्र बाइबल",
    "om": "Macaafa Qulqulluu",
    "or": "ପବିତ୍ର ବାଇବଲ",
    "ps": "مقدس کتاب",
    "qu": "Diospa Simin",
    "rw": "Bibiliya",
    "sd": "پاڪ ڪتاب",
    "si": "ශුද්ධ බයිබලය",
    "sn": "Bhaibheri",
    "so": "Kitaabka Quduuska",
    "syr": "ܦܫܝܛܬܐ",
    "tg": "Китоби Муқаддас",
    "zu": "IBhayibheli",
}


def fetch_readme(local_path: Path | None) -> str:
    if local_path and local_path.is_file():
        return local_path.read_text(encoding="utf-8")
    if shutil.which("curl"):
        res = subprocess.run(
            ["curl", "-fsSL", "--retry", "3", BIBLEXML_README_URL],
            capture_output=True,
            text=True,
            check=True,
        )
        return res.stdout
    with urllib.request.urlopen(BIBLEXML_README_URL, timeout=30) as resp:
        return resp.read().decode("utf-8")


def parse_readme_table(readme: str) -> list[dict]:
    rows = []
    # Формат строки таблицы:
    # | 1 | Азербайджан | [Азербайджанский (Azərbaycan)](./az/README.md) | `az` | ~35 млн | 1189 / 31 057 | [`azbible.xml`](./az/azbible.xml) (4.9 MB) | Müqəddəs Kitab |
    line_re = re.compile(
        r"^\|\s*(\d+)\s*\|\s*([^|]+?)\s*\|\s*\[([^\]]+?)\]\(\./([^/]+)/README\.md\)\s*\|\s*`([^`]+)`\s*\|\s*([^|]+?)\s*\|\s*([^|]+?)\s*\|\s*\[`([^`]+)`\]\([^)]+\)[^|]*\|\s*([^|]+?)\s*\|$"
    )
    for line in readme.splitlines():
        m = line_re.match(line.strip())
        if not m:
            continue
        idx = int(m.group(1))
        country_ru = m.group(2).strip()
        lang_label = m.group(3).strip()
        code = m.group(5).strip()
        xml_file = m.group(8).strip()
        translation = m.group(9).strip()

        # Извлекаем родное имя из скобок: "Азербайджанский (Azərbaycan)"
        nm = re.search(r"\(([^)]+)\)\s*$", lang_label)
        native_name = nm.group(1).strip() if nm else lang_label
        russian_name = re.sub(r"\s*\([^)]+\)\s*$", "", lang_label).strip()

        # Безопасный суффикс для applicationId (только [a-z0-9]) под новый домен theholybible.site
        pkg_suffix = re.sub(r"[^a-z0-9]", "", code.lower())
        app_id = f"site.theholybible.{pkg_suffix}bible"

        icon_label = ICON_LABELS.get(code, translation.split("(")[0].strip()[:14] or native_name[:12])

        rows.append({
            "index": idx,
            "code": code,
            "applicationId": app_id,
            "nativeName": native_name,
            "russianName": russian_name,
            "countryRu": country_ru,
            "translationName": translation,
            "appName": f"{native_name} — {translation}" if len(translation) <= 22 else translation,
            "iconLabel": icon_label,
            "xmlFile": f"{code}/{xml_file}",
            "isRtl": code in RTL_LANGS,
            "ftsTokenizer": "trigram" if code in TRIGRAM_LANGS else "unicode61",
            "useYoNorm": code in YO_NORM_LANGS,
            "versionCode": 100,
            "versionName": "2.0.0",
        })
    return rows


def main() -> None:
    repo_root = Path(__file__).resolve().parent.parent
    local_biblexml = repo_root.parent / "BibleXML" / "README.md"
    readme = fetch_readme(local_biblexml if local_biblexml.is_file() else None)
    langs = parse_readme_table(readme)
    if len(langs) < 100:
        raise RuntimeError(f"Ожидалось 110 языков в BibleXML/README.md, распарсено: {len(langs)}")

    langs.sort(key=lambda x: x["code"])

    # Подтягиваем english_name и метаданные из BibleFullSearch/i18n/langs, если доступны локально
    bfs_i18n = repo_root.parent / "BibleFullSearch" / "i18n" / "langs"
    if bfs_i18n.is_dir():
        for entry in langs:
            p = bfs_i18n / f"{entry['code']}.json"
            if p.is_file():
                meta = json.loads(p.read_text(encoding="utf-8"))
                if meta.get("english_name"):
                    entry["englishName"] = meta["english_name"]
                if meta.get("is_rtl") is not None:
                    entry["isRtl"] = bool(meta["is_rtl"])

    out_path = repo_root / "config" / "languages.json"
    out_path.parent.mkdir(parents=True, exist_ok=True)
    out_path.write_text(json.dumps(langs, ensure_ascii=False, indent=2) + "\n", encoding="utf-8")
    print(f"Сохранено {len(langs)} языков в {out_path}")


if __name__ == "__main__":
    main()
