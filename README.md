# Raamattu (Android) — Suomi (`fi`)

Offline-Raamattusovellus Androidille (Kotlin + Jetpack Compose + SQLite FTS5), rakennettu BibleXML-aineistosta.

- **Kielikoodi**: `fi`
- **Android-paketti**: `site.theholybible.fibible`
- **Git-haara**: [`fi`](https://github.com/mkoldaev/BibleAndroid/tree/fi)
- **Maat**: Suomi
- **Puhujia**: ~5.5 milj.
- **Käännös**: Pyhä Raamattu (1933/1938)
- **Sisältö**: **66 kirjaa**, **1189 lukua**, **31 360 jaetta**
- **Verkkosivusto**: [theholybible.site](https://theholybible.site)
- **Tietosuojakäytäntö**: [theholybible.site/privacy.html](https://theholybible.site/privacy.html)

## Tärkeimmät ominaisuudet

- Minimalistinen kirjamainen käyttöliittymä: 4 teemaa (Automaattinen, Paperi `#FAF8F4`, Vaalea `#FFFFFF`, Tumma `#141414`), oletusfontti `21 pt` (`14..40 pt`), Sans-Serif / Serif, kirjanmerkit, kopiointi ja jakaminen, tarkan lukukohdan tallennus, RTL-tuki.
- Välitön offline-kokotekstihaku (SQLite FTS5 + BM25): esirakennettu indeksi (`0 ms`), tarkat fraasit, etuliitteet, tarkkeiden poisto, suodatus kirjan tai Testamentin mukaan.
- 100% offline ja yksityinen: **0 käyttöoikeutta** tiedostossa `AndroidManifest.xml`, Android 16 (`targetSdk = 36`, `minSdk = 24`), 16 KB sivukoko, Edge-to-edge, AAB.

## Lukueleitä

| Ele | Toiminto |
|---|---|
| Pyyhkäise 1 sormella vasemmalle (`←`) | Seuraava luku |
| Pyyhkäise 1 sormella oikealle (`→`) | Edellinen luku |
| Pyyhkäise 2 sormella vasemmalle (`←`) | Seuraava kirja |
| Pyyhkäise 2 sormella oikealle (`→`) | Edellinen kirja |
| Loitonna / lähennä 2 sormea | Suurenna / pienennä fonttikokoa (`14..40 pt`) |

## Nopea käännös (Android)

Vaatii JDK 17, Android SDK (`platforms;android-36`, `build-tools;36.0.0`) ja Python 3 (`pillow`).

```bash
git clone -b fi --single-branch https://github.com/mkoldaev/BibleAndroid.git
cd BibleAndroid
./gradlew assembleRelease bundleRelease
```

## Maailman kattavuuskartta (110 kieltä)

![Maailman kattavuuskartta (110 kieltä)](./world_coverage_110.svg)

## Kaikki projektin 110 kieltä (maittain ryhmiteltynä)

| # | Maa | Kieli | Kielikoodi | Puhujia | Luvut / Jakeet | Haara | Käännös |
|---:|---|---|---|---:|---:|---|---|
| 1 | Afganistan, Pakistan | [Paštu (پښتو)](https://github.com/mkoldaev/BibleAndroid/tree/ps) | `ps` | ~55 milj. | 1189 / 30 280 | [`ps`](https://github.com/mkoldaev/BibleAndroid/tree/ps) | Pashto Bible (2019) |
| 2 | Alankomaat, Belgia, Suriname | [Hollanti (Nederlands)](https://github.com/mkoldaev/BibleAndroid/tree/du) | `du` | ~25 milj. | 1189 / 31 352 | [`du`](https://github.com/mkoldaev/BibleAndroid/tree/du) | Statenvertaling |
| 3 | Albania, Kosovo | [Albania (Shqip)](https://github.com/mkoldaev/BibleAndroid/tree/sq) | `sq` | ~7.5 milj. | 1189 / 31 375 | [`sq`](https://github.com/mkoldaev/BibleAndroid/tree/sq) | Bibla Shqip |
| 4 | Armenia | [Armenia (Հայերեն)](https://github.com/mkoldaev/BibleAndroid/tree/hy) | `hy` | ~6 milj. | 1195 / 31 544 | [`hy`](https://github.com/mkoldaev/BibleAndroid/tree/hy) | Etchmiadzin (1994) |
| 5 | Azerbaidžan | [Azeri (Azərbaycan)](https://github.com/mkoldaev/BibleAndroid/tree/az) | `az` | ~35 milj. | 1189 / 31 057 | [`az`](https://github.com/mkoldaev/BibleAndroid/tree/az) | Müqəddəs Kitab |
| 6 | Bangladesh, Intia | [Bengali (বাংলা)](https://github.com/mkoldaev/BibleAndroid/tree/bn) | `bn` | ~270 milj. | 1189 / 30 491 | [`bn`](https://github.com/mkoldaev/BibleAndroid/tree/bn) | Bengali ERV |
| 7 | Bosnia ja Hertsegovina | [Bosnia (Bosanski)](https://github.com/mkoldaev/BibleAndroid/tree/bs) | `bs` | ~2.5 milj. | 1189 / 31 103 | [`bs`](https://github.com/mkoldaev/BibleAndroid/tree/bs) | Biblija (Bosanski) |
| 8 | Brasilia, Portugali, Angola, Mosambik | [Portugali (Português)](https://github.com/mkoldaev/BibleAndroid/tree/pt) | `pt` | ~265 milj. | 1189 / 31 100 | [`pt`](https://github.com/mkoldaev/BibleAndroid/tree/pt) | João Ferreira de Almeida |
| 9 | Bulgaria | [Bulgaria (Български)](https://github.com/mkoldaev/BibleAndroid/tree/bg) | `bg` | ~8 milj. | 1189 / 31 101 | [`bg`](https://github.com/mkoldaev/BibleAndroid/tree/bg) | Българска Библия (1940) |
| 10 | Egypti, Saudi-Arabia, Irak, Marokko | [Arabia (العربية)](https://github.com/mkoldaev/BibleAndroid/tree/ara) | `ara` | ~380 milj. | 1189 / 31 102 | [`ara`](https://github.com/mkoldaev/BibleAndroid/tree/ara) | Smith & Van Dyke |
| 11 | Eritrea, Etiopia | [Tigrinja (ትግርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/ti) | `ti` | ~9 milj. | 1189 / 30 740 | [`ti`](https://github.com/mkoldaev/BibleAndroid/tree/ti) | መጽሓፍ ቅዱስ (Tigrinya) |
| 12 | Espanja, Andorra | [Katalaani (Català)](https://github.com/mkoldaev/BibleAndroid/tree/ca) | `ca` | ~10 milj. | 1189 / 31 012 | [`ca`](https://github.com/mkoldaev/BibleAndroid/tree/ca) | Bíblia Catalana Interconfessional |
| 13 | Espanja, Meksiko, Argentiina, Kolumbia | [Espanja (Español)](https://github.com/mkoldaev/BibleAndroid/tree/es) | `es` | ~560 milj. | 1189 / 31 056 | [`es`](https://github.com/mkoldaev/BibleAndroid/tree/es) | Reina-Valera |
| 14 | Espanja, Ranska | [Baski (Euskara)](https://github.com/mkoldaev/BibleAndroid/tree/eu) | `eu` | ~0.8 milj. | 1189 / 30 846 | [`eu`](https://github.com/mkoldaev/BibleAndroid/tree/eu) | Elizen Arteko Biblia (2008) |
| 15 | Espanja | [Galicia (Galego)](https://github.com/mkoldaev/BibleAndroid/tree/gl) | `gl` | ~2.4 milj. | 1188 / 31 280 | [`gl`](https://github.com/mkoldaev/BibleAndroid/tree/gl) | A Biblia Galega (SEPT) |
| 16 | Etelä-Afrikka, Namibia | [Afrikaans](https://github.com/mkoldaev/BibleAndroid/tree/af) | `af` | ~17 milj. | 1189 / 31 203 | [`af`](https://github.com/mkoldaev/BibleAndroid/tree/af) | Afrikaans 1933/1953 |
| 17 | Etelä-Afrikka | [Xhosa (isiXhosa)](https://github.com/mkoldaev/BibleAndroid/tree/xh) | `xh` | ~20 milj. | 1189 / 30 698 | [`xh`](https://github.com/mkoldaev/BibleAndroid/tree/xh) | IBhayibhile (1996) |
| 18 | Etelä-Afrikka | [Zulu (isiZulu)](https://github.com/mkoldaev/BibleAndroid/tree/zu) | `zu` | ~28 milj. | 1189 / 31 103 | [`zu`](https://github.com/mkoldaev/BibleAndroid/tree/zu) | IBhayibheli Elingcwele (2020) |
| 19 | Etelä-Korea, Pohjois-Korea | [Korea (한국어)](https://github.com/mkoldaev/BibleAndroid/tree/ko) | `ko` | ~82 milj. | 1189 / 31 287 | [`ko`](https://github.com/mkoldaev/BibleAndroid/tree/ko) | 개역한글판 (KRV 1961) |
| 20 | Etiopia, Kenia | [Oromo (Afaan Oromoo)](https://github.com/mkoldaev/BibleAndroid/tree/om) | `om` | ~40 milj. | 1189 / 31 068 | [`om`](https://github.com/mkoldaev/BibleAndroid/tree/om) | Macaafa Qulqulluu |
| 21 | Etiopia | [Amhara (አማርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/am) | `am` | ~57 milj. | 1189 / 30 356 | [`am`](https://github.com/mkoldaev/BibleAndroid/tree/am) | Haile Selassie 1962 |
| 22 | Filippiinit | [Cebuano](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | `ceb` | ~25 milj. | 1189 / 31 102 | [`ceb`](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | Ang Biblia (PBS) |
| 23 | Filippiinit | [Filipino (Tagalog)](https://github.com/mkoldaev/BibleAndroid/tree/tl) | `tl` | ~83 milj. | 1189 / 31 102 | [`tl`](https://github.com/mkoldaev/BibleAndroid/tree/tl) | Ang Dating Biblia (1905) |
| 24 | Georgia | [Georgia (ქართული)](https://github.com/mkoldaev/BibleAndroid/tree/ka) | `ka` | ~4 milj. | 1191 / 31 319 | [`ka`](https://github.com/mkoldaev/BibleAndroid/tree/ka) | Georgian Patriarchate |
| 25 | Haiti | [Haiti (Kreyòl)](https://github.com/mkoldaev/BibleAndroid/tree/ht) | `ht` | ~12 milj. | 1189 / 31 103 | [`ht`](https://github.com/mkoldaev/BibleAndroid/tree/ht) | Bib La (BSA) |
| 26 | Indonesia | [Indonesia (Bahasa Indonesia)](https://github.com/mkoldaev/BibleAndroid/tree/id) | `id` | ~200 milj. | 1189 / 31 172 | [`id`](https://github.com/mkoldaev/BibleAndroid/tree/id) | Alkitab Indonesia (TL) |
| 27 | Indonesia | [Jaava (Basa Jawa)](https://github.com/mkoldaev/BibleAndroid/tree/jv) | `jv` | ~80 milj. | 1189 / 31 172 | [`jv`](https://github.com/mkoldaev/BibleAndroid/tree/jv) | Kitab Suci (LAI) |
| 28 | Indonesia | [Sunda (Basa Sunda)](https://github.com/mkoldaev/BibleAndroid/tree/su) | `su` | ~42 milj. | 1189 / 30 247 | [`su`](https://github.com/mkoldaev/BibleAndroid/tree/su) | Kitab Suci (LAI) |
| 29 | Iran, Afganistan | [Persia (فارسی)](https://github.com/mkoldaev/BibleAndroid/tree/fa) | `fa` | ~110 milj. | 1189 / 31 052 | [`fa`](https://github.com/mkoldaev/BibleAndroid/tree/fa) | Tarjumeh-ye Qadim |
| 30 | Irlanti | [Iiri (Gaeilge)](https://github.com/mkoldaev/BibleAndroid/tree/ga) | `ga` | ~1.8 milj. | 1189 / 31 102 | [`ga`](https://github.com/mkoldaev/BibleAndroid/tree/ga) | An Bíobla Naofa (1817) |
| 31 | Islanti | [Islanti (Íslenska)](https://github.com/mkoldaev/BibleAndroid/tree/is) | `is` | ~0.38 milj. | 1189 / 31 383 | [`is`](https://github.com/mkoldaev/BibleAndroid/tree/is) | Íslenska Biblían (1981) |
| 32 | Iso-Britannia | [Kymri (Cymraeg)](https://github.com/mkoldaev/BibleAndroid/tree/cy) | `cy` | ~0.9 milj. | 1189 / 30 764 | [`cy`](https://github.com/mkoldaev/BibleAndroid/tree/cy) | Beibl Cymraeg (2015) |
| 33 | Iso-Britannia | [Gaeli (Gàidhlig)](https://github.com/mkoldaev/BibleAndroid/tree/gd) | `gd` | ~0.1 milj. | 1189 / 31 104 | [`gd`](https://github.com/mkoldaev/BibleAndroid/tree/gd) | Am Bìoball Gàidhlig |
| 34 | Israel | [Heprea (עברית)](https://github.com/mkoldaev/BibleAndroid/tree/heb) | `heb` | ~9.5 milj. | 1189 / 31 102 | [`heb`](https://github.com/mkoldaev/BibleAndroid/tree/heb) | Masoretic OT + NT |
| 35 | Italia, Sveitsi | [Italia (Italiano)](https://github.com/mkoldaev/BibleAndroid/tree/it) | `it` | ~68 milj. | 1189 / 31 102 | [`it`](https://github.com/mkoldaev/BibleAndroid/tree/it) | Riveduta / Diodati |
| 36 | Japani | [Japani (日本語)](https://github.com/mkoldaev/BibleAndroid/tree/jap) | `jap` | ~125 milj. | 1189 / 31 387 | [`jap`](https://github.com/mkoldaev/BibleAndroid/tree/jap) | 口語訳聖書 (Kougo-yaku) |
| 37 | Kambodža | [Khmer (ភាសាខ្មែរ)](https://github.com/mkoldaev/BibleAndroid/tree/km) | `km` | ~18 milj. | 1189 / 31 102 | [`km`](https://github.com/mkoldaev/BibleAndroid/tree/km) | Khmer Standard Version (2005) |
| 38 | Kansainvälinen | [Esperanto](https://github.com/mkoldaev/BibleAndroid/tree/eo) | `eo` | ~2 milj. | 1189 / 31 102 | [`eo`](https://github.com/mkoldaev/BibleAndroid/tree/eo) | Londona Biblio (1926) |
| 39 | Kazakstan | [Kazakki (Қазақша)](https://github.com/mkoldaev/BibleAndroid/tree/kk) | `kk` | ~16 milj. | 1189 / 31 062 | [`kk`](https://github.com/mkoldaev/BibleAndroid/tree/kk) | Киелі Кітап |
| 40 | Kiina, Kazakstan | [Uiguuri (ئۇيغۇرچە)](https://github.com/mkoldaev/BibleAndroid/tree/ug) | `ug` | ~13 milj. | 1189 / 30 779 | [`ug`](https://github.com/mkoldaev/BibleAndroid/tree/ug) | Муқәддәс Китап |
| 41 | Kiina, Taiwan, Singapore | [Kiina (中文)](https://github.com/mkoldaev/BibleAndroid/tree/zh) | `zh` | ~1 140 milj. | 1189 / 31 032 | [`zh`](https://github.com/mkoldaev/BibleAndroid/tree/zh) | 和合本 (CUV) |
| 42 | Kirgisia | [Kirgiisi (Кыргызча)](https://github.com/mkoldaev/BibleAndroid/tree/ky) | `ky` | ~5 milj. | 1189 / 31 129 | [`ky`](https://github.com/mkoldaev/BibleAndroid/tree/ky) | Ыйык Китеп (2004) |
| 43 | Kongon demokraattinen tasavalta, Kongon tasavalta | [Lingala (Lingála)](https://github.com/mkoldaev/BibleAndroid/tree/ln) | `ln` | ~40 milj. | 1188 / 31 148 | [`ln`](https://github.com/mkoldaev/BibleAndroid/tree/ln) | Biblia Lingala (2020) |
| 44 | Kreikka, Kypros | [Kreikka (Ελληνικά)](https://github.com/mkoldaev/BibleAndroid/tree/gr) | `gr` | ~13.5 milj. | 1189 / 31 102 | [`gr`](https://github.com/mkoldaev/BibleAndroid/tree/gr) | Vamvas |
| 45 | Kroatia, Bosnia ja Hertsegovina | [Kroatia (Hrvatski)](https://github.com/mkoldaev/BibleAndroid/tree/hr) | `hr` | ~5.5 milj. | 1191 / 31 607 | [`hr`](https://github.com/mkoldaev/BibleAndroid/tree/hr) | Biblija (Hrvatski) |
| 46 | Laos | [Lao (ພາສາລາວ)](https://github.com/mkoldaev/BibleAndroid/tree/lo) | `lo` | ~7 milj. | 1189 / 30 468 | [`lo`](https://github.com/mkoldaev/BibleAndroid/tree/lo) | Lao Revised Version (2012) |
| 47 | Latvia | [Latvia (Latviešu)](https://github.com/mkoldaev/BibleAndroid/tree/lv) | `lv` | ~1.8 milj. | 1188 / 31 146 | [`lv`](https://github.com/mkoldaev/BibleAndroid/tree/lv) | Latviešu Bībele (1965) |
| 48 | Liettua | [Liettua (Lietuvių)](https://github.com/mkoldaev/BibleAndroid/tree/lt) | `lt` | ~3 milj. | 1189 / 31 374 | [`lt`](https://github.com/mkoldaev/BibleAndroid/tree/lt) | Lietuviška Biblija |
| 49 | Madagaskar | [Malagassi (Malagasy)](https://github.com/mkoldaev/BibleAndroid/tree/mg) | `mg` | ~25 milj. | 1188 / 30 951 | [`mg`](https://github.com/mkoldaev/BibleAndroid/tree/mg) | Ny Baiboly (1865) |
| 50 | Malesia, Brunei, Singapore | [Malaiji (Bahasa Melayu)](https://github.com/mkoldaev/BibleAndroid/tree/ms) | `ms` | ~30 milj. | 1189 / 31 074 | [`ms`](https://github.com/mkoldaev/BibleAndroid/tree/ms) | Alkitab Berita Baik (1996) |
| 51 | Malta | [Malta (Malti)](https://github.com/mkoldaev/BibleAndroid/tree/mt) | `mt` | ~0.5 milj. | 1191 / 31 416 | [`mt`](https://github.com/mkoldaev/BibleAndroid/tree/mt) | Il-Bibbja (GBM) |
| 52 | Mongolia, Kiina | [Mongoli (Монгол)](https://github.com/mkoldaev/BibleAndroid/tree/mn) | `mn` | ~6 milj. | 1189 / 31 104 | [`mn`](https://github.com/mkoldaev/BibleAndroid/tree/mn) | Ариун Библи (2013) |
| 53 | Myanmar (Burma) | [Burma (မြန်မာဘာသာ)](https://github.com/mkoldaev/BibleAndroid/tree/my) | `my` | ~43 milj. | 1189 / 29 046 | [`my`](https://github.com/mkoldaev/BibleAndroid/tree/my) | Judson Bible (1928) |
| 54 | Nepal, Intia, Bhutan | [Nepali (नेपाली)](https://github.com/mkoldaev/BibleAndroid/tree/ne) | `ne` | ~25 milj. | 1189 / 30 548 | [`ne`](https://github.com/mkoldaev/BibleAndroid/tree/ne) | Nepali Bible (NBS) |
| 55 | Nigeria, Niger, Ghana | [Hausa](https://github.com/mkoldaev/BibleAndroid/tree/ha) | `ha` | ~75 milj. | 1189 / 31 087 | [`ha`](https://github.com/mkoldaev/BibleAndroid/tree/ha) | Littafi Mai-tsarki (2013) |
| 56 | Nigeria | [Igbo](https://github.com/mkoldaev/BibleAndroid/tree/ig) | `ig` | ~30 milj. | 1189 / 31 103 | [`ig`](https://github.com/mkoldaev/BibleAndroid/tree/ig) | Baịbụl Nsọ (2006) |
| 57 | Nigeria, Benin, Togo | [Joruba (Yorùbá)](https://github.com/mkoldaev/BibleAndroid/tree/yo) | `yo` | ~45 milj. | 1189 / 31 101 | [`yo`](https://github.com/mkoldaev/BibleAndroid/tree/yo) | Bíbélì Mímọ́ (2010) |
| 58 | Norja | [Norja (Norsk)](https://github.com/mkoldaev/BibleAndroid/tree/no) | `no` | ~5.5 milj. | 1189 / 31 836 | [`no`](https://github.com/mkoldaev/BibleAndroid/tree/no) | Det Norsk Bibelselskap (1930) |
| 59 | Pakistan, Intia | [Urdu (اردو)](https://github.com/mkoldaev/BibleAndroid/tree/ur) | `ur` | ~230 milj. | 1189 / 30 679 | [`ur`](https://github.com/mkoldaev/BibleAndroid/tree/ur) | Urdu Revised Version (OV) |
| 60 | Pakistan, Intia | [Sindhi (سنڌي)](https://github.com/mkoldaev/BibleAndroid/tree/sd) | `sd` | ~35 milj. | 1189 / 31 103 | [`sd`](https://github.com/mkoldaev/BibleAndroid/tree/sd) | Sindhi Bible |
| 61 | Pakistan, Intia | [Pandžabi (ਪੰਜਾਬੀ)](https://github.com/mkoldaev/BibleAndroid/tree/pa) | `pa` | ~120 milj. | 1189 / 31 104 | [`pa`](https://github.com/mkoldaev/BibleAndroid/tree/pa) | Punjabi IRV |
| 62 | Paraguay, Argentiina | [Guarani (Avañe'ẽ)](https://github.com/mkoldaev/BibleAndroid/tree/gn) | `gn` | ~6.5 milj. | 1189 / 31 101 | [`gn`](https://github.com/mkoldaev/BibleAndroid/tree/gn) | Ñandejára Ñe'ẽ |
| 63 | Peru, Bolivia, Ecuador | [Ketšua (Runasimi)](https://github.com/mkoldaev/BibleAndroid/tree/qu) | `qu` | ~8 milj. | 1189 / 30 871 | [`qu`](https://github.com/mkoldaev/BibleAndroid/tree/qu) | Diospa Simin Qellqa (2010) |
| 64 | Pohjois-Makedonia | [Makedonia (Македонски)](https://github.com/mkoldaev/BibleAndroid/tree/mk) | `mk` | ~2 milj. | 1189 / 31 373 | [`mk`](https://github.com/mkoldaev/BibleAndroid/tree/mk) | Македонска Библија |
| 65 | Puola | [Puola (Polski)](https://github.com/mkoldaev/BibleAndroid/tree/pl) | `pl` | ~40 milj. | 1189 / 62 419 | [`pl`](https://github.com/mkoldaev/BibleAndroid/tree/pl) | Biblia Gdańska (1881) |
| 66 | Ranska, Belgia, Sveitsi, Kanada | [Ranska (Français)](https://github.com/mkoldaev/BibleAndroid/tree/fr) | `fr` | ~310 milj. | 1189 / 31 102 | [`fr`](https://github.com/mkoldaev/BibleAndroid/tree/fr) | Louis Segond (1910) |
| 67 | Romania, Moldova | [Romania (Română)](https://github.com/mkoldaev/BibleAndroid/tree/ro) | `ro` | ~24 milj. | 1189 / 31 375 | [`ro`](https://github.com/mkoldaev/BibleAndroid/tree/ro) | Dumitru Cornilescu |
| 68 | Ruanda, Uganda, Kongon demokraattinen tasavalta | [Ruanda (Ikinyarwanda)](https://github.com/mkoldaev/BibleAndroid/tree/rw) | `rw` | ~15 milj. | 1189 / 31 145 | [`rw`](https://github.com/mkoldaev/BibleAndroid/tree/rw) | Bibiliya Yera (2001) |
| 69 | Ruotsi, Suomi | [Ruotsi (Svenska)](https://github.com/mkoldaev/BibleAndroid/tree/sv) | `sv` | ~10.5 milj. | 1189 / 31 424 | [`sv`](https://github.com/mkoldaev/BibleAndroid/tree/sv) | Svenska 1917 |
| 70 | Saksa, Itävalta, Sveitsi | [Saksa (Deutsch)](https://github.com/mkoldaev/BibleAndroid/tree/de) | `de` | ~130 milj. | 1189 / 31 077 | [`de`](https://github.com/mkoldaev/BibleAndroid/tree/de) | Lutherbibel |
| 71 | Serbia, Montenegro, Bosnia ja Hertsegovina | [Serbia (Српски)](https://github.com/mkoldaev/BibleAndroid/tree/sr) | `sr` | ~9 milj. | 1189 / 31 375 | [`sr`](https://github.com/mkoldaev/BibleAndroid/tree/sr) | Даничић–Караџић |
| 72 | Slovakia | [Slovakki (Slovenčina)](https://github.com/mkoldaev/BibleAndroid/tree/sk) | `sk` | ~5.4 milj. | 1197 / 31 711 | [`sk`](https://github.com/mkoldaev/BibleAndroid/tree/sk) | Katolícky preklad SSV |
| 73 | Slovenia | [Sloveeni (Slovenščina)](https://github.com/mkoldaev/BibleAndroid/tree/sl) | `sl` | ~2.5 milj. | 1189 / 31 102 | [`sl`](https://github.com/mkoldaev/BibleAndroid/tree/sl) | Slovenski standardni prevod |
| 74 | Somalia, Etiopia, Djibouti | [Somali (Soomaali)](https://github.com/mkoldaev/BibleAndroid/tree/so) | `so` | ~22 milj. | 1189 / 31 103 | [`so`](https://github.com/mkoldaev/BibleAndroid/tree/so) | Kitaabka Quduuska ah (2018) |
| 75 | Sri Lanka | [Sinhala (සිංහල)](https://github.com/mkoldaev/BibleAndroid/tree/si) | `si` | ~17 milj. | 1189 / 31 102 | [`si`](https://github.com/mkoldaev/BibleAndroid/tree/si) | Sinhala NRSV |
| 76 | Suomi | **▶ Suomi** | `fi` | ~5.5 milj. | 1189 / 31 360 | [`fi`](https://github.com/mkoldaev/BibleAndroid/tree/fi) | Pyhä Raamattu (1933/1938) |
| 77 | Syyria, Irak, Libanon | [Syyria (ܣܘܪܝܝܐ)](https://github.com/mkoldaev/BibleAndroid/tree/syr) | `syr` | liturginen | 1199 / 33 546 | [`syr`](https://github.com/mkoldaev/BibleAndroid/tree/syr) | Peshitta |
| 78 | Tadžikistan | [Tadžikki (Тоҷикӣ)](https://github.com/mkoldaev/BibleAndroid/tree/tg) | `tg` | ~10 milj. | 1189 / 31 164 | [`tg`](https://github.com/mkoldaev/BibleAndroid/tree/tg) | Китоби Муқаддас (1992) |
| 79 | Tansania, Kenia, Uganda, Kongon demokraattinen tasavalta | [Swahili (Kiswahili)](https://github.com/mkoldaev/BibleAndroid/tree/sw) | `sw` | ~100 milj. | 1189 / 31 052 | [`sw`](https://github.com/mkoldaev/BibleAndroid/tree/sw) | Swahili Union Version (SUV) |
| 80 | Tanska, Grönlanti | [Tanska (Dansk)](https://github.com/mkoldaev/BibleAndroid/tree/da) | `da` | ~6 milj. | 1189 / 31 375 | [`da`](https://github.com/mkoldaev/BibleAndroid/tree/da) | Dansk Bibel (1931/1933) |
| 81 | Thaimaa | [Thai (ไทย)](https://github.com/mkoldaev/BibleAndroid/tree/th) | `th` | ~61 milj. | 1189 / 31 375 | [`th`](https://github.com/mkoldaev/BibleAndroid/tree/th) | Thai KJV |
| 82 | Turkki, Irak, Iran, Syyria | [Kurdi (Kurdî)](https://github.com/mkoldaev/BibleAndroid/tree/ku) | `ku` | ~30 milj. | 1189 / 31 103 | [`ku`](https://github.com/mkoldaev/BibleAndroid/tree/ku) | Kitêba Pîroz |
| 83 | Turkki, Kypros | [Turkki (Türkçe)](https://github.com/mkoldaev/BibleAndroid/tree/tr) | `tr` | ~88 milj. | 1189 / 29 688 | [`tr`](https://github.com/mkoldaev/BibleAndroid/tree/tr) | Kutsal Kitap (Yeni Çeviri) |
| 84 | Turkmenistan | [Turkmeeni (Türkmençe)](https://github.com/mkoldaev/BibleAndroid/tree/tk) | `tk` | ~7 milj. | 1189 / 30 540 | [`tk`](https://github.com/mkoldaev/BibleAndroid/tree/tk) | Mukaddes Kitap (2016) |
| 85 | Tšekki | [Tšekki (Čeština)](https://github.com/mkoldaev/BibleAndroid/tree/cs) | `cs` | ~10.7 milj. | 1189 / 31 353 | [`cs`](https://github.com/mkoldaev/BibleAndroid/tree/cs) | Bible kralická (BKR) |
| 86 | Ukraina | [Ukraina (Українська)](https://github.com/mkoldaev/BibleAndroid/tree/uk) | `uk` | ~35 milj. | 1190 / 31 171 | [`uk`](https://github.com/mkoldaev/BibleAndroid/tree/uk) | Переклад Івана Огієнка |
| 87 | Unkari | [Unkari (Magyar)](https://github.com/mkoldaev/BibleAndroid/tree/hu) | `hu` | ~13 milj. | 1189 / 31 340 | [`hu`](https://github.com/mkoldaev/BibleAndroid/tree/hu) | Károli Gáspár |
| 88 | Uusi-Seelanti | [Maori (Te Reo Māori)](https://github.com/mkoldaev/BibleAndroid/tree/mi) | `mi` | ~0.2 milj. | 1189 / 31 102 | [`mi`](https://github.com/mkoldaev/BibleAndroid/tree/mi) | Te Paipera Tapu |
| 89 | Uzbekistan, Afganistan | [Uzbekki (Oʻzbekcha)](https://github.com/mkoldaev/BibleAndroid/tree/uz) | `uz` | ~45 milj. | 1189 / 31 161 | [`uz`](https://github.com/mkoldaev/BibleAndroid/tree/uz) | Muqaddas Kitob (UZB) |
| 90 | Valko-Venäjä | [Valkovenäjä (Беларуская)](https://github.com/mkoldaev/BibleAndroid/tree/be) | `be` | ~6 milj. | 1190 / 31 151 | [`be`](https://github.com/mkoldaev/BibleAndroid/tree/be) | Пераклад Васіля Сёмухі |
| 91 | Vatikaani | [Latina](https://github.com/mkoldaev/BibleAndroid/tree/la) | `la` | liturginen | 1191 / 31 320 | [`la`](https://github.com/mkoldaev/BibleAndroid/tree/la) | Vulgata |
| 92 | Venäjä | [Baškiiri (Башҡортса)](https://github.com/mkoldaev/BibleAndroid/tree/ba) | `ba` | ~1.2 milj. | 1189 / 30 909 | [`ba`](https://github.com/mkoldaev/BibleAndroid/tree/ba) | Изге Яҙма (2023) |
| 93 | Venäjä | [Tšetšeeni (Нохчийн)](https://github.com/mkoldaev/BibleAndroid/tree/ce) | `ce` | ~1.5 milj. | 1189 / 31 160 | [`ce`](https://github.com/mkoldaev/BibleAndroid/tree/ce) | Делан Йозанаш |
| 94 | Venäjä, Valko-Venäjä, Kazakstan | [Venäjä (Русский)](https://github.com/mkoldaev/BibleAndroid/tree/ru) | `ru` | ~255 milj. | 1191 / 31 274 | [`ru`](https://github.com/mkoldaev/BibleAndroid/tree/ru) | Синодальный перевод |
| 95 | Venäjä, Valko-Venäjä, Ukraina, Serbia | [Kirkkoslaavi (Словѣ́ньскъ)](https://github.com/mkoldaev/BibleAndroid/tree/cu) | `cu` | liturginen | 1192 / 31 307 | [`cu`](https://github.com/mkoldaev/BibleAndroid/tree/cu) | Елизаветинская Библия (1757) |
| 96 | Venäjä | [Tataari (Татарча)](https://github.com/mkoldaev/BibleAndroid/tree/tt) | `tt` | ~5 milj. | 1189 / 31 078 | [`tt`](https://github.com/mkoldaev/BibleAndroid/tree/tt) | Изге Язма (2015) |
| 97 | Venäjä | [Tšuvassi (Чӑвашла)](https://github.com/mkoldaev/BibleAndroid/tree/cv) | `cv` | ~1 milj. | 1189 / 31 054 | [`cv`](https://github.com/mkoldaev/BibleAndroid/tree/cv) | Сӑваплӑ Ҫыру |
| 98 | Vietnam | [Vietnam (Tiếng Việt)](https://github.com/mkoldaev/BibleAndroid/tree/vi) | `vi` | ~86 milj. | 1189 / 31 375 | [`vi`](https://github.com/mkoldaev/BibleAndroid/tree/vi) | Bản Truyền Thống (1934) |
| 99 | Viro | [Viro (Eesti)](https://github.com/mkoldaev/BibleAndroid/tree/et) | `et` | ~1.1 milj. | 1189 / 31 458 | [`et`](https://github.com/mkoldaev/BibleAndroid/tree/et) | Eesti Piibel (1997) |
| 100 | Yhdysvallat, Iso-Britannia, Kanada, Australia | [Englanti (English)](https://github.com/mkoldaev/BibleAndroid/tree/en) | `en` | ~1 500 milj. | 1189 / 31 094 | [`en`](https://github.com/mkoldaev/BibleAndroid/tree/en) | King James Version (KJV) |
| 101 | Zimbabwe, Mosambik | [Šona (chiShona)](https://github.com/mkoldaev/BibleAndroid/tree/sn) | `sn` | ~14 milj. | 1189 / 31 104 | [`sn`](https://github.com/mkoldaev/BibleAndroid/tree/sn) | Bhaibheri Dzvene (1949) |
| 102 | Intia | [Marathi (मराठी)](https://github.com/mkoldaev/BibleAndroid/tree/mr) | `mr` | ~95 milj. | 1189 / 30 441 | [`mr`](https://github.com/mkoldaev/BibleAndroid/tree/mr) | Marathi OV (BSI) |
| 103 | Intia | [Hindi (हिन्दी)](https://github.com/mkoldaev/BibleAndroid/tree/hin) | `hin` | ~610 milj. | 1189 / 31 066 | [`hin`](https://github.com/mkoldaev/BibleAndroid/tree/hin) | Hindi OV (BSI) |
| 104 | Intia | [Assami (অসমীয়া)](https://github.com/mkoldaev/BibleAndroid/tree/as) | `as` | ~15 milj. | 1189 / 31 093 | [`as`](https://github.com/mkoldaev/BibleAndroid/tree/as) | Assamese OV (BSI) |
| 105 | Intia | [Gudžarati (ગુજરાતી)](https://github.com/mkoldaev/BibleAndroid/tree/gu) | `gu` | ~60 milj. | 1189 / 30 928 | [`gu`](https://github.com/mkoldaev/BibleAndroid/tree/gu) | Gujarati OV (BSI) |
| 106 | Intia | [Orija (ଓଡ଼ିଆ)](https://github.com/mkoldaev/BibleAndroid/tree/or) | `or` | ~35 milj. | 1189 / 31 102 | [`or`](https://github.com/mkoldaev/BibleAndroid/tree/or) | Odia OV (BSI) |
| 107 | Intia, Sri Lanka, Singapore | [Tamili (தமிழ்)](https://github.com/mkoldaev/BibleAndroid/tree/tam) | `tam` | ~85 milj. | 1189 / 31 303 | [`tam`](https://github.com/mkoldaev/BibleAndroid/tree/tam) | Tamil OV (BSI) |
| 108 | Intia | [Telugu (తెలుగు)](https://github.com/mkoldaev/BibleAndroid/tree/te) | `te` | ~95 milj. | 1189 / 31 100 | [`te`](https://github.com/mkoldaev/BibleAndroid/tree/te) | Telugu OV (BSI) |
| 109 | Intia | [Kannada (ಕನ್ನಡ)](https://github.com/mkoldaev/BibleAndroid/tree/kn) | `kn` | ~55 milj. | 1189 / 31 103 | [`kn`](https://github.com/mkoldaev/BibleAndroid/tree/kn) | Kannada BSI |
| 110 | Intia | [Malajalam (മലയാളം)](https://github.com/mkoldaev/BibleAndroid/tree/ml) | `ml` | ~38 milj. | 1189 / 31 098 | [`ml`](https://github.com/mkoldaev/BibleAndroid/tree/ml) | Satyavedapustakam (1910) |
