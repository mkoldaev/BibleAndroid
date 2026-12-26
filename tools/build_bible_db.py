#!/usr/bin/env python3
from __future__ import annotations
"""
Генератор предсобранной SQLite FTS5 базы данных bible.db для любого из 110 языков
репозитория mkoldaev/BibleXML.

Схема базы:
  meta(key TEXT PRIMARY KEY, value TEXT)
  books(id INTEGER PRIMARY KEY, name TEXT NOT NULL, chapters_count INTEGER NOT NULL)
  verses(id INTEGER PRIMARY KEY, book_id INTEGER NOT NULL, chapter INTEGER NOT NULL,
         verse INTEGER NOT NULL, text TEXT NOT NULL, norm_text TEXT NOT NULL)
  verses_fts USING fts5(norm_text, content='verses', content_rowid='id', tokenize=...)
"""

import argparse
import json
import os
import re
import shutil
import sqlite3
import subprocess
import sys
import unicodedata
import urllib.request
import xml.etree.ElementTree as ET
from pathlib import Path

BIBLEXML_RAW_BASE = "https://raw.githubusercontent.com/mkoldaev/BibleXML/main"

# Базовые строки интерфейса (по умолчанию английский + переводы для ключевых языков;
# для остальных языков можно дополнять в config/ui_translations.json).
DEFAULT_UI = {
    "ui_search_hint": "Search scripture...",
    "ui_search_title": "Search",
    "ui_books_title": "Books",
    "ui_old_testament": "Old Testament",
    "ui_new_testament": "New Testament",
    "ui_all_bible": "All",
    "ui_current_book": "This book",
    "ui_bookmarks_title": "Bookmarks",
    "ui_bookmarks_empty": "No bookmarks yet. Tap any verse to bookmark it.",
    "ui_typography_title": "Reading Appearance",
    "ui_font_size": "Font size",
    "ui_font_family": "Typeface",
    "ui_font_serif": "Serif",
    "ui_font_sans": "Sans",
    "ui_line_spacing": "Line spacing",
    "ui_theme": "Theme",
    "ui_theme_paper": "Paper",
    "ui_theme_light": "Light",
    "ui_theme_dark": "Dark",
    "ui_theme_system": "System",
    "ui_reset": "Reset",
    "ui_copy": "Copy",
    "ui_share": "Share",
    "ui_bookmark": "Bookmark",
    "ui_copied": "Copied",
    "ui_no_results": "No matching verses found",
    "ui_results_count": "{count} results",
    "ui_book_filter_hint": "Filter books...",
    "ui_search_tip": "Use quotes for exact phrase, e.g. \"in the beginning\"",
    "ui_chapter_short": "Ch.",
}

