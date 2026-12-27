# Sveto pismo (Android) — Slovenščina (`sl`)

Aplikacija Sveto pismo brez povezave za Android (Kotlin + Jetpack Compose + SQLite FTS5) iz BibleXML.

- **Koda jezika**: `sl`
- **Paket Android**: `site.theholybible.slbible`
- **Veja Git**: [`sl`](https://github.com/mkoldaev/BibleAndroid/tree/sl)
- **Države**: Slovenija
- **Govorci**: ~2.5 mio.
- **Prevod**: Slovenski standardni prevod
- **Vsebina**: **66 knjig**, **1189 poglavij**, **31 102 vrstic**
- **Spletna stran**: [theholybible.site](https://theholybible.site)
- **Politika zasebnosti**: [theholybible.site/privacy.html](https://theholybible.site/privacy.html)

## Ključne funkcije

- Minimalistični knjižni vmesnik: 4 teme (Samodejno, Papir `#FAF8F4`, Svetla `#FFFFFF`, Temna `#141414`), privzeta pisava `21 pt` (`14..40 pt`), Sans-Serif / Serif, zaznamki, kopiranje in deljenje, natančno shranjevanje mesta branja, podpora RTL.
- Takojšnje iskanje po celotnem besedilu brez povezave (SQLite FTS5 + BM25): vnaprej zgrajen indeks (`0 ms`), natančne fraze, predpone, filter po knjigi ali Zavezi.
- 100% brez povezave in zasebno: **0 dovoljenj** v `AndroidManifest.xml`, Android 16 (`targetSdk = 36`, `minSdk = 24`), 16 KB page size, Edge-to-edge, AAB.

## Geste pri branju

| Gesta | Dejanje |
|---|---|
| Poteg z 1 prstom v levo (`←`) | Naslednje poglavje |
| Poteg z 1 prstom v desno (`→`) | Prejšnje poglavje |
| Poteg z 2 prstoma v levo (`←`) | Naslednja knjiga |
| Poteg z 2 prstoma v desno (`→`) | Prejšnja knjiga |
| Razmik / stisk z 2 prstoma | Povečanje / zmanjšanje pisave (`14..40 pt`) |

## Hitra gradnja (Android)

Zahteva JDK 17, Android SDK (`platforms;android-36`, `build-tools;36.0.0`) in Python 3 s `pillow`.

```bash
git clone -b sl --single-branch https://github.com/mkoldaev/BibleAndroid.git
cd BibleAndroid
./gradlew assembleRelease bundleRelease
```

## Zemljevid svetovne pokritosti (110 jezikov)

![Zemljevid svetovne pokritosti (110 jezikov)](./world_coverage_110.svg)

## Vseh 110 jezikov projekta (razvrščeno po državah)

| # | Država | Jezik | Koda jezika | Govorci | Poglavja / Vrstice | Veja | Prevod |
|---:|---|---|---|---:|---:|---|---|
| 1 | Afganistan, Pakistan | [Paštunščina (پښتو)](https://github.com/mkoldaev/BibleAndroid/tree/ps) | `ps` | ~55 mio. | 1189 / 30 280 | [`ps`](https://github.com/mkoldaev/BibleAndroid/tree/ps) | Pashto Bible (2019) |
| 2 | Albanija, Kosovo | [Albanščina (Shqip)](https://github.com/mkoldaev/BibleAndroid/tree/sq) | `sq` | ~7.5 mio. | 1189 / 31 375 | [`sq`](https://github.com/mkoldaev/BibleAndroid/tree/sq) | Bibla Shqip |
| 3 | Armenija | [Armenščina (Հայերեն)](https://github.com/mkoldaev/BibleAndroid/tree/hy) | `hy` | ~6 mio. | 1195 / 31 544 | [`hy`](https://github.com/mkoldaev/BibleAndroid/tree/hy) | Etchmiadzin (1994) |
| 4 | Azerbajdžan | [Azerbajdžanščina (Azərbaycan)](https://github.com/mkoldaev/BibleAndroid/tree/az) | `az` | ~35 mio. | 1189 / 31 057 | [`az`](https://github.com/mkoldaev/BibleAndroid/tree/az) | Müqəddəs Kitab |
| 5 | Bangladeš, Indija | [Bengalščina (বাংলা)](https://github.com/mkoldaev/BibleAndroid/tree/bn) | `bn` | ~270 mio. | 1189 / 30 491 | [`bn`](https://github.com/mkoldaev/BibleAndroid/tree/bn) | Bengali ERV |
| 6 | Belorusija | [Beloruščina (Беларуская)](https://github.com/mkoldaev/BibleAndroid/tree/be) | `be` | ~6 mio. | 1190 / 31 151 | [`be`](https://github.com/mkoldaev/BibleAndroid/tree/be) | Пераклад Васіля Сёмухі |
| 7 | Bolgarija | [Bolgarščina (Български)](https://github.com/mkoldaev/BibleAndroid/tree/bg) | `bg` | ~8 mio. | 1189 / 31 101 | [`bg`](https://github.com/mkoldaev/BibleAndroid/tree/bg) | Българска Библия (1940) |
| 8 | Bosna in Hercegovina | [Bosanščina (Bosanski)](https://github.com/mkoldaev/BibleAndroid/tree/bs) | `bs` | ~2.5 mio. | 1189 / 31 103 | [`bs`](https://github.com/mkoldaev/BibleAndroid/tree/bs) | Biblija (Bosanski) |
| 9 | Brazilija, Portugalska, Angola, Mozambik | [Portugalščina (Português)](https://github.com/mkoldaev/BibleAndroid/tree/pt) | `pt` | ~265 mio. | 1189 / 31 100 | [`pt`](https://github.com/mkoldaev/BibleAndroid/tree/pt) | João Ferreira de Almeida |
| 10 | Danska, Grenlandija | [Danščina (Dansk)](https://github.com/mkoldaev/BibleAndroid/tree/da) | `da` | ~6 mio. | 1189 / 31 375 | [`da`](https://github.com/mkoldaev/BibleAndroid/tree/da) | Dansk Bibel (1931/1933) |
| 11 | Demokratična republika Kongo, Kongo - Brazzaville | [Lingala (Lingála)](https://github.com/mkoldaev/BibleAndroid/tree/ln) | `ln` | ~40 mio. | 1188 / 31 148 | [`ln`](https://github.com/mkoldaev/BibleAndroid/tree/ln) | Biblia Lingala (2020) |
| 12 | Egipt, Saudova Arabija, Irak, Maroko | [Arabščina (العربية)](https://github.com/mkoldaev/BibleAndroid/tree/ara) | `ara` | ~380 mio. | 1189 / 31 102 | [`ara`](https://github.com/mkoldaev/BibleAndroid/tree/ara) | Smith & Van Dyke |
| 13 | Eritreja, Etiopija | [Tigrajščina (ትግርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/ti) | `ti` | ~9 mio. | 1189 / 30 740 | [`ti`](https://github.com/mkoldaev/BibleAndroid/tree/ti) | መጽሓፍ ቅዱስ (Tigrinya) |
| 14 | Estonija | [Estonščina (Eesti)](https://github.com/mkoldaev/BibleAndroid/tree/et) | `et` | ~1.1 mio. | 1189 / 31 458 | [`et`](https://github.com/mkoldaev/BibleAndroid/tree/et) | Eesti Piibel (1997) |
| 15 | Etiopija, Kenija | [Oromo (Afaan Oromoo)](https://github.com/mkoldaev/BibleAndroid/tree/om) | `om` | ~40 mio. | 1189 / 31 068 | [`om`](https://github.com/mkoldaev/BibleAndroid/tree/om) | Macaafa Qulqulluu |
| 16 | Etiopija | [Amharščina (አማርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/am) | `am` | ~57 mio. | 1189 / 30 356 | [`am`](https://github.com/mkoldaev/BibleAndroid/tree/am) | Haile Selassie 1962 |
| 17 | Filipini | [Sebuanščina (Cebuano)](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | `ceb` | ~25 mio. | 1189 / 31 102 | [`ceb`](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | Ang Biblia (PBS) |
| 18 | Filipini | [Filipinščina (Tagalog)](https://github.com/mkoldaev/BibleAndroid/tree/tl) | `tl` | ~83 mio. | 1189 / 31 102 | [`tl`](https://github.com/mkoldaev/BibleAndroid/tree/tl) | Ang Dating Biblia (1905) |
| 19 | Finska | [Finščina (Suomi)](https://github.com/mkoldaev/BibleAndroid/tree/fi) | `fi` | ~5.5 mio. | 1189 / 31 360 | [`fi`](https://github.com/mkoldaev/BibleAndroid/tree/fi) | Pyhä Raamattu (1933/1938) |
| 20 | Francija, Belgija, Švica, Kanada | [Francoščina (Français)](https://github.com/mkoldaev/BibleAndroid/tree/fr) | `fr` | ~310 mio. | 1189 / 31 102 | [`fr`](https://github.com/mkoldaev/BibleAndroid/tree/fr) | Louis Segond (1910) |
| 21 | Gruzija | [Gruzijščina (ქართული)](https://github.com/mkoldaev/BibleAndroid/tree/ka) | `ka` | ~4 mio. | 1191 / 31 319 | [`ka`](https://github.com/mkoldaev/BibleAndroid/tree/ka) | Georgian Patriarchate |
| 22 | Grčija, Ciper | [Grščina (Ελληνικά)](https://github.com/mkoldaev/BibleAndroid/tree/gr) | `gr` | ~13.5 mio. | 1189 / 31 102 | [`gr`](https://github.com/mkoldaev/BibleAndroid/tree/gr) | Vamvas |
| 23 | Haiti | [Haitijska kreolščina (Kreyòl)](https://github.com/mkoldaev/BibleAndroid/tree/ht) | `ht` | ~12 mio. | 1189 / 31 103 | [`ht`](https://github.com/mkoldaev/BibleAndroid/tree/ht) | Bib La (BSA) |
| 24 | Hrvaška, Bosna in Hercegovina | [Hrvaščina (Hrvatski)](https://github.com/mkoldaev/BibleAndroid/tree/hr) | `hr` | ~5.5 mio. | 1191 / 31 607 | [`hr`](https://github.com/mkoldaev/BibleAndroid/tree/hr) | Biblija (Hrvatski) |
| 25 | Indonezija | [Indonezijščina (Bahasa Indonesia)](https://github.com/mkoldaev/BibleAndroid/tree/id) | `id` | ~200 mio. | 1189 / 31 172 | [`id`](https://github.com/mkoldaev/BibleAndroid/tree/id) | Alkitab Indonesia (TL) |
| 26 | Indonezija | [Javanščina (Basa Jawa)](https://github.com/mkoldaev/BibleAndroid/tree/jv) | `jv` | ~80 mio. | 1189 / 31 172 | [`jv`](https://github.com/mkoldaev/BibleAndroid/tree/jv) | Kitab Suci (LAI) |
| 27 | Indonezija | [Sundanščina (Basa Sunda)](https://github.com/mkoldaev/BibleAndroid/tree/su) | `su` | ~42 mio. | 1189 / 30 247 | [`su`](https://github.com/mkoldaev/BibleAndroid/tree/su) | Kitab Suci (LAI) |
| 28 | Iran, Afganistan | [Perzijščina (فارسی)](https://github.com/mkoldaev/BibleAndroid/tree/fa) | `fa` | ~110 mio. | 1189 / 31 052 | [`fa`](https://github.com/mkoldaev/BibleAndroid/tree/fa) | Tarjumeh-ye Qadim |
| 29 | Irska | [Irščina (Gaeilge)](https://github.com/mkoldaev/BibleAndroid/tree/ga) | `ga` | ~1.8 mio. | 1189 / 31 102 | [`ga`](https://github.com/mkoldaev/BibleAndroid/tree/ga) | An Bíobla Naofa (1817) |
| 30 | Islandija | [Islandščina (Íslenska)](https://github.com/mkoldaev/BibleAndroid/tree/is) | `is` | ~0.38 mio. | 1189 / 31 383 | [`is`](https://github.com/mkoldaev/BibleAndroid/tree/is) | Íslenska Biblían (1981) |
| 31 | Italija, Švica | [Italijanščina (Italiano)](https://github.com/mkoldaev/BibleAndroid/tree/it) | `it` | ~68 mio. | 1189 / 31 102 | [`it`](https://github.com/mkoldaev/BibleAndroid/tree/it) | Riveduta / Diodati |
| 32 | Izrael | [Hebrejščina (עברית)](https://github.com/mkoldaev/BibleAndroid/tree/heb) | `heb` | ~9.5 mio. | 1189 / 31 102 | [`heb`](https://github.com/mkoldaev/BibleAndroid/tree/heb) | Masoretic OT + NT |
| 33 | Japonska | [Japonščina (日本語)](https://github.com/mkoldaev/BibleAndroid/tree/jap) | `jap` | ~125 mio. | 1189 / 31 387 | [`jap`](https://github.com/mkoldaev/BibleAndroid/tree/jap) | 口語訳聖書 (Kougo-yaku) |
| 34 | Južna Koreja, Severna Koreja | [Korejščina (한국어)](https://github.com/mkoldaev/BibleAndroid/tree/ko) | `ko` | ~82 mio. | 1189 / 31 287 | [`ko`](https://github.com/mkoldaev/BibleAndroid/tree/ko) | 개역한글판 (KRV 1961) |
| 35 | Južnoafriška republika, Namibija | [Afrikanščina (Afrikaans)](https://github.com/mkoldaev/BibleAndroid/tree/af) | `af` | ~17 mio. | 1189 / 31 203 | [`af`](https://github.com/mkoldaev/BibleAndroid/tree/af) | Afrikaans 1933/1953 |
| 36 | Južnoafriška republika | [Koščina (isiXhosa)](https://github.com/mkoldaev/BibleAndroid/tree/xh) | `xh` | ~20 mio. | 1189 / 30 698 | [`xh`](https://github.com/mkoldaev/BibleAndroid/tree/xh) | IBhayibhile (1996) |
| 37 | Južnoafriška republika | [Zulujščina (isiZulu)](https://github.com/mkoldaev/BibleAndroid/tree/zu) | `zu` | ~28 mio. | 1189 / 31 103 | [`zu`](https://github.com/mkoldaev/BibleAndroid/tree/zu) | IBhayibheli Elingcwele (2020) |
| 38 | Kambodža | [Kmerščina (ភាសាខ្មែរ)](https://github.com/mkoldaev/BibleAndroid/tree/km) | `km` | ~18 mio. | 1189 / 31 102 | [`km`](https://github.com/mkoldaev/BibleAndroid/tree/km) | Khmer Standard Version (2005) |
| 39 | Kazahstan | [Kazaščina (Қазақша)](https://github.com/mkoldaev/BibleAndroid/tree/kk) | `kk` | ~16 mio. | 1189 / 31 062 | [`kk`](https://github.com/mkoldaev/BibleAndroid/tree/kk) | Киелі Кітап |
| 40 | Kirgizistan | [Kirgiščina (Кыргызча)](https://github.com/mkoldaev/BibleAndroid/tree/ky) | `ky` | ~5 mio. | 1189 / 31 129 | [`ky`](https://github.com/mkoldaev/BibleAndroid/tree/ky) | Ыйык Китеп (2004) |
| 41 | Kitajska, Kazahstan | [Ujgurščina (ئۇيغۇرچە)](https://github.com/mkoldaev/BibleAndroid/tree/ug) | `ug` | ~13 mio. | 1189 / 30 779 | [`ug`](https://github.com/mkoldaev/BibleAndroid/tree/ug) | Муқәддәс Китап |
| 42 | Kitajska, Tajvan, Singapur | [Kitajščina (中文)](https://github.com/mkoldaev/BibleAndroid/tree/zh) | `zh` | ~1 140 mio. | 1189 / 31 032 | [`zh`](https://github.com/mkoldaev/BibleAndroid/tree/zh) | 和合本 (CUV) |
| 43 | Laos | [Laoščina (ພາສາລາວ)](https://github.com/mkoldaev/BibleAndroid/tree/lo) | `lo` | ~7 mio. | 1189 / 30 468 | [`lo`](https://github.com/mkoldaev/BibleAndroid/tree/lo) | Lao Revised Version (2012) |
| 44 | Latvija | [Latvijščina (Latviešu)](https://github.com/mkoldaev/BibleAndroid/tree/lv) | `lv` | ~1.8 mio. | 1188 / 31 146 | [`lv`](https://github.com/mkoldaev/BibleAndroid/tree/lv) | Latviešu Bībele (1965) |
| 45 | Litva | [Litovščina (Lietuvių)](https://github.com/mkoldaev/BibleAndroid/tree/lt) | `lt` | ~3 mio. | 1189 / 31 374 | [`lt`](https://github.com/mkoldaev/BibleAndroid/tree/lt) | Lietuviška Biblija |
| 46 | Madagaskar | [Malgaščina (Malagasy)](https://github.com/mkoldaev/BibleAndroid/tree/mg) | `mg` | ~25 mio. | 1188 / 30 951 | [`mg`](https://github.com/mkoldaev/BibleAndroid/tree/mg) | Ny Baiboly (1865) |
| 47 | Madžarska | [Madžarščina (Magyar)](https://github.com/mkoldaev/BibleAndroid/tree/hu) | `hu` | ~13 mio. | 1189 / 31 340 | [`hu`](https://github.com/mkoldaev/BibleAndroid/tree/hu) | Károli Gáspár |
| 48 | Malezija, Brunej, Singapur | [Malajščina (Bahasa Melayu)](https://github.com/mkoldaev/BibleAndroid/tree/ms) | `ms` | ~30 mio. | 1189 / 31 074 | [`ms`](https://github.com/mkoldaev/BibleAndroid/tree/ms) | Alkitab Berita Baik (1996) |
| 49 | Malta | [Malteščina (Malti)](https://github.com/mkoldaev/BibleAndroid/tree/mt) | `mt` | ~0.5 mio. | 1191 / 31 416 | [`mt`](https://github.com/mkoldaev/BibleAndroid/tree/mt) | Il-Bibbja (GBM) |
| 50 | Mednarodni | [Esperanto](https://github.com/mkoldaev/BibleAndroid/tree/eo) | `eo` | ~2 mio. | 1189 / 31 102 | [`eo`](https://github.com/mkoldaev/BibleAndroid/tree/eo) | Londona Biblio (1926) |
| 51 | Mjanmar (Burma) | [Burmanščina (မြန်မာဘာသာ)](https://github.com/mkoldaev/BibleAndroid/tree/my) | `my` | ~43 mio. | 1189 / 29 046 | [`my`](https://github.com/mkoldaev/BibleAndroid/tree/my) | Judson Bible (1928) |
| 52 | Mongolija, Kitajska | [Mongolščina (Монгол)](https://github.com/mkoldaev/BibleAndroid/tree/mn) | `mn` | ~6 mio. | 1189 / 31 104 | [`mn`](https://github.com/mkoldaev/BibleAndroid/tree/mn) | Ариун Библи (2013) |
| 53 | Nemčija, Avstrija, Švica | [Nemščina (Deutsch)](https://github.com/mkoldaev/BibleAndroid/tree/de) | `de` | ~130 mio. | 1189 / 31 077 | [`de`](https://github.com/mkoldaev/BibleAndroid/tree/de) | Lutherbibel |
| 54 | Nepal, Indija, Butan | [Nepalščina (नेपाली)](https://github.com/mkoldaev/BibleAndroid/tree/ne) | `ne` | ~25 mio. | 1189 / 30 548 | [`ne`](https://github.com/mkoldaev/BibleAndroid/tree/ne) | Nepali Bible (NBS) |
| 55 | Nigerija, Niger, Gana | [Havščina (Hausa)](https://github.com/mkoldaev/BibleAndroid/tree/ha) | `ha` | ~75 mio. | 1189 / 31 087 | [`ha`](https://github.com/mkoldaev/BibleAndroid/tree/ha) | Littafi Mai-tsarki (2013) |
| 56 | Nigerija | [Igboščina (Igbo)](https://github.com/mkoldaev/BibleAndroid/tree/ig) | `ig` | ~30 mio. | 1189 / 31 103 | [`ig`](https://github.com/mkoldaev/BibleAndroid/tree/ig) | Baịbụl Nsọ (2006) |
| 57 | Nigerija, Benin, Togo | [Jorubščina (Yorùbá)](https://github.com/mkoldaev/BibleAndroid/tree/yo) | `yo` | ~45 mio. | 1189 / 31 101 | [`yo`](https://github.com/mkoldaev/BibleAndroid/tree/yo) | Bíbélì Mímọ́ (2010) |
| 58 | Nizozemska, Belgija, Surinam | [Nizozemščina (Nederlands)](https://github.com/mkoldaev/BibleAndroid/tree/du) | `du` | ~25 mio. | 1189 / 31 352 | [`du`](https://github.com/mkoldaev/BibleAndroid/tree/du) | Statenvertaling |
| 59 | Norveška | [Norveščina (Norsk)](https://github.com/mkoldaev/BibleAndroid/tree/no) | `no` | ~5.5 mio. | 1189 / 31 836 | [`no`](https://github.com/mkoldaev/BibleAndroid/tree/no) | Det Norsk Bibelselskap (1930) |
| 60 | Nova Zelandija | [Maorščina (Te Reo Māori)](https://github.com/mkoldaev/BibleAndroid/tree/mi) | `mi` | ~0.2 mio. | 1189 / 31 102 | [`mi`](https://github.com/mkoldaev/BibleAndroid/tree/mi) | Te Paipera Tapu |
| 61 | Pakistan, Indija | [Urdujščina (اردو)](https://github.com/mkoldaev/BibleAndroid/tree/ur) | `ur` | ~230 mio. | 1189 / 30 679 | [`ur`](https://github.com/mkoldaev/BibleAndroid/tree/ur) | Urdu Revised Version (OV) |
| 62 | Pakistan, Indija | [Sindščina (سنڌي)](https://github.com/mkoldaev/BibleAndroid/tree/sd) | `sd` | ~35 mio. | 1189 / 31 103 | [`sd`](https://github.com/mkoldaev/BibleAndroid/tree/sd) | Sindhi Bible |
| 63 | Pakistan, Indija | [Pandžabščina (ਪੰਜਾਬੀ)](https://github.com/mkoldaev/BibleAndroid/tree/pa) | `pa` | ~120 mio. | 1189 / 31 104 | [`pa`](https://github.com/mkoldaev/BibleAndroid/tree/pa) | Punjabi IRV |
| 64 | Paragvaj, Argentina | [Gvaranijščina (Avañe'ẽ)](https://github.com/mkoldaev/BibleAndroid/tree/gn) | `gn` | ~6.5 mio. | 1189 / 31 101 | [`gn`](https://github.com/mkoldaev/BibleAndroid/tree/gn) | Ñandejára Ñe'ẽ |
| 65 | Peru, Bolivija, Ekvador | [Kečuanščina (Runasimi)](https://github.com/mkoldaev/BibleAndroid/tree/qu) | `qu` | ~8 mio. | 1189 / 30 871 | [`qu`](https://github.com/mkoldaev/BibleAndroid/tree/qu) | Diospa Simin Qellqa (2010) |
| 66 | Poljska | [Poljščina (Polski)](https://github.com/mkoldaev/BibleAndroid/tree/pl) | `pl` | ~40 mio. | 1189 / 62 419 | [`pl`](https://github.com/mkoldaev/BibleAndroid/tree/pl) | Biblia Gdańska (1881) |
| 67 | Romunija, Moldavija | [Romunščina (Română)](https://github.com/mkoldaev/BibleAndroid/tree/ro) | `ro` | ~24 mio. | 1189 / 31 375 | [`ro`](https://github.com/mkoldaev/BibleAndroid/tree/ro) | Dumitru Cornilescu |
| 68 | Ruanda, Uganda, Demokratična republika Kongo | [Ruandščina (Ikinyarwanda)](https://github.com/mkoldaev/BibleAndroid/tree/rw) | `rw` | ~15 mio. | 1189 / 31 145 | [`rw`](https://github.com/mkoldaev/BibleAndroid/tree/rw) | Bibiliya Yera (2001) |
| 69 | Rusija | [Baškirščina (Башҡортса)](https://github.com/mkoldaev/BibleAndroid/tree/ba) | `ba` | ~1.2 mio. | 1189 / 30 909 | [`ba`](https://github.com/mkoldaev/BibleAndroid/tree/ba) | Изге Яҙма (2023) |
| 70 | Rusija | [Čečenščina (Нохчийн)](https://github.com/mkoldaev/BibleAndroid/tree/ce) | `ce` | ~1.5 mio. | 1189 / 31 160 | [`ce`](https://github.com/mkoldaev/BibleAndroid/tree/ce) | Делан Йозанаш |
| 71 | Rusija, Belorusija, Kazahstan | [Ruščina (Русский)](https://github.com/mkoldaev/BibleAndroid/tree/ru) | `ru` | ~255 mio. | 1191 / 31 274 | [`ru`](https://github.com/mkoldaev/BibleAndroid/tree/ru) | Синодальный перевод |
| 72 | Rusija, Belorusija, Ukrajina, Srbija | [Stara cerkvena slovanščina (Словѣ́ньскъ)](https://github.com/mkoldaev/BibleAndroid/tree/cu) | `cu` | liturgični | 1192 / 31 307 | [`cu`](https://github.com/mkoldaev/BibleAndroid/tree/cu) | Елизаветинская Библия (1757) |
| 73 | Rusija | [Tatarščina (Татарча)](https://github.com/mkoldaev/BibleAndroid/tree/tt) | `tt` | ~5 mio. | 1189 / 31 078 | [`tt`](https://github.com/mkoldaev/BibleAndroid/tree/tt) | Изге Язма (2015) |
| 74 | Rusija | [Čuvaščina (Чӑвашла)](https://github.com/mkoldaev/BibleAndroid/tree/cv) | `cv` | ~1 mio. | 1189 / 31 054 | [`cv`](https://github.com/mkoldaev/BibleAndroid/tree/cv) | Сӑваплӑ Ҫыру |
| 75 | Severna Makedonija | [Makedonščina (Македонски)](https://github.com/mkoldaev/BibleAndroid/tree/mk) | `mk` | ~2 mio. | 1189 / 31 373 | [`mk`](https://github.com/mkoldaev/BibleAndroid/tree/mk) | Македонска Библија |
| 76 | Sirija, Irak, Libanon | [Sirščina (ܣܘܪܝܝܐ)](https://github.com/mkoldaev/BibleAndroid/tree/syr) | `syr` | liturgični | 1199 / 33 546 | [`syr`](https://github.com/mkoldaev/BibleAndroid/tree/syr) | Peshitta |
| 77 | Slovaška | [Slovaščina (Slovenčina)](https://github.com/mkoldaev/BibleAndroid/tree/sk) | `sk` | ~5.4 mio. | 1197 / 31 711 | [`sk`](https://github.com/mkoldaev/BibleAndroid/tree/sk) | Katolícky preklad SSV |
| 78 | Slovenija | **▶ Slovenščina** | `sl` | ~2.5 mio. | 1189 / 31 102 | [`sl`](https://github.com/mkoldaev/BibleAndroid/tree/sl) | Slovenski standardni prevod |
| 79 | Somalija, Etiopija, Džibuti | [Somalščina (Soomaali)](https://github.com/mkoldaev/BibleAndroid/tree/so) | `so` | ~22 mio. | 1189 / 31 103 | [`so`](https://github.com/mkoldaev/BibleAndroid/tree/so) | Kitaabka Quduuska ah (2018) |
| 80 | Srbija, Črna gora, Bosna in Hercegovina | [Srbščina (Српски)](https://github.com/mkoldaev/BibleAndroid/tree/sr) | `sr` | ~9 mio. | 1189 / 31 375 | [`sr`](https://github.com/mkoldaev/BibleAndroid/tree/sr) | Даничић–Караџић |
| 81 | Tadžikistan | [Tadžiščina (Тоҷикӣ)](https://github.com/mkoldaev/BibleAndroid/tree/tg) | `tg` | ~10 mio. | 1189 / 31 164 | [`tg`](https://github.com/mkoldaev/BibleAndroid/tree/tg) | Китоби Муқаддас (1992) |
| 82 | Tajska | [Tajščina (ไทย)](https://github.com/mkoldaev/BibleAndroid/tree/th) | `th` | ~61 mio. | 1189 / 31 375 | [`th`](https://github.com/mkoldaev/BibleAndroid/tree/th) | Thai KJV |
| 83 | Tanzanija, Kenija, Uganda, Demokratična republika Kongo | [Svahili (Kiswahili)](https://github.com/mkoldaev/BibleAndroid/tree/sw) | `sw` | ~100 mio. | 1189 / 31 052 | [`sw`](https://github.com/mkoldaev/BibleAndroid/tree/sw) | Swahili Union Version (SUV) |
| 84 | Turkmenistan | [Turkmenščina (Türkmençe)](https://github.com/mkoldaev/BibleAndroid/tree/tk) | `tk` | ~7 mio. | 1189 / 30 540 | [`tk`](https://github.com/mkoldaev/BibleAndroid/tree/tk) | Mukaddes Kitap (2016) |
| 85 | Turčija, Irak, Iran, Sirija | [Kurdščina (Kurdî)](https://github.com/mkoldaev/BibleAndroid/tree/ku) | `ku` | ~30 mio. | 1189 / 31 103 | [`ku`](https://github.com/mkoldaev/BibleAndroid/tree/ku) | Kitêba Pîroz |
| 86 | Turčija, Ciper | [Turščina (Türkçe)](https://github.com/mkoldaev/BibleAndroid/tree/tr) | `tr` | ~88 mio. | 1189 / 29 688 | [`tr`](https://github.com/mkoldaev/BibleAndroid/tree/tr) | Kutsal Kitap (Yeni Çeviri) |
| 87 | Ukrajina | [Ukrajinščina (Українська)](https://github.com/mkoldaev/BibleAndroid/tree/uk) | `uk` | ~35 mio. | 1190 / 31 171 | [`uk`](https://github.com/mkoldaev/BibleAndroid/tree/uk) | Переклад Івана Огієнка |
| 88 | Uzbekistan, Afganistan | [Uzbeščina (Oʻzbekcha)](https://github.com/mkoldaev/BibleAndroid/tree/uz) | `uz` | ~45 mio. | 1189 / 31 161 | [`uz`](https://github.com/mkoldaev/BibleAndroid/tree/uz) | Muqaddas Kitob (UZB) |
| 89 | Vatikan | [Latinščina (Latina)](https://github.com/mkoldaev/BibleAndroid/tree/la) | `la` | liturgični | 1191 / 31 320 | [`la`](https://github.com/mkoldaev/BibleAndroid/tree/la) | Vulgata |
| 90 | Vietnam | [Vietnamščina (Tiếng Việt)](https://github.com/mkoldaev/BibleAndroid/tree/vi) | `vi` | ~86 mio. | 1189 / 31 375 | [`vi`](https://github.com/mkoldaev/BibleAndroid/tree/vi) | Bản Truyền Thống (1934) |
| 91 | Združene države Amerike, Združeno kraljestvo, Kanada, Avstralija | [Angleščina (English)](https://github.com/mkoldaev/BibleAndroid/tree/en) | `en` | ~1 500 mio. | 1189 / 31 094 | [`en`](https://github.com/mkoldaev/BibleAndroid/tree/en) | King James Version (KJV) |
| 92 | Združeno kraljestvo | [Valižanščina (Cymraeg)](https://github.com/mkoldaev/BibleAndroid/tree/cy) | `cy` | ~0.9 mio. | 1189 / 30 764 | [`cy`](https://github.com/mkoldaev/BibleAndroid/tree/cy) | Beibl Cymraeg (2015) |
| 93 | Združeno kraljestvo | [Škotska gelščina (Gàidhlig)](https://github.com/mkoldaev/BibleAndroid/tree/gd) | `gd` | ~0.1 mio. | 1189 / 31 104 | [`gd`](https://github.com/mkoldaev/BibleAndroid/tree/gd) | Am Bìoball Gàidhlig |
| 94 | Zimbabve, Mozambik | [Šonščina (chiShona)](https://github.com/mkoldaev/BibleAndroid/tree/sn) | `sn` | ~14 mio. | 1189 / 31 104 | [`sn`](https://github.com/mkoldaev/BibleAndroid/tree/sn) | Bhaibheri Dzvene (1949) |
| 95 | Češka | [Češčina (Čeština)](https://github.com/mkoldaev/BibleAndroid/tree/cs) | `cs` | ~10.7 mio. | 1189 / 31 353 | [`cs`](https://github.com/mkoldaev/BibleAndroid/tree/cs) | Bible kralická (BKR) |
| 96 | Španija, Andora | [Katalonščina (Català)](https://github.com/mkoldaev/BibleAndroid/tree/ca) | `ca` | ~10 mio. | 1189 / 31 012 | [`ca`](https://github.com/mkoldaev/BibleAndroid/tree/ca) | Bíblia Catalana Interconfessional |
| 97 | Španija, Mehika, Argentina, Kolumbija | [Španščina (Español)](https://github.com/mkoldaev/BibleAndroid/tree/es) | `es` | ~560 mio. | 1189 / 31 056 | [`es`](https://github.com/mkoldaev/BibleAndroid/tree/es) | Reina-Valera |
| 98 | Španija, Francija | [Baskovščina (Euskara)](https://github.com/mkoldaev/BibleAndroid/tree/eu) | `eu` | ~0.8 mio. | 1189 / 30 846 | [`eu`](https://github.com/mkoldaev/BibleAndroid/tree/eu) | Elizen Arteko Biblia (2008) |
| 99 | Španija | [Galicijščina (Galego)](https://github.com/mkoldaev/BibleAndroid/tree/gl) | `gl` | ~2.4 mio. | 1188 / 31 280 | [`gl`](https://github.com/mkoldaev/BibleAndroid/tree/gl) | A Biblia Galega (SEPT) |
| 100 | Šrilanka | [Sinhalščina (සිංහල)](https://github.com/mkoldaev/BibleAndroid/tree/si) | `si` | ~17 mio. | 1189 / 31 102 | [`si`](https://github.com/mkoldaev/BibleAndroid/tree/si) | Sinhala NRSV |
| 101 | Švedska, Finska | [Švedščina (Svenska)](https://github.com/mkoldaev/BibleAndroid/tree/sv) | `sv` | ~10.5 mio. | 1189 / 31 424 | [`sv`](https://github.com/mkoldaev/BibleAndroid/tree/sv) | Svenska 1917 |
| 102 | Indija | [Maratščina (मराठी)](https://github.com/mkoldaev/BibleAndroid/tree/mr) | `mr` | ~95 mio. | 1189 / 30 441 | [`mr`](https://github.com/mkoldaev/BibleAndroid/tree/mr) | Marathi OV (BSI) |
| 103 | Indija | [Hindijščina (हिन्दी)](https://github.com/mkoldaev/BibleAndroid/tree/hin) | `hin` | ~610 mio. | 1189 / 31 066 | [`hin`](https://github.com/mkoldaev/BibleAndroid/tree/hin) | Hindi OV (BSI) |
| 104 | Indija | [Asamščina (অসমীয়া)](https://github.com/mkoldaev/BibleAndroid/tree/as) | `as` | ~15 mio. | 1189 / 31 093 | [`as`](https://github.com/mkoldaev/BibleAndroid/tree/as) | Assamese OV (BSI) |
| 105 | Indija | [Gudžaratščina (ગુજરાતી)](https://github.com/mkoldaev/BibleAndroid/tree/gu) | `gu` | ~60 mio. | 1189 / 30 928 | [`gu`](https://github.com/mkoldaev/BibleAndroid/tree/gu) | Gujarati OV (BSI) |
| 106 | Indija | [Odijščina (ଓଡ଼ିଆ)](https://github.com/mkoldaev/BibleAndroid/tree/or) | `or` | ~35 mio. | 1189 / 31 102 | [`or`](https://github.com/mkoldaev/BibleAndroid/tree/or) | Odia OV (BSI) |
| 107 | Indija, Šrilanka, Singapur | [Tamilščina (தமிழ்)](https://github.com/mkoldaev/BibleAndroid/tree/tam) | `tam` | ~85 mio. | 1189 / 31 303 | [`tam`](https://github.com/mkoldaev/BibleAndroid/tree/tam) | Tamil OV (BSI) |
| 108 | Indija | [Telugijščina (తెలుగు)](https://github.com/mkoldaev/BibleAndroid/tree/te) | `te` | ~95 mio. | 1189 / 31 100 | [`te`](https://github.com/mkoldaev/BibleAndroid/tree/te) | Telugu OV (BSI) |
| 109 | Indija | [Kanareščina (ಕನ್ನಡ)](https://github.com/mkoldaev/BibleAndroid/tree/kn) | `kn` | ~55 mio. | 1189 / 31 103 | [`kn`](https://github.com/mkoldaev/BibleAndroid/tree/kn) | Kannada BSI |
| 110 | Indija | [Malajalamščina (മലയാളം)](https://github.com/mkoldaev/BibleAndroid/tree/ml) | `ml` | ~38 mio. | 1189 / 31 098 | [`ml`](https://github.com/mkoldaev/BibleAndroid/tree/ml) | Satyavedapustakam (1910) |
