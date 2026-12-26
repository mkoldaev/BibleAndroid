# BibleAndroid — Автономная Библия для Android на 110 языках

Единая кодовая база на **Kotlin + Jetpack Compose (Material 3)** с предсобранным полнотекстовым поиском **SQLite FTS5** (`androidx.sqlite:sqlite-bundled`) для сборки 110 отдельных автономных приложений Библии из [mkoldaev/BibleXML](https://github.com/mkoldaev/BibleXML).

## Ключевые особенности

- **Строгий книжный минималистичный UI**:
  - 4 режима темы: **Авто** (Бумага днём / Тёмная ночью), **Бумага** (`#FAF8F4`), **Светлая** (`#FFFFFF`), **Тёмная** (`#141414`).
  - **Настройка шрифта (`Aa`)**: размер по умолчанию **`15 pt`** (в диапазоне 14–16 pt), плавная регулировка **`12..34 pt`** (`A−` / `A+` + слайдер + сброс), переключение **Serif / Sans-Serif** и межстрочного интервала (`1.45×` / `1.6×` / `1.85×`).
  - Плавное перелистывание глав свайпом (`HorizontalPager`), выбор книги/главы с быстрым фильтром и вкладками Ветхий/Новый Завет.
  - Закладки, копирование и отправка стиха со ссылкой (`Бытие 1:1`), запоминание последней позиции чтения.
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

## Подписание release-сборок

Создайте файл `signing.properties` в корне репозитория (он уже в `.gitignore`):

```properties
storeFile=/path/to/upload.keystore
storePassword=your_store_password
keyAlias=your_key_alias
keyPassword=your_key_password
```

Либо передайте переменные окружения `KEYSTORE_PATH`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`.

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