UI_OVERRIDES = {
    "ru": {
        "ui_search_hint": "Поиск по Писанию...",
        "ui_search_title": "Поиск",
        "ui_books_title": "Книги",
        "ui_old_testament": "Ветхий Завет",
        "ui_new_testament": "Новый Завет",
        "ui_all_bible": "Вся Библия",
        "ui_current_book": "Эта книга",
        "ui_bookmarks_title": "Закладки",
        "ui_bookmarks_empty": "Закладок пока нет. Нажмите на любой стих, чтобы сохранить его.",
        "ui_typography_title": "Оформление чтения",
        "ui_font_size": "Размер шрифта",
        "ui_font_family": "Шрифт",
        "ui_font_serif": "С засечками",
        "ui_font_sans": "Без засечек",
        "ui_line_spacing": "Интервал",
        "ui_theme": "Тема",
        "ui_theme_paper": "Бумага",
        "ui_theme_light": "Светлая",
        "ui_theme_dark": "Тёмная",
        "ui_theme_system": "Авто",
        "ui_reset": "Сброс",
        "ui_copy": "Копировать",
        "ui_share": "Поделиться",
        "ui_bookmark": "В закладки",
        "ui_copied": "Скопировано",
        "ui_no_results": "Совпадений не найдено",
        "ui_results_count": "Найдено: {count}",
        "ui_book_filter_hint": "Фильтр по названию книги...",
        "ui_search_tip": "Фраза в кавычках — точный поиск, например: \"да будет свет\"",
        "ui_chapter_short": "Гл.",
    },
    "uk": {
        "ui_search_hint": "Пошук по Писанню...",
        "ui_search_title": "Пошук",
        "ui_books_title": "Книги",
        "ui_old_testament": "Старий Завіт",
        "ui_new_testament": "Новий Завіт",
        "ui_all_bible": "Уся Біблія",
        "ui_current_book": "Ця книга",
        "ui_bookmarks_title": "Закладки",
        "ui_bookmarks_empty": "Закладок поки немає. Торкніться будь-якого вірша.",
        "ui_typography_title": "Оформлення читання",
        "ui_font_size": "Розмір шрифту",
        "ui_font_family": "Шрифт",
        "ui_font_serif": "Із засічками",
        "ui_font_sans": "Без засічок",
        "ui_line_spacing": "Інтервал",
        "ui_theme": "Тема",
        "ui_theme_paper": "Папір",
        "ui_theme_light": "Світла",
        "ui_theme_dark": "Темна",
        "ui_theme_system": "Авто",
        "ui_reset": "Скинути",
        "ui_copy": "Копіювати",
        "ui_share": "Поділитися",
        "ui_bookmark": "Закладка",
        "ui_copied": "Скопійовано",
        "ui_no_results": "Збігів не знайдено",
        "ui_results_count": "Знайдено: {count}",
        "ui_book_filter_hint": "Пошук книги...",
        "ui_search_tip": "Лапки для точної фрази",
        "ui_chapter_short": "Розд.",
    },
    "lt": {
        "ui_search_hint": "Ieškoti Rašte...",
        "ui_search_title": "Paieška",
        "ui_books_title": "Knygos",
        "ui_old_testament": "Senasis Testamentas",
        "ui_new_testament": "Naujasis Testamentas",
        "ui_all_bible": "Visa Biblija",
        "ui_current_book": "Ši knyga",
        "ui_bookmarks_title": "Žymės",
        "ui_bookmarks_empty": "Žymių dar nėra. Bakstelėkite eilutę.",
        "ui_typography_title": "Skaitymo išvaizda",
        "ui_font_size": "Šrifto dydis",
        "ui_font_family": "Šriftas",
        "ui_theme": "Tema",
        "ui_theme_paper": "Popierius",
        "ui_theme_light": "Šviesi",
        "ui_theme_dark": "Tamsi",
        "ui_theme_system": "Auto",
        "ui_reset": "Atstatyti",
        "ui_copy": "Kopijuoti",
        "ui_share": "Dalintis",
        "ui_bookmark": "Žymė",
        "ui_copied": "Nukopijuota",
        "ui_no_results": "Atitikmenų nerasta",
        "ui_results_count": "Rasta: {count}",
        "ui_book_filter_hint": "Filtruoti knygas...",
    },
    "de": {
        "ui_search_hint": "In der Bibel suchen...",
        "ui_search_title": "Suche",
        "ui_books_title": "Bücher",
        "ui_old_testament": "Altes Testament",
        "ui_new_testament": "Neues Testament",
        "ui_all_bible": "Alle",
        "ui_current_book": "Dieses Buch",
        "ui_bookmarks_title": "Lesezeichen",
        "ui_typography_title": "Lesedarstellung",
        "ui_font_size": "Schriftgröße",
        "ui_theme": "Design",
        "ui_theme_paper": "Papier",
        "ui_theme_light": "Hell",
        "ui_theme_dark": "Dunkel",
        "ui_copy": "Kopieren",
        "ui_share": "Teilen",
        "ui_no_results": "Keine Treffer gefunden",
        "ui_results_count": "{count} Treffer",
    },
    "es": {
        "ui_search_hint": "Buscar en las Escrituras...",
        "ui_search_title": "Buscar",
        "ui_books_title": "Libros",
        "ui_old_testament": "Antiguo Testamento",
        "ui_new_testament": "Nuevo Testamento",
        "ui_all_bible": "Toda",
        "ui_current_book": "Este libro",
        "ui_bookmarks_title": "Marcadores",
        "ui_typography_title": "Apariencia de lectura",
        "ui_font_size": "Tamaño de fuente",
        "ui_theme": "Tema",
        "ui_theme_paper": "Papel",
        "ui_theme_light": "Claro",
        "ui_theme_dark": "Oscuro",
        "ui_copy": "Copiar",
        "ui_share": "Compartir",
        "ui_no_results": "No se encontraron resultados",
        "ui_results_count": "{count} resultados",
    },
    "fr": {
        "ui_search_hint": "Rechercher dans la Bible...",
        "ui_search_title": "Recherche",
        "ui_books_title": "Livres",
        "ui_old_testament": "Ancien Testament",
        "ui_new_testament": "Nouveau Testament",
        "ui_all_bible": "Toute",
        "ui_current_book": "Ce livre",
        "ui_bookmarks_title": "Signets",
        "ui_typography_title": "Apparence",
        "ui_font_size": "Taille de police",
        "ui_theme": "Thème",
        "ui_theme_paper": "Papier",
        "ui_theme_light": "Clair",
        "ui_theme_dark": "Sombre",
        "ui_copy": "Copier",
        "ui_share": "Partager",
        "ui_no_results": "Aucun résultat",
        "ui_results_count": "{count} résultats",
    },
    "it": {
        "ui_search_hint": "Cerca nelle Scritture...",
        "ui_search_title": "Cerca",
        "ui_books_title": "Libri",
        "ui_old_testament": "Antico Testamento",
        "ui_new_testament": "Nuovo Testamento",
        "ui_bookmarks_title": "Segnalibri",
        "ui_typography_title": "Aspetto lettura",
        "ui_font_size": "Dimensione carattere",
        "ui_theme_paper": "Carta",
        "ui_theme_light": "Chiaro",
        "ui_theme_dark": "Scuro",
        "ui_copy": "Copia",
        "ui_share": "Condividi",
    },
    "ara": {
        "ui_search_hint": "البحث في الكتاب المقدس...",
        "ui_search_title": "بحث",
        "ui_books_title": "الأسفار",
        "ui_old_testament": "العهد القديم",
        "ui_new_testament": "العهد الجديد",
        "ui_all_bible": "الكل",
        "ui_current_book": "هذا السفر",
        "ui_bookmarks_title": "الإشارات المرجعية",
        "ui_typography_title": "إعدادات القراءة",
        "ui_font_size": "حجم الخط",
        "ui_theme": "المظهر",
        "ui_theme_paper": "ورقي",
        "ui_theme_light": "فاتح",
        "ui_theme_dark": "داكن",
        "ui_copy": "نسخ",
        "ui_share": "مشاركة",
        "ui_no_results": "لم يتم العثور على نتائج",
        "ui_results_count": "{count} نتيجة",
    },
    "zh": {
        "ui_search_hint": "搜索经文...",
        "ui_search_title": "搜索",
        "ui_books_title": "书卷",
        "ui_old_testament": "旧约",
        "ui_new_testament": "新约",
        "ui_all_bible": "全部",
        "ui_current_book": "本卷",
        "ui_bookmarks_title": "书签",
        "ui_typography_title": "阅读外观",
        "ui_font_size": "字号",
        "ui_theme": "主题",
        "ui_theme_paper": "纸张",
        "ui_theme_light": "浅色",
        "ui_theme_dark": "深色",
        "ui_copy": "复制",
        "ui_share": "分享",
        "ui_no_results": "未找到匹配的经文",
        "ui_results_count": "共 {count} 条结果",
    },
}


