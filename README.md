# Biblia (Android) — Magyar (`hu`)

Offline Biblia alkalmazás Androidra (Kotlin + Jetpack Compose + SQLite FTS5), a BibleXML alapján.

- **Nyelvkód**: `hu`
- **Android csomag**: `site.theholybible.hubible`
- **Git ág**: [`hu`](https://github.com/mkoldaev/BibleAndroid/tree/hu)
- **Országok**: Magyarország
- **Beszélők**: ~13 millió
- **Fordítás**: Károli Gáspár
- **Tartalom**: **66 könyv**, **1189 fejezet**, **31 340 vers**
- **Weboldal**: [theholybible.site](https://theholybible.site)
- **Adatvédelmi irányelvek**: [theholybible.site/privacy.html](https://theholybible.site/privacy.html)

## Főbb jellemzők

- Minimalista könyvfelület: 4 téma (Automatikus, Papír `#FAF8F4`, Világos `#FFFFFF`, Sötét `#141414`), alapértelmezett betűméret `21 pt` (`14..40 pt`), Sans-Serif / Serif, könyvjelzők, másolás és megosztás, pontos olvasási pozíció megjegyzése, RTL támogatás.
- Azonnali offline teljes szöveges keresés (SQLite FTS5 + BM25): előre felépített index (`0 ms`), pontos kifejezések, előtagok, ékezetek normalizálása, szűrés könyv vagy Szövetség szerint.
- 100% offline és privát: **0 engedély** az `AndroidManifest.xml`-ben, Android 16 (`targetSdk = 36`, `minSdk = 24`), 16 KB page size, Edge-to-edge, AAB.

## Olvasási gesztusok

| Gesztus | Művelet |
|---|---|
| 1 ujj csúsztatása balra (`←`) | Következő fejezet |
| 1 ujj csúsztatása jobbra (`→`) | Előző fejezet |
| 2 ujj csúsztatása balra (`←`) | Következő könyv |
| 2 ujj csúsztatása jobbra (`→`) | Előző könyv |
| 2 ujj szétnyitása / összecsípése | Betűméret növelése / csökkentése (`14..40 pt`) |

## Gyors fordítás (Android)

JDK 17, Android SDK (`platforms;android-36`, `build-tools;36.0.0`) és `pillow` csomaggal rendelkező Python 3 szükséges.

```bash
git clone -b hu --single-branch https://github.com/mkoldaev/BibleAndroid.git
cd BibleAndroid
./gradlew assembleRelease bundleRelease
```

## Világtérkép (110 nyelv)

![Világtérkép (110 nyelv)](./world_coverage_110.svg)

## A projekt mind a 110 nyelve (országok szerint csoportosítva)

| # | Ország | Nyelv | Nyelvkód | Beszélők | Fejezetek / Versek | Ág | Fordítás |
|---:|---|---|---|---:|---:|---|---|
| 1 | Afganisztán, Pakisztán | [Pastu (پښتو)](https://github.com/mkoldaev/BibleAndroid/tree/ps) | `ps` | ~55 millió | 1189 / 30 280 | [`ps`](https://github.com/mkoldaev/BibleAndroid/tree/ps) | Pashto Bible (2019) |
| 2 | Albánia, Koszovó | [Albán (Shqip)](https://github.com/mkoldaev/BibleAndroid/tree/sq) | `sq` | ~7.5 millió | 1189 / 31 375 | [`sq`](https://github.com/mkoldaev/BibleAndroid/tree/sq) | Bibla Shqip |
| 3 | Azerbajdzsán | [Azerbajdzsáni (Azərbaycan)](https://github.com/mkoldaev/BibleAndroid/tree/az) | `az` | ~35 millió | 1189 / 31 057 | [`az`](https://github.com/mkoldaev/BibleAndroid/tree/az) | Müqəddəs Kitab |
| 4 | Banglades, India | [Bangla (বাংলা)](https://github.com/mkoldaev/BibleAndroid/tree/bn) | `bn` | ~270 millió | 1189 / 30 491 | [`bn`](https://github.com/mkoldaev/BibleAndroid/tree/bn) | Bengali ERV |
| 5 | Belarusz | [Belarusz (Беларуская)](https://github.com/mkoldaev/BibleAndroid/tree/be) | `be` | ~6 millió | 1190 / 31 151 | [`be`](https://github.com/mkoldaev/BibleAndroid/tree/be) | Пераклад Васіля Сёмухі |
| 6 | Bosznia-Hercegovina | [Bosnyák (Bosanski)](https://github.com/mkoldaev/BibleAndroid/tree/bs) | `bs` | ~2.5 millió | 1189 / 31 103 | [`bs`](https://github.com/mkoldaev/BibleAndroid/tree/bs) | Biblija (Bosanski) |
| 7 | Brazília, Portugália, Angola, Mozambik | [Portugál (Português)](https://github.com/mkoldaev/BibleAndroid/tree/pt) | `pt` | ~265 millió | 1189 / 31 100 | [`pt`](https://github.com/mkoldaev/BibleAndroid/tree/pt) | João Ferreira de Almeida |
| 8 | Bulgária | [Bolgár (Български)](https://github.com/mkoldaev/BibleAndroid/tree/bg) | `bg` | ~8 millió | 1189 / 31 101 | [`bg`](https://github.com/mkoldaev/BibleAndroid/tree/bg) | Българска Библия (1940) |
| 9 | Csehország | [Cseh (Čeština)](https://github.com/mkoldaev/BibleAndroid/tree/cs) | `cs` | ~10.7 millió | 1189 / 31 353 | [`cs`](https://github.com/mkoldaev/BibleAndroid/tree/cs) | Bible kralická (BKR) |
| 10 | Dánia, Grönland | [Dán (Dansk)](https://github.com/mkoldaev/BibleAndroid/tree/da) | `da` | ~6 millió | 1189 / 31 375 | [`da`](https://github.com/mkoldaev/BibleAndroid/tree/da) | Dansk Bibel (1931/1933) |
| 11 | Dél-afrikai Köztársaság, Namíbia | [Afrikaans](https://github.com/mkoldaev/BibleAndroid/tree/af) | `af` | ~17 millió | 1189 / 31 203 | [`af`](https://github.com/mkoldaev/BibleAndroid/tree/af) | Afrikaans 1933/1953 |
| 12 | Dél-afrikai Köztársaság | [Xhosza (isiXhosa)](https://github.com/mkoldaev/BibleAndroid/tree/xh) | `xh` | ~20 millió | 1189 / 30 698 | [`xh`](https://github.com/mkoldaev/BibleAndroid/tree/xh) | IBhayibhile (1996) |
| 13 | Dél-afrikai Köztársaság | [Zulu (isiZulu)](https://github.com/mkoldaev/BibleAndroid/tree/zu) | `zu` | ~28 millió | 1189 / 31 103 | [`zu`](https://github.com/mkoldaev/BibleAndroid/tree/zu) | IBhayibheli Elingcwele (2020) |
| 14 | Dél-Korea, Észak-Korea | [Koreai (한국어)](https://github.com/mkoldaev/BibleAndroid/tree/ko) | `ko` | ~82 millió | 1189 / 31 287 | [`ko`](https://github.com/mkoldaev/BibleAndroid/tree/ko) | 개역한글판 (KRV 1961) |
| 15 | Egyesült Királyság | [Walesi (Cymraeg)](https://github.com/mkoldaev/BibleAndroid/tree/cy) | `cy` | ~0.9 millió | 1189 / 30 764 | [`cy`](https://github.com/mkoldaev/BibleAndroid/tree/cy) | Beibl Cymraeg (2015) |
| 16 | Egyesült Királyság | [Skóciai kelta (Gàidhlig)](https://github.com/mkoldaev/BibleAndroid/tree/gd) | `gd` | ~0.1 millió | 1189 / 31 104 | [`gd`](https://github.com/mkoldaev/BibleAndroid/tree/gd) | Am Bìoball Gàidhlig |
| 17 | Egyesült Államok, Egyesült Királyság, Kanada, Ausztrália | [Angol (English)](https://github.com/mkoldaev/BibleAndroid/tree/en) | `en` | ~1 500 millió | 1189 / 31 094 | [`en`](https://github.com/mkoldaev/BibleAndroid/tree/en) | King James Version (KJV) |
| 18 | Egyiptom, Szaúd-Arábia, Irak, Marokkó | [Arab (العربية)](https://github.com/mkoldaev/BibleAndroid/tree/ara) | `ara` | ~380 millió | 1189 / 31 102 | [`ara`](https://github.com/mkoldaev/BibleAndroid/tree/ara) | Smith & Van Dyke |
| 19 | Eritrea, Etiópia | [Tigrinya (ትግርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/ti) | `ti` | ~9 millió | 1189 / 30 740 | [`ti`](https://github.com/mkoldaev/BibleAndroid/tree/ti) | መጽሓፍ ቅዱስ (Tigrinya) |
| 20 | Etiópia, Kenya | [Oromo (Afaan Oromoo)](https://github.com/mkoldaev/BibleAndroid/tree/om) | `om` | ~40 millió | 1189 / 31 068 | [`om`](https://github.com/mkoldaev/BibleAndroid/tree/om) | Macaafa Qulqulluu |
| 21 | Etiópia | [Amhara (አማርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/am) | `am` | ~57 millió | 1189 / 30 356 | [`am`](https://github.com/mkoldaev/BibleAndroid/tree/am) | Haile Selassie 1962 |
| 22 | Finnország | [Finn (Suomi)](https://github.com/mkoldaev/BibleAndroid/tree/fi) | `fi` | ~5.5 millió | 1189 / 31 360 | [`fi`](https://github.com/mkoldaev/BibleAndroid/tree/fi) | Pyhä Raamattu (1933/1938) |
| 23 | Franciaország, Belgium, Svájc, Kanada | [Francia (Français)](https://github.com/mkoldaev/BibleAndroid/tree/fr) | `fr` | ~310 millió | 1189 / 31 102 | [`fr`](https://github.com/mkoldaev/BibleAndroid/tree/fr) | Louis Segond (1910) |
| 24 | Fülöp-szigetek | [Szebuano (Cebuano)](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | `ceb` | ~25 millió | 1189 / 31 102 | [`ceb`](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | Ang Biblia (PBS) |
| 25 | Fülöp-szigetek | [Filippínó (Tagalog)](https://github.com/mkoldaev/BibleAndroid/tree/tl) | `tl` | ~83 millió | 1189 / 31 102 | [`tl`](https://github.com/mkoldaev/BibleAndroid/tree/tl) | Ang Dating Biblia (1905) |
| 26 | Grúzia | [Grúz (ქართული)](https://github.com/mkoldaev/BibleAndroid/tree/ka) | `ka` | ~4 millió | 1191 / 31 319 | [`ka`](https://github.com/mkoldaev/BibleAndroid/tree/ka) | Georgian Patriarchate |
| 27 | Görögország, Ciprus | [Görög (Ελληνικά)](https://github.com/mkoldaev/BibleAndroid/tree/gr) | `gr` | ~13.5 millió | 1189 / 31 102 | [`gr`](https://github.com/mkoldaev/BibleAndroid/tree/gr) | Vamvas |
| 28 | Haiti | [Haiti kreol (Kreyòl)](https://github.com/mkoldaev/BibleAndroid/tree/ht) | `ht` | ~12 millió | 1189 / 31 103 | [`ht`](https://github.com/mkoldaev/BibleAndroid/tree/ht) | Bib La (BSA) |
| 29 | Hollandia, Belgium, Suriname | [Holland (Nederlands)](https://github.com/mkoldaev/BibleAndroid/tree/du) | `du` | ~25 millió | 1189 / 31 352 | [`du`](https://github.com/mkoldaev/BibleAndroid/tree/du) | Statenvertaling |
| 30 | Horvátország, Bosznia-Hercegovina | [Horvát (Hrvatski)](https://github.com/mkoldaev/BibleAndroid/tree/hr) | `hr` | ~5.5 millió | 1191 / 31 607 | [`hr`](https://github.com/mkoldaev/BibleAndroid/tree/hr) | Biblija (Hrvatski) |
| 31 | Indonézia | [Indonéz (Bahasa Indonesia)](https://github.com/mkoldaev/BibleAndroid/tree/id) | `id` | ~200 millió | 1189 / 31 172 | [`id`](https://github.com/mkoldaev/BibleAndroid/tree/id) | Alkitab Indonesia (TL) |
| 32 | Indonézia | [Jávai (Basa Jawa)](https://github.com/mkoldaev/BibleAndroid/tree/jv) | `jv` | ~80 millió | 1189 / 31 172 | [`jv`](https://github.com/mkoldaev/BibleAndroid/tree/jv) | Kitab Suci (LAI) |
| 33 | Indonézia | [Szundanéz (Basa Sunda)](https://github.com/mkoldaev/BibleAndroid/tree/su) | `su` | ~42 millió | 1189 / 30 247 | [`su`](https://github.com/mkoldaev/BibleAndroid/tree/su) | Kitab Suci (LAI) |
| 34 | Irán, Afganisztán | [Perzsa (فارسی)](https://github.com/mkoldaev/BibleAndroid/tree/fa) | `fa` | ~110 millió | 1189 / 31 052 | [`fa`](https://github.com/mkoldaev/BibleAndroid/tree/fa) | Tarjumeh-ye Qadim |
| 35 | Izland | [Izlandi (Íslenska)](https://github.com/mkoldaev/BibleAndroid/tree/is) | `is` | ~0.38 millió | 1189 / 31 383 | [`is`](https://github.com/mkoldaev/BibleAndroid/tree/is) | Íslenska Biblían (1981) |
| 36 | Izrael | [Héber (עברית)](https://github.com/mkoldaev/BibleAndroid/tree/heb) | `heb` | ~9.5 millió | 1189 / 31 102 | [`heb`](https://github.com/mkoldaev/BibleAndroid/tree/heb) | Masoretic OT + NT |
| 37 | Japán | [Japán (日本語)](https://github.com/mkoldaev/BibleAndroid/tree/jap) | `jap` | ~125 millió | 1189 / 31 387 | [`jap`](https://github.com/mkoldaev/BibleAndroid/tree/jap) | 口語訳聖書 (Kougo-yaku) |
| 38 | Kambodzsa | [Khmer (ភាសាខ្មែរ)](https://github.com/mkoldaev/BibleAndroid/tree/km) | `km` | ~18 millió | 1189 / 31 102 | [`km`](https://github.com/mkoldaev/BibleAndroid/tree/km) | Khmer Standard Version (2005) |
| 39 | Kazahsztán | [Kazah (Қазақша)](https://github.com/mkoldaev/BibleAndroid/tree/kk) | `kk` | ~16 millió | 1189 / 31 062 | [`kk`](https://github.com/mkoldaev/BibleAndroid/tree/kk) | Киелі Кітап |
| 40 | Kirgizisztán | [Kirgiz (Кыргызча)](https://github.com/mkoldaev/BibleAndroid/tree/ky) | `ky` | ~5 millió | 1189 / 31 129 | [`ky`](https://github.com/mkoldaev/BibleAndroid/tree/ky) | Ыйык Китеп (2004) |
| 41 | Kongó – Kinshasa, Kongó – Brazzaville | [Lingala (Lingála)](https://github.com/mkoldaev/BibleAndroid/tree/ln) | `ln` | ~40 millió | 1188 / 31 148 | [`ln`](https://github.com/mkoldaev/BibleAndroid/tree/ln) | Biblia Lingala (2020) |
| 42 | Kína, Kazahsztán | [Ujgur (ئۇيغۇرچە)](https://github.com/mkoldaev/BibleAndroid/tree/ug) | `ug` | ~13 millió | 1189 / 30 779 | [`ug`](https://github.com/mkoldaev/BibleAndroid/tree/ug) | Муқәддәс Китап |
| 43 | Kína, Tajvan, Szingapúr | [Kínai (中文)](https://github.com/mkoldaev/BibleAndroid/tree/zh) | `zh` | ~1 140 millió | 1189 / 31 032 | [`zh`](https://github.com/mkoldaev/BibleAndroid/tree/zh) | 和合本 (CUV) |
| 44 | Laosz | [Lao (ພາສາລາວ)](https://github.com/mkoldaev/BibleAndroid/tree/lo) | `lo` | ~7 millió | 1189 / 30 468 | [`lo`](https://github.com/mkoldaev/BibleAndroid/tree/lo) | Lao Revised Version (2012) |
| 45 | Lengyelország | [Lengyel (Polski)](https://github.com/mkoldaev/BibleAndroid/tree/pl) | `pl` | ~40 millió | 1189 / 62 419 | [`pl`](https://github.com/mkoldaev/BibleAndroid/tree/pl) | Biblia Gdańska (1881) |
| 46 | Lettország | [Lett (Latviešu)](https://github.com/mkoldaev/BibleAndroid/tree/lv) | `lv` | ~1.8 millió | 1188 / 31 146 | [`lv`](https://github.com/mkoldaev/BibleAndroid/tree/lv) | Latviešu Bībele (1965) |
| 47 | Litvánia | [Litván (Lietuvių)](https://github.com/mkoldaev/BibleAndroid/tree/lt) | `lt` | ~3 millió | 1189 / 31 374 | [`lt`](https://github.com/mkoldaev/BibleAndroid/tree/lt) | Lietuviška Biblija |
| 48 | Madagaszkár | [Malgas (Malagasy)](https://github.com/mkoldaev/BibleAndroid/tree/mg) | `mg` | ~25 millió | 1188 / 30 951 | [`mg`](https://github.com/mkoldaev/BibleAndroid/tree/mg) | Ny Baiboly (1865) |
| 49 | Magyarország | **▶ Magyar** | `hu` | ~13 millió | 1189 / 31 340 | [`hu`](https://github.com/mkoldaev/BibleAndroid/tree/hu) | Károli Gáspár |
| 50 | Malajzia, Brunei, Szingapúr | [Maláj (Bahasa Melayu)](https://github.com/mkoldaev/BibleAndroid/tree/ms) | `ms` | ~30 millió | 1189 / 31 074 | [`ms`](https://github.com/mkoldaev/BibleAndroid/tree/ms) | Alkitab Berita Baik (1996) |
| 51 | Mianmar | [Burmai (မြန်မာဘာသာ)](https://github.com/mkoldaev/BibleAndroid/tree/my) | `my` | ~43 millió | 1189 / 29 046 | [`my`](https://github.com/mkoldaev/BibleAndroid/tree/my) | Judson Bible (1928) |
| 52 | Mongólia, Kína | [Mongol (Монгол)](https://github.com/mkoldaev/BibleAndroid/tree/mn) | `mn` | ~6 millió | 1189 / 31 104 | [`mn`](https://github.com/mkoldaev/BibleAndroid/tree/mn) | Ариун Библи (2013) |
| 53 | Málta | [Máltai (Malti)](https://github.com/mkoldaev/BibleAndroid/tree/mt) | `mt` | ~0.5 millió | 1191 / 31 416 | [`mt`](https://github.com/mkoldaev/BibleAndroid/tree/mt) | Il-Bibbja (GBM) |
| 54 | Nemzetközi | [Eszperantó (Esperanto)](https://github.com/mkoldaev/BibleAndroid/tree/eo) | `eo` | ~2 millió | 1189 / 31 102 | [`eo`](https://github.com/mkoldaev/BibleAndroid/tree/eo) | Londona Biblio (1926) |
| 55 | Nepál, India, Bhután | [Nepáli (नेपाली)](https://github.com/mkoldaev/BibleAndroid/tree/ne) | `ne` | ~25 millió | 1189 / 30 548 | [`ne`](https://github.com/mkoldaev/BibleAndroid/tree/ne) | Nepali Bible (NBS) |
| 56 | Nigéria, Niger, Ghána | [Hausza (Hausa)](https://github.com/mkoldaev/BibleAndroid/tree/ha) | `ha` | ~75 millió | 1189 / 31 087 | [`ha`](https://github.com/mkoldaev/BibleAndroid/tree/ha) | Littafi Mai-tsarki (2013) |
| 57 | Nigéria | [Igbó (Igbo)](https://github.com/mkoldaev/BibleAndroid/tree/ig) | `ig` | ~30 millió | 1189 / 31 103 | [`ig`](https://github.com/mkoldaev/BibleAndroid/tree/ig) | Baịbụl Nsọ (2006) |
| 58 | Nigéria, Benin, Togo | [Joruba (Yorùbá)](https://github.com/mkoldaev/BibleAndroid/tree/yo) | `yo` | ~45 millió | 1189 / 31 101 | [`yo`](https://github.com/mkoldaev/BibleAndroid/tree/yo) | Bíbélì Mímọ́ (2010) |
| 59 | Norvégia | [Norvég (Norsk)](https://github.com/mkoldaev/BibleAndroid/tree/no) | `no` | ~5.5 millió | 1189 / 31 836 | [`no`](https://github.com/mkoldaev/BibleAndroid/tree/no) | Det Norsk Bibelselskap (1930) |
| 60 | Németország, Ausztria, Svájc | [Német (Deutsch)](https://github.com/mkoldaev/BibleAndroid/tree/de) | `de` | ~130 millió | 1189 / 31 077 | [`de`](https://github.com/mkoldaev/BibleAndroid/tree/de) | Lutherbibel |
| 61 | Olaszország, Svájc | [Olasz (Italiano)](https://github.com/mkoldaev/BibleAndroid/tree/it) | `it` | ~68 millió | 1189 / 31 102 | [`it`](https://github.com/mkoldaev/BibleAndroid/tree/it) | Riveduta / Diodati |
| 62 | Oroszország | [Baskír (Башҡортса)](https://github.com/mkoldaev/BibleAndroid/tree/ba) | `ba` | ~1.2 millió | 1189 / 30 909 | [`ba`](https://github.com/mkoldaev/BibleAndroid/tree/ba) | Изге Яҙма (2023) |
| 63 | Oroszország | [Csecsen (Нохчийн)](https://github.com/mkoldaev/BibleAndroid/tree/ce) | `ce` | ~1.5 millió | 1189 / 31 160 | [`ce`](https://github.com/mkoldaev/BibleAndroid/tree/ce) | Делан Йозанаш |
| 64 | Oroszország, Belarusz, Kazahsztán | [Orosz (Русский)](https://github.com/mkoldaev/BibleAndroid/tree/ru) | `ru` | ~255 millió | 1191 / 31 274 | [`ru`](https://github.com/mkoldaev/BibleAndroid/tree/ru) | Синодальный перевод |
| 65 | Oroszország, Belarusz, Ukrajna, Szerbia | [Egyházi szláv (Словѣ́ньскъ)](https://github.com/mkoldaev/BibleAndroid/tree/cu) | `cu` | liturgikus | 1192 / 31 307 | [`cu`](https://github.com/mkoldaev/BibleAndroid/tree/cu) | Елизаветинская Библия (1757) |
| 66 | Oroszország | [Tatár (Татарча)](https://github.com/mkoldaev/BibleAndroid/tree/tt) | `tt` | ~5 millió | 1189 / 31 078 | [`tt`](https://github.com/mkoldaev/BibleAndroid/tree/tt) | Изге Язма (2015) |
| 67 | Oroszország | [Csuvas (Чӑвашла)](https://github.com/mkoldaev/BibleAndroid/tree/cv) | `cv` | ~1 millió | 1189 / 31 054 | [`cv`](https://github.com/mkoldaev/BibleAndroid/tree/cv) | Сӑваплӑ Ҫыру |
| 68 | Pakisztán, India | [Urdu (اردو)](https://github.com/mkoldaev/BibleAndroid/tree/ur) | `ur` | ~230 millió | 1189 / 30 679 | [`ur`](https://github.com/mkoldaev/BibleAndroid/tree/ur) | Urdu Revised Version (OV) |
| 69 | Pakisztán, India | [Szindhi (سنڌي)](https://github.com/mkoldaev/BibleAndroid/tree/sd) | `sd` | ~35 millió | 1189 / 31 103 | [`sd`](https://github.com/mkoldaev/BibleAndroid/tree/sd) | Sindhi Bible |
| 70 | Pakisztán, India | [Pandzsábi (ਪੰਜਾਬੀ)](https://github.com/mkoldaev/BibleAndroid/tree/pa) | `pa` | ~120 millió | 1189 / 31 104 | [`pa`](https://github.com/mkoldaev/BibleAndroid/tree/pa) | Punjabi IRV |
| 71 | Paraguay, Argentína | [Guarani (Avañe'ẽ)](https://github.com/mkoldaev/BibleAndroid/tree/gn) | `gn` | ~6.5 millió | 1189 / 31 101 | [`gn`](https://github.com/mkoldaev/BibleAndroid/tree/gn) | Ñandejára Ñe'ẽ |
| 72 | Peru, Bolívia, Ecuador | [Kecsua (Runasimi)](https://github.com/mkoldaev/BibleAndroid/tree/qu) | `qu` | ~8 millió | 1189 / 30 871 | [`qu`](https://github.com/mkoldaev/BibleAndroid/tree/qu) | Diospa Simin Qellqa (2010) |
| 73 | Románia, Moldova | [Román (Română)](https://github.com/mkoldaev/BibleAndroid/tree/ro) | `ro` | ~24 millió | 1189 / 31 375 | [`ro`](https://github.com/mkoldaev/BibleAndroid/tree/ro) | Dumitru Cornilescu |
| 74 | Ruanda, Uganda, Kongó – Kinshasa | [Kinyarvanda (Ikinyarwanda)](https://github.com/mkoldaev/BibleAndroid/tree/rw) | `rw` | ~15 millió | 1189 / 31 145 | [`rw`](https://github.com/mkoldaev/BibleAndroid/tree/rw) | Bibiliya Yera (2001) |
| 75 | Spanyolország, Andorra | [Katalán (Català)](https://github.com/mkoldaev/BibleAndroid/tree/ca) | `ca` | ~10 millió | 1189 / 31 012 | [`ca`](https://github.com/mkoldaev/BibleAndroid/tree/ca) | Bíblia Catalana Interconfessional |
| 76 | Spanyolország, Mexikó, Argentína, Kolumbia | [Spanyol (Español)](https://github.com/mkoldaev/BibleAndroid/tree/es) | `es` | ~560 millió | 1189 / 31 056 | [`es`](https://github.com/mkoldaev/BibleAndroid/tree/es) | Reina-Valera |
| 77 | Spanyolország, Franciaország | [Baszk (Euskara)](https://github.com/mkoldaev/BibleAndroid/tree/eu) | `eu` | ~0.8 millió | 1189 / 30 846 | [`eu`](https://github.com/mkoldaev/BibleAndroid/tree/eu) | Elizen Arteko Biblia (2008) |
| 78 | Spanyolország | [Gallego (Galego)](https://github.com/mkoldaev/BibleAndroid/tree/gl) | `gl` | ~2.4 millió | 1188 / 31 280 | [`gl`](https://github.com/mkoldaev/BibleAndroid/tree/gl) | A Biblia Galega (SEPT) |
| 79 | Srí Lanka | [Szingaléz (සිංහල)](https://github.com/mkoldaev/BibleAndroid/tree/si) | `si` | ~17 millió | 1189 / 31 102 | [`si`](https://github.com/mkoldaev/BibleAndroid/tree/si) | Sinhala NRSV |
| 80 | Svédország, Finnország | [Svéd (Svenska)](https://github.com/mkoldaev/BibleAndroid/tree/sv) | `sv` | ~10.5 millió | 1189 / 31 424 | [`sv`](https://github.com/mkoldaev/BibleAndroid/tree/sv) | Svenska 1917 |
| 81 | Szerbia, Montenegró, Bosznia-Hercegovina | [Szerb (Српски)](https://github.com/mkoldaev/BibleAndroid/tree/sr) | `sr` | ~9 millió | 1189 / 31 375 | [`sr`](https://github.com/mkoldaev/BibleAndroid/tree/sr) | Даничић–Караџић |
| 82 | Szlovákia | [Szlovák (Slovenčina)](https://github.com/mkoldaev/BibleAndroid/tree/sk) | `sk` | ~5.4 millió | 1197 / 31 711 | [`sk`](https://github.com/mkoldaev/BibleAndroid/tree/sk) | Katolícky preklad SSV |
| 83 | Szlovénia | [Szlovén (Slovenščina)](https://github.com/mkoldaev/BibleAndroid/tree/sl) | `sl` | ~2.5 millió | 1189 / 31 102 | [`sl`](https://github.com/mkoldaev/BibleAndroid/tree/sl) | Slovenski standardni prevod |
| 84 | Szomália, Etiópia, Dzsibuti | [Szomáli (Soomaali)](https://github.com/mkoldaev/BibleAndroid/tree/so) | `so` | ~22 millió | 1189 / 31 103 | [`so`](https://github.com/mkoldaev/BibleAndroid/tree/so) | Kitaabka Quduuska ah (2018) |
| 85 | Szíria, Irak, Libanon | [Szír (ܣܘܪܝܝܐ)](https://github.com/mkoldaev/BibleAndroid/tree/syr) | `syr` | liturgikus | 1199 / 33 546 | [`syr`](https://github.com/mkoldaev/BibleAndroid/tree/syr) | Peshitta |
| 86 | Tanzánia, Kenya, Uganda, Kongó – Kinshasa | [Szuahéli (Kiswahili)](https://github.com/mkoldaev/BibleAndroid/tree/sw) | `sw` | ~100 millió | 1189 / 31 052 | [`sw`](https://github.com/mkoldaev/BibleAndroid/tree/sw) | Swahili Union Version (SUV) |
| 87 | Thaiföld | [Thai (ไทย)](https://github.com/mkoldaev/BibleAndroid/tree/th) | `th` | ~61 millió | 1189 / 31 375 | [`th`](https://github.com/mkoldaev/BibleAndroid/tree/th) | Thai KJV |
| 88 | Tádzsikisztán | [Tadzsik (Тоҷикӣ)](https://github.com/mkoldaev/BibleAndroid/tree/tg) | `tg` | ~10 millió | 1189 / 31 164 | [`tg`](https://github.com/mkoldaev/BibleAndroid/tree/tg) | Китоби Муқаддас (1992) |
| 89 | Törökország, Irak, Irán, Szíria | [Kurd (Kurdî)](https://github.com/mkoldaev/BibleAndroid/tree/ku) | `ku` | ~30 millió | 1189 / 31 103 | [`ku`](https://github.com/mkoldaev/BibleAndroid/tree/ku) | Kitêba Pîroz |
| 90 | Törökország, Ciprus | [Török (Türkçe)](https://github.com/mkoldaev/BibleAndroid/tree/tr) | `tr` | ~88 millió | 1189 / 29 688 | [`tr`](https://github.com/mkoldaev/BibleAndroid/tree/tr) | Kutsal Kitap (Yeni Çeviri) |
| 91 | Türkmenisztán | [Türkmén (Türkmençe)](https://github.com/mkoldaev/BibleAndroid/tree/tk) | `tk` | ~7 millió | 1189 / 30 540 | [`tk`](https://github.com/mkoldaev/BibleAndroid/tree/tk) | Mukaddes Kitap (2016) |
| 92 | Ukrajna | [Ukrán (Українська)](https://github.com/mkoldaev/BibleAndroid/tree/uk) | `uk` | ~35 millió | 1190 / 31 171 | [`uk`](https://github.com/mkoldaev/BibleAndroid/tree/uk) | Переклад Івана Огієнка |
| 93 | Vatikán | [Latin (Latina)](https://github.com/mkoldaev/BibleAndroid/tree/la) | `la` | liturgikus | 1191 / 31 320 | [`la`](https://github.com/mkoldaev/BibleAndroid/tree/la) | Vulgata |
| 94 | Vietnám | [Vietnámi (Tiếng Việt)](https://github.com/mkoldaev/BibleAndroid/tree/vi) | `vi` | ~86 millió | 1189 / 31 375 | [`vi`](https://github.com/mkoldaev/BibleAndroid/tree/vi) | Bản Truyền Thống (1934) |
| 95 | Zimbabwe, Mozambik | [Sona (chiShona)](https://github.com/mkoldaev/BibleAndroid/tree/sn) | `sn` | ~14 millió | 1189 / 31 104 | [`sn`](https://github.com/mkoldaev/BibleAndroid/tree/sn) | Bhaibheri Dzvene (1949) |
| 96 | Észak-Macedónia | [Macedón (Македонски)](https://github.com/mkoldaev/BibleAndroid/tree/mk) | `mk` | ~2 millió | 1189 / 31 373 | [`mk`](https://github.com/mkoldaev/BibleAndroid/tree/mk) | Македонска Библија |
| 97 | Észtország | [Észt (Eesti)](https://github.com/mkoldaev/BibleAndroid/tree/et) | `et` | ~1.1 millió | 1189 / 31 458 | [`et`](https://github.com/mkoldaev/BibleAndroid/tree/et) | Eesti Piibel (1997) |
| 98 | Írország | [Ír (Gaeilge)](https://github.com/mkoldaev/BibleAndroid/tree/ga) | `ga` | ~1.8 millió | 1189 / 31 102 | [`ga`](https://github.com/mkoldaev/BibleAndroid/tree/ga) | An Bíobla Naofa (1817) |
| 99 | Örményország | [Örmény (Հայերեն)](https://github.com/mkoldaev/BibleAndroid/tree/hy) | `hy` | ~6 millió | 1195 / 31 544 | [`hy`](https://github.com/mkoldaev/BibleAndroid/tree/hy) | Etchmiadzin (1994) |
| 100 | Új-Zéland | [Maori (Te Reo Māori)](https://github.com/mkoldaev/BibleAndroid/tree/mi) | `mi` | ~0.2 millió | 1189 / 31 102 | [`mi`](https://github.com/mkoldaev/BibleAndroid/tree/mi) | Te Paipera Tapu |
| 101 | Üzbegisztán, Afganisztán | [Üzbég (Oʻzbekcha)](https://github.com/mkoldaev/BibleAndroid/tree/uz) | `uz` | ~45 millió | 1189 / 31 161 | [`uz`](https://github.com/mkoldaev/BibleAndroid/tree/uz) | Muqaddas Kitob (UZB) |
| 102 | India | [Maráthi (मराठी)](https://github.com/mkoldaev/BibleAndroid/tree/mr) | `mr` | ~95 millió | 1189 / 30 441 | [`mr`](https://github.com/mkoldaev/BibleAndroid/tree/mr) | Marathi OV (BSI) |
| 103 | India | [Hindi (हिन्दी)](https://github.com/mkoldaev/BibleAndroid/tree/hin) | `hin` | ~610 millió | 1189 / 31 066 | [`hin`](https://github.com/mkoldaev/BibleAndroid/tree/hin) | Hindi OV (BSI) |
| 104 | India | [Asszámi (অসমীয়া)](https://github.com/mkoldaev/BibleAndroid/tree/as) | `as` | ~15 millió | 1189 / 31 093 | [`as`](https://github.com/mkoldaev/BibleAndroid/tree/as) | Assamese OV (BSI) |
| 105 | India | [Gudzsaráti (ગુજરાતી)](https://github.com/mkoldaev/BibleAndroid/tree/gu) | `gu` | ~60 millió | 1189 / 30 928 | [`gu`](https://github.com/mkoldaev/BibleAndroid/tree/gu) | Gujarati OV (BSI) |
| 106 | India | [Odia (ଓଡ଼ିଆ)](https://github.com/mkoldaev/BibleAndroid/tree/or) | `or` | ~35 millió | 1189 / 31 102 | [`or`](https://github.com/mkoldaev/BibleAndroid/tree/or) | Odia OV (BSI) |
| 107 | India, Srí Lanka, Szingapúr | [Tamil (தமிழ்)](https://github.com/mkoldaev/BibleAndroid/tree/tam) | `tam` | ~85 millió | 1189 / 31 303 | [`tam`](https://github.com/mkoldaev/BibleAndroid/tree/tam) | Tamil OV (BSI) |
| 108 | India | [Telugu (తెలుగు)](https://github.com/mkoldaev/BibleAndroid/tree/te) | `te` | ~95 millió | 1189 / 31 100 | [`te`](https://github.com/mkoldaev/BibleAndroid/tree/te) | Telugu OV (BSI) |
| 109 | India | [Kannada (ಕನ್ನಡ)](https://github.com/mkoldaev/BibleAndroid/tree/kn) | `kn` | ~55 millió | 1189 / 31 103 | [`kn`](https://github.com/mkoldaev/BibleAndroid/tree/kn) | Kannada BSI |
| 110 | India | [Malajálam (മലയാളം)](https://github.com/mkoldaev/BibleAndroid/tree/ml) | `ml` | ~38 millió | 1189 / 31 098 | [`ml`](https://github.com/mkoldaev/BibleAndroid/tree/ml) | Satyavedapustakam (1910) |
