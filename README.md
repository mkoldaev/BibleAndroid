# Bībele (Android) — Latviešu (`lv`)

Bezsaistes Bībeles lietotne operētājsistēmai Android (Kotlin + Jetpack Compose + SQLite FTS5), veidota no BibleXML.

- **Valodas kods**: `lv`
- **Android pakotne**: `site.theholybible.lvbible`
- **Git zars**: [`lv`](https://github.com/mkoldaev/BibleAndroid/tree/lv)
- **Valstis**: Latvija
- **Runātāji**: ~1.8 milj.
- **Tulkojums**: Latviešu Bībele (1965)
- **Saturs**: **66 grāmatas**, **1188 nodaļas**, **31 146 panti**
- **Tīmekļa vietne**: [theholybible.site](https://theholybible.site)
- **Privātuma politika**: [theholybible.site/privacy.html](https://theholybible.site/privacy.html)

## Galvenās funkcijas

- Minimālistiska grāmatas saskarne: 4 tēmas (Automātiska, Papīrs `#FAF8F4`, Gaiša `#FFFFFF`, Tumša `#141414`), noklusējuma fonts `21 pt` (`14..40 pt`), Sans-Serif / Serif, grāmatzīmes, kopēšana un kopīgošana, precīza lasīšanas vietas saglabāšana, RTL atbalsts.
- Tūlītēja bezsaistes pilna teksta meklēšana (SQLite FTS5 + BM25): iepriekš izveidots indekss (`0 ms`), precīzas frāzes, prefiksi, diakritikas noņemšana, filtrs pēc grāmatas vai Derības.
- 100% bezsaistē un privāti: **0 atļauju** failā `AndroidManifest.xml`, Android 16 (`targetSdk = 36`, `minSdk = 24`), 16 KB page size, Edge-to-edge, AAB.

## Lasīšanas žesti

| Žests | Darbība |
|---|---|
| Vilkšana ar 1 pirkstu pa kreisi (`←`) | Nākamā nodaļa |
| Vilkšana ar 1 pirkstu pa labi (`→`) | Iepriekšējā nodaļa |
| Vilkšana ar 2 pirkstiem pa kreisi (`←`) | Nākamā grāmata |
| Vilkšana ar 2 pirkstiem pa labi (`→`) | Iepriekšējā grāmata |
| 2 pirkstu izplešana / savilkšana | Palielināt / samazināt fontu (`14..40 pt`) |

## Ātra būvēšana (Android)

Nepieciešams JDK 17, Android SDK (`platforms;android-36`, `build-tools;36.0.0`) un Python 3 ar `pillow`.

```bash
git clone -b lv --single-branch https://github.com/mkoldaev/BibleAndroid.git
cd BibleAndroid
./gradlew assembleRelease bundleRelease
```

## Pasaules pārklājuma karte (110 valodas)

![Pasaules pārklājuma karte (110 valodas)](./world_coverage_110.svg)

## Visas 110 projekta valodas (grupētas pa valstīm)

| # | Valsts | Valoda | Valodas kods | Runātāji | Nodaļas / Panti | Zars | Tulkojums |
|---:|---|---|---|---:|---:|---|---|
| 1 | Afganistāna, Pakistāna | [Puštu (پښتو)](https://github.com/mkoldaev/BibleAndroid/tree/ps) | `ps` | ~55 milj. | 1189 / 30 280 | [`ps`](https://github.com/mkoldaev/BibleAndroid/tree/ps) | Pashto Bible (2019) |
| 2 | Albānija, Kosova | [Albāņu (Shqip)](https://github.com/mkoldaev/BibleAndroid/tree/sq) | `sq` | ~7.5 milj. | 1189 / 31 375 | [`sq`](https://github.com/mkoldaev/BibleAndroid/tree/sq) | Bibla Shqip |
| 3 | Amerikas Savienotās Valstis, Apvienotā Karaliste, Kanāda, Austrālija | [Angļu (English)](https://github.com/mkoldaev/BibleAndroid/tree/en) | `en` | ~1 500 milj. | 1189 / 31 094 | [`en`](https://github.com/mkoldaev/BibleAndroid/tree/en) | King James Version (KJV) |
| 4 | Apvienotā Karaliste | [Velsiešu (Cymraeg)](https://github.com/mkoldaev/BibleAndroid/tree/cy) | `cy` | ~0.9 milj. | 1189 / 30 764 | [`cy`](https://github.com/mkoldaev/BibleAndroid/tree/cy) | Beibl Cymraeg (2015) |
| 5 | Apvienotā Karaliste | [Skotu gēlu (Gàidhlig)](https://github.com/mkoldaev/BibleAndroid/tree/gd) | `gd` | ~0.1 milj. | 1189 / 31 104 | [`gd`](https://github.com/mkoldaev/BibleAndroid/tree/gd) | Am Bìoball Gàidhlig |
| 6 | Armēnija | [Armēņu (Հայերեն)](https://github.com/mkoldaev/BibleAndroid/tree/hy) | `hy` | ~6 milj. | 1195 / 31 544 | [`hy`](https://github.com/mkoldaev/BibleAndroid/tree/hy) | Etchmiadzin (1994) |
| 7 | Azerbaidžāna | [Azerbaidžāņu (Azərbaycan)](https://github.com/mkoldaev/BibleAndroid/tree/az) | `az` | ~35 milj. | 1189 / 31 057 | [`az`](https://github.com/mkoldaev/BibleAndroid/tree/az) | Müqəddəs Kitab |
| 8 | Baltkrievija | [Baltkrievu (Беларуская)](https://github.com/mkoldaev/BibleAndroid/tree/be) | `be` | ~6 milj. | 1190 / 31 151 | [`be`](https://github.com/mkoldaev/BibleAndroid/tree/be) | Пераклад Васіля Сёмухі |
| 9 | Bangladeša, Indija | [Bengāļu (বাংলা)](https://github.com/mkoldaev/BibleAndroid/tree/bn) | `bn` | ~270 milj. | 1189 / 30 491 | [`bn`](https://github.com/mkoldaev/BibleAndroid/tree/bn) | Bengali ERV |
| 10 | Bosnija un Hercegovina | [Bosniešu (Bosanski)](https://github.com/mkoldaev/BibleAndroid/tree/bs) | `bs` | ~2.5 milj. | 1189 / 31 103 | [`bs`](https://github.com/mkoldaev/BibleAndroid/tree/bs) | Biblija (Bosanski) |
| 11 | Brazīlija, Portugāle, Angola, Mozambika | [Portugāļu (Português)](https://github.com/mkoldaev/BibleAndroid/tree/pt) | `pt` | ~265 milj. | 1189 / 31 100 | [`pt`](https://github.com/mkoldaev/BibleAndroid/tree/pt) | João Ferreira de Almeida |
| 12 | Bulgārija | [Bulgāru (Български)](https://github.com/mkoldaev/BibleAndroid/tree/bg) | `bg` | ~8 milj. | 1189 / 31 101 | [`bg`](https://github.com/mkoldaev/BibleAndroid/tree/bg) | Българска Библия (1940) |
| 13 | Dienvidkoreja, Ziemeļkoreja | [Korejiešu (한국어)](https://github.com/mkoldaev/BibleAndroid/tree/ko) | `ko` | ~82 milj. | 1189 / 31 287 | [`ko`](https://github.com/mkoldaev/BibleAndroid/tree/ko) | 개역한글판 (KRV 1961) |
| 14 | Dienvidāfrikas Republika, Namībija | [Afrikandu (Afrikaans)](https://github.com/mkoldaev/BibleAndroid/tree/af) | `af` | ~17 milj. | 1189 / 31 203 | [`af`](https://github.com/mkoldaev/BibleAndroid/tree/af) | Afrikaans 1933/1953 |
| 15 | Dienvidāfrikas Republika | [Khosu (isiXhosa)](https://github.com/mkoldaev/BibleAndroid/tree/xh) | `xh` | ~20 milj. | 1189 / 30 698 | [`xh`](https://github.com/mkoldaev/BibleAndroid/tree/xh) | IBhayibhile (1996) |
| 16 | Dienvidāfrikas Republika | [Zulu (isiZulu)](https://github.com/mkoldaev/BibleAndroid/tree/zu) | `zu` | ~28 milj. | 1189 / 31 103 | [`zu`](https://github.com/mkoldaev/BibleAndroid/tree/zu) | IBhayibheli Elingcwele (2020) |
| 17 | Dānija, Grenlande | [Dāņu (Dansk)](https://github.com/mkoldaev/BibleAndroid/tree/da) | `da` | ~6 milj. | 1189 / 31 375 | [`da`](https://github.com/mkoldaev/BibleAndroid/tree/da) | Dansk Bibel (1931/1933) |
| 18 | Eritreja, Etiopija | [Tigrinja (ትግርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/ti) | `ti` | ~9 milj. | 1189 / 30 740 | [`ti`](https://github.com/mkoldaev/BibleAndroid/tree/ti) | መጽሓፍ ቅዱስ (Tigrinya) |
| 19 | Etiopija, Kenija | [Oromu (Afaan Oromoo)](https://github.com/mkoldaev/BibleAndroid/tree/om) | `om` | ~40 milj. | 1189 / 31 068 | [`om`](https://github.com/mkoldaev/BibleAndroid/tree/om) | Macaafa Qulqulluu |
| 20 | Etiopija | [Amharu (አማርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/am) | `am` | ~57 milj. | 1189 / 30 356 | [`am`](https://github.com/mkoldaev/BibleAndroid/tree/am) | Haile Selassie 1962 |
| 21 | Filipīnas | [Sebuāņu (Cebuano)](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | `ceb` | ~25 milj. | 1189 / 31 102 | [`ceb`](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | Ang Biblia (PBS) |
| 22 | Filipīnas | [Filipīniešu (Tagalog)](https://github.com/mkoldaev/BibleAndroid/tree/tl) | `tl` | ~83 milj. | 1189 / 31 102 | [`tl`](https://github.com/mkoldaev/BibleAndroid/tree/tl) | Ang Dating Biblia (1905) |
| 23 | Francija, Beļģija, Šveice, Kanāda | [Franču (Français)](https://github.com/mkoldaev/BibleAndroid/tree/fr) | `fr` | ~310 milj. | 1189 / 31 102 | [`fr`](https://github.com/mkoldaev/BibleAndroid/tree/fr) | Louis Segond (1910) |
| 24 | Grieķija, Kipra | [Grieķu (Ελληνικά)](https://github.com/mkoldaev/BibleAndroid/tree/gr) | `gr` | ~13.5 milj. | 1189 / 31 102 | [`gr`](https://github.com/mkoldaev/BibleAndroid/tree/gr) | Vamvas |
| 25 | Gruzija | [Gruzīnu (ქართული)](https://github.com/mkoldaev/BibleAndroid/tree/ka) | `ka` | ~4 milj. | 1191 / 31 319 | [`ka`](https://github.com/mkoldaev/BibleAndroid/tree/ka) | Georgian Patriarchate |
| 26 | Haiti | [Haitiešu (Kreyòl)](https://github.com/mkoldaev/BibleAndroid/tree/ht) | `ht` | ~12 milj. | 1189 / 31 103 | [`ht`](https://github.com/mkoldaev/BibleAndroid/tree/ht) | Bib La (BSA) |
| 27 | Horvātija, Bosnija un Hercegovina | [Horvātu (Hrvatski)](https://github.com/mkoldaev/BibleAndroid/tree/hr) | `hr` | ~5.5 milj. | 1191 / 31 607 | [`hr`](https://github.com/mkoldaev/BibleAndroid/tree/hr) | Biblija (Hrvatski) |
| 28 | Igaunija | [Igauņu (Eesti)](https://github.com/mkoldaev/BibleAndroid/tree/et) | `et` | ~1.1 milj. | 1189 / 31 458 | [`et`](https://github.com/mkoldaev/BibleAndroid/tree/et) | Eesti Piibel (1997) |
| 29 | Indonēzija | [Indonēziešu (Bahasa Indonesia)](https://github.com/mkoldaev/BibleAndroid/tree/id) | `id` | ~200 milj. | 1189 / 31 172 | [`id`](https://github.com/mkoldaev/BibleAndroid/tree/id) | Alkitab Indonesia (TL) |
| 30 | Indonēzija | [Javiešu (Basa Jawa)](https://github.com/mkoldaev/BibleAndroid/tree/jv) | `jv` | ~80 milj. | 1189 / 31 172 | [`jv`](https://github.com/mkoldaev/BibleAndroid/tree/jv) | Kitab Suci (LAI) |
| 31 | Indonēzija | [Zundu (Basa Sunda)](https://github.com/mkoldaev/BibleAndroid/tree/su) | `su` | ~42 milj. | 1189 / 30 247 | [`su`](https://github.com/mkoldaev/BibleAndroid/tree/su) | Kitab Suci (LAI) |
| 32 | Irāna, Afganistāna | [Persiešu (فارسی)](https://github.com/mkoldaev/BibleAndroid/tree/fa) | `fa` | ~110 milj. | 1189 / 31 052 | [`fa`](https://github.com/mkoldaev/BibleAndroid/tree/fa) | Tarjumeh-ye Qadim |
| 33 | Islande | [Islandiešu (Íslenska)](https://github.com/mkoldaev/BibleAndroid/tree/is) | `is` | ~0.38 milj. | 1189 / 31 383 | [`is`](https://github.com/mkoldaev/BibleAndroid/tree/is) | Íslenska Biblían (1981) |
| 34 | Itālija, Šveice | [Itāļu (Italiano)](https://github.com/mkoldaev/BibleAndroid/tree/it) | `it` | ~68 milj. | 1189 / 31 102 | [`it`](https://github.com/mkoldaev/BibleAndroid/tree/it) | Riveduta / Diodati |
| 35 | Izraēla | [Ivrits (עברית)](https://github.com/mkoldaev/BibleAndroid/tree/heb) | `heb` | ~9.5 milj. | 1189 / 31 102 | [`heb`](https://github.com/mkoldaev/BibleAndroid/tree/heb) | Masoretic OT + NT |
| 36 | Japāna | [Japāņu (日本語)](https://github.com/mkoldaev/BibleAndroid/tree/jap) | `jap` | ~125 milj. | 1189 / 31 387 | [`jap`](https://github.com/mkoldaev/BibleAndroid/tree/jap) | 口語訳聖書 (Kougo-yaku) |
| 37 | Jaunzēlande | [Maoru (Te Reo Māori)](https://github.com/mkoldaev/BibleAndroid/tree/mi) | `mi` | ~0.2 milj. | 1189 / 31 102 | [`mi`](https://github.com/mkoldaev/BibleAndroid/tree/mi) | Te Paipera Tapu |
| 38 | Kambodža | [Khmeru (ភាសាខ្មែរ)](https://github.com/mkoldaev/BibleAndroid/tree/km) | `km` | ~18 milj. | 1189 / 31 102 | [`km`](https://github.com/mkoldaev/BibleAndroid/tree/km) | Khmer Standard Version (2005) |
| 39 | Kazahstāna | [Kazahu (Қазақша)](https://github.com/mkoldaev/BibleAndroid/tree/kk) | `kk` | ~16 milj. | 1189 / 31 062 | [`kk`](https://github.com/mkoldaev/BibleAndroid/tree/kk) | Киелі Кітап |
| 40 | Kirgizstāna | [Kirgīzu (Кыргызча)](https://github.com/mkoldaev/BibleAndroid/tree/ky) | `ky` | ~5 milj. | 1189 / 31 129 | [`ky`](https://github.com/mkoldaev/BibleAndroid/tree/ky) | Ыйык Китеп (2004) |
| 41 | Kongo (Kinšasa), Kongo (Brazavila) | [Lingala (Lingála)](https://github.com/mkoldaev/BibleAndroid/tree/ln) | `ln` | ~40 milj. | 1188 / 31 148 | [`ln`](https://github.com/mkoldaev/BibleAndroid/tree/ln) | Biblia Lingala (2020) |
| 42 | Krievija | [Baškīru (Башҡортса)](https://github.com/mkoldaev/BibleAndroid/tree/ba) | `ba` | ~1.2 milj. | 1189 / 30 909 | [`ba`](https://github.com/mkoldaev/BibleAndroid/tree/ba) | Изге Яҙма (2023) |
| 43 | Krievija | [Čečenu (Нохчийн)](https://github.com/mkoldaev/BibleAndroid/tree/ce) | `ce` | ~1.5 milj. | 1189 / 31 160 | [`ce`](https://github.com/mkoldaev/BibleAndroid/tree/ce) | Делан Йозанаш |
| 44 | Krievija, Baltkrievija, Kazahstāna | [Krievu (Русский)](https://github.com/mkoldaev/BibleAndroid/tree/ru) | `ru` | ~255 milj. | 1191 / 31 274 | [`ru`](https://github.com/mkoldaev/BibleAndroid/tree/ru) | Синодальный перевод |
| 45 | Krievija, Baltkrievija, Ukraina, Serbija | [Baznīcslāvu (Словѣ́ньскъ)](https://github.com/mkoldaev/BibleAndroid/tree/cu) | `cu` | liturģiska | 1192 / 31 307 | [`cu`](https://github.com/mkoldaev/BibleAndroid/tree/cu) | Елизаветинская Библия (1757) |
| 46 | Krievija | [Tatāru (Татарча)](https://github.com/mkoldaev/BibleAndroid/tree/tt) | `tt` | ~5 milj. | 1189 / 31 078 | [`tt`](https://github.com/mkoldaev/BibleAndroid/tree/tt) | Изге Язма (2015) |
| 47 | Krievija | [Čuvašu (Чӑвашла)](https://github.com/mkoldaev/BibleAndroid/tree/cv) | `cv` | ~1 milj. | 1189 / 31 054 | [`cv`](https://github.com/mkoldaev/BibleAndroid/tree/cv) | Сӑваплӑ Ҫыру |
| 48 | Laosa | [Laosiešu (ພາສາລາວ)](https://github.com/mkoldaev/BibleAndroid/tree/lo) | `lo` | ~7 milj. | 1189 / 30 468 | [`lo`](https://github.com/mkoldaev/BibleAndroid/tree/lo) | Lao Revised Version (2012) |
| 49 | Latvija | **▶ Latviešu** | `lv` | ~1.8 milj. | 1188 / 31 146 | [`lv`](https://github.com/mkoldaev/BibleAndroid/tree/lv) | Latviešu Bībele (1965) |
| 50 | Lietuva | [Lietuviešu (Lietuvių)](https://github.com/mkoldaev/BibleAndroid/tree/lt) | `lt` | ~3 milj. | 1189 / 31 374 | [`lt`](https://github.com/mkoldaev/BibleAndroid/tree/lt) | Lietuviška Biblija |
| 51 | Madagaskara | [Malagasu (Malagasy)](https://github.com/mkoldaev/BibleAndroid/tree/mg) | `mg` | ~25 milj. | 1188 / 30 951 | [`mg`](https://github.com/mkoldaev/BibleAndroid/tree/mg) | Ny Baiboly (1865) |
| 52 | Malaizija, Bruneja, Singapūra | [Malajiešu (Bahasa Melayu)](https://github.com/mkoldaev/BibleAndroid/tree/ms) | `ms` | ~30 milj. | 1189 / 31 074 | [`ms`](https://github.com/mkoldaev/BibleAndroid/tree/ms) | Alkitab Berita Baik (1996) |
| 53 | Malta | [Maltiešu (Malti)](https://github.com/mkoldaev/BibleAndroid/tree/mt) | `mt` | ~0.5 milj. | 1191 / 31 416 | [`mt`](https://github.com/mkoldaev/BibleAndroid/tree/mt) | Il-Bibbja (GBM) |
| 54 | Mjanma (Birma) | [Birmiešu (မြန်မာဘာသာ)](https://github.com/mkoldaev/BibleAndroid/tree/my) | `my` | ~43 milj. | 1189 / 29 046 | [`my`](https://github.com/mkoldaev/BibleAndroid/tree/my) | Judson Bible (1928) |
| 55 | Mongolija, Ķīna | [Mongoļu (Монгол)](https://github.com/mkoldaev/BibleAndroid/tree/mn) | `mn` | ~6 milj. | 1189 / 31 104 | [`mn`](https://github.com/mkoldaev/BibleAndroid/tree/mn) | Ариун Библи (2013) |
| 56 | Nepāla, Indija, Butāna | [Nepāliešu (नेपाली)](https://github.com/mkoldaev/BibleAndroid/tree/ne) | `ne` | ~25 milj. | 1189 / 30 548 | [`ne`](https://github.com/mkoldaev/BibleAndroid/tree/ne) | Nepali Bible (NBS) |
| 57 | Nigērija, Nigēra, Gana | [Hausu (Hausa)](https://github.com/mkoldaev/BibleAndroid/tree/ha) | `ha` | ~75 milj. | 1189 / 31 087 | [`ha`](https://github.com/mkoldaev/BibleAndroid/tree/ha) | Littafi Mai-tsarki (2013) |
| 58 | Nigērija | [Igbo](https://github.com/mkoldaev/BibleAndroid/tree/ig) | `ig` | ~30 milj. | 1189 / 31 103 | [`ig`](https://github.com/mkoldaev/BibleAndroid/tree/ig) | Baịbụl Nsọ (2006) |
| 59 | Nigērija, Benina, Togo | [Jorubu (Yorùbá)](https://github.com/mkoldaev/BibleAndroid/tree/yo) | `yo` | ~45 milj. | 1189 / 31 101 | [`yo`](https://github.com/mkoldaev/BibleAndroid/tree/yo) | Bíbélì Mímọ́ (2010) |
| 60 | Norvēģija | [Norvēģu (Norsk)](https://github.com/mkoldaev/BibleAndroid/tree/no) | `no` | ~5.5 milj. | 1189 / 31 836 | [`no`](https://github.com/mkoldaev/BibleAndroid/tree/no) | Det Norsk Bibelselskap (1930) |
| 61 | Nīderlande, Beļģija, Surinama | [Holandiešu (Nederlands)](https://github.com/mkoldaev/BibleAndroid/tree/du) | `du` | ~25 milj. | 1189 / 31 352 | [`du`](https://github.com/mkoldaev/BibleAndroid/tree/du) | Statenvertaling |
| 62 | Pakistāna, Indija | [Urdu (اردو)](https://github.com/mkoldaev/BibleAndroid/tree/ur) | `ur` | ~230 milj. | 1189 / 30 679 | [`ur`](https://github.com/mkoldaev/BibleAndroid/tree/ur) | Urdu Revised Version (OV) |
| 63 | Pakistāna, Indija | [Sindhu (سنڌي)](https://github.com/mkoldaev/BibleAndroid/tree/sd) | `sd` | ~35 milj. | 1189 / 31 103 | [`sd`](https://github.com/mkoldaev/BibleAndroid/tree/sd) | Sindhi Bible |
| 64 | Pakistāna, Indija | [Pandžabu (ਪੰਜਾਬੀ)](https://github.com/mkoldaev/BibleAndroid/tree/pa) | `pa` | ~120 milj. | 1189 / 31 104 | [`pa`](https://github.com/mkoldaev/BibleAndroid/tree/pa) | Punjabi IRV |
| 65 | Paragvaja, Argentīna | [Gvaranu (Avañe'ẽ)](https://github.com/mkoldaev/BibleAndroid/tree/gn) | `gn` | ~6.5 milj. | 1189 / 31 101 | [`gn`](https://github.com/mkoldaev/BibleAndroid/tree/gn) | Ñandejára Ñe'ẽ |
| 66 | Peru, Bolīvija, Ekvadora | [Kečvu (Runasimi)](https://github.com/mkoldaev/BibleAndroid/tree/qu) | `qu` | ~8 milj. | 1189 / 30 871 | [`qu`](https://github.com/mkoldaev/BibleAndroid/tree/qu) | Diospa Simin Qellqa (2010) |
| 67 | Polija | [Poļu (Polski)](https://github.com/mkoldaev/BibleAndroid/tree/pl) | `pl` | ~40 milj. | 1189 / 62 419 | [`pl`](https://github.com/mkoldaev/BibleAndroid/tree/pl) | Biblia Gdańska (1881) |
| 68 | Ruanda, Uganda, Kongo (Kinšasa) | [Kiņaruanda (Ikinyarwanda)](https://github.com/mkoldaev/BibleAndroid/tree/rw) | `rw` | ~15 milj. | 1189 / 31 145 | [`rw`](https://github.com/mkoldaev/BibleAndroid/tree/rw) | Bibiliya Yera (2001) |
| 69 | Rumānija, Moldova | [Rumāņu (Română)](https://github.com/mkoldaev/BibleAndroid/tree/ro) | `ro` | ~24 milj. | 1189 / 31 375 | [`ro`](https://github.com/mkoldaev/BibleAndroid/tree/ro) | Dumitru Cornilescu |
| 70 | Serbija, Melnkalne, Bosnija un Hercegovina | [Serbu (Српски)](https://github.com/mkoldaev/BibleAndroid/tree/sr) | `sr` | ~9 milj. | 1189 / 31 375 | [`sr`](https://github.com/mkoldaev/BibleAndroid/tree/sr) | Даничић–Караџић |
| 71 | Slovākija | [Slovāku (Slovenčina)](https://github.com/mkoldaev/BibleAndroid/tree/sk) | `sk` | ~5.4 milj. | 1197 / 31 711 | [`sk`](https://github.com/mkoldaev/BibleAndroid/tree/sk) | Katolícky preklad SSV |
| 72 | Slovēnija | [Slovēņu (Slovenščina)](https://github.com/mkoldaev/BibleAndroid/tree/sl) | `sl` | ~2.5 milj. | 1189 / 31 102 | [`sl`](https://github.com/mkoldaev/BibleAndroid/tree/sl) | Slovenski standardni prevod |
| 73 | Somija | [Somu (Suomi)](https://github.com/mkoldaev/BibleAndroid/tree/fi) | `fi` | ~5.5 milj. | 1189 / 31 360 | [`fi`](https://github.com/mkoldaev/BibleAndroid/tree/fi) | Pyhä Raamattu (1933/1938) |
| 74 | Somālija, Etiopija, Džibutija | [Somāļu (Soomaali)](https://github.com/mkoldaev/BibleAndroid/tree/so) | `so` | ~22 milj. | 1189 / 31 103 | [`so`](https://github.com/mkoldaev/BibleAndroid/tree/so) | Kitaabka Quduuska ah (2018) |
| 75 | Spānija, Andora | [Katalāņu (Català)](https://github.com/mkoldaev/BibleAndroid/tree/ca) | `ca` | ~10 milj. | 1189 / 31 012 | [`ca`](https://github.com/mkoldaev/BibleAndroid/tree/ca) | Bíblia Catalana Interconfessional |
| 76 | Spānija, Meksika, Argentīna, Kolumbija | [Spāņu (Español)](https://github.com/mkoldaev/BibleAndroid/tree/es) | `es` | ~560 milj. | 1189 / 31 056 | [`es`](https://github.com/mkoldaev/BibleAndroid/tree/es) | Reina-Valera |
| 77 | Spānija, Francija | [Basku (Euskara)](https://github.com/mkoldaev/BibleAndroid/tree/eu) | `eu` | ~0.8 milj. | 1189 / 30 846 | [`eu`](https://github.com/mkoldaev/BibleAndroid/tree/eu) | Elizen Arteko Biblia (2008) |
| 78 | Spānija | [Galisiešu (Galego)](https://github.com/mkoldaev/BibleAndroid/tree/gl) | `gl` | ~2.4 milj. | 1188 / 31 280 | [`gl`](https://github.com/mkoldaev/BibleAndroid/tree/gl) | A Biblia Galega (SEPT) |
| 79 | Starptautiska | [Esperanto](https://github.com/mkoldaev/BibleAndroid/tree/eo) | `eo` | ~2 milj. | 1189 / 31 102 | [`eo`](https://github.com/mkoldaev/BibleAndroid/tree/eo) | Londona Biblio (1926) |
| 80 | Sīrija, Irāka, Libāna | [Sīriešu (ܣܘܪܝܝܐ)](https://github.com/mkoldaev/BibleAndroid/tree/syr) | `syr` | liturģiska | 1199 / 33 546 | [`syr`](https://github.com/mkoldaev/BibleAndroid/tree/syr) | Peshitta |
| 81 | Tadžikistāna | [Tadžiku (Тоҷикӣ)](https://github.com/mkoldaev/BibleAndroid/tree/tg) | `tg` | ~10 milj. | 1189 / 31 164 | [`tg`](https://github.com/mkoldaev/BibleAndroid/tree/tg) | Китоби Муқаддас (1992) |
| 82 | Taizeme | [Taju (ไทย)](https://github.com/mkoldaev/BibleAndroid/tree/th) | `th` | ~61 milj. | 1189 / 31 375 | [`th`](https://github.com/mkoldaev/BibleAndroid/tree/th) | Thai KJV |
| 83 | Tanzānija, Kenija, Uganda, Kongo (Kinšasa) | [Svahili (Kiswahili)](https://github.com/mkoldaev/BibleAndroid/tree/sw) | `sw` | ~100 milj. | 1189 / 31 052 | [`sw`](https://github.com/mkoldaev/BibleAndroid/tree/sw) | Swahili Union Version (SUV) |
| 84 | Turcija, Irāka, Irāna, Sīrija | [Kurdu (Kurdî)](https://github.com/mkoldaev/BibleAndroid/tree/ku) | `ku` | ~30 milj. | 1189 / 31 103 | [`ku`](https://github.com/mkoldaev/BibleAndroid/tree/ku) | Kitêba Pîroz |
| 85 | Turcija, Kipra | [Turku (Türkçe)](https://github.com/mkoldaev/BibleAndroid/tree/tr) | `tr` | ~88 milj. | 1189 / 29 688 | [`tr`](https://github.com/mkoldaev/BibleAndroid/tree/tr) | Kutsal Kitap (Yeni Çeviri) |
| 86 | Turkmenistāna | [Turkmēņu (Türkmençe)](https://github.com/mkoldaev/BibleAndroid/tree/tk) | `tk` | ~7 milj. | 1189 / 30 540 | [`tk`](https://github.com/mkoldaev/BibleAndroid/tree/tk) | Mukaddes Kitap (2016) |
| 87 | Ukraina | [Ukraiņu (Українська)](https://github.com/mkoldaev/BibleAndroid/tree/uk) | `uk` | ~35 milj. | 1190 / 31 171 | [`uk`](https://github.com/mkoldaev/BibleAndroid/tree/uk) | Переклад Івана Огієнка |
| 88 | Ungārija | [Ungāru (Magyar)](https://github.com/mkoldaev/BibleAndroid/tree/hu) | `hu` | ~13 milj. | 1189 / 31 340 | [`hu`](https://github.com/mkoldaev/BibleAndroid/tree/hu) | Károli Gáspár |
| 89 | Uzbekistāna, Afganistāna | [Uzbeku (Oʻzbekcha)](https://github.com/mkoldaev/BibleAndroid/tree/uz) | `uz` | ~45 milj. | 1189 / 31 161 | [`uz`](https://github.com/mkoldaev/BibleAndroid/tree/uz) | Muqaddas Kitob (UZB) |
| 90 | Vatikāns | [Latīņu (Latina)](https://github.com/mkoldaev/BibleAndroid/tree/la) | `la` | liturģiska | 1191 / 31 320 | [`la`](https://github.com/mkoldaev/BibleAndroid/tree/la) | Vulgata |
| 91 | Vjetnama | [Vjetnamiešu (Tiếng Việt)](https://github.com/mkoldaev/BibleAndroid/tree/vi) | `vi` | ~86 milj. | 1189 / 31 375 | [`vi`](https://github.com/mkoldaev/BibleAndroid/tree/vi) | Bản Truyền Thống (1934) |
| 92 | Vācija, Austrija, Šveice | [Vācu (Deutsch)](https://github.com/mkoldaev/BibleAndroid/tree/de) | `de` | ~130 milj. | 1189 / 31 077 | [`de`](https://github.com/mkoldaev/BibleAndroid/tree/de) | Lutherbibel |
| 93 | Ziemeļmaķedonija | [Maķedoniešu (Македонски)](https://github.com/mkoldaev/BibleAndroid/tree/mk) | `mk` | ~2 milj. | 1189 / 31 373 | [`mk`](https://github.com/mkoldaev/BibleAndroid/tree/mk) | Македонска Библија |
| 94 | Zimbabve, Mozambika | [Šonu (chiShona)](https://github.com/mkoldaev/BibleAndroid/tree/sn) | `sn` | ~14 milj. | 1189 / 31 104 | [`sn`](https://github.com/mkoldaev/BibleAndroid/tree/sn) | Bhaibheri Dzvene (1949) |
| 95 | Zviedrija, Somija | [Zviedru (Svenska)](https://github.com/mkoldaev/BibleAndroid/tree/sv) | `sv` | ~10.5 milj. | 1189 / 31 424 | [`sv`](https://github.com/mkoldaev/BibleAndroid/tree/sv) | Svenska 1917 |
| 96 | Čehija | [Čehu (Čeština)](https://github.com/mkoldaev/BibleAndroid/tree/cs) | `cs` | ~10.7 milj. | 1189 / 31 353 | [`cs`](https://github.com/mkoldaev/BibleAndroid/tree/cs) | Bible kralická (BKR) |
| 97 | Ēģipte, Saūda Arābija, Irāka, Maroka | [Arābu (العربية)](https://github.com/mkoldaev/BibleAndroid/tree/ara) | `ara` | ~380 milj. | 1189 / 31 102 | [`ara`](https://github.com/mkoldaev/BibleAndroid/tree/ara) | Smith & Van Dyke |
| 98 | Īrija | [Īru (Gaeilge)](https://github.com/mkoldaev/BibleAndroid/tree/ga) | `ga` | ~1.8 milj. | 1189 / 31 102 | [`ga`](https://github.com/mkoldaev/BibleAndroid/tree/ga) | An Bíobla Naofa (1817) |
| 99 | Ķīna, Kazahstāna | [Uiguru (ئۇيغۇرچە)](https://github.com/mkoldaev/BibleAndroid/tree/ug) | `ug` | ~13 milj. | 1189 / 30 779 | [`ug`](https://github.com/mkoldaev/BibleAndroid/tree/ug) | Муқәддәс Китап |
| 100 | Ķīna, Taivāna, Singapūra | [Ķīniešu (中文)](https://github.com/mkoldaev/BibleAndroid/tree/zh) | `zh` | ~1 140 milj. | 1189 / 31 032 | [`zh`](https://github.com/mkoldaev/BibleAndroid/tree/zh) | 和合本 (CUV) |
| 101 | Šrilanka | [Singāļu (සිංහල)](https://github.com/mkoldaev/BibleAndroid/tree/si) | `si` | ~17 milj. | 1189 / 31 102 | [`si`](https://github.com/mkoldaev/BibleAndroid/tree/si) | Sinhala NRSV |
| 102 | Indija | [Marathu (मराठी)](https://github.com/mkoldaev/BibleAndroid/tree/mr) | `mr` | ~95 milj. | 1189 / 30 441 | [`mr`](https://github.com/mkoldaev/BibleAndroid/tree/mr) | Marathi OV (BSI) |
| 103 | Indija | [Hindi (हिन्दी)](https://github.com/mkoldaev/BibleAndroid/tree/hin) | `hin` | ~610 milj. | 1189 / 31 066 | [`hin`](https://github.com/mkoldaev/BibleAndroid/tree/hin) | Hindi OV (BSI) |
| 104 | Indija | [Asamiešu (অসমীয়া)](https://github.com/mkoldaev/BibleAndroid/tree/as) | `as` | ~15 milj. | 1189 / 31 093 | [`as`](https://github.com/mkoldaev/BibleAndroid/tree/as) | Assamese OV (BSI) |
| 105 | Indija | [Gudžaratu (ગુજરાતી)](https://github.com/mkoldaev/BibleAndroid/tree/gu) | `gu` | ~60 milj. | 1189 / 30 928 | [`gu`](https://github.com/mkoldaev/BibleAndroid/tree/gu) | Gujarati OV (BSI) |
| 106 | Indija | [Oriju (ଓଡ଼ିଆ)](https://github.com/mkoldaev/BibleAndroid/tree/or) | `or` | ~35 milj. | 1189 / 31 102 | [`or`](https://github.com/mkoldaev/BibleAndroid/tree/or) | Odia OV (BSI) |
| 107 | Indija, Šrilanka, Singapūra | [Tamilu (தமிழ்)](https://github.com/mkoldaev/BibleAndroid/tree/tam) | `tam` | ~85 milj. | 1189 / 31 303 | [`tam`](https://github.com/mkoldaev/BibleAndroid/tree/tam) | Tamil OV (BSI) |
| 108 | Indija | [Telugu (తెలుగు)](https://github.com/mkoldaev/BibleAndroid/tree/te) | `te` | ~95 milj. | 1189 / 31 100 | [`te`](https://github.com/mkoldaev/BibleAndroid/tree/te) | Telugu OV (BSI) |
| 109 | Indija | [Kannadu (ಕನ್ನಡ)](https://github.com/mkoldaev/BibleAndroid/tree/kn) | `kn` | ~55 milj. | 1189 / 31 103 | [`kn`](https://github.com/mkoldaev/BibleAndroid/tree/kn) | Kannada BSI |
| 110 | Indija | [Malajalu (മലയാളം)](https://github.com/mkoldaev/BibleAndroid/tree/ml) | `ml` | ~38 milj. | 1189 / 31 098 | [`ml`](https://github.com/mkoldaev/BibleAndroid/tree/ml) | Satyavedapustakam (1910) |