def normalize_for_index(text: str, use_yo_norm: bool, is_rtl: bool) -> str:
    """
    Нормализация текста для индекса FTS5:
    - NFKC + нижний регистр
    - опционально ё -> е
    - снятие диакритических знаков (арабских огласовок, еврейского никуда, ударений)
      при сохранении базовых букв (важно: сохраняем неразложимые буквы)
    """
    s = unicodedata.normalize("NFKC", text).lower()
    if use_yo_norm:
        s = s.replace("ё", "е")
    # Удаляем combining marks (Mn/Me — огласовки, ударения, харакат, никуд)
    if is_rtl:
        decomposed = unicodedata.normalize("NFD", s)
        s = "".join(ch for ch in decomposed if unicodedata.category(ch) not in ("Mn", "Me"))
        # Унификация арабских форм алифа и та марбуты для удобного поиска
        s = s.replace("أ", "ا").replace("إ", "ا").replace("آ", "ا").replace("ى", "ي")
        s = unicodedata.normalize("NFC", s)
    return s


def download_or_find_xml(lang_entry: dict, xml_cache_dir: Path, local_biblexml_dir: Path | None) -> Path:
    rel = lang_entry["xmlFile"]
    if local_biblexml_dir:
        cand = local_biblexml_dir / rel
        if cand.is_file():
            return cand
    cached = xml_cache_dir / rel
    if cached.is_file() and cached.stat().st_size > 1000:
        return cached
    cached.parent.mkdir(parents=True, exist_ok=True)
    url = f"{BIBLEXML_RAW_BASE}/{rel}"
    print(f"Скачиваю {url} ...")
    if shutil.which("curl"):
        subprocess.run(["curl", "-fsSL", "--retry", "3", url, "-o", str(cached)], check=True)
    else:
        urllib.request.urlretrieve(url, cached)
    return cached


