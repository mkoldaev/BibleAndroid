# Китоби Муқаддас (Android) — Тоҷикӣ (`tg`)

Барномаи офлайни Китоби Муқаддас барои Android (Kotlin + Jetpack Compose + SQLite FTS5), дар асоси BibleXML.

- **Рамзи забон**: `tg`
- **Бастаи Android**: `site.theholybible.tgbible`
- **Шохаи Git**: [`tg`](https://github.com/mkoldaev/BibleAndroid/tree/tg)
- **Кишварҳо**: Тоҷикистон
- **Гӯяндагон**: ~10 млн
- **Тарҷума**: Китоби Муқаддас (1992)
- **Таркиб**: **66 китоб**, **1189 боб**, **31 164 оят**
- **Вебсайт**: [theholybible.site](https://theholybible.site)
- **Сиёсати махфият**: [theholybible.site/privacy.html](https://theholybible.site/privacy.html)

## Хусусиятҳои асосӣ

- Интерфейси соддаи китобӣ: 4 мавзӯъ (Авто, Коғаз `#FAF8F4`, Равшан `#FFFFFF`, Торик `#141414`), андозаи шрифт `21 pt` (`14..40 pt`), хатчӯбҳо, нусхабардорӣ ва мубодила, захираи дақиқи мавқеи хониш, дастгирии RTL.
- Ҷустуҷӯи фаврии офлайн дар тамоми матн (SQLite FTS5 + BM25): индекси пешакӣ сохташуда (`0 мс`), ибораҳои дақиқ, филтр аз рӯи китоб ё Аҳд.
- 100% офлайн ва махфӣ: **0 иҷозат** дар `AndroidManifest.xml`, Android 16 (`targetSdk = 36`, `minSdk = 24`), 16 KB page size, Edge-to-edge, AAB.

## Ишораҳои хониш

| Ишора | Амал |
|---|---|
| 1 ангушт ба чап (`←`) | Боби навбатӣ |
| 1 ангушт ба рост (`→`) | Боби қаблӣ |
| 2 ангушт ба чап (`←`) | Китоби навбатӣ |
| 2 ангушт ба рост (`→`) | Китоби қаблӣ |
| 2 ангушт кушодан / наздик кардан | Калон / хурд кардани шрифт (`14..40 pt`) |

## Ҷамъоварии зуд (Android)

JDK 17, Android SDK (`platforms;android-36`, `build-tools;36.0.0`) ва Python 3 бо `pillow` лозим аст.

```bash
git clone -b tg --single-branch https://github.com/mkoldaev/BibleAndroid.git
cd BibleAndroid
./gradlew assembleRelease bundleRelease
```

## Харитаи фарогирии ҷаҳон (110 забон)

![Харитаи фарогирии ҷаҳон (110 забон)](./world_coverage_110.svg)

## Ҳамаи 110 забони лоиҳа (аз рӯи кишварҳо)

| № | Кишвар | Забон | Рамзи забон | Гӯяндагон | Бобҳо / Оятҳо | Шоха | Тарҷума |
|---:|---|---|---|---:|---:|---|---|
| 1 | South Korea, Кореяи Шимолӣ | [Кореягӣ (한국어)](https://github.com/mkoldaev/BibleAndroid/tree/ko) | `ko` | ~82 млн | 1189 / 31 287 | [`ko`](https://github.com/mkoldaev/BibleAndroid/tree/ko) | 개역한글판 (KRV 1961) |
| 2 | Албания, Косово | [Албанӣ (Shqip)](https://github.com/mkoldaev/BibleAndroid/tree/sq) | `sq` | ~7.5 млн | 1189 / 31 375 | [`sq`](https://github.com/mkoldaev/BibleAndroid/tree/sq) | Bibla Shqip |
| 3 | Арманистон | [Арманӣ (Հայերեն)](https://github.com/mkoldaev/BibleAndroid/tree/hy) | `hy` | ~6 млн | 1195 / 31 544 | [`hy`](https://github.com/mkoldaev/BibleAndroid/tree/hy) | Etchmiadzin (1994) |
| 4 | Африкаи Ҷанубӣ, Намибия | [Африкаанс (Afrikaans)](https://github.com/mkoldaev/BibleAndroid/tree/af) | `af` | ~17 млн | 1189 / 31 203 | [`af`](https://github.com/mkoldaev/BibleAndroid/tree/af) | Afrikaans 1933/1953 |
| 5 | Африкаи Ҷанубӣ | [isiXhosa](https://github.com/mkoldaev/BibleAndroid/tree/xh) | `xh` | ~20 млн | 1189 / 30 698 | [`xh`](https://github.com/mkoldaev/BibleAndroid/tree/xh) | IBhayibhile (1996) |
| 6 | Африкаи Ҷанубӣ | [Зулу (isiZulu)](https://github.com/mkoldaev/BibleAndroid/tree/zu) | `zu` | ~28 млн | 1189 / 31 103 | [`zu`](https://github.com/mkoldaev/BibleAndroid/tree/zu) | IBhayibheli Elingcwele (2020) |
| 7 | Афғонистон, Покистон | [Пушту (پښتو)](https://github.com/mkoldaev/BibleAndroid/tree/ps) | `ps` | ~55 млн | 1189 / 30 280 | [`ps`](https://github.com/mkoldaev/BibleAndroid/tree/ps) | Pashto Bible (2019) |
| 8 | Байналмилалӣ | [Эсперанто (Esperanto)](https://github.com/mkoldaev/BibleAndroid/tree/eo) | `eo` | ~2 млн | 1189 / 31 102 | [`eo`](https://github.com/mkoldaev/BibleAndroid/tree/eo) | Londona Biblio (1926) |
| 9 | Бангладеш, Ҳиндустон | [Бинғолӣ (বাংলা)](https://github.com/mkoldaev/BibleAndroid/tree/bn) | `bn` | ~270 млн | 1189 / 30 491 | [`bn`](https://github.com/mkoldaev/BibleAndroid/tree/bn) | Bengali ERV |
| 10 | Белорус | [Белорусӣ (Беларуская)](https://github.com/mkoldaev/BibleAndroid/tree/be) | `be` | ~6 млн | 1190 / 31 151 | [`be`](https://github.com/mkoldaev/BibleAndroid/tree/be) | Пераклад Васіля Сёмухі |
| 11 | Босния ва Ҳерсеговина | [Босниягӣ (Bosanski)](https://github.com/mkoldaev/BibleAndroid/tree/bs) | `bs` | ~2.5 млн | 1189 / 31 103 | [`bs`](https://github.com/mkoldaev/BibleAndroid/tree/bs) | Biblija (Bosanski) |
| 12 | Бразилия, Португалия, Ангола, Мозамбик | [Португалӣ (Português)](https://github.com/mkoldaev/BibleAndroid/tree/pt) | `pt` | ~265 млн | 1189 / 31 100 | [`pt`](https://github.com/mkoldaev/BibleAndroid/tree/pt) | João Ferreira de Almeida |
| 13 | Булғория | [Булғорӣ (Български)](https://github.com/mkoldaev/BibleAndroid/tree/bg) | `bg` | ~8 млн | 1189 / 31 101 | [`bg`](https://github.com/mkoldaev/BibleAndroid/tree/bg) | Българска Библия (1940) |
| 14 | Ветнам | [Ветнамӣ (Tiếng Việt)](https://github.com/mkoldaev/BibleAndroid/tree/vi) | `vi` | ~86 млн | 1189 / 31 375 | [`vi`](https://github.com/mkoldaev/BibleAndroid/tree/vi) | Bản Truyền Thống (1934) |
| 15 | Гаити | [Гаитии креолӣ (Kreyòl)](https://github.com/mkoldaev/BibleAndroid/tree/ht) | `ht` | ~12 млн | 1189 / 31 103 | [`ht`](https://github.com/mkoldaev/BibleAndroid/tree/ht) | Bib La (BSA) |
| 16 | Германия, Австрия, Швейтсария | [Немисӣ (Deutsch)](https://github.com/mkoldaev/BibleAndroid/tree/de) | `de` | ~130 млн | 1189 / 31 077 | [`de`](https://github.com/mkoldaev/BibleAndroid/tree/de) | Lutherbibel |
| 17 | Гурҷистон | [Гурҷӣ (ქართული)](https://github.com/mkoldaev/BibleAndroid/tree/ka) | `ka` | ~4 млн | 1191 / 31 319 | [`ka`](https://github.com/mkoldaev/BibleAndroid/tree/ka) | Georgian Patriarchate |
| 18 | Дания, Гренландия | [Даниягӣ (Dansk)](https://github.com/mkoldaev/BibleAndroid/tree/da) | `da` | ~6 млн | 1189 / 31 375 | [`da`](https://github.com/mkoldaev/BibleAndroid/tree/da) | Dansk Bibel (1931/1933) |
| 19 | Зеландияи Нав | [Маорӣ (Te Reo Māori)](https://github.com/mkoldaev/BibleAndroid/tree/mi) | `mi` | ~0.2 млн | 1189 / 31 102 | [`mi`](https://github.com/mkoldaev/BibleAndroid/tree/mi) | Te Paipera Tapu |
| 20 | Зимбабве, Мозамбик | [chiShona](https://github.com/mkoldaev/BibleAndroid/tree/sn) | `sn` | ~14 млн | 1189 / 31 104 | [`sn`](https://github.com/mkoldaev/BibleAndroid/tree/sn) | Bhaibheri Dzvene (1949) |
| 21 | Индонезия | [Индонезӣ (Bahasa Indonesia)](https://github.com/mkoldaev/BibleAndroid/tree/id) | `id` | ~200 млн | 1189 / 31 172 | [`id`](https://github.com/mkoldaev/BibleAndroid/tree/id) | Alkitab Indonesia (TL) |
| 22 | Индонезия | [Ҷаванизӣ (Basa Jawa)](https://github.com/mkoldaev/BibleAndroid/tree/jv) | `jv` | ~80 млн | 1189 / 31 172 | [`jv`](https://github.com/mkoldaev/BibleAndroid/tree/jv) | Kitab Suci (LAI) |
| 23 | Индонезия | [Basa Sunda](https://github.com/mkoldaev/BibleAndroid/tree/su) | `su` | ~42 млн | 1189 / 30 247 | [`su`](https://github.com/mkoldaev/BibleAndroid/tree/su) | Kitab Suci (LAI) |
| 24 | Ирландия | [Ирландӣ (Gaeilge)](https://github.com/mkoldaev/BibleAndroid/tree/ga) | `ga` | ~1.8 млн | 1189 / 31 102 | [`ga`](https://github.com/mkoldaev/BibleAndroid/tree/ga) | An Bíobla Naofa (1817) |
| 25 | Исландия | [Исландӣ (Íslenska)](https://github.com/mkoldaev/BibleAndroid/tree/is) | `is` | ~0.38 млн | 1189 / 31 383 | [`is`](https://github.com/mkoldaev/BibleAndroid/tree/is) | Íslenska Biblían (1981) |
| 26 | Испания, Андорра | [Каталонӣ (Català)](https://github.com/mkoldaev/BibleAndroid/tree/ca) | `ca` | ~10 млн | 1189 / 31 012 | [`ca`](https://github.com/mkoldaev/BibleAndroid/tree/ca) | Bíblia Catalana Interconfessional |
| 27 | Испания, Мексика, Аргентина, Колумбия | [Испанӣ (Español)](https://github.com/mkoldaev/BibleAndroid/tree/es) | `es` | ~560 млн | 1189 / 31 056 | [`es`](https://github.com/mkoldaev/BibleAndroid/tree/es) | Reina-Valera |
| 28 | Испания, Фаронса | [Баскӣ (Euskara)](https://github.com/mkoldaev/BibleAndroid/tree/eu) | `eu` | ~0.8 млн | 1189 / 30 846 | [`eu`](https://github.com/mkoldaev/BibleAndroid/tree/eu) | Elizen Arteko Biblia (2008) |
| 29 | Испания | [Галисиягӣ (Galego)](https://github.com/mkoldaev/BibleAndroid/tree/gl) | `gl` | ~2.4 млн | 1188 / 31 280 | [`gl`](https://github.com/mkoldaev/BibleAndroid/tree/gl) | A Biblia Galega (SEPT) |
| 30 | Исроил | [Ибронӣ (עברית)](https://github.com/mkoldaev/BibleAndroid/tree/heb) | `heb` | ~9.5 млн | 1189 / 31 102 | [`heb`](https://github.com/mkoldaev/BibleAndroid/tree/heb) | Masoretic OT + NT |
| 31 | Италия, Швейтсария | [Италиявӣ (Italiano)](https://github.com/mkoldaev/BibleAndroid/tree/it) | `it` | ~68 млн | 1189 / 31 102 | [`it`](https://github.com/mkoldaev/BibleAndroid/tree/it) | Riveduta / Diodati |
| 32 | Иёлоти Муттаҳида, Шоҳигарии Муттаҳида, Канада, Австралия | [Англисӣ (English)](https://github.com/mkoldaev/BibleAndroid/tree/en) | `en` | ~1 500 млн | 1189 / 31 094 | [`en`](https://github.com/mkoldaev/BibleAndroid/tree/en) | King James Version (KJV) |
| 33 | Камбоҷа | [Кхмерӣ (ភាសាខ្មែរ)](https://github.com/mkoldaev/BibleAndroid/tree/km) | `km` | ~18 млн | 1189 / 31 102 | [`km`](https://github.com/mkoldaev/BibleAndroid/tree/km) | Khmer Standard Version (2005) |
| 34 | Конго (ҶДК), Конго | [Lingála](https://github.com/mkoldaev/BibleAndroid/tree/ln) | `ln` | ~40 млн | 1188 / 31 148 | [`ln`](https://github.com/mkoldaev/BibleAndroid/tree/ln) | Biblia Lingala (2020) |
| 35 | Лаос | [Лаосӣ (ພາສາລາວ)](https://github.com/mkoldaev/BibleAndroid/tree/lo) | `lo` | ~7 млн | 1189 / 30 468 | [`lo`](https://github.com/mkoldaev/BibleAndroid/tree/lo) | Lao Revised Version (2012) |
| 36 | Латвия | [Латишӣ (Latviešu)](https://github.com/mkoldaev/BibleAndroid/tree/lv) | `lv` | ~1.8 млн | 1188 / 31 146 | [`lv`](https://github.com/mkoldaev/BibleAndroid/tree/lv) | Latviešu Bībele (1965) |
| 37 | Лаҳистон | [Лаҳистонӣ (Polski)](https://github.com/mkoldaev/BibleAndroid/tree/pl) | `pl` | ~40 млн | 1189 / 62 419 | [`pl`](https://github.com/mkoldaev/BibleAndroid/tree/pl) | Biblia Gdańska (1881) |
| 38 | Литва | [Литвонӣ (Lietuvių)](https://github.com/mkoldaev/BibleAndroid/tree/lt) | `lt` | ~3 млн | 1189 / 31 374 | [`lt`](https://github.com/mkoldaev/BibleAndroid/tree/lt) | Lietuviška Biblija |
| 39 | Мадагаскар | [Малагасӣ (Malagasy)](https://github.com/mkoldaev/BibleAndroid/tree/mg) | `mg` | ~25 млн | 1188 / 30 951 | [`mg`](https://github.com/mkoldaev/BibleAndroid/tree/mg) | Ny Baiboly (1865) |
| 40 | Македонияи Шимолӣ | [Мақдунӣ (Македонски)](https://github.com/mkoldaev/BibleAndroid/tree/mk) | `mk` | ~2 млн | 1189 / 31 373 | [`mk`](https://github.com/mkoldaev/BibleAndroid/tree/mk) | Македонска Библија |
| 41 | Малайзия, Бруней, Сингапур | [Малайӣ (Bahasa Melayu)](https://github.com/mkoldaev/BibleAndroid/tree/ms) | `ms` | ~30 млн | 1189 / 31 074 | [`ms`](https://github.com/mkoldaev/BibleAndroid/tree/ms) | Alkitab Berita Baik (1996) |
| 42 | Малта | [Малтӣ (Malti)](https://github.com/mkoldaev/BibleAndroid/tree/mt) | `mt` | ~0.5 млн | 1191 / 31 416 | [`mt`](https://github.com/mkoldaev/BibleAndroid/tree/mt) | Il-Bibbja (GBM) |
| 43 | Маҷористон | [Маҷорӣ (Magyar)](https://github.com/mkoldaev/BibleAndroid/tree/hu) | `hu` | ~13 млн | 1189 / 31 340 | [`hu`](https://github.com/mkoldaev/BibleAndroid/tree/hu) | Károli Gáspár |
| 44 | Миср, Арабистони Саудӣ, Ироқ, Марокаш | [Арабӣ (العربية)](https://github.com/mkoldaev/BibleAndroid/tree/ara) | `ara` | ~380 млн | 1189 / 31 102 | [`ara`](https://github.com/mkoldaev/BibleAndroid/tree/ara) | Smith & Van Dyke |
| 45 | Муғулистон, Хитой | [Муғулӣ (Монгол)](https://github.com/mkoldaev/BibleAndroid/tree/mn) | `mn` | ~6 млн | 1189 / 31 104 | [`mn`](https://github.com/mkoldaev/BibleAndroid/tree/mn) | Ариун Библи (2013) |
| 46 | Мянма | [Бирманӣ (မြန်မာဘာသာ)](https://github.com/mkoldaev/BibleAndroid/tree/my) | `my` | ~43 млн | 1189 / 29 046 | [`my`](https://github.com/mkoldaev/BibleAndroid/tree/my) | Judson Bible (1928) |
| 47 | Непал, Ҳиндустон, Бутон | [Непалӣ (नेपाली)](https://github.com/mkoldaev/BibleAndroid/tree/ne) | `ne` | ~25 млн | 1189 / 30 548 | [`ne`](https://github.com/mkoldaev/BibleAndroid/tree/ne) | Nepali Bible (NBS) |
| 48 | Нигерия, Нигер, Гана | [Ҳауса (Hausa)](https://github.com/mkoldaev/BibleAndroid/tree/ha) | `ha` | ~75 млн | 1189 / 31 087 | [`ha`](https://github.com/mkoldaev/BibleAndroid/tree/ha) | Littafi Mai-tsarki (2013) |
| 49 | Нигерия | [Игбо (Igbo)](https://github.com/mkoldaev/BibleAndroid/tree/ig) | `ig` | ~30 млн | 1189 / 31 103 | [`ig`](https://github.com/mkoldaev/BibleAndroid/tree/ig) | Baịbụl Nsọ (2006) |
| 50 | Нигерия, Бенин, Того | [Йоруба (Yorùbá)](https://github.com/mkoldaev/BibleAndroid/tree/yo) | `yo` | ~45 млн | 1189 / 31 101 | [`yo`](https://github.com/mkoldaev/BibleAndroid/tree/yo) | Bíbélì Mímọ́ (2010) |
| 51 | Нидерландия, Белгия, Суринам | [Голландӣ (Nederlands)](https://github.com/mkoldaev/BibleAndroid/tree/du) | `du` | ~25 млн | 1189 / 31 352 | [`du`](https://github.com/mkoldaev/BibleAndroid/tree/du) | Statenvertaling |
| 52 | Норвегия | [Норвегӣ (Norsk)](https://github.com/mkoldaev/BibleAndroid/tree/no) | `no` | ~5.5 млн | 1189 / 31 836 | [`no`](https://github.com/mkoldaev/BibleAndroid/tree/no) | Det Norsk Bibelselskap (1930) |
| 53 | Озарбойҷон | [Озарбойҷонӣ (Azərbaycan)](https://github.com/mkoldaev/BibleAndroid/tree/az) | `az` | ~35 млн | 1189 / 31 057 | [`az`](https://github.com/mkoldaev/BibleAndroid/tree/az) | Müqəddəs Kitab |
| 54 | Парагвай, Аргентина | [Гуаранӣ (Avañe'ẽ)](https://github.com/mkoldaev/BibleAndroid/tree/gn) | `gn` | ~6.5 млн | 1189 / 31 101 | [`gn`](https://github.com/mkoldaev/BibleAndroid/tree/gn) | Ñandejára Ñe'ẽ |
| 55 | Перу, Боливия, Эквадор | [Кечуа (Runasimi)](https://github.com/mkoldaev/BibleAndroid/tree/qu) | `qu` | ~8 млн | 1189 / 30 871 | [`qu`](https://github.com/mkoldaev/BibleAndroid/tree/qu) | Diospa Simin Qellqa (2010) |
| 56 | Покистон, Ҳиндустон | [Урду (اردو)](https://github.com/mkoldaev/BibleAndroid/tree/ur) | `ur` | ~230 млн | 1189 / 30 679 | [`ur`](https://github.com/mkoldaev/BibleAndroid/tree/ur) | Urdu Revised Version (OV) |
| 57 | Покистон, Ҳиндустон | [Синдӣ (سنڌي)](https://github.com/mkoldaev/BibleAndroid/tree/sd) | `sd` | ~35 млн | 1189 / 31 103 | [`sd`](https://github.com/mkoldaev/BibleAndroid/tree/sd) | Sindhi Bible |
| 58 | Покистон, Ҳиндустон | [Панҷобӣ (ਪੰਜਾਬੀ)](https://github.com/mkoldaev/BibleAndroid/tree/pa) | `pa` | ~120 млн | 1189 / 31 104 | [`pa`](https://github.com/mkoldaev/BibleAndroid/tree/pa) | Punjabi IRV |
| 59 | Руанда, Уганда, Конго (ҶДК) | [Киняруанда (Ikinyarwanda)](https://github.com/mkoldaev/BibleAndroid/tree/rw) | `rw` | ~15 млн | 1189 / 31 145 | [`rw`](https://github.com/mkoldaev/BibleAndroid/tree/rw) | Bibiliya Yera (2001) |
| 60 | Руминия, Молдова | [Руминӣ (Română)](https://github.com/mkoldaev/BibleAndroid/tree/ro) | `ro` | ~24 млн | 1189 / 31 375 | [`ro`](https://github.com/mkoldaev/BibleAndroid/tree/ro) | Dumitru Cornilescu |
| 61 | Русия | [Бошқирдӣ (Башҡортса)](https://github.com/mkoldaev/BibleAndroid/tree/ba) | `ba` | ~1.2 млн | 1189 / 30 909 | [`ba`](https://github.com/mkoldaev/BibleAndroid/tree/ba) | Изге Яҙма (2023) |
| 62 | Русия | [Нохчийн](https://github.com/mkoldaev/BibleAndroid/tree/ce) | `ce` | ~1.5 млн | 1189 / 31 160 | [`ce`](https://github.com/mkoldaev/BibleAndroid/tree/ce) | Делан Йозанаш |
| 63 | Русия, Белорус, Қазоқистон | [Русӣ (Русский)](https://github.com/mkoldaev/BibleAndroid/tree/ru) | `ru` | ~255 млн | 1191 / 31 274 | [`ru`](https://github.com/mkoldaev/BibleAndroid/tree/ru) | Синодальный перевод |
| 64 | Русия, Белорус, Украина, Сербия | [Словѣ́ньскъ](https://github.com/mkoldaev/BibleAndroid/tree/cu) | `cu` | динӣ | 1192 / 31 307 | [`cu`](https://github.com/mkoldaev/BibleAndroid/tree/cu) | Елизаветинская Библия (1757) |
| 65 | Русия | [Тоторӣ (Татарча)](https://github.com/mkoldaev/BibleAndroid/tree/tt) | `tt` | ~5 млн | 1189 / 31 078 | [`tt`](https://github.com/mkoldaev/BibleAndroid/tree/tt) | Изге Язма (2015) |
| 66 | Русия | [Чӑвашла](https://github.com/mkoldaev/BibleAndroid/tree/cv) | `cv` | ~1 млн | 1189 / 31 054 | [`cv`](https://github.com/mkoldaev/BibleAndroid/tree/cv) | Сӑваплӑ Ҫыру |
| 67 | Сербия, Черногория, Босния ва Ҳерсеговина | [Сербӣ (Српски)](https://github.com/mkoldaev/BibleAndroid/tree/sr) | `sr` | ~9 млн | 1189 / 31 375 | [`sr`](https://github.com/mkoldaev/BibleAndroid/tree/sr) | Даничић–Караџић |
| 68 | Словакия | [Словакӣ (Slovenčina)](https://github.com/mkoldaev/BibleAndroid/tree/sk) | `sk` | ~5.4 млн | 1197 / 31 711 | [`sk`](https://github.com/mkoldaev/BibleAndroid/tree/sk) | Katolícky preklad SSV |
| 69 | Словения | [Словенӣ (Slovenščina)](https://github.com/mkoldaev/BibleAndroid/tree/sl) | `sl` | ~2.5 млн | 1189 / 31 102 | [`sl`](https://github.com/mkoldaev/BibleAndroid/tree/sl) | Slovenski standardni prevod |
| 70 | Сомалӣ, Эфиопия, Ҷибути | [Сомалӣ (Soomaali)](https://github.com/mkoldaev/BibleAndroid/tree/so) | `so` | ~22 млн | 1189 / 31 103 | [`so`](https://github.com/mkoldaev/BibleAndroid/tree/so) | Kitaabka Quduuska ah (2018) |
| 71 | Сурия, Ироқ, Лубнон | [Суриёнӣ (ܣܘܪܝܝܐ)](https://github.com/mkoldaev/BibleAndroid/tree/syr) | `syr` | динӣ | 1199 / 33 546 | [`syr`](https://github.com/mkoldaev/BibleAndroid/tree/syr) | Peshitta |
| 72 | Таиланд | [Тайӣ (ไทย)](https://github.com/mkoldaev/BibleAndroid/tree/th) | `th` | ~61 млн | 1189 / 31 375 | [`th`](https://github.com/mkoldaev/BibleAndroid/tree/th) | Thai KJV |
| 73 | Танзания, Кения, Уганда, Конго (ҶДК) | [Kiswahili](https://github.com/mkoldaev/BibleAndroid/tree/sw) | `sw` | ~100 млн | 1189 / 31 052 | [`sw`](https://github.com/mkoldaev/BibleAndroid/tree/sw) | Swahili Union Version (SUV) |
| 74 | Тоҷикистон | **▶ Тоҷикӣ** | `tg` | ~10 млн | 1189 / 31 164 | [`tg`](https://github.com/mkoldaev/BibleAndroid/tree/tg) | Китоби Муқаддас (1992) |
| 75 | Туркия, Ироқ, Эрон, Сурия | [Курдӣ (Kurdî)](https://github.com/mkoldaev/BibleAndroid/tree/ku) | `ku` | ~30 млн | 1189 / 31 103 | [`ku`](https://github.com/mkoldaev/BibleAndroid/tree/ku) | Kitêba Pîroz |
| 76 | Туркия, Кипр | [Туркӣ (Türkçe)](https://github.com/mkoldaev/BibleAndroid/tree/tr) | `tr` | ~88 млн | 1189 / 29 688 | [`tr`](https://github.com/mkoldaev/BibleAndroid/tree/tr) | Kutsal Kitap (Yeni Çeviri) |
| 77 | Туркманистон | [Туркманӣ (Türkmençe)](https://github.com/mkoldaev/BibleAndroid/tree/tk) | `tk` | ~7 млн | 1189 / 30 540 | [`tk`](https://github.com/mkoldaev/BibleAndroid/tree/tk) | Mukaddes Kitap (2016) |
| 78 | Украина | [Украинӣ (Українська)](https://github.com/mkoldaev/BibleAndroid/tree/uk) | `uk` | ~35 млн | 1190 / 31 171 | [`uk`](https://github.com/mkoldaev/BibleAndroid/tree/uk) | Переклад Івана Огієнка |
| 79 | Фаронса, Белгия, Швейтсария, Канада | [Франсузӣ (Français)](https://github.com/mkoldaev/BibleAndroid/tree/fr) | `fr` | ~310 млн | 1189 / 31 102 | [`fr`](https://github.com/mkoldaev/BibleAndroid/tree/fr) | Louis Segond (1910) |
| 80 | Филиппин | [Себуано (Cebuano)](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | `ceb` | ~25 млн | 1189 / 31 102 | [`ceb`](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | Ang Biblia (PBS) |
| 81 | Филиппин | [Филиппинӣ (Tagalog)](https://github.com/mkoldaev/BibleAndroid/tree/tl) | `tl` | ~83 млн | 1189 / 31 102 | [`tl`](https://github.com/mkoldaev/BibleAndroid/tree/tl) | Ang Dating Biblia (1905) |
| 82 | Финляндия | [Финӣ (Suomi)](https://github.com/mkoldaev/BibleAndroid/tree/fi) | `fi` | ~5.5 млн | 1189 / 31 360 | [`fi`](https://github.com/mkoldaev/BibleAndroid/tree/fi) | Pyhä Raamattu (1933/1938) |
| 83 | Хитой, Қазоқистон | [Ӯйғурӣ (ئۇيغۇرچە)](https://github.com/mkoldaev/BibleAndroid/tree/ug) | `ug` | ~13 млн | 1189 / 30 779 | [`ug`](https://github.com/mkoldaev/BibleAndroid/tree/ug) | Муқәддәс Китап |
| 84 | Хитой, Тайван, Сингапур | [Хитоӣ (中文)](https://github.com/mkoldaev/BibleAndroid/tree/zh) | `zh` | ~1 140 млн | 1189 / 31 032 | [`zh`](https://github.com/mkoldaev/BibleAndroid/tree/zh) | 和合本 (CUV) |
| 85 | Хорватия, Босния ва Ҳерсеговина | [Хорватӣ (Hrvatski)](https://github.com/mkoldaev/BibleAndroid/tree/hr) | `hr` | ~5.5 млн | 1191 / 31 607 | [`hr`](https://github.com/mkoldaev/BibleAndroid/tree/hr) | Biblija (Hrvatski) |
| 86 | Шаҳри Вотикон | [Лотинӣ (Latina)](https://github.com/mkoldaev/BibleAndroid/tree/la) | `la` | динӣ | 1191 / 31 320 | [`la`](https://github.com/mkoldaev/BibleAndroid/tree/la) | Vulgata |
| 87 | Шветсия, Финляндия | [Шведӣ (Svenska)](https://github.com/mkoldaev/BibleAndroid/tree/sv) | `sv` | ~10.5 млн | 1189 / 31 424 | [`sv`](https://github.com/mkoldaev/BibleAndroid/tree/sv) | Svenska 1917 |
| 88 | Шоҳигарии Муттаҳида | [Валлӣ (Cymraeg)](https://github.com/mkoldaev/BibleAndroid/tree/cy) | `cy` | ~0.9 млн | 1189 / 30 764 | [`cy`](https://github.com/mkoldaev/BibleAndroid/tree/cy) | Beibl Cymraeg (2015) |
| 89 | Шоҳигарии Муттаҳида | [Шотландии гэлӣ (Gàidhlig)](https://github.com/mkoldaev/BibleAndroid/tree/gd) | `gd` | ~0.1 млн | 1189 / 31 104 | [`gd`](https://github.com/mkoldaev/BibleAndroid/tree/gd) | Am Bìoball Gàidhlig |
| 90 | Шри-Ланка | [Сингалӣ (සිංහල)](https://github.com/mkoldaev/BibleAndroid/tree/si) | `si` | ~17 млн | 1189 / 31 102 | [`si`](https://github.com/mkoldaev/BibleAndroid/tree/si) | Sinhala NRSV |
| 91 | Эритрея, Эфиопия | [Тигриня (ትግርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/ti) | `ti` | ~9 млн | 1189 / 30 740 | [`ti`](https://github.com/mkoldaev/BibleAndroid/tree/ti) | መጽሓፍ ቅዱስ (Tigrinya) |
| 92 | Эрон, Афғонистон | [Форсӣ (فارسی)](https://github.com/mkoldaev/BibleAndroid/tree/fa) | `fa` | ~110 млн | 1189 / 31 052 | [`fa`](https://github.com/mkoldaev/BibleAndroid/tree/fa) | Tarjumeh-ye Qadim |
| 93 | Эстония | [Эстонӣ (Eesti)](https://github.com/mkoldaev/BibleAndroid/tree/et) | `et` | ~1.1 млн | 1189 / 31 458 | [`et`](https://github.com/mkoldaev/BibleAndroid/tree/et) | Eesti Piibel (1997) |
| 94 | Эфиопия, Кения | [Оромо (Afaan Oromoo)](https://github.com/mkoldaev/BibleAndroid/tree/om) | `om` | ~40 млн | 1189 / 31 068 | [`om`](https://github.com/mkoldaev/BibleAndroid/tree/om) | Macaafa Qulqulluu |
| 95 | Эфиопия | [Амҳарӣ (አማርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/am) | `am` | ~57 млн | 1189 / 30 356 | [`am`](https://github.com/mkoldaev/BibleAndroid/tree/am) | Haile Selassie 1962 |
| 96 | Юнон, Кипр | [Юнонӣ (Ελληνικά)](https://github.com/mkoldaev/BibleAndroid/tree/gr) | `gr` | ~13.5 млн | 1189 / 31 102 | [`gr`](https://github.com/mkoldaev/BibleAndroid/tree/gr) | Vamvas |
| 97 | Япония | [Японӣ (日本語)](https://github.com/mkoldaev/BibleAndroid/tree/jap) | `jap` | ~125 млн | 1189 / 31 387 | [`jap`](https://github.com/mkoldaev/BibleAndroid/tree/jap) | 口語訳聖書 (Kougo-yaku) |
| 98 | Қазоқистон | [Қазоқӣ (Қазақша)](https://github.com/mkoldaev/BibleAndroid/tree/kk) | `kk` | ~16 млн | 1189 / 31 062 | [`kk`](https://github.com/mkoldaev/BibleAndroid/tree/kk) | Киелі Кітап |
| 99 | Қирғизистон | [Қирғизӣ (Кыргызча)](https://github.com/mkoldaev/BibleAndroid/tree/ky) | `ky` | ~5 млн | 1189 / 31 129 | [`ky`](https://github.com/mkoldaev/BibleAndroid/tree/ky) | Ыйык Китеп (2004) |
| 100 | Ҷумҳурии Чех | [Чехӣ (Čeština)](https://github.com/mkoldaev/BibleAndroid/tree/cs) | `cs` | ~10.7 млн | 1189 / 31 353 | [`cs`](https://github.com/mkoldaev/BibleAndroid/tree/cs) | Bible kralická (BKR) |
| 101 | Ӯзбекистон, Афғонистон | [Ӯзбекӣ (Oʻzbekcha)](https://github.com/mkoldaev/BibleAndroid/tree/uz) | `uz` | ~45 млн | 1189 / 31 161 | [`uz`](https://github.com/mkoldaev/BibleAndroid/tree/uz) | Muqaddas Kitob (UZB) |
| 102 | Ҳиндустон | [Маратҳӣ (मराठी)](https://github.com/mkoldaev/BibleAndroid/tree/mr) | `mr` | ~95 млн | 1189 / 30 441 | [`mr`](https://github.com/mkoldaev/BibleAndroid/tree/mr) | Marathi OV (BSI) |
| 103 | Ҳиндустон | [Ҳиндӣ (हिन्दी)](https://github.com/mkoldaev/BibleAndroid/tree/hin) | `hin` | ~610 млн | 1189 / 31 066 | [`hin`](https://github.com/mkoldaev/BibleAndroid/tree/hin) | Hindi OV (BSI) |
| 104 | Ҳиндустон | [Ассомӣ (অসমীয়া)](https://github.com/mkoldaev/BibleAndroid/tree/as) | `as` | ~15 млн | 1189 / 31 093 | [`as`](https://github.com/mkoldaev/BibleAndroid/tree/as) | Assamese OV (BSI) |
| 105 | Ҳиндустон | [Гуҷаротӣ (ગુજરાતી)](https://github.com/mkoldaev/BibleAndroid/tree/gu) | `gu` | ~60 млн | 1189 / 30 928 | [`gu`](https://github.com/mkoldaev/BibleAndroid/tree/gu) | Gujarati OV (BSI) |
| 106 | Ҳиндустон | [Одия (ଓଡ଼ିଆ)](https://github.com/mkoldaev/BibleAndroid/tree/or) | `or` | ~35 млн | 1189 / 31 102 | [`or`](https://github.com/mkoldaev/BibleAndroid/tree/or) | Odia OV (BSI) |
| 107 | Ҳиндустон, Шри-Ланка, Сингапур | [Тамилӣ (தமிழ்)](https://github.com/mkoldaev/BibleAndroid/tree/tam) | `tam` | ~85 млн | 1189 / 31 303 | [`tam`](https://github.com/mkoldaev/BibleAndroid/tree/tam) | Tamil OV (BSI) |
| 108 | Ҳиндустон | [Телугу (తెలుగు)](https://github.com/mkoldaev/BibleAndroid/tree/te) | `te` | ~95 млн | 1189 / 31 100 | [`te`](https://github.com/mkoldaev/BibleAndroid/tree/te) | Telugu OV (BSI) |
| 109 | Ҳиндустон | [Каннада (ಕನ್ನಡ)](https://github.com/mkoldaev/BibleAndroid/tree/kn) | `kn` | ~55 млн | 1189 / 31 103 | [`kn`](https://github.com/mkoldaev/BibleAndroid/tree/kn) | Kannada BSI |
| 110 | Ҳиндустон | [Малаяламӣ (മലയാളം)](https://github.com/mkoldaev/BibleAndroid/tree/ml) | `ml` | ~38 млн | 1189 / 31 098 | [`ml`](https://github.com/mkoldaev/BibleAndroid/tree/ml) | Satyavedapustakam (1910) |
