# Біблія (Android) — Українська (`uk`)

Автономна Біблія для Android (Kotlin + Jetpack Compose + SQLite FTS5), зібрана з BibleXML.

- **Код мови**: `uk`
- **Пакет Android**: `site.theholybible.ukbible`
- **Гілка Git**: [`uk`](https://github.com/mkoldaev/BibleAndroid/tree/uk)
- **Країни**: Україна
- **Носії**: ~35 млн
- **Переклад**: Переклад Івана Огієнка
- **Склад**: **66 книг**, **1190 розділів**, **31 171 віршів**
- **Сайт**: [theholybible.site](https://theholybible.site)
- **Політика конфіденційності**: [theholybible.site/privacy.html](https://theholybible.site/privacy.html)

## Ключові особливості

- Мінімалістичний книжковий інтерфейс: 4 теми (Авто, Папір `#FAF8F4`, Світла `#FFFFFF`, Темна `#141414`), шрифт за замовчуванням `21 pt` (`14..40 pt`), Sans-Serif / Serif, закладки, копіювання й поширення, точне збереження позиції читання, підтримка RTL.
- Миттєвий офлайн повнотекстовий пошук (SQLite FTS5 + BM25): попередньо зібраний індекс (`0 мс`), точні фрази, префікси, зняття діакритики, фільтр за книгою або Заповітом.
- 100% офлайн і приватність: **0 дозволів** у `AndroidManifest.xml`, Android 16 (`targetSdk = 36`, `minSdk = 24`), 16 KB page size, Edge-to-edge, AAB.

## Жести читання

| Жест | Дія |
|---|---|
| 1 палець свайп вліво (`←`) | Наступний розділ |
| 1 палець свайп вправо (`→`) | Попередній розділ |
| 2 пальці свайп вліво (`←`) | Наступна книга |
| 2 пальці свайп вправо (`→`) | Попередня книга |
| 2 пальці розвести / звести | Збільшити / зменшити шрифт (`14..40 pt`) |

## Швидка збірка (Android)

Потрібні JDK 17, Android SDK (`platforms;android-36`, `build-tools;36.0.0`) та Python 3 із `pillow`.

```bash
git clone -b uk --single-branch https://github.com/mkoldaev/BibleAndroid.git
cd BibleAndroid
./gradlew assembleRelease bundleRelease
```

## Карта охоплення світу (110 мов)

![Карта охоплення світу (110 мов)](./world_coverage_110.svg)

## Усі 110 мов проєкту (згруповані за країнами)

| № | Країна | Мова | Код мови | Носії | Розділи / Вірші | Гілка | Переклад |
|---:|---|---|---|---:|---:|---|---|
| 1 | Азербайджан | [Азербайджанська (Azərbaycan)](https://github.com/mkoldaev/BibleAndroid/tree/az) | `az` | ~35 млн | 1189 / 31 057 | [`az`](https://github.com/mkoldaev/BibleAndroid/tree/az) | Müqəddəs Kitab |
| 2 | Албанія, Косово | [Албанська (Shqip)](https://github.com/mkoldaev/BibleAndroid/tree/sq) | `sq` | ~7.5 млн | 1189 / 31 375 | [`sq`](https://github.com/mkoldaev/BibleAndroid/tree/sq) | Bibla Shqip |
| 3 | Афганістан, Пакистан | [Пушту (پښتو)](https://github.com/mkoldaev/BibleAndroid/tree/ps) | `ps` | ~55 млн | 1189 / 30 280 | [`ps`](https://github.com/mkoldaev/BibleAndroid/tree/ps) | Pashto Bible (2019) |
| 4 | Бангладеш, Індія | [Бенгальська (বাংলা)](https://github.com/mkoldaev/BibleAndroid/tree/bn) | `bn` | ~270 млн | 1189 / 30 491 | [`bn`](https://github.com/mkoldaev/BibleAndroid/tree/bn) | Bengali ERV |
| 5 | Болгарія | [Болгарська (Български)](https://github.com/mkoldaev/BibleAndroid/tree/bg) | `bg` | ~8 млн | 1189 / 31 101 | [`bg`](https://github.com/mkoldaev/BibleAndroid/tree/bg) | Българска Библия (1940) |
| 6 | Боснія і Герцеговина | [Боснійська (Bosanski)](https://github.com/mkoldaev/BibleAndroid/tree/bs) | `bs` | ~2.5 млн | 1189 / 31 103 | [`bs`](https://github.com/mkoldaev/BibleAndroid/tree/bs) | Biblija (Bosanski) |
| 7 | Бразилія, Португалія, Ангола, Мозамбік | [Португальська (Português)](https://github.com/mkoldaev/BibleAndroid/tree/pt) | `pt` | ~265 млн | 1189 / 31 100 | [`pt`](https://github.com/mkoldaev/BibleAndroid/tree/pt) | João Ferreira de Almeida |
| 8 | Білорусь | [Білоруська (Беларуская)](https://github.com/mkoldaev/BibleAndroid/tree/be) | `be` | ~6 млн | 1190 / 31 151 | [`be`](https://github.com/mkoldaev/BibleAndroid/tree/be) | Пераклад Васіля Сёмухі |
| 9 | Вʼєтнам | [Вʼєтнамська (Tiếng Việt)](https://github.com/mkoldaev/BibleAndroid/tree/vi) | `vi` | ~86 млн | 1189 / 31 375 | [`vi`](https://github.com/mkoldaev/BibleAndroid/tree/vi) | Bản Truyền Thống (1934) |
| 10 | Ватикан | [Латинська (Latina)](https://github.com/mkoldaev/BibleAndroid/tree/la) | `la` | богослуж. | 1191 / 31 320 | [`la`](https://github.com/mkoldaev/BibleAndroid/tree/la) | Vulgata |
| 11 | Велика Британія | [Валлійська (Cymraeg)](https://github.com/mkoldaev/BibleAndroid/tree/cy) | `cy` | ~0.9 млн | 1189 / 30 764 | [`cy`](https://github.com/mkoldaev/BibleAndroid/tree/cy) | Beibl Cymraeg (2015) |
| 12 | Велика Британія | [Шотландська гельська (Gàidhlig)](https://github.com/mkoldaev/BibleAndroid/tree/gd) | `gd` | ~0.1 млн | 1189 / 31 104 | [`gd`](https://github.com/mkoldaev/BibleAndroid/tree/gd) | Am Bìoball Gàidhlig |
| 13 | Вірменія | [Вірменська (Հայերեն)](https://github.com/mkoldaev/BibleAndroid/tree/hy) | `hy` | ~6 млн | 1195 / 31 544 | [`hy`](https://github.com/mkoldaev/BibleAndroid/tree/hy) | Etchmiadzin (1994) |
| 14 | Гаїті | [Гаїтянська креольська (Kreyòl)](https://github.com/mkoldaev/BibleAndroid/tree/ht) | `ht` | ~12 млн | 1189 / 31 103 | [`ht`](https://github.com/mkoldaev/BibleAndroid/tree/ht) | Bib La (BSA) |
| 15 | Греція, Кіпр | [Грецька (Ελληνικά)](https://github.com/mkoldaev/BibleAndroid/tree/gr) | `gr` | ~13.5 млн | 1189 / 31 102 | [`gr`](https://github.com/mkoldaev/BibleAndroid/tree/gr) | Vamvas |
| 16 | Грузія | [Грузинська (ქართული)](https://github.com/mkoldaev/BibleAndroid/tree/ka) | `ka` | ~4 млн | 1191 / 31 319 | [`ka`](https://github.com/mkoldaev/BibleAndroid/tree/ka) | Georgian Patriarchate |
| 17 | Данія, Гренландія | [Данська (Dansk)](https://github.com/mkoldaev/BibleAndroid/tree/da) | `da` | ~6 млн | 1189 / 31 375 | [`da`](https://github.com/mkoldaev/BibleAndroid/tree/da) | Dansk Bibel (1931/1933) |
| 18 | Еритрея, Ефіопія | [Тигринья (ትግርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/ti) | `ti` | ~9 млн | 1189 / 30 740 | [`ti`](https://github.com/mkoldaev/BibleAndroid/tree/ti) | መጽሓፍ ቅዱስ (Tigrinya) |
| 19 | Естонія | [Естонська (Eesti)](https://github.com/mkoldaev/BibleAndroid/tree/et) | `et` | ~1.1 млн | 1189 / 31 458 | [`et`](https://github.com/mkoldaev/BibleAndroid/tree/et) | Eesti Piibel (1997) |
| 20 | Ефіопія, Кенія | [Оромо (Afaan Oromoo)](https://github.com/mkoldaev/BibleAndroid/tree/om) | `om` | ~40 млн | 1189 / 31 068 | [`om`](https://github.com/mkoldaev/BibleAndroid/tree/om) | Macaafa Qulqulluu |
| 21 | Ефіопія | [Амхарська (አማርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/am) | `am` | ~57 млн | 1189 / 30 356 | [`am`](https://github.com/mkoldaev/BibleAndroid/tree/am) | Haile Selassie 1962 |
| 22 | Зімбабве, Мозамбік | [Шона (chiShona)](https://github.com/mkoldaev/BibleAndroid/tree/sn) | `sn` | ~14 млн | 1189 / 31 104 | [`sn`](https://github.com/mkoldaev/BibleAndroid/tree/sn) | Bhaibheri Dzvene (1949) |
| 23 | Казахстан | [Казахська (Қазақша)](https://github.com/mkoldaev/BibleAndroid/tree/kk) | `kk` | ~16 млн | 1189 / 31 062 | [`kk`](https://github.com/mkoldaev/BibleAndroid/tree/kk) | Киелі Кітап |
| 24 | Камбоджа | [Кхмерська (ភាសាខ្មែរ)](https://github.com/mkoldaev/BibleAndroid/tree/km) | `km` | ~18 млн | 1189 / 31 102 | [`km`](https://github.com/mkoldaev/BibleAndroid/tree/km) | Khmer Standard Version (2005) |
| 25 | Киргизстан | [Киргизька (Кыргызча)](https://github.com/mkoldaev/BibleAndroid/tree/ky) | `ky` | ~5 млн | 1189 / 31 129 | [`ky`](https://github.com/mkoldaev/BibleAndroid/tree/ky) | Ыйык Китеп (2004) |
| 26 | Китай, Казахстан | [Уйгурська (ئۇيغۇرچە)](https://github.com/mkoldaev/BibleAndroid/tree/ug) | `ug` | ~13 млн | 1189 / 30 779 | [`ug`](https://github.com/mkoldaev/BibleAndroid/tree/ug) | Муқәддәс Китап |
| 27 | Китай, Тайвань, Сінгапур | [Китайська (中文)](https://github.com/mkoldaev/BibleAndroid/tree/zh) | `zh` | ~1 140 млн | 1189 / 31 032 | [`zh`](https://github.com/mkoldaev/BibleAndroid/tree/zh) | 和合本 (CUV) |
| 28 | Конго – Кіншаса, Конго – Браззавіль | [Лінгала (Lingála)](https://github.com/mkoldaev/BibleAndroid/tree/ln) | `ln` | ~40 млн | 1188 / 31 148 | [`ln`](https://github.com/mkoldaev/BibleAndroid/tree/ln) | Biblia Lingala (2020) |
| 29 | Лаос | [Лаоська (ພາສາລາວ)](https://github.com/mkoldaev/BibleAndroid/tree/lo) | `lo` | ~7 млн | 1189 / 30 468 | [`lo`](https://github.com/mkoldaev/BibleAndroid/tree/lo) | Lao Revised Version (2012) |
| 30 | Латвія | [Латиська (Latviešu)](https://github.com/mkoldaev/BibleAndroid/tree/lv) | `lv` | ~1.8 млн | 1188 / 31 146 | [`lv`](https://github.com/mkoldaev/BibleAndroid/tree/lv) | Latviešu Bībele (1965) |
| 31 | Литва | [Литовська (Lietuvių)](https://github.com/mkoldaev/BibleAndroid/tree/lt) | `lt` | ~3 млн | 1189 / 31 374 | [`lt`](https://github.com/mkoldaev/BibleAndroid/tree/lt) | Lietuviška Biblija |
| 32 | Мʼянма (Бірма) | [Бірманська (မြန်မာဘာသာ)](https://github.com/mkoldaev/BibleAndroid/tree/my) | `my` | ~43 млн | 1189 / 29 046 | [`my`](https://github.com/mkoldaev/BibleAndroid/tree/my) | Judson Bible (1928) |
| 33 | Мадагаскар | [Малагасійська (Malagasy)](https://github.com/mkoldaev/BibleAndroid/tree/mg) | `mg` | ~25 млн | 1188 / 30 951 | [`mg`](https://github.com/mkoldaev/BibleAndroid/tree/mg) | Ny Baiboly (1865) |
| 34 | Малайзія, Бруней, Сінгапур | [Малайська (Bahasa Melayu)](https://github.com/mkoldaev/BibleAndroid/tree/ms) | `ms` | ~30 млн | 1189 / 31 074 | [`ms`](https://github.com/mkoldaev/BibleAndroid/tree/ms) | Alkitab Berita Baik (1996) |
| 35 | Мальта | [Мальтійська (Malti)](https://github.com/mkoldaev/BibleAndroid/tree/mt) | `mt` | ~0.5 млн | 1191 / 31 416 | [`mt`](https://github.com/mkoldaev/BibleAndroid/tree/mt) | Il-Bibbja (GBM) |
| 36 | Монголія, Китай | [Монгольська (Монгол)](https://github.com/mkoldaev/BibleAndroid/tree/mn) | `mn` | ~6 млн | 1189 / 31 104 | [`mn`](https://github.com/mkoldaev/BibleAndroid/tree/mn) | Ариун Библи (2013) |
| 37 | Міжнародний | [Есперанто (Esperanto)](https://github.com/mkoldaev/BibleAndroid/tree/eo) | `eo` | ~2 млн | 1189 / 31 102 | [`eo`](https://github.com/mkoldaev/BibleAndroid/tree/eo) | Londona Biblio (1926) |
| 38 | Непал, Індія, Бутан | [Непальська (नेपाली)](https://github.com/mkoldaev/BibleAndroid/tree/ne) | `ne` | ~25 млн | 1189 / 30 548 | [`ne`](https://github.com/mkoldaev/BibleAndroid/tree/ne) | Nepali Bible (NBS) |
| 39 | Нова Зеландія | [Маорі (Te Reo Māori)](https://github.com/mkoldaev/BibleAndroid/tree/mi) | `mi` | ~0.2 млн | 1189 / 31 102 | [`mi`](https://github.com/mkoldaev/BibleAndroid/tree/mi) | Te Paipera Tapu |
| 40 | Норвегія | [Норвезька (Norsk)](https://github.com/mkoldaev/BibleAndroid/tree/no) | `no` | ~5.5 млн | 1189 / 31 836 | [`no`](https://github.com/mkoldaev/BibleAndroid/tree/no) | Det Norsk Bibelselskap (1930) |
| 41 | Нігерія, Нігер, Гана | [Хауса (Hausa)](https://github.com/mkoldaev/BibleAndroid/tree/ha) | `ha` | ~75 млн | 1189 / 31 087 | [`ha`](https://github.com/mkoldaev/BibleAndroid/tree/ha) | Littafi Mai-tsarki (2013) |
| 42 | Нігерія | [Ігбо (Igbo)](https://github.com/mkoldaev/BibleAndroid/tree/ig) | `ig` | ~30 млн | 1189 / 31 103 | [`ig`](https://github.com/mkoldaev/BibleAndroid/tree/ig) | Baịbụl Nsọ (2006) |
| 43 | Нігерія, Бенін, Того | [Йоруба (Yorùbá)](https://github.com/mkoldaev/BibleAndroid/tree/yo) | `yo` | ~45 млн | 1189 / 31 101 | [`yo`](https://github.com/mkoldaev/BibleAndroid/tree/yo) | Bíbélì Mímọ́ (2010) |
| 44 | Нідерланди, Бельгія, Суринам | [Нідерландська (Nederlands)](https://github.com/mkoldaev/BibleAndroid/tree/du) | `du` | ~25 млн | 1189 / 31 352 | [`du`](https://github.com/mkoldaev/BibleAndroid/tree/du) | Statenvertaling |
| 45 | Німеччина, Австрія, Швейцарія | [Німецька (Deutsch)](https://github.com/mkoldaev/BibleAndroid/tree/de) | `de` | ~130 млн | 1189 / 31 077 | [`de`](https://github.com/mkoldaev/BibleAndroid/tree/de) | Lutherbibel |
| 46 | Пакистан, Індія | [Урду (اردو)](https://github.com/mkoldaev/BibleAndroid/tree/ur) | `ur` | ~230 млн | 1189 / 30 679 | [`ur`](https://github.com/mkoldaev/BibleAndroid/tree/ur) | Urdu Revised Version (OV) |
| 47 | Пакистан, Індія | [Синдхі (سنڌي)](https://github.com/mkoldaev/BibleAndroid/tree/sd) | `sd` | ~35 млн | 1189 / 31 103 | [`sd`](https://github.com/mkoldaev/BibleAndroid/tree/sd) | Sindhi Bible |
| 48 | Пакистан, Індія | [Панджабі (ਪੰਜਾਬੀ)](https://github.com/mkoldaev/BibleAndroid/tree/pa) | `pa` | ~120 млн | 1189 / 31 104 | [`pa`](https://github.com/mkoldaev/BibleAndroid/tree/pa) | Punjabi IRV |
| 49 | Парагвай, Аргентина | [Гуарані (Avañe'ẽ)](https://github.com/mkoldaev/BibleAndroid/tree/gn) | `gn` | ~6.5 млн | 1189 / 31 101 | [`gn`](https://github.com/mkoldaev/BibleAndroid/tree/gn) | Ñandejára Ñe'ẽ |
| 50 | Перу, Болівія, Еквадор | [Кечуа (Runasimi)](https://github.com/mkoldaev/BibleAndroid/tree/qu) | `qu` | ~8 млн | 1189 / 30 871 | [`qu`](https://github.com/mkoldaev/BibleAndroid/tree/qu) | Diospa Simin Qellqa (2010) |
| 51 | Польща | [Польська (Polski)](https://github.com/mkoldaev/BibleAndroid/tree/pl) | `pl` | ~40 млн | 1189 / 62 419 | [`pl`](https://github.com/mkoldaev/BibleAndroid/tree/pl) | Biblia Gdańska (1881) |
| 52 | Південна Корея, Північна Корея | [Корейська (한국어)](https://github.com/mkoldaev/BibleAndroid/tree/ko) | `ko` | ~82 млн | 1189 / 31 287 | [`ko`](https://github.com/mkoldaev/BibleAndroid/tree/ko) | 개역한글판 (KRV 1961) |
| 53 | Південно-Африканська Республіка, Намібія | [Африкаанс (Afrikaans)](https://github.com/mkoldaev/BibleAndroid/tree/af) | `af` | ~17 млн | 1189 / 31 203 | [`af`](https://github.com/mkoldaev/BibleAndroid/tree/af) | Afrikaans 1933/1953 |
| 54 | Південно-Африканська Республіка | [Кхоса (isiXhosa)](https://github.com/mkoldaev/BibleAndroid/tree/xh) | `xh` | ~20 млн | 1189 / 30 698 | [`xh`](https://github.com/mkoldaev/BibleAndroid/tree/xh) | IBhayibhile (1996) |
| 55 | Південно-Африканська Республіка | [Зулуська (isiZulu)](https://github.com/mkoldaev/BibleAndroid/tree/zu) | `zu` | ~28 млн | 1189 / 31 103 | [`zu`](https://github.com/mkoldaev/BibleAndroid/tree/zu) | IBhayibheli Elingcwele (2020) |
| 56 | Північна Македонія | [Македонська (Македонски)](https://github.com/mkoldaev/BibleAndroid/tree/mk) | `mk` | ~2 млн | 1189 / 31 373 | [`mk`](https://github.com/mkoldaev/BibleAndroid/tree/mk) | Македонска Библија |
| 57 | Росія | [Башкирська (Башҡортса)](https://github.com/mkoldaev/BibleAndroid/tree/ba) | `ba` | ~1.2 млн | 1189 / 30 909 | [`ba`](https://github.com/mkoldaev/BibleAndroid/tree/ba) | Изге Яҙма (2023) |
| 58 | Росія | [Чеченська (Нохчийн)](https://github.com/mkoldaev/BibleAndroid/tree/ce) | `ce` | ~1.5 млн | 1189 / 31 160 | [`ce`](https://github.com/mkoldaev/BibleAndroid/tree/ce) | Делан Йозанаш |
| 59 | Росія, Білорусь, Казахстан | [Російська (Русский)](https://github.com/mkoldaev/BibleAndroid/tree/ru) | `ru` | ~255 млн | 1191 / 31 274 | [`ru`](https://github.com/mkoldaev/BibleAndroid/tree/ru) | Синодальный перевод |
| 60 | Росія, Білорусь, Україна, Сербія | [Церковнословʼянська (Словѣ́ньскъ)](https://github.com/mkoldaev/BibleAndroid/tree/cu) | `cu` | богослуж. | 1192 / 31 307 | [`cu`](https://github.com/mkoldaev/BibleAndroid/tree/cu) | Елизаветинская Библия (1757) |
| 61 | Росія | [Татарська (Татарча)](https://github.com/mkoldaev/BibleAndroid/tree/tt) | `tt` | ~5 млн | 1189 / 31 078 | [`tt`](https://github.com/mkoldaev/BibleAndroid/tree/tt) | Изге Язма (2015) |
| 62 | Росія | [Чуваська (Чӑвашла)](https://github.com/mkoldaev/BibleAndroid/tree/cv) | `cv` | ~1 млн | 1189 / 31 054 | [`cv`](https://github.com/mkoldaev/BibleAndroid/tree/cv) | Сӑваплӑ Ҫыру |
| 63 | Руанда, Уганда, Конго – Кіншаса | [Кіньяруанда (Ikinyarwanda)](https://github.com/mkoldaev/BibleAndroid/tree/rw) | `rw` | ~15 млн | 1189 / 31 145 | [`rw`](https://github.com/mkoldaev/BibleAndroid/tree/rw) | Bibiliya Yera (2001) |
| 64 | Румунія, Молдова | [Румунська (Română)](https://github.com/mkoldaev/BibleAndroid/tree/ro) | `ro` | ~24 млн | 1189 / 31 375 | [`ro`](https://github.com/mkoldaev/BibleAndroid/tree/ro) | Dumitru Cornilescu |
| 65 | Сербія, Чорногорія, Боснія і Герцеговина | [Сербська (Српски)](https://github.com/mkoldaev/BibleAndroid/tree/sr) | `sr` | ~9 млн | 1189 / 31 375 | [`sr`](https://github.com/mkoldaev/BibleAndroid/tree/sr) | Даничић–Караџић |
| 66 | Сирія, Ірак, Ліван | [Сирійська (ܣܘܪܝܝܐ)](https://github.com/mkoldaev/BibleAndroid/tree/syr) | `syr` | богослуж. | 1199 / 33 546 | [`syr`](https://github.com/mkoldaev/BibleAndroid/tree/syr) | Peshitta |
| 67 | Словаччина | [Словацька (Slovenčina)](https://github.com/mkoldaev/BibleAndroid/tree/sk) | `sk` | ~5.4 млн | 1197 / 31 711 | [`sk`](https://github.com/mkoldaev/BibleAndroid/tree/sk) | Katolícky preklad SSV |
| 68 | Словенія | [Словенська (Slovenščina)](https://github.com/mkoldaev/BibleAndroid/tree/sl) | `sl` | ~2.5 млн | 1189 / 31 102 | [`sl`](https://github.com/mkoldaev/BibleAndroid/tree/sl) | Slovenski standardni prevod |
| 69 | Сомалі, Ефіопія, Джибуті | [Сомалі (Soomaali)](https://github.com/mkoldaev/BibleAndroid/tree/so) | `so` | ~22 млн | 1189 / 31 103 | [`so`](https://github.com/mkoldaev/BibleAndroid/tree/so) | Kitaabka Quduuska ah (2018) |
| 70 | Сполучені Штати, Велика Британія, Канада, Австралія | [Англійська (English)](https://github.com/mkoldaev/BibleAndroid/tree/en) | `en` | ~1 500 млн | 1189 / 31 094 | [`en`](https://github.com/mkoldaev/BibleAndroid/tree/en) | King James Version (KJV) |
| 71 | Таджикистан | [Таджицька (Тоҷикӣ)](https://github.com/mkoldaev/BibleAndroid/tree/tg) | `tg` | ~10 млн | 1189 / 31 164 | [`tg`](https://github.com/mkoldaev/BibleAndroid/tree/tg) | Китоби Муқаддас (1992) |
| 72 | Танзанія, Кенія, Уганда, Конго – Кіншаса | [Суахілі (Kiswahili)](https://github.com/mkoldaev/BibleAndroid/tree/sw) | `sw` | ~100 млн | 1189 / 31 052 | [`sw`](https://github.com/mkoldaev/BibleAndroid/tree/sw) | Swahili Union Version (SUV) |
| 73 | Таїланд | [Тайська (ไทย)](https://github.com/mkoldaev/BibleAndroid/tree/th) | `th` | ~61 млн | 1189 / 31 375 | [`th`](https://github.com/mkoldaev/BibleAndroid/tree/th) | Thai KJV |
| 74 | Туреччина, Ірак, Іран, Сирія | [Курдська (Kurdî)](https://github.com/mkoldaev/BibleAndroid/tree/ku) | `ku` | ~30 млн | 1189 / 31 103 | [`ku`](https://github.com/mkoldaev/BibleAndroid/tree/ku) | Kitêba Pîroz |
| 75 | Туреччина, Кіпр | [Турецька (Türkçe)](https://github.com/mkoldaev/BibleAndroid/tree/tr) | `tr` | ~88 млн | 1189 / 29 688 | [`tr`](https://github.com/mkoldaev/BibleAndroid/tree/tr) | Kutsal Kitap (Yeni Çeviri) |
| 76 | Туркменістан | [Туркменська (Türkmençe)](https://github.com/mkoldaev/BibleAndroid/tree/tk) | `tk` | ~7 млн | 1189 / 30 540 | [`tk`](https://github.com/mkoldaev/BibleAndroid/tree/tk) | Mukaddes Kitap (2016) |
| 77 | Угорщина | [Угорська (Magyar)](https://github.com/mkoldaev/BibleAndroid/tree/hu) | `hu` | ~13 млн | 1189 / 31 340 | [`hu`](https://github.com/mkoldaev/BibleAndroid/tree/hu) | Károli Gáspár |
| 78 | Узбекистан, Афганістан | [Узбецька (Oʻzbekcha)](https://github.com/mkoldaev/BibleAndroid/tree/uz) | `uz` | ~45 млн | 1189 / 31 161 | [`uz`](https://github.com/mkoldaev/BibleAndroid/tree/uz) | Muqaddas Kitob (UZB) |
| 79 | Україна | **▶ Українська** | `uk` | ~35 млн | 1190 / 31 171 | [`uk`](https://github.com/mkoldaev/BibleAndroid/tree/uk) | Переклад Івана Огієнка |
| 80 | Франція, Бельгія, Швейцарія, Канада | [Французька (Français)](https://github.com/mkoldaev/BibleAndroid/tree/fr) | `fr` | ~310 млн | 1189 / 31 102 | [`fr`](https://github.com/mkoldaev/BibleAndroid/tree/fr) | Louis Segond (1910) |
| 81 | Філіппіни | [Себуанська (Cebuano)](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | `ceb` | ~25 млн | 1189 / 31 102 | [`ceb`](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | Ang Biblia (PBS) |
| 82 | Філіппіни | [Філіппінська (Tagalog)](https://github.com/mkoldaev/BibleAndroid/tree/tl) | `tl` | ~83 млн | 1189 / 31 102 | [`tl`](https://github.com/mkoldaev/BibleAndroid/tree/tl) | Ang Dating Biblia (1905) |
| 83 | Фінляндія | [Фінська (Suomi)](https://github.com/mkoldaev/BibleAndroid/tree/fi) | `fi` | ~5.5 млн | 1189 / 31 360 | [`fi`](https://github.com/mkoldaev/BibleAndroid/tree/fi) | Pyhä Raamattu (1933/1938) |
| 84 | Хорватія, Боснія і Герцеговина | [Хорватська (Hrvatski)](https://github.com/mkoldaev/BibleAndroid/tree/hr) | `hr` | ~5.5 млн | 1191 / 31 607 | [`hr`](https://github.com/mkoldaev/BibleAndroid/tree/hr) | Biblija (Hrvatski) |
| 85 | Чехія | [Чеська (Čeština)](https://github.com/mkoldaev/BibleAndroid/tree/cs) | `cs` | ~10.7 млн | 1189 / 31 353 | [`cs`](https://github.com/mkoldaev/BibleAndroid/tree/cs) | Bible kralická (BKR) |
| 86 | Швеція, Фінляндія | [Шведська (Svenska)](https://github.com/mkoldaev/BibleAndroid/tree/sv) | `sv` | ~10.5 млн | 1189 / 31 424 | [`sv`](https://github.com/mkoldaev/BibleAndroid/tree/sv) | Svenska 1917 |
| 87 | Шрі-Ланка | [Сингальська (සිංහල)](https://github.com/mkoldaev/BibleAndroid/tree/si) | `si` | ~17 млн | 1189 / 31 102 | [`si`](https://github.com/mkoldaev/BibleAndroid/tree/si) | Sinhala NRSV |
| 88 | Японія | [Японська (日本語)](https://github.com/mkoldaev/BibleAndroid/tree/jap) | `jap` | ~125 млн | 1189 / 31 387 | [`jap`](https://github.com/mkoldaev/BibleAndroid/tree/jap) | 口語訳聖書 (Kougo-yaku) |
| 89 | Єгипет, Саудівська Аравія, Ірак, Марокко | [Арабська (العربية)](https://github.com/mkoldaev/BibleAndroid/tree/ara) | `ara` | ~380 млн | 1189 / 31 102 | [`ara`](https://github.com/mkoldaev/BibleAndroid/tree/ara) | Smith & Van Dyke |
| 90 | Ізраїль | [Іврит (עברית)](https://github.com/mkoldaev/BibleAndroid/tree/heb) | `heb` | ~9.5 млн | 1189 / 31 102 | [`heb`](https://github.com/mkoldaev/BibleAndroid/tree/heb) | Masoretic OT + NT |
| 91 | Індонезія | [Індонезійська (Bahasa Indonesia)](https://github.com/mkoldaev/BibleAndroid/tree/id) | `id` | ~200 млн | 1189 / 31 172 | [`id`](https://github.com/mkoldaev/BibleAndroid/tree/id) | Alkitab Indonesia (TL) |
| 92 | Індонезія | [Яванська (Basa Jawa)](https://github.com/mkoldaev/BibleAndroid/tree/jv) | `jv` | ~80 млн | 1189 / 31 172 | [`jv`](https://github.com/mkoldaev/BibleAndroid/tree/jv) | Kitab Suci (LAI) |
| 93 | Індонезія | [Сунданська (Basa Sunda)](https://github.com/mkoldaev/BibleAndroid/tree/su) | `su` | ~42 млн | 1189 / 30 247 | [`su`](https://github.com/mkoldaev/BibleAndroid/tree/su) | Kitab Suci (LAI) |
| 94 | Іран, Афганістан | [Перська (فارسی)](https://github.com/mkoldaev/BibleAndroid/tree/fa) | `fa` | ~110 млн | 1189 / 31 052 | [`fa`](https://github.com/mkoldaev/BibleAndroid/tree/fa) | Tarjumeh-ye Qadim |
| 95 | Ірландія | [Ірландська (Gaeilge)](https://github.com/mkoldaev/BibleAndroid/tree/ga) | `ga` | ~1.8 млн | 1189 / 31 102 | [`ga`](https://github.com/mkoldaev/BibleAndroid/tree/ga) | An Bíobla Naofa (1817) |
| 96 | Ісландія | [Ісландська (Íslenska)](https://github.com/mkoldaev/BibleAndroid/tree/is) | `is` | ~0.38 млн | 1189 / 31 383 | [`is`](https://github.com/mkoldaev/BibleAndroid/tree/is) | Íslenska Biblían (1981) |
| 97 | Іспанія, Андорра | [Каталонська (Català)](https://github.com/mkoldaev/BibleAndroid/tree/ca) | `ca` | ~10 млн | 1189 / 31 012 | [`ca`](https://github.com/mkoldaev/BibleAndroid/tree/ca) | Bíblia Catalana Interconfessional |
| 98 | Іспанія, Мексика, Аргентина, Колумбія | [Іспанська (Español)](https://github.com/mkoldaev/BibleAndroid/tree/es) | `es` | ~560 млн | 1189 / 31 056 | [`es`](https://github.com/mkoldaev/BibleAndroid/tree/es) | Reina-Valera |
| 99 | Іспанія, Франція | [Баскська (Euskara)](https://github.com/mkoldaev/BibleAndroid/tree/eu) | `eu` | ~0.8 млн | 1189 / 30 846 | [`eu`](https://github.com/mkoldaev/BibleAndroid/tree/eu) | Elizen Arteko Biblia (2008) |
| 100 | Іспанія | [Галісійська (Galego)](https://github.com/mkoldaev/BibleAndroid/tree/gl) | `gl` | ~2.4 млн | 1188 / 31 280 | [`gl`](https://github.com/mkoldaev/BibleAndroid/tree/gl) | A Biblia Galega (SEPT) |
| 101 | Італія, Швейцарія | [Італійська (Italiano)](https://github.com/mkoldaev/BibleAndroid/tree/it) | `it` | ~68 млн | 1189 / 31 102 | [`it`](https://github.com/mkoldaev/BibleAndroid/tree/it) | Riveduta / Diodati |
| 102 | Індія | [Маратхі (मराठी)](https://github.com/mkoldaev/BibleAndroid/tree/mr) | `mr` | ~95 млн | 1189 / 30 441 | [`mr`](https://github.com/mkoldaev/BibleAndroid/tree/mr) | Marathi OV (BSI) |
| 103 | Індія | [Гінді (हिन्दी)](https://github.com/mkoldaev/BibleAndroid/tree/hin) | `hin` | ~610 млн | 1189 / 31 066 | [`hin`](https://github.com/mkoldaev/BibleAndroid/tree/hin) | Hindi OV (BSI) |
| 104 | Індія | [Асамська (অসমীয়া)](https://github.com/mkoldaev/BibleAndroid/tree/as) | `as` | ~15 млн | 1189 / 31 093 | [`as`](https://github.com/mkoldaev/BibleAndroid/tree/as) | Assamese OV (BSI) |
| 105 | Індія | [Гуджараті (ગુજરાતી)](https://github.com/mkoldaev/BibleAndroid/tree/gu) | `gu` | ~60 млн | 1189 / 30 928 | [`gu`](https://github.com/mkoldaev/BibleAndroid/tree/gu) | Gujarati OV (BSI) |
| 106 | Індія | [Одія (ଓଡ଼ିଆ)](https://github.com/mkoldaev/BibleAndroid/tree/or) | `or` | ~35 млн | 1189 / 31 102 | [`or`](https://github.com/mkoldaev/BibleAndroid/tree/or) | Odia OV (BSI) |
| 107 | Індія, Шрі-Ланка, Сінгапур | [Тамільська (தமிழ்)](https://github.com/mkoldaev/BibleAndroid/tree/tam) | `tam` | ~85 млн | 1189 / 31 303 | [`tam`](https://github.com/mkoldaev/BibleAndroid/tree/tam) | Tamil OV (BSI) |
| 108 | Індія | [Телугу (తెలుగు)](https://github.com/mkoldaev/BibleAndroid/tree/te) | `te` | ~95 млн | 1189 / 31 100 | [`te`](https://github.com/mkoldaev/BibleAndroid/tree/te) | Telugu OV (BSI) |
| 109 | Індія | [Каннада (ಕನ್ನಡ)](https://github.com/mkoldaev/BibleAndroid/tree/kn) | `kn` | ~55 млн | 1189 / 31 103 | [`kn`](https://github.com/mkoldaev/BibleAndroid/tree/kn) | Kannada BSI |
| 110 | Індія | [Малаялам (മലയാളം)](https://github.com/mkoldaev/BibleAndroid/tree/ml) | `ml` | ~38 млн | 1189 / 31 098 | [`ml`](https://github.com/mkoldaev/BibleAndroid/tree/ml) | Satyavedapustakam (1910) |