def parse_biblexml(xml_path: Path):
    tree = ET.parse(xml_path)
    root = tree.getroot()

    version_el = root.find(".//version")
    version_title = (version_el.text or "").strip() if version_el is not None else ""

    ch_el = root.find(".//chapterviews/chapter")
    ps_el = root.find(".//chapterviews/psalom")
    chapter_label = (ch_el.attrib.get("name") or "Chapter").strip() if ch_el is not None else "Chapter"
    psalm_label = (ps_el.attrib.get("name") or chapter_label).strip() if ps_el is not None else chapter_label

    books_meta = []
    for idx, b_el in enumerate(root.findall("./booknames/book"), start=1):
        idbook = b_el.attrib.get("idbook", f"book{idx}")
        m = re.search(r"(\d+)$", idbook)
        book_id = int(m.group(1)) if m else idx
        name = (b_el.attrib.get("name") or f"Book {book_id}").strip()
        books_meta.append((book_id, name))

    book_names_map = dict(books_meta)
    verses = []
    chapters_per_book = {}

    for bt in root.findall("./booktext"):
        bid_str = bt.attrib.get("id", "")
        m = re.search(r"(\d+)$", bid_str)
        if not m:
            continue
        book_id = int(m.group(1))
        ch_count = 0
        for ch_el in bt.findall("./chapter"):
            cid_str = ch_el.attrib.get("id", "")
            cm = re.search(r"\.(\d+)$", cid_str)
            ch_num = int(cm.group(1)) if cm else (ch_count + 1)
            ch_count = max(ch_count, ch_num)
            v_fallback = 0
            for v_el in ch_el.findall("./verse"):
                v_fallback += 1
                vid_str = v_el.attrib.get("id", "")
                vm = re.search(r"\.(\d+)$", vid_str)
                v_num = int(vm.group(1)) if vm else v_fallback
                text = (v_el.text or "").strip()
                if not text:
                    continue
                verses.append((book_id, ch_num, v_num, text))
        chapters_per_book[book_id] = ch_count

    books = [
        (bid, book_names_map.get(bid, f"Book {bid}"), chapters_per_book.get(bid, 1))
        for bid in sorted(chapters_per_book.keys())
    ]

    return {
        "version_title": version_title,
        "chapter_label": chapter_label,
        "psalm_label": psalm_label,
        "books": books,
        "verses": verses,
    }


