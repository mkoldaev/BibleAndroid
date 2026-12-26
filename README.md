# BibleAndroid — Автономная Библия для Android на 110 языках

Единая кодовая база на **Kotlin + Jetpack Compose (Material 3)** с предсобранным полнотекстовым поиском **SQLite FTS5** (`androidx.sqlite:sqlite-bundled`) для сборки 110 отдельных автономных приложений Библии из [mkoldaev/BibleXML](https://github.com/mkoldaev/BibleXML).

## Ключевые особенности

- **Строгий книжный минималистичный UI**:
  - 4 режима темы: **Авто** (Бумага днём / Тёмная ночью), **Бумага** (`#FAF8F4`), **Светлая** (`#FFFFFF`), **Тёмная** (`#141414`).
  - **Настройка шрифта (`Aa`)**: размер по умолчанию **`21 pt`** (обычный чистый `Sans-Serif`), плавная регулировка **`14..40 pt`** (`A−` / `A+` + слайдер + сброс), переключение **Обычный / Книжный** и межстрочного интервала (`1.4×` / `1.55×` / `1.8×`).
  - **Жесты чтения**: 1 палец влево/вправо — следующая/предыдущая глава; 2 пальца влево/вправо — следующая/предыдущая книга; 2 пальца развести/свести — плавный зум шрифта (`14..40 pt`).
  - Закладки, копирование и отправка стиха со ссылкой (`Бытие 1:1`), запоминание точной позиции текста (книга, глава, стих/курсор) и шрифта при выходе.
  - Безрамочные адаптивные иконки с фоном неба и облаков ([icon_bg_sky.jpg](tools/icon_bg_sky.jpg)) и названием на родном языке.
  - Автоматическая поддержка **RTL** (арабский, иврит, фарси, урду, пушту и др.).
- **Мгновенный офлайн полнотекстовый поиск (SQLite FTS5 + BM25)**:
  - Индекс строится заранее на этапе сборки (`0 мс` на индексацию при запуске).
  - Точные фразы в кавычках (`"да будет свет"`), префиксы (`возлюб*`), нормализация `ё → е`, снятие диакритики и огласовок (арабский *харакат*, еврейский *никуд*).
  - Для языков без пробелов (`zh`, `jap`, `ko`, `th`, `km`, `lo`, `my`) используется FTS5 **`trigram`** + автоматический fallback для коротких запросов в 1–2 иероглифа.
  - Фильтр области поиска: *Вся Библия / Ветхий Завет / Новый Завет / Текущая книга*, подсветка совпадений в списке и в тексте главы.
- **100% офлайн и приватность**: **0 разрешений** в `AndroidManifest.xml` (даже `INTERNET` не требуется), совместимость с требованиями Google Play (`targetSdk = 35`, 16 KB page size, Edge-to-edge, AAB).

## Быстрая сборка для любого из 110 языков

Требуется JDK 17, Android SDK (`platforms;android-35`, `build-tools;35.0.0`) и Python 3 с `pillow`.

```bash
# Собрать русскую версию (APK + AAB)
python3 tools/build_lang.py --lang ru --apk --aab

# Собрать несколько языков сразу (например, для обновления существующих приложений в Google Play)
python3 tools/build_lang.py --lang lt,zh,hin,it --aab

# Собрать все 110 языков из локального клона BibleXML
python3 tools/build_lang.py --all --aab --xml-dir ../BibleXML
```

Готовые файлы сохраняются в `dist/<lang>/`:
- `bible-<lang>-release.aab` — пакет для Google Play
- `bible-<lang>-release.apk` — автономный APK
- `play_icon_512.png` — иконка 512×512 для карточки в Google Play

## Подписание release-сборок для Google Play

Скопируйте [.env.example](.env.example) в `.env` (файл `.env` и папка `keys/` находятся в `.gitignore` и никогда не коммитятся в git):

```dotenv
KEYSTORE_PATH=keys/bible_upload.jks
KEYSTORE_PASSWORD=your_store_password
KEY_ALIAS=bible_upload
KEY_PASSWORD=your_key_password
```

Создать новый Upload Keystore и экспортировать публичный сертификат (`keys/upload_certificate.pem`, нужен для Play Console / сброса ключа загрузки в Play App Signing):

```bash
python3 tools/init_keystore.py
```

После этого `app/build.gradle.kts` автоматически подписывает все release `.aab` и `.apk` этим ключом. Также поддерживаются переменные окружения (`KEYSTORE_PATH`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`) и `signing.properties`.

## Автоматическая выгрузка в Google Play (API v3)

```bash
pip install google-api-python-client google-auth

# Проверка без загрузки
python3 tools/publish_play.py --service-account play-service-account.json --lang lt,zh,hin,it --dry-run

# Загрузка в production
python3 tools/publish_play.py --service-account play-service-account.json --lang lt,zh,hin,it --track production
```

## Обновление реестра 110 языков

Список всех 110 языков (`applicationId`, названия, RTL, токенизатор FTS5, `versionCode`) хранится в [config/languages.json](config/languages.json) и синхронизируется с `mkoldaev/BibleXML`:

```bash
python3 tools/sync_languages.py
```
