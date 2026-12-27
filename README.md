# Il-Bibbja (Android) — Malti (`mt`)

Applikazzjoni tal-Bibbja offline għal Android (Kotlin + Jetpack Compose + SQLite FTS5) mibnija minn BibleXML.

- **Kodiċi tal-lingwa**: `mt`
- **Pakkett Android**: `site.theholybible.mtbible`
- **Fergħa Git**: [`mt`](https://github.com/mkoldaev/BibleAndroid/tree/mt)
- **Pajjiżi**: Malta
- **Kelliema**: ~0.5 M
- **Traduzzjoni**: Il-Bibbja (GBM)
- **Kontenut**: **66 kotba**, **1191 kapitli**, **31 416 versi**
- **Sit web**: [theholybible.site](https://theholybible.site)
- **Politika tal-Privatezza**: [theholybible.site/privacy.html](https://theholybible.site/privacy.html)

## Karatteristiċi Ewlenin

- Interfaċċja minimalista ta' ktieb: 4 temi (Awtomatiku, Karta `#FAF8F4`, Ċar `#FFFFFF`, Skur `#141414`), font default `21 pt` (`14..40 pt`), bookmarks, ikkopja u aqsam, ħażna eżatta tal-pożizzjoni tal-qari, appoġġ RTL.
- Tfittxija immedjata offline fit-test kollu (SQLite FTS5 + BM25): indiċi mibni minn qabel (`0 ms`), frażijiet eżatti, filtru skont ktieb jew Testment.
- 100% offline u privat: **0 permessi** f'`AndroidManifest.xml`, Android 16 (`targetSdk = 36`, `minSdk = 24`), 16 KB page size, Edge-to-edge, AAB.

## Ġesti tal-Qari

| Ġest | Azzjoni |
|---|---|
| Skorri b'saba' 1 lejn ix-xellug (`←`) | Kapitlu li jmiss |
| Skorri b'saba' 1 lejn il-lemin (`→`) | Kapitlu ta' qabel |
| Skorri b'2 swaba' lejn ix-xellug (`←`) | Ktieb li jmiss |
| Skorri b'2 swaba' lejn il-lemin (`→`) | Ktieb ta' qabel |
| Iftaħ / agħlaq 2 swaba' | Kabbar / ċekken id-daqs tal-font (`14..40 pt`) |

## Bini Mgħaġġel (Android)

Jeħtieġ JDK 17, Android SDK (`platforms;android-36`, `build-tools;36.0.0`) u Python 3 b'`pillow`.

```bash
git clone -b mt --single-branch https://github.com/mkoldaev/BibleAndroid.git
cd BibleAndroid
./gradlew assembleRelease bundleRelease
```

## Mappa tad-dinja (110 lingwa)

![Mappa tad-dinja (110 lingwa)](./world_coverage_110.svg)

## Il-110 lingwa kollha tal-proġett (miġbura skont il-pajjiż)

| # | Pajjiż | Lingwa | Kodiċi tal-lingwa | Kelliema | Kapitli / Versi | Fergħa | Traduzzjoni |
|---:|---|---|---|---:|---:|---|---|
| 1 | Franza, il-Belġju, l-Iżvizzera, il-Kanada | [Franċiż (Français)](https://github.com/mkoldaev/BibleAndroid/tree/fr) | `fr` | ~310 M | 1189 / 31 102 | [`fr`](https://github.com/mkoldaev/BibleAndroid/tree/fr) | Louis Segond (1910) |
| 2 | id-Danimarka, Greenland | [Daniż (Dansk)](https://github.com/mkoldaev/BibleAndroid/tree/da) | `da` | ~6 M | 1189 / 31 375 | [`da`](https://github.com/mkoldaev/BibleAndroid/tree/da) | Dansk Bibel (1931/1933) |
| 3 | il-Bangladesh, l-Indja | [Bengali (বাংলা)](https://github.com/mkoldaev/BibleAndroid/tree/bn) | `bn` | ~270 M | 1189 / 30 491 | [`bn`](https://github.com/mkoldaev/BibleAndroid/tree/bn) | Bengali ERV |
| 4 | il-Belarussja | [Belarussu (Беларуская)](https://github.com/mkoldaev/BibleAndroid/tree/be) | `be` | ~6 M | 1190 / 31 151 | [`be`](https://github.com/mkoldaev/BibleAndroid/tree/be) | Пераклад Васіля Сёмухі |
| 5 | il-Bożnija-Ħerzegovina | [Bożnijaku (Bosanski)](https://github.com/mkoldaev/BibleAndroid/tree/bs) | `bs` | ~2.5 M | 1189 / 31 103 | [`bs`](https://github.com/mkoldaev/BibleAndroid/tree/bs) | Biblija (Bosanski) |
| 6 | Il-Brażil, il-Portugall, l-Angola, il-Mozambique | [Portugiż (Português)](https://github.com/mkoldaev/BibleAndroid/tree/pt) | `pt` | ~265 M | 1189 / 31 100 | [`pt`](https://github.com/mkoldaev/BibleAndroid/tree/pt) | João Ferreira de Almeida |
| 7 | il-Bulgarija | [Bulgaru (Български)](https://github.com/mkoldaev/BibleAndroid/tree/bg) | `bg` | ~8 M | 1189 / 31 101 | [`bg`](https://github.com/mkoldaev/BibleAndroid/tree/bg) | Българска Библия (1940) |
| 8 | il-Filippini | [Cebuano](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | `ceb` | ~25 M | 1189 / 31 102 | [`ceb`](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | Ang Biblia (PBS) |
| 9 | il-Filippini | [Filippin (Tagalog)](https://github.com/mkoldaev/BibleAndroid/tree/tl) | `tl` | ~83 M | 1189 / 31 102 | [`tl`](https://github.com/mkoldaev/BibleAndroid/tree/tl) | Ang Dating Biblia (1905) |
| 10 | il-Finlandja | [Finlandiż (Suomi)](https://github.com/mkoldaev/BibleAndroid/tree/fi) | `fi` | ~5.5 M | 1189 / 31 360 | [`fi`](https://github.com/mkoldaev/BibleAndroid/tree/fi) | Pyhä Raamattu (1933/1938) |
| 11 | il-Georgia | [Ġorġjan (ქართული)](https://github.com/mkoldaev/BibleAndroid/tree/ka) | `ka` | ~4 M | 1191 / 31 319 | [`ka`](https://github.com/mkoldaev/BibleAndroid/tree/ka) | Georgian Patriarchate |
| 12 | il-Greċja, Ċipru | [Grieg (Ελληνικά)](https://github.com/mkoldaev/BibleAndroid/tree/gr) | `gr` | ~13.5 M | 1189 / 31 102 | [`gr`](https://github.com/mkoldaev/BibleAndroid/tree/gr) | Vamvas |
| 13 | il-Haiti | [Creole ta’ Haiti (Kreyòl)](https://github.com/mkoldaev/BibleAndroid/tree/ht) | `ht` | ~12 M | 1189 / 31 103 | [`ht`](https://github.com/mkoldaev/BibleAndroid/tree/ht) | Bib La (BSA) |
| 14 | il-Kambodja | [Khmer (ភាសាខ្មែរ)](https://github.com/mkoldaev/BibleAndroid/tree/km) | `km` | ~18 M | 1189 / 31 102 | [`km`](https://github.com/mkoldaev/BibleAndroid/tree/km) | Khmer Standard Version (2005) |
| 15 | il-Każakistan | [Każak (Қазақша)](https://github.com/mkoldaev/BibleAndroid/tree/kk) | `kk` | ~16 M | 1189 / 31 062 | [`kk`](https://github.com/mkoldaev/BibleAndroid/tree/kk) | Киелі Кітап |
| 16 | il-Kirgiżistan | [Kirgiż (Кыргызча)](https://github.com/mkoldaev/BibleAndroid/tree/ky) | `ky` | ~5 M | 1189 / 31 129 | [`ky`](https://github.com/mkoldaev/BibleAndroid/tree/ky) | Ыйык Китеп (2004) |
| 17 | il-Korea t’Isfel, il-Korea ta’ Fuq | [Korean (한국어)](https://github.com/mkoldaev/BibleAndroid/tree/ko) | `ko` | ~82 M | 1189 / 31 287 | [`ko`](https://github.com/mkoldaev/BibleAndroid/tree/ko) | 개역한글판 (KRV 1961) |
| 18 | il-Kroazja, il-Bożnija-Ħerzegovina | [Kroat (Hrvatski)](https://github.com/mkoldaev/BibleAndroid/tree/hr) | `hr` | ~5.5 M | 1191 / 31 607 | [`hr`](https://github.com/mkoldaev/BibleAndroid/tree/hr) | Biblija (Hrvatski) |
| 19 | il-Laos | [Laosjan (ພາສາລາວ)](https://github.com/mkoldaev/BibleAndroid/tree/lo) | `lo` | ~7 M | 1189 / 30 468 | [`lo`](https://github.com/mkoldaev/BibleAndroid/tree/lo) | Lao Revised Version (2012) |
| 20 | il-Latvja | [Latvjan (Latviešu)](https://github.com/mkoldaev/BibleAndroid/tree/lv) | `lv` | ~1.8 M | 1188 / 31 146 | [`lv`](https://github.com/mkoldaev/BibleAndroid/tree/lv) | Latviešu Bībele (1965) |
| 21 | il-Litwanja | [Litwan (Lietuvių)](https://github.com/mkoldaev/BibleAndroid/tree/lt) | `lt` | ~3 M | 1189 / 31 374 | [`lt`](https://github.com/mkoldaev/BibleAndroid/tree/lt) | Lietuviška Biblija |
| 22 | il-Malasja, il-Brunei, Singapore | [Malay (Bahasa Melayu)](https://github.com/mkoldaev/BibleAndroid/tree/ms) | `ms` | ~30 M | 1189 / 31 074 | [`ms`](https://github.com/mkoldaev/BibleAndroid/tree/ms) | Alkitab Berita Baik (1996) |
| 23 | il-Maċedonja ta’ Fuq | [Maċedonjan (Македонски)](https://github.com/mkoldaev/BibleAndroid/tree/mk) | `mk` | ~2 M | 1189 / 31 373 | [`mk`](https://github.com/mkoldaev/BibleAndroid/tree/mk) | Македонска Библија |
| 24 | il-Mongolja, iċ-Ċina | [Mongoljan (Монгол)](https://github.com/mkoldaev/BibleAndroid/tree/mn) | `mn` | ~6 M | 1189 / 31 104 | [`mn`](https://github.com/mkoldaev/BibleAndroid/tree/mn) | Ариун Библи (2013) |
| 25 | il-Myanmar/Burma | [Burmiż (မြန်မာဘာသာ)](https://github.com/mkoldaev/BibleAndroid/tree/my) | `my` | ~43 M | 1189 / 29 046 | [`my`](https://github.com/mkoldaev/BibleAndroid/tree/my) | Judson Bible (1928) |
| 26 | il-Pakistan, l-Indja | [Urdu (اردو)](https://github.com/mkoldaev/BibleAndroid/tree/ur) | `ur` | ~230 M | 1189 / 30 679 | [`ur`](https://github.com/mkoldaev/BibleAndroid/tree/ur) | Urdu Revised Version (OV) |
| 27 | il-Pakistan, l-Indja | [Sindhi (سنڌي)](https://github.com/mkoldaev/BibleAndroid/tree/sd) | `sd` | ~35 M | 1189 / 31 103 | [`sd`](https://github.com/mkoldaev/BibleAndroid/tree/sd) | Sindhi Bible |
| 28 | il-Pakistan, l-Indja | [Punjabi (ਪੰਜਾਬੀ)](https://github.com/mkoldaev/BibleAndroid/tree/pa) | `pa` | ~120 M | 1189 / 31 104 | [`pa`](https://github.com/mkoldaev/BibleAndroid/tree/pa) | Punjabi IRV |
| 29 | il-Paragwaj, l-Arġentina | [Guarani (Avañe'ẽ)](https://github.com/mkoldaev/BibleAndroid/tree/gn) | `gn` | ~6.5 M | 1189 / 31 101 | [`gn`](https://github.com/mkoldaev/BibleAndroid/tree/gn) | Ñandejára Ñe'ẽ |
| 30 | il-Perù, il-Bolivja, l-Ekwador | [Quechua (Runasimi)](https://github.com/mkoldaev/BibleAndroid/tree/qu) | `qu` | ~8 M | 1189 / 30 871 | [`qu`](https://github.com/mkoldaev/BibleAndroid/tree/qu) | Diospa Simin Qellqa (2010) |
| 31 | il-Polonja | [Pollakk (Polski)](https://github.com/mkoldaev/BibleAndroid/tree/pl) | `pl` | ~40 M | 1189 / 62 419 | [`pl`](https://github.com/mkoldaev/BibleAndroid/tree/pl) | Biblia Gdańska (1881) |
| 32 | il-Vjetnam | [Vjetnamiż (Tiếng Việt)](https://github.com/mkoldaev/BibleAndroid/tree/vi) | `vi` | ~86 M | 1189 / 31 375 | [`vi`](https://github.com/mkoldaev/BibleAndroid/tree/vi) | Bản Truyền Thống (1934) |
| 33 | il-Ġappun | [Ġappuniż (日本語)](https://github.com/mkoldaev/BibleAndroid/tree/jap) | `jap` | ~125 M | 1189 / 31 387 | [`jap`](https://github.com/mkoldaev/BibleAndroid/tree/jap) | 口語訳聖書 (Kougo-yaku) |
| 34 | il-Ġermanja, l-Awstrija, l-Iżvizzera | [Ġermaniż (Deutsch)](https://github.com/mkoldaev/BibleAndroid/tree/de) | `de` | ~130 M | 1189 / 31 077 | [`de`](https://github.com/mkoldaev/BibleAndroid/tree/de) | Lutherbibel |
| 35 | in-Nepal, l-Indja, il-Bhutan | [Nepaliż (नेपाली)](https://github.com/mkoldaev/BibleAndroid/tree/ne) | `ne` | ~25 M | 1189 / 30 548 | [`ne`](https://github.com/mkoldaev/BibleAndroid/tree/ne) | Nepali Bible (NBS) |
| 36 | in-Netherlands, il-Belġju, is-Suriname | [Olandiż (Nederlands)](https://github.com/mkoldaev/BibleAndroid/tree/du) | `du` | ~25 M | 1189 / 31 352 | [`du`](https://github.com/mkoldaev/BibleAndroid/tree/du) | Statenvertaling |
| 37 | in-Niġerja, in-Niġer, il-Ghana | [Hausa](https://github.com/mkoldaev/BibleAndroid/tree/ha) | `ha` | ~75 M | 1189 / 31 087 | [`ha`](https://github.com/mkoldaev/BibleAndroid/tree/ha) | Littafi Mai-tsarki (2013) |
| 38 | in-Niġerja | [Igbo](https://github.com/mkoldaev/BibleAndroid/tree/ig) | `ig` | ~30 M | 1189 / 31 103 | [`ig`](https://github.com/mkoldaev/BibleAndroid/tree/ig) | Baịbụl Nsọ (2006) |
| 39 | in-Niġerja, il-Benin, it-Togo | [Yoruba (Yorùbá)](https://github.com/mkoldaev/BibleAndroid/tree/yo) | `yo` | ~45 M | 1189 / 31 101 | [`yo`](https://github.com/mkoldaev/BibleAndroid/tree/yo) | Bíbélì Mímọ́ (2010) |
| 40 | in-Norveġja | [Norveġiż (Norsk)](https://github.com/mkoldaev/BibleAndroid/tree/no) | `no` | ~5.5 M | 1189 / 31 836 | [`no`](https://github.com/mkoldaev/BibleAndroid/tree/no) | Det Norsk Bibelselskap (1930) |
| 41 | Internazzjonali | [Esperanto](https://github.com/mkoldaev/BibleAndroid/tree/eo) | `eo` | ~2 M | 1189 / 31 102 | [`eo`](https://github.com/mkoldaev/BibleAndroid/tree/eo) | Londona Biblio (1926) |
| 42 | ir-Renju Unit | [Welsh (Cymraeg)](https://github.com/mkoldaev/BibleAndroid/tree/cy) | `cy` | ~0.9 M | 1189 / 30 764 | [`cy`](https://github.com/mkoldaev/BibleAndroid/tree/cy) | Beibl Cymraeg (2015) |
| 43 | ir-Renju Unit | [Galliku Skoċċiż (Gàidhlig)](https://github.com/mkoldaev/BibleAndroid/tree/gd) | `gd` | ~0.1 M | 1189 / 31 104 | [`gd`](https://github.com/mkoldaev/BibleAndroid/tree/gd) | Am Bìoball Gàidhlig |
| 44 | ir-Repubblika Demokratika tal-Kongo, il-Kongo - Brazzaville | [Lingaljan (Lingála)](https://github.com/mkoldaev/BibleAndroid/tree/ln) | `ln` | ~40 M | 1188 / 31 148 | [`ln`](https://github.com/mkoldaev/BibleAndroid/tree/ln) | Biblia Lingala (2020) |
| 45 | ir-Repubblika Ċeka | [Ċek (Čeština)](https://github.com/mkoldaev/BibleAndroid/tree/cs) | `cs` | ~10.7 M | 1189 / 31 353 | [`cs`](https://github.com/mkoldaev/BibleAndroid/tree/cs) | Bible kralická (BKR) |
| 46 | ir-Rumanija, il-Moldova | [Rumen (Română)](https://github.com/mkoldaev/BibleAndroid/tree/ro) | `ro` | ~24 M | 1189 / 31 375 | [`ro`](https://github.com/mkoldaev/BibleAndroid/tree/ro) | Dumitru Cornilescu |
| 47 | ir-Russja | [Bashkir (Башҡортса)](https://github.com/mkoldaev/BibleAndroid/tree/ba) | `ba` | ~1.2 M | 1189 / 30 909 | [`ba`](https://github.com/mkoldaev/BibleAndroid/tree/ba) | Изге Яҙма (2023) |
| 48 | ir-Russja | [Chechen (Нохчийн)](https://github.com/mkoldaev/BibleAndroid/tree/ce) | `ce` | ~1.5 M | 1189 / 31 160 | [`ce`](https://github.com/mkoldaev/BibleAndroid/tree/ce) | Делан Йозанаш |
| 49 | ir-Russja, il-Belarussja, il-Każakistan | [Russu (Русский)](https://github.com/mkoldaev/BibleAndroid/tree/ru) | `ru` | ~255 M | 1191 / 31 274 | [`ru`](https://github.com/mkoldaev/BibleAndroid/tree/ru) | Синодальный перевод |
| 50 | ir-Russja, il-Belarussja, l-Ukrajna, is-Serbja | [Slaviku tal-Knisja (Словѣ́ньскъ)](https://github.com/mkoldaev/BibleAndroid/tree/cu) | `cu` | liturġika | 1192 / 31 307 | [`cu`](https://github.com/mkoldaev/BibleAndroid/tree/cu) | Елизаветинская Библия (1757) |
| 51 | ir-Russja | [Tatar (Татарча)](https://github.com/mkoldaev/BibleAndroid/tree/tt) | `tt` | ~5 M | 1189 / 31 078 | [`tt`](https://github.com/mkoldaev/BibleAndroid/tree/tt) | Изге Язма (2015) |
| 52 | ir-Russja | [Chuvash (Чӑвашла)](https://github.com/mkoldaev/BibleAndroid/tree/cv) | `cv` | ~1 M | 1189 / 31 054 | [`cv`](https://github.com/mkoldaev/BibleAndroid/tree/cv) | Сӑваплӑ Ҫыру |
| 53 | ir-Rwanda, l-Uganda, ir-Repubblika Demokratika tal-Kongo | [Kinjarwanda (Ikinyarwanda)](https://github.com/mkoldaev/BibleAndroid/tree/rw) | `rw` | ~15 M | 1189 / 31 145 | [`rw`](https://github.com/mkoldaev/BibleAndroid/tree/rw) | Bibiliya Yera (2001) |
| 54 | is-Serbja, il-Montenegro, il-Bożnija-Ħerzegovina | [Serb (Српски)](https://github.com/mkoldaev/BibleAndroid/tree/sr) | `sr` | ~9 M | 1189 / 31 375 | [`sr`](https://github.com/mkoldaev/BibleAndroid/tree/sr) | Даничић–Караџић |
| 55 | is-Sirja, l-Iraq, il-Libanu | [Sirjan (ܣܘܪܝܝܐ)](https://github.com/mkoldaev/BibleAndroid/tree/syr) | `syr` | liturġika | 1199 / 33 546 | [`syr`](https://github.com/mkoldaev/BibleAndroid/tree/syr) | Peshitta |
| 56 | is-Slovakkja | [Slovakk (Slovenčina)](https://github.com/mkoldaev/BibleAndroid/tree/sk) | `sk` | ~5.4 M | 1197 / 31 711 | [`sk`](https://github.com/mkoldaev/BibleAndroid/tree/sk) | Katolícky preklad SSV |
| 57 | is-Slovenja | [Sloven (Slovenščina)](https://github.com/mkoldaev/BibleAndroid/tree/sl) | `sl` | ~2.5 M | 1189 / 31 102 | [`sl`](https://github.com/mkoldaev/BibleAndroid/tree/sl) | Slovenski standardni prevod |
| 58 | is-Somalja, l-Etjopja, il-Djibouti | [Somali (Soomaali)](https://github.com/mkoldaev/BibleAndroid/tree/so) | `so` | ~22 M | 1189 / 31 103 | [`so`](https://github.com/mkoldaev/BibleAndroid/tree/so) | Kitaabka Quduuska ah (2018) |
| 59 | is-Sri Lanka | [Sinhala (සිංහල)](https://github.com/mkoldaev/BibleAndroid/tree/si) | `si` | ~17 M | 1189 / 31 102 | [`si`](https://github.com/mkoldaev/BibleAndroid/tree/si) | Sinhala NRSV |
| 60 | it-Tajlandja | [Tajlandiż (ไทย)](https://github.com/mkoldaev/BibleAndroid/tree/th) | `th` | ~61 M | 1189 / 31 375 | [`th`](https://github.com/mkoldaev/BibleAndroid/tree/th) | Thai KJV |
| 61 | it-Tanzanija, il-Kenja, l-Uganda, ir-Repubblika Demokratika tal-Kongo | [Swahili (Kiswahili)](https://github.com/mkoldaev/BibleAndroid/tree/sw) | `sw` | ~100 M | 1189 / 31 052 | [`sw`](https://github.com/mkoldaev/BibleAndroid/tree/sw) | Swahili Union Version (SUV) |
| 62 | it-Taġikistan | [Taġik (Тоҷикӣ)](https://github.com/mkoldaev/BibleAndroid/tree/tg) | `tg` | ~10 M | 1189 / 31 164 | [`tg`](https://github.com/mkoldaev/BibleAndroid/tree/tg) | Китоби Муқаддас (1992) |
| 63 | it-Turkija, l-Iraq, l-Iran, is-Sirja | [Kurd (Kurdî)](https://github.com/mkoldaev/BibleAndroid/tree/ku) | `ku` | ~30 M | 1189 / 31 103 | [`ku`](https://github.com/mkoldaev/BibleAndroid/tree/ku) | Kitêba Pîroz |
| 64 | it-Turkija, Ċipru | [Tork (Türkçe)](https://github.com/mkoldaev/BibleAndroid/tree/tr) | `tr` | ~88 M | 1189 / 29 688 | [`tr`](https://github.com/mkoldaev/BibleAndroid/tree/tr) | Kutsal Kitap (Yeni Çeviri) |
| 65 | it-Turkmenistan | [Turkmeni (Türkmençe)](https://github.com/mkoldaev/BibleAndroid/tree/tk) | `tk` | ~7 M | 1189 / 30 540 | [`tk`](https://github.com/mkoldaev/BibleAndroid/tree/tk) | Mukaddes Kitap (2016) |
| 66 | iċ-Ċina, il-Każakistan | [Uyghur (ئۇيغۇرچە)](https://github.com/mkoldaev/BibleAndroid/tree/ug) | `ug` | ~13 M | 1189 / 30 779 | [`ug`](https://github.com/mkoldaev/BibleAndroid/tree/ug) | Муқәддәс Китап |
| 67 | iċ-Ċina, it-Tajwan, Singapore | [Ċiniż (中文)](https://github.com/mkoldaev/BibleAndroid/tree/zh) | `zh` | ~1 140 M | 1189 / 31 032 | [`zh`](https://github.com/mkoldaev/BibleAndroid/tree/zh) | 和合本 (CUV) |
| 68 | iż-Żimbabwe, il-Mozambique | [Shona (chiShona)](https://github.com/mkoldaev/BibleAndroid/tree/sn) | `sn` | ~14 M | 1189 / 31 104 | [`sn`](https://github.com/mkoldaev/BibleAndroid/tree/sn) | Bhaibheri Dzvene (1949) |
| 69 | Iżrael | [Ebrajk (עברית)](https://github.com/mkoldaev/BibleAndroid/tree/heb) | `heb` | ~9.5 M | 1189 / 31 102 | [`heb`](https://github.com/mkoldaev/BibleAndroid/tree/heb) | Masoretic OT + NT |
| 70 | l-Afganistan, il-Pakistan | [Pashto (پښتو)](https://github.com/mkoldaev/BibleAndroid/tree/ps) | `ps` | ~55 M | 1189 / 30 280 | [`ps`](https://github.com/mkoldaev/BibleAndroid/tree/ps) | Pashto Bible (2019) |
| 71 | l-Afrika t’Isfel, in-Namibja | [Afrikans (Afrikaans)](https://github.com/mkoldaev/BibleAndroid/tree/af) | `af` | ~17 M | 1189 / 31 203 | [`af`](https://github.com/mkoldaev/BibleAndroid/tree/af) | Afrikaans 1933/1953 |
| 72 | l-Afrika t’Isfel | [Xhosa (isiXhosa)](https://github.com/mkoldaev/BibleAndroid/tree/xh) | `xh` | ~20 M | 1189 / 30 698 | [`xh`](https://github.com/mkoldaev/BibleAndroid/tree/xh) | IBhayibhile (1996) |
| 73 | l-Afrika t’Isfel | [Zulu (isiZulu)](https://github.com/mkoldaev/BibleAndroid/tree/zu) | `zu` | ~28 M | 1189 / 31 103 | [`zu`](https://github.com/mkoldaev/BibleAndroid/tree/zu) | IBhayibheli Elingcwele (2020) |
| 74 | l-Albanija, il-Kosovo | [Albaniż (Shqip)](https://github.com/mkoldaev/BibleAndroid/tree/sq) | `sq` | ~7.5 M | 1189 / 31 375 | [`sq`](https://github.com/mkoldaev/BibleAndroid/tree/sq) | Bibla Shqip |
| 75 | l-Armenja | [Armen (Հայերեն)](https://github.com/mkoldaev/BibleAndroid/tree/hy) | `hy` | ~6 M | 1195 / 31 544 | [`hy`](https://github.com/mkoldaev/BibleAndroid/tree/hy) | Etchmiadzin (1994) |
| 76 | l-Ażerbajġan | [Ażerbajġani (Azərbaycan)](https://github.com/mkoldaev/BibleAndroid/tree/az) | `az` | ~35 M | 1189 / 31 057 | [`az`](https://github.com/mkoldaev/BibleAndroid/tree/az) | Müqəddəs Kitab |
| 77 | l-Eritrea, l-Etjopja | [Tigrinya (ትግርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/ti) | `ti` | ~9 M | 1189 / 30 740 | [`ti`](https://github.com/mkoldaev/BibleAndroid/tree/ti) | መጽሓፍ ቅዱስ (Tigrinya) |
| 78 | l-Estonja | [Estonjan (Eesti)](https://github.com/mkoldaev/BibleAndroid/tree/et) | `et` | ~1.1 M | 1189 / 31 458 | [`et`](https://github.com/mkoldaev/BibleAndroid/tree/et) | Eesti Piibel (1997) |
| 79 | l-Etjopja, il-Kenja | [Oromo (Afaan Oromoo)](https://github.com/mkoldaev/BibleAndroid/tree/om) | `om` | ~40 M | 1189 / 31 068 | [`om`](https://github.com/mkoldaev/BibleAndroid/tree/om) | Macaafa Qulqulluu |
| 80 | l-Etjopja | [Amhariku (አማርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/am) | `am` | ~57 M | 1189 / 30 356 | [`am`](https://github.com/mkoldaev/BibleAndroid/tree/am) | Haile Selassie 1962 |
| 81 | l-Eġittu, l-Arabja Sawdija, l-Iraq, il-Marokk | [Għarbi (العربية)](https://github.com/mkoldaev/BibleAndroid/tree/ara) | `ara` | ~380 M | 1189 / 31 102 | [`ara`](https://github.com/mkoldaev/BibleAndroid/tree/ara) | Smith & Van Dyke |
| 82 | l-Indoneżja | [Indoneżjan (Bahasa Indonesia)](https://github.com/mkoldaev/BibleAndroid/tree/id) | `id` | ~200 M | 1189 / 31 172 | [`id`](https://github.com/mkoldaev/BibleAndroid/tree/id) | Alkitab Indonesia (TL) |
| 83 | l-Indoneżja | [Ġavaniż (Basa Jawa)](https://github.com/mkoldaev/BibleAndroid/tree/jv) | `jv` | ~80 M | 1189 / 31 172 | [`jv`](https://github.com/mkoldaev/BibleAndroid/tree/jv) | Kitab Suci (LAI) |
| 84 | l-Indoneżja | [Sundaniż (Basa Sunda)](https://github.com/mkoldaev/BibleAndroid/tree/su) | `su` | ~42 M | 1189 / 30 247 | [`su`](https://github.com/mkoldaev/BibleAndroid/tree/su) | Kitab Suci (LAI) |
| 85 | l-Iran, l-Afganistan | [Persjan (فارسی)](https://github.com/mkoldaev/BibleAndroid/tree/fa) | `fa` | ~110 M | 1189 / 31 052 | [`fa`](https://github.com/mkoldaev/BibleAndroid/tree/fa) | Tarjumeh-ye Qadim |
| 86 | l-Irlanda | [Irlandiż (Gaeilge)](https://github.com/mkoldaev/BibleAndroid/tree/ga) | `ga` | ~1.8 M | 1189 / 31 102 | [`ga`](https://github.com/mkoldaev/BibleAndroid/tree/ga) | An Bíobla Naofa (1817) |
| 87 | l-Istat tal-Belt tal-Vatikan | [Latin (Latina)](https://github.com/mkoldaev/BibleAndroid/tree/la) | `la` | liturġika | 1191 / 31 320 | [`la`](https://github.com/mkoldaev/BibleAndroid/tree/la) | Vulgata |
| 88 | l-Istati Uniti, ir-Renju Unit, il-Kanada, l-Awstralja | [Ingliż (English)](https://github.com/mkoldaev/BibleAndroid/tree/en) | `en` | ~1 500 M | 1189 / 31 094 | [`en`](https://github.com/mkoldaev/BibleAndroid/tree/en) | King James Version (KJV) |
| 89 | l-Italja, l-Iżvizzera | [Taljan (Italiano)](https://github.com/mkoldaev/BibleAndroid/tree/it) | `it` | ~68 M | 1189 / 31 102 | [`it`](https://github.com/mkoldaev/BibleAndroid/tree/it) | Riveduta / Diodati |
| 90 | l-Iżlanda | [Iżlandiż (Íslenska)](https://github.com/mkoldaev/BibleAndroid/tree/is) | `is` | ~0.38 M | 1189 / 31 383 | [`is`](https://github.com/mkoldaev/BibleAndroid/tree/is) | Íslenska Biblían (1981) |
| 91 | l-Iżvezja, il-Finlandja | [Żvediż (Svenska)](https://github.com/mkoldaev/BibleAndroid/tree/sv) | `sv` | ~10.5 M | 1189 / 31 424 | [`sv`](https://github.com/mkoldaev/BibleAndroid/tree/sv) | Svenska 1917 |
| 92 | l-Ukrajna | [Ukren (Українська)](https://github.com/mkoldaev/BibleAndroid/tree/uk) | `uk` | ~35 M | 1190 / 31 171 | [`uk`](https://github.com/mkoldaev/BibleAndroid/tree/uk) | Переклад Івана Огієнка |
| 93 | l-Ungerija | [Ungeriż (Magyar)](https://github.com/mkoldaev/BibleAndroid/tree/hu) | `hu` | ~13 M | 1189 / 31 340 | [`hu`](https://github.com/mkoldaev/BibleAndroid/tree/hu) | Károli Gáspár |
| 94 | l-Użbekistan, l-Afganistan | [Uzbek (Oʻzbekcha)](https://github.com/mkoldaev/BibleAndroid/tree/uz) | `uz` | ~45 M | 1189 / 31 161 | [`uz`](https://github.com/mkoldaev/BibleAndroid/tree/uz) | Muqaddas Kitob (UZB) |
| 95 | Madagascar | [Malagasy](https://github.com/mkoldaev/BibleAndroid/tree/mg) | `mg` | ~25 M | 1188 / 30 951 | [`mg`](https://github.com/mkoldaev/BibleAndroid/tree/mg) | Ny Baiboly (1865) |
| 96 | Malta | **▶ Malti** | `mt` | ~0.5 M | 1191 / 31 416 | [`mt`](https://github.com/mkoldaev/BibleAndroid/tree/mt) | Il-Bibbja (GBM) |
| 97 | New Zealand | [Maori (Te Reo Māori)](https://github.com/mkoldaev/BibleAndroid/tree/mi) | `mi` | ~0.2 M | 1189 / 31 102 | [`mi`](https://github.com/mkoldaev/BibleAndroid/tree/mi) | Te Paipera Tapu |
| 98 | Spanja, Andorra | [Katalan (Català)](https://github.com/mkoldaev/BibleAndroid/tree/ca) | `ca` | ~10 M | 1189 / 31 012 | [`ca`](https://github.com/mkoldaev/BibleAndroid/tree/ca) | Bíblia Catalana Interconfessional |
| 99 | Spanja, il-Messiku, l-Arġentina, il-Kolombja | [Spanjol (Español)](https://github.com/mkoldaev/BibleAndroid/tree/es) | `es` | ~560 M | 1189 / 31 056 | [`es`](https://github.com/mkoldaev/BibleAndroid/tree/es) | Reina-Valera |
| 100 | Spanja, Franza | [Bask (Euskara)](https://github.com/mkoldaev/BibleAndroid/tree/eu) | `eu` | ~0.8 M | 1189 / 30 846 | [`eu`](https://github.com/mkoldaev/BibleAndroid/tree/eu) | Elizen Arteko Biblia (2008) |
| 101 | Spanja | [Galiċjan (Galego)](https://github.com/mkoldaev/BibleAndroid/tree/gl) | `gl` | ~2.4 M | 1188 / 31 280 | [`gl`](https://github.com/mkoldaev/BibleAndroid/tree/gl) | A Biblia Galega (SEPT) |
| 102 | l-Indja | [Marathi (मराठी)](https://github.com/mkoldaev/BibleAndroid/tree/mr) | `mr` | ~95 M | 1189 / 30 441 | [`mr`](https://github.com/mkoldaev/BibleAndroid/tree/mr) | Marathi OV (BSI) |
| 103 | l-Indja | [Hindi (हिन्दी)](https://github.com/mkoldaev/BibleAndroid/tree/hin) | `hin` | ~610 M | 1189 / 31 066 | [`hin`](https://github.com/mkoldaev/BibleAndroid/tree/hin) | Hindi OV (BSI) |
| 104 | l-Indja | [Assamiż (অসমীয়া)](https://github.com/mkoldaev/BibleAndroid/tree/as) | `as` | ~15 M | 1189 / 31 093 | [`as`](https://github.com/mkoldaev/BibleAndroid/tree/as) | Assamese OV (BSI) |
| 105 | l-Indja | [Gujarati (ગુજરાતી)](https://github.com/mkoldaev/BibleAndroid/tree/gu) | `gu` | ~60 M | 1189 / 30 928 | [`gu`](https://github.com/mkoldaev/BibleAndroid/tree/gu) | Gujarati OV (BSI) |
| 106 | l-Indja | [Odia (ଓଡ଼ିଆ)](https://github.com/mkoldaev/BibleAndroid/tree/or) | `or` | ~35 M | 1189 / 31 102 | [`or`](https://github.com/mkoldaev/BibleAndroid/tree/or) | Odia OV (BSI) |
| 107 | l-Indja, is-Sri Lanka, Singapore | [Tamil (தமிழ்)](https://github.com/mkoldaev/BibleAndroid/tree/tam) | `tam` | ~85 M | 1189 / 31 303 | [`tam`](https://github.com/mkoldaev/BibleAndroid/tree/tam) | Tamil OV (BSI) |
| 108 | l-Indja | [Telugu (తెలుగు)](https://github.com/mkoldaev/BibleAndroid/tree/te) | `te` | ~95 M | 1189 / 31 100 | [`te`](https://github.com/mkoldaev/BibleAndroid/tree/te) | Telugu OV (BSI) |
| 109 | l-Indja | [Kannada (ಕನ್ನಡ)](https://github.com/mkoldaev/BibleAndroid/tree/kn) | `kn` | ~55 M | 1189 / 31 103 | [`kn`](https://github.com/mkoldaev/BibleAndroid/tree/kn) | Kannada BSI |
| 110 | l-Indja | [Malayalam (മലയാളം)](https://github.com/mkoldaev/BibleAndroid/tree/ml) | `ml` | ~38 M | 1189 / 31 098 | [`ml`](https://github.com/mkoldaev/BibleAndroid/tree/ml) | Satyavedapustakam (1910) |