def build_sqlite_db(lang_entry: dict, parsed: dict, out_db: Path) -> None:
    if out_db.exists():
        out_db.unlink()
    out_db.parent.mkdir(parents=True, exist_ok=True)

    code = lang_entry["code"]
    fts_mode = lang_entry.get("ftsTokenizer", "unicode61")
    is_rtl = bool(lang_entry.get("isRtl", False))
    use_yo_norm = bool(lang_entry.get("useYoNorm", False))

    tokenizer_sql = "trigram" if fts_mode == "trigram" else "unicode61 remove_diacritics 2"

    conn = sqlite3.connect(str(out_db))
    cur = conn.cursor()
    cur.execute("PRAGMA page_size = 4096;")
    cur.execute("PRAGMA journal_mode = OFF;")
    cur.execute("PRAGMA synchronous = OFF;")

    cur.executescript(
        f"""
        CREATE TABLE meta (
            key TEXT PRIMARY KEY,
            value TEXT NOT NULL
        );

        CREATE TABLE books (
            id INTEGER PRIMARY KEY,
            name TEXT NOT NULL,
            chapters_count INTEGER NOT NULL
        );

        CREATE TABLE verses (
            id INTEGER PRIMARY KEY,
            book_id INTEGER NOT NULL,
            chapter INTEGER NOT NULL,
            verse INTEGER NOT NULL,
            text TEXT NOT NULL
        );

        CREATE INDEX idx_verses_book_chapter ON verses(book_id, chapter, verse);

        CREATE VIRTUAL TABLE verses_fts USING fts5(
            norm_text,
            content='',
            tokenize='{tokenizer_sql}'
        );
        """
    )

    # Формируем UI-строки с учётом переводов
    ui = dict(DEFAULT_UI)
    if code in UI_OVERRIDES:
        ui.update(UI_OVERRIDES[code])

    meta_rows = {
        "lang_code": code,
        "application_id": lang_entry["applicationId"],
        "native_name": lang_entry["nativeName"],
        "translation_name": parsed["version_title"] or lang_entry["translationName"],
        "chapter_label": parsed["chapter_label"],
        "psalm_label": parsed["psalm_label"],
        "is_rtl": "1" if is_rtl else "0",
        "fts_tokenizer": fts_mode,
        "use_yo_norm": "1" if use_yo_norm else "0",
        "books_count": str(len(parsed["books"])),
        "verses_count": str(len(parsed["verses"])),
    }
    meta_rows.update(ui)

    cur.executemany("INSERT INTO meta(key, value) VALUES(?, ?)", list(meta_rows.items()))
    cur.executemany("INSERT INTO books(id, name, chapters_count) VALUES(?, ?, ?)", parsed["books"])

    verse_rows = [
        (idx, b_id, ch, v_num, txt)
        for idx, (b_id, ch, v_num, txt) in enumerate(parsed["verses"], start=1)
    ]
    cur.executemany(
        "INSERT INTO verses(id, book_id, chapter, verse, text) VALUES(?, ?, ?, ?, ?)",
        verse_rows,
    )

    fts_rows = [
        (idx, normalize_for_index(txt, use_yo_norm, is_rtl))
        for idx, (_, _, _, txt) in enumerate(parsed["verses"], start=1)
    ]
    cur.executemany(
        "INSERT INTO verses_fts(rowid, norm_text) VALUES(?, ?)",
        fts_rows,
    )

    # Сжимаем сегменты FTS5
    cur.execute("INSERT INTO verses_fts(verses_fts) VALUES('optimize');")
    conn.commit()
    cur.execute("VACUUM;")
    conn.close()


def main() -> None:
    parser = argparse.ArgumentParser(description="Build pre-indexed SQLite FTS5 Bible database")
    parser.add_argument("--lang", required=True, help="Language code from config/languages.json (e.g. ru, lt, ara, zh)")
    parser.add_argument("--output", required=True, help="Output .db file path")
    parser.add_argument("--xml-dir", default="", help="Optional local clone of mkoldaev/BibleXML")
    parser.add_argument("--cache-dir", default="", help="Directory to cache downloaded XML files")
    args = parser.parse_args()

    repo_root = Path(__file__).resolve().parent.parent
    langs_path = repo_root / "config" / "languages.json"
    langs = {x["code"]: x for x in json.loads(langs_path.read_text(encoding="utf-8"))}

    if args.lang not in langs:
        sys.exit(f"Язык '{args.lang}' не найден в {langs_path}")

    lang_entry = langs[args.lang]
    cache_dir = Path(args.cache_dir) if args.cache_dir else (repo_root / ".cache" / "biblexml")
    local_dir = Path(args.xml_dir) if args.xml_dir else None

    xml_path = download_or_find_xml(lang_entry, cache_dir, local_dir)
    parsed = parse_biblexml(xml_path)
    out_db = Path(args.output)
    build_sqlite_db(lang_entry, parsed, out_db)

    size_mb = out_db.stat().st_size / (1024 * 1024)
    print(
        f"[{args.lang}] Готово: {out_db} ({size_mb:.2f} МБ) — "
        f"{len(parsed['books'])} книг, {len(parsed['verses'])} стихов, FTS5={lang_entry['ftsTokenizer']}"
    )


if __name__ == "__main__":
    main()
