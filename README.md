# Kinh Thánh (Android) — Tiếng Việt (`vi`)

Ứng dụng Kinh Thánh ngoại tuyến cho Android (Kotlin + Jetpack Compose + SQLite FTS5) xây dựng từ BibleXML.

- **Mã ngôn ngữ**: `vi`
- **Gói Android**: `site.theholybible.vibible`
- **Nhánh Git**: [`vi`](https://github.com/mkoldaev/BibleAndroid/tree/vi)
- **Quốc gia**: Việt Nam
- **Người nói**: ~86 triệu
- **Bản dịch**: Bản Truyền Thống (1934)
- **Nội dung**: **66 sách**, **1189 chương**, **31 375 câu**
- **Trang web**: [theholybible.site](https://theholybible.site)
- **Chính sách bảo mật**: [theholybible.site/privacy.html](https://theholybible.site/privacy.html)

## Tính năng chính

- Giao diện sách tối giản: 4 chủ đề (Tự động, Giấy `#FAF8F4`, Sáng `#FFFFFF`, Tối `#141414`), cỡ chữ mặc định `21 pt` (`14..40 pt`), Sans-Serif / Serif, đánh dấu trang, sao chép & chia sẻ, khôi phục chính xác vị trí đọc, hỗ trợ RTL.
- Tìm kiếm toàn văn ngoại tuyến tức thì (SQLite FTS5 + BM25): chỉ mục dựng sẵn (`0 ms`), cụm từ chính xác, tiền tố, bỏ dấu, lọc theo sách hoặc Giao Ước.
- 100% ngoại tuyến & riêng tư: **0 quyền** trong `AndroidManifest.xml`, Android 16 (`targetSdk = 36`, `minSdk = 24`), 16 KB page size, Edge-to-edge, AAB.

## Cử chỉ đọc

| Cử chỉ | Hành động |
|---|---|
| Vuốt 1 ngón sang trái (`←`) | Chương tiếp theo |
| Vuốt 1 ngón sang phải (`→`) | Chương trước |
| Vuốt 2 ngón sang trái (`←`) | Sách tiếp theo |
| Vuốt 2 ngón sang phải (`→`) | Sách trước |
| Mở rộng / chụm 2 ngón tay | Phóng to / thu nhỏ cỡ chữ (`14..40 pt`) |

## Biên dịch nhanh (Android)

Yêu cầu JDK 17, Android SDK (`platforms;android-36`, `build-tools;36.0.0`) và Python 3 có `pillow`.

```bash
git clone -b vi --single-branch https://github.com/mkoldaev/BibleAndroid.git
cd BibleAndroid
./gradlew assembleRelease bundleRelease
```

## Bản đồ phủ sóng thế giới (110 ngôn ngữ)

![Bản đồ phủ sóng thế giới (110 ngôn ngữ)](./world_coverage_110.svg)

## Tất cả 110 ngôn ngữ của dự án (theo quốc gia)

| # | Quốc gia | Ngôn ngữ | Mã ngôn ngữ | Người nói | Chương / Câu | Nhánh | Bản dịch |
|---:|---|---|---|---:|---:|---|---|
| 1 | Afghanistan, Pakistan | [Tiếng Pashto (پښتو)](https://github.com/mkoldaev/BibleAndroid/tree/ps) | `ps` | ~55 triệu | 1189 / 30 280 | [`ps`](https://github.com/mkoldaev/BibleAndroid/tree/ps) | Pashto Bible (2019) |
| 2 | Ai Cập, Ả Rập Xê-út, Iraq, Ma-rốc | [Tiếng Ả Rập (العربية)](https://github.com/mkoldaev/BibleAndroid/tree/ara) | `ara` | ~380 triệu | 1189 / 31 102 | [`ara`](https://github.com/mkoldaev/BibleAndroid/tree/ara) | Smith & Van Dyke |
| 3 | Albania, Kosovo | [Tiếng Albania (Shqip)](https://github.com/mkoldaev/BibleAndroid/tree/sq) | `sq` | ~7.5 triệu | 1189 / 31 375 | [`sq`](https://github.com/mkoldaev/BibleAndroid/tree/sq) | Bibla Shqip |
| 4 | Armenia | [Tiếng Armenia (Հայերեն)](https://github.com/mkoldaev/BibleAndroid/tree/hy) | `hy` | ~6 triệu | 1195 / 31 544 | [`hy`](https://github.com/mkoldaev/BibleAndroid/tree/hy) | Etchmiadzin (1994) |
| 5 | Azerbaijan | [Tiếng Azerbaijan (Azərbaycan)](https://github.com/mkoldaev/BibleAndroid/tree/az) | `az` | ~35 triệu | 1189 / 31 057 | [`az`](https://github.com/mkoldaev/BibleAndroid/tree/az) | Müqəddəs Kitab |
| 6 | Ba Lan | [Tiếng Ba Lan (Polski)](https://github.com/mkoldaev/BibleAndroid/tree/pl) | `pl` | ~40 triệu | 1189 / 62 419 | [`pl`](https://github.com/mkoldaev/BibleAndroid/tree/pl) | Biblia Gdańska (1881) |
| 7 | Bangladesh, Ấn Độ | [Tiếng Bangla (বাংলা)](https://github.com/mkoldaev/BibleAndroid/tree/bn) | `bn` | ~270 triệu | 1189 / 30 491 | [`bn`](https://github.com/mkoldaev/BibleAndroid/tree/bn) | Bengali ERV |
| 8 | Belarus | [Tiếng Belarus (Беларуская)](https://github.com/mkoldaev/BibleAndroid/tree/be) | `be` | ~6 triệu | 1190 / 31 151 | [`be`](https://github.com/mkoldaev/BibleAndroid/tree/be) | Пераклад Васіля Сёмухі |
| 9 | Bosnia và Herzegovina | [Tiếng Bosnia (Bosanski)](https://github.com/mkoldaev/BibleAndroid/tree/bs) | `bs` | ~2.5 triệu | 1189 / 31 103 | [`bs`](https://github.com/mkoldaev/BibleAndroid/tree/bs) | Biblija (Bosanski) |
| 10 | Brazil, Bồ Đào Nha, Angola, Mozambique | [Tiếng Bồ Đào Nha (Português)](https://github.com/mkoldaev/BibleAndroid/tree/pt) | `pt` | ~265 triệu | 1189 / 31 100 | [`pt`](https://github.com/mkoldaev/BibleAndroid/tree/pt) | João Ferreira de Almeida |
| 11 | Bulgaria | [Tiếng Bulgaria (Български)](https://github.com/mkoldaev/BibleAndroid/tree/bg) | `bg` | ~8 triệu | 1189 / 31 101 | [`bg`](https://github.com/mkoldaev/BibleAndroid/tree/bg) | Българска Библия (1940) |
| 12 | Bắc Macedonia | [Tiếng Macedonia (Македонски)](https://github.com/mkoldaev/BibleAndroid/tree/mk) | `mk` | ~2 triệu | 1189 / 31 373 | [`mk`](https://github.com/mkoldaev/BibleAndroid/tree/mk) | Македонска Библија |
| 13 | Campuchia | [Tiếng Khmer (ភាសាខ្មែរ)](https://github.com/mkoldaev/BibleAndroid/tree/km) | `km` | ~18 triệu | 1189 / 31 102 | [`km`](https://github.com/mkoldaev/BibleAndroid/tree/km) | Khmer Standard Version (2005) |
| 14 | Congo - Kinshasa, Congo - Brazzaville | [Tiếng Lingala (Lingála)](https://github.com/mkoldaev/BibleAndroid/tree/ln) | `ln` | ~40 triệu | 1188 / 31 148 | [`ln`](https://github.com/mkoldaev/BibleAndroid/tree/ln) | Biblia Lingala (2020) |
| 15 | Croatia, Bosnia và Herzegovina | [Tiếng Croatia (Hrvatski)](https://github.com/mkoldaev/BibleAndroid/tree/hr) | `hr` | ~5.5 triệu | 1191 / 31 607 | [`hr`](https://github.com/mkoldaev/BibleAndroid/tree/hr) | Biblija (Hrvatski) |
| 16 | Eritrea, Ethiopia | [Tiếng Tigrinya (ትግርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/ti) | `ti` | ~9 triệu | 1189 / 30 740 | [`ti`](https://github.com/mkoldaev/BibleAndroid/tree/ti) | መጽሓፍ ቅዱስ (Tigrinya) |
| 17 | Estonia | [Tiếng Estonia (Eesti)](https://github.com/mkoldaev/BibleAndroid/tree/et) | `et` | ~1.1 triệu | 1189 / 31 458 | [`et`](https://github.com/mkoldaev/BibleAndroid/tree/et) | Eesti Piibel (1997) |
| 18 | Ethiopia, Kenya | [Tiếng Oromo (Afaan Oromoo)](https://github.com/mkoldaev/BibleAndroid/tree/om) | `om` | ~40 triệu | 1189 / 31 068 | [`om`](https://github.com/mkoldaev/BibleAndroid/tree/om) | Macaafa Qulqulluu |
| 19 | Ethiopia | [Tiếng Amharic (አማርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/am) | `am` | ~57 triệu | 1189 / 30 356 | [`am`](https://github.com/mkoldaev/BibleAndroid/tree/am) | Haile Selassie 1962 |
| 20 | Georgia | [Tiếng Georgia (ქართული)](https://github.com/mkoldaev/BibleAndroid/tree/ka) | `ka` | ~4 triệu | 1191 / 31 319 | [`ka`](https://github.com/mkoldaev/BibleAndroid/tree/ka) | Georgian Patriarchate |
| 21 | Haiti | [Tiếng Haiti (Kreyòl)](https://github.com/mkoldaev/BibleAndroid/tree/ht) | `ht` | ~12 triệu | 1189 / 31 103 | [`ht`](https://github.com/mkoldaev/BibleAndroid/tree/ht) | Bib La (BSA) |
| 22 | Hoa Kỳ, Vương quốc Anh, Canada, Australia | [Tiếng Anh (English)](https://github.com/mkoldaev/BibleAndroid/tree/en) | `en` | ~1 500 triệu | 1189 / 31 094 | [`en`](https://github.com/mkoldaev/BibleAndroid/tree/en) | King James Version (KJV) |
| 23 | Hungary | [Tiếng Hungary (Magyar)](https://github.com/mkoldaev/BibleAndroid/tree/hu) | `hu` | ~13 triệu | 1189 / 31 340 | [`hu`](https://github.com/mkoldaev/BibleAndroid/tree/hu) | Károli Gáspár |
| 24 | Hy Lạp, Síp | [Tiếng Hy Lạp (Ελληνικά)](https://github.com/mkoldaev/BibleAndroid/tree/gr) | `gr` | ~13.5 triệu | 1189 / 31 102 | [`gr`](https://github.com/mkoldaev/BibleAndroid/tree/gr) | Vamvas |
| 25 | Hà Lan, Bỉ, Suriname | [Tiếng Hà Lan (Nederlands)](https://github.com/mkoldaev/BibleAndroid/tree/du) | `du` | ~25 triệu | 1189 / 31 352 | [`du`](https://github.com/mkoldaev/BibleAndroid/tree/du) | Statenvertaling |
| 26 | Hàn Quốc, Triều Tiên | [Tiếng Hàn (한국어)](https://github.com/mkoldaev/BibleAndroid/tree/ko) | `ko` | ~82 triệu | 1189 / 31 287 | [`ko`](https://github.com/mkoldaev/BibleAndroid/tree/ko) | 개역한글판 (KRV 1961) |
| 27 | Iceland | [Tiếng Iceland (Íslenska)](https://github.com/mkoldaev/BibleAndroid/tree/is) | `is` | ~0.38 triệu | 1189 / 31 383 | [`is`](https://github.com/mkoldaev/BibleAndroid/tree/is) | Íslenska Biblían (1981) |
| 28 | Indonesia | [Tiếng Indonesia (Bahasa Indonesia)](https://github.com/mkoldaev/BibleAndroid/tree/id) | `id` | ~200 triệu | 1189 / 31 172 | [`id`](https://github.com/mkoldaev/BibleAndroid/tree/id) | Alkitab Indonesia (TL) |
| 29 | Indonesia | [Tiếng Java (Basa Jawa)](https://github.com/mkoldaev/BibleAndroid/tree/jv) | `jv` | ~80 triệu | 1189 / 31 172 | [`jv`](https://github.com/mkoldaev/BibleAndroid/tree/jv) | Kitab Suci (LAI) |
| 30 | Indonesia | [Tiếng Sunda (Basa Sunda)](https://github.com/mkoldaev/BibleAndroid/tree/su) | `su` | ~42 triệu | 1189 / 30 247 | [`su`](https://github.com/mkoldaev/BibleAndroid/tree/su) | Kitab Suci (LAI) |
| 31 | Iran, Afghanistan | [Tiếng Ba Tư (فارسی)](https://github.com/mkoldaev/BibleAndroid/tree/fa) | `fa` | ~110 triệu | 1189 / 31 052 | [`fa`](https://github.com/mkoldaev/BibleAndroid/tree/fa) | Tarjumeh-ye Qadim |
| 32 | Ireland | [Tiếng Ireland (Gaeilge)](https://github.com/mkoldaev/BibleAndroid/tree/ga) | `ga` | ~1.8 triệu | 1189 / 31 102 | [`ga`](https://github.com/mkoldaev/BibleAndroid/tree/ga) | An Bíobla Naofa (1817) |
| 33 | Israel | [Tiếng Do Thái (עברית)](https://github.com/mkoldaev/BibleAndroid/tree/heb) | `heb` | ~9.5 triệu | 1189 / 31 102 | [`heb`](https://github.com/mkoldaev/BibleAndroid/tree/heb) | Masoretic OT + NT |
| 34 | Italy, Thụy Sĩ | [Tiếng Italy (Italiano)](https://github.com/mkoldaev/BibleAndroid/tree/it) | `it` | ~68 triệu | 1189 / 31 102 | [`it`](https://github.com/mkoldaev/BibleAndroid/tree/it) | Riveduta / Diodati |
| 35 | Kazakhstan | [Tiếng Kazakh (Қазақша)](https://github.com/mkoldaev/BibleAndroid/tree/kk) | `kk` | ~16 triệu | 1189 / 31 062 | [`kk`](https://github.com/mkoldaev/BibleAndroid/tree/kk) | Киелі Кітап |
| 36 | Kyrgyzstan | [Tiếng Kyrgyz (Кыргызча)](https://github.com/mkoldaev/BibleAndroid/tree/ky) | `ky` | ~5 triệu | 1189 / 31 129 | [`ky`](https://github.com/mkoldaev/BibleAndroid/tree/ky) | Ыйык Китеп (2004) |
| 37 | Latvia | [Tiếng Latvia (Latviešu)](https://github.com/mkoldaev/BibleAndroid/tree/lv) | `lv` | ~1.8 triệu | 1188 / 31 146 | [`lv`](https://github.com/mkoldaev/BibleAndroid/tree/lv) | Latviešu Bībele (1965) |
| 38 | Litva | [Tiếng Litva (Lietuvių)](https://github.com/mkoldaev/BibleAndroid/tree/lt) | `lt` | ~3 triệu | 1189 / 31 374 | [`lt`](https://github.com/mkoldaev/BibleAndroid/tree/lt) | Lietuviška Biblija |
| 39 | Lào | [Tiếng Lào (ພາສາລາວ)](https://github.com/mkoldaev/BibleAndroid/tree/lo) | `lo` | ~7 triệu | 1189 / 30 468 | [`lo`](https://github.com/mkoldaev/BibleAndroid/tree/lo) | Lao Revised Version (2012) |
| 40 | Madagascar | [Tiếng Malagasy (Malagasy)](https://github.com/mkoldaev/BibleAndroid/tree/mg) | `mg` | ~25 triệu | 1188 / 30 951 | [`mg`](https://github.com/mkoldaev/BibleAndroid/tree/mg) | Ny Baiboly (1865) |
| 41 | Malaysia, Brunei, Singapore | [Tiếng Mã Lai (Bahasa Melayu)](https://github.com/mkoldaev/BibleAndroid/tree/ms) | `ms` | ~30 triệu | 1189 / 31 074 | [`ms`](https://github.com/mkoldaev/BibleAndroid/tree/ms) | Alkitab Berita Baik (1996) |
| 42 | Malta | [Tiếng Malta (Malti)](https://github.com/mkoldaev/BibleAndroid/tree/mt) | `mt` | ~0.5 triệu | 1191 / 31 416 | [`mt`](https://github.com/mkoldaev/BibleAndroid/tree/mt) | Il-Bibbja (GBM) |
| 43 | Myanmar (Miến Điện) | [Tiếng Miến Điện (မြန်မာဘာသာ)](https://github.com/mkoldaev/BibleAndroid/tree/my) | `my` | ~43 triệu | 1189 / 29 046 | [`my`](https://github.com/mkoldaev/BibleAndroid/tree/my) | Judson Bible (1928) |
| 44 | Mông Cổ, Trung Quốc | [Tiếng Mông Cổ (Монгол)](https://github.com/mkoldaev/BibleAndroid/tree/mn) | `mn` | ~6 triệu | 1189 / 31 104 | [`mn`](https://github.com/mkoldaev/BibleAndroid/tree/mn) | Ариун Библи (2013) |
| 45 | Na Uy | [Tiếng Na Uy (Norsk)](https://github.com/mkoldaev/BibleAndroid/tree/no) | `no` | ~5.5 triệu | 1189 / 31 836 | [`no`](https://github.com/mkoldaev/BibleAndroid/tree/no) | Det Norsk Bibelselskap (1930) |
| 46 | Nam Phi, Namibia | [Tiếng Afrikaans (Afrikaans)](https://github.com/mkoldaev/BibleAndroid/tree/af) | `af` | ~17 triệu | 1189 / 31 203 | [`af`](https://github.com/mkoldaev/BibleAndroid/tree/af) | Afrikaans 1933/1953 |
| 47 | Nam Phi | [Tiếng Xhosa (isiXhosa)](https://github.com/mkoldaev/BibleAndroid/tree/xh) | `xh` | ~20 triệu | 1189 / 30 698 | [`xh`](https://github.com/mkoldaev/BibleAndroid/tree/xh) | IBhayibhile (1996) |
| 48 | Nam Phi | [Tiếng Zulu (isiZulu)](https://github.com/mkoldaev/BibleAndroid/tree/zu) | `zu` | ~28 triệu | 1189 / 31 103 | [`zu`](https://github.com/mkoldaev/BibleAndroid/tree/zu) | IBhayibheli Elingcwele (2020) |
| 49 | Nepal, Ấn Độ, Bhutan | [Tiếng Nepal (नेपाली)](https://github.com/mkoldaev/BibleAndroid/tree/ne) | `ne` | ~25 triệu | 1189 / 30 548 | [`ne`](https://github.com/mkoldaev/BibleAndroid/tree/ne) | Nepali Bible (NBS) |
| 50 | New Zealand | [Tiếng Māori (Te Reo Māori)](https://github.com/mkoldaev/BibleAndroid/tree/mi) | `mi` | ~0.2 triệu | 1189 / 31 102 | [`mi`](https://github.com/mkoldaev/BibleAndroid/tree/mi) | Te Paipera Tapu |
| 51 | Nga | [Tiếng Bashkir (Башҡортса)](https://github.com/mkoldaev/BibleAndroid/tree/ba) | `ba` | ~1.2 triệu | 1189 / 30 909 | [`ba`](https://github.com/mkoldaev/BibleAndroid/tree/ba) | Изге Яҙма (2023) |
| 52 | Nga | [Tiếng Chechen (Нохчийн)](https://github.com/mkoldaev/BibleAndroid/tree/ce) | `ce` | ~1.5 triệu | 1189 / 31 160 | [`ce`](https://github.com/mkoldaev/BibleAndroid/tree/ce) | Делан Йозанаш |
| 53 | Nga, Belarus, Kazakhstan | [Tiếng Nga (Русский)](https://github.com/mkoldaev/BibleAndroid/tree/ru) | `ru` | ~255 triệu | 1191 / 31 274 | [`ru`](https://github.com/mkoldaev/BibleAndroid/tree/ru) | Синодальный перевод |
| 54 | Nga, Belarus, Ukraina, Serbia | [Tiếng Slavơ Nhà thờ (Словѣ́ньскъ)](https://github.com/mkoldaev/BibleAndroid/tree/cu) | `cu` | phụng vụ | 1192 / 31 307 | [`cu`](https://github.com/mkoldaev/BibleAndroid/tree/cu) | Елизаветинская Библия (1757) |
| 55 | Nga | [Tiếng Tatar (Татарча)](https://github.com/mkoldaev/BibleAndroid/tree/tt) | `tt` | ~5 triệu | 1189 / 31 078 | [`tt`](https://github.com/mkoldaev/BibleAndroid/tree/tt) | Изге Язма (2015) |
| 56 | Nga | [Tiếng Chuvash (Чӑвашла)](https://github.com/mkoldaev/BibleAndroid/tree/cv) | `cv` | ~1 triệu | 1189 / 31 054 | [`cv`](https://github.com/mkoldaev/BibleAndroid/tree/cv) | Сӑваплӑ Ҫыру |
| 57 | Nhật Bản | [Tiếng Nhật (日本語)](https://github.com/mkoldaev/BibleAndroid/tree/jap) | `jap` | ~125 triệu | 1189 / 31 387 | [`jap`](https://github.com/mkoldaev/BibleAndroid/tree/jap) | 口語訳聖書 (Kougo-yaku) |
| 58 | Nigeria, Niger, Ghana | [Tiếng Hausa (Hausa)](https://github.com/mkoldaev/BibleAndroid/tree/ha) | `ha` | ~75 triệu | 1189 / 31 087 | [`ha`](https://github.com/mkoldaev/BibleAndroid/tree/ha) | Littafi Mai-tsarki (2013) |
| 59 | Nigeria | [Tiếng Igbo (Igbo)](https://github.com/mkoldaev/BibleAndroid/tree/ig) | `ig` | ~30 triệu | 1189 / 31 103 | [`ig`](https://github.com/mkoldaev/BibleAndroid/tree/ig) | Baịbụl Nsọ (2006) |
| 60 | Nigeria, Benin, Togo | [Tiếng Yoruba (Yorùbá)](https://github.com/mkoldaev/BibleAndroid/tree/yo) | `yo` | ~45 triệu | 1189 / 31 101 | [`yo`](https://github.com/mkoldaev/BibleAndroid/tree/yo) | Bíbélì Mímọ́ (2010) |
| 61 | Pakistan, Ấn Độ | [Tiếng Urdu (اردو)](https://github.com/mkoldaev/BibleAndroid/tree/ur) | `ur` | ~230 triệu | 1189 / 30 679 | [`ur`](https://github.com/mkoldaev/BibleAndroid/tree/ur) | Urdu Revised Version (OV) |
| 62 | Pakistan, Ấn Độ | [Tiếng Sindhi (سنڌي)](https://github.com/mkoldaev/BibleAndroid/tree/sd) | `sd` | ~35 triệu | 1189 / 31 103 | [`sd`](https://github.com/mkoldaev/BibleAndroid/tree/sd) | Sindhi Bible |
| 63 | Pakistan, Ấn Độ | [Tiếng Punjab (ਪੰਜਾਬੀ)](https://github.com/mkoldaev/BibleAndroid/tree/pa) | `pa` | ~120 triệu | 1189 / 31 104 | [`pa`](https://github.com/mkoldaev/BibleAndroid/tree/pa) | Punjabi IRV |
| 64 | Paraguay, Argentina | [Tiếng Guarani (Avañe'ẽ)](https://github.com/mkoldaev/BibleAndroid/tree/gn) | `gn` | ~6.5 triệu | 1189 / 31 101 | [`gn`](https://github.com/mkoldaev/BibleAndroid/tree/gn) | Ñandejára Ñe'ẽ |
| 65 | Peru, Bolivia, Ecuador | [Tiếng Quechua (Runasimi)](https://github.com/mkoldaev/BibleAndroid/tree/qu) | `qu` | ~8 triệu | 1189 / 30 871 | [`qu`](https://github.com/mkoldaev/BibleAndroid/tree/qu) | Diospa Simin Qellqa (2010) |
| 66 | Philippines | [Tiếng Cebuano (Cebuano)](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | `ceb` | ~25 triệu | 1189 / 31 102 | [`ceb`](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | Ang Biblia (PBS) |
| 67 | Philippines | [Tiếng Philippines (Tagalog)](https://github.com/mkoldaev/BibleAndroid/tree/tl) | `tl` | ~83 triệu | 1189 / 31 102 | [`tl`](https://github.com/mkoldaev/BibleAndroid/tree/tl) | Ang Dating Biblia (1905) |
| 68 | Pháp, Bỉ, Thụy Sĩ, Canada | [Tiếng Pháp (Français)](https://github.com/mkoldaev/BibleAndroid/tree/fr) | `fr` | ~310 triệu | 1189 / 31 102 | [`fr`](https://github.com/mkoldaev/BibleAndroid/tree/fr) | Louis Segond (1910) |
| 69 | Phần Lan | [Tiếng Phần Lan (Suomi)](https://github.com/mkoldaev/BibleAndroid/tree/fi) | `fi` | ~5.5 triệu | 1189 / 31 360 | [`fi`](https://github.com/mkoldaev/BibleAndroid/tree/fi) | Pyhä Raamattu (1933/1938) |
| 70 | Quốc tế | [Tiếng Quốc Tế Ngữ (Esperanto)](https://github.com/mkoldaev/BibleAndroid/tree/eo) | `eo` | ~2 triệu | 1189 / 31 102 | [`eo`](https://github.com/mkoldaev/BibleAndroid/tree/eo) | Londona Biblio (1926) |
| 71 | Romania, Moldova | [Tiếng Romania (Română)](https://github.com/mkoldaev/BibleAndroid/tree/ro) | `ro` | ~24 triệu | 1189 / 31 375 | [`ro`](https://github.com/mkoldaev/BibleAndroid/tree/ro) | Dumitru Cornilescu |
| 72 | Rwanda, Uganda, Congo - Kinshasa | [Tiếng Kinyarwanda (Ikinyarwanda)](https://github.com/mkoldaev/BibleAndroid/tree/rw) | `rw` | ~15 triệu | 1189 / 31 145 | [`rw`](https://github.com/mkoldaev/BibleAndroid/tree/rw) | Bibiliya Yera (2001) |
| 73 | Serbia, Montenegro, Bosnia và Herzegovina | [Tiếng Serbia (Српски)](https://github.com/mkoldaev/BibleAndroid/tree/sr) | `sr` | ~9 triệu | 1189 / 31 375 | [`sr`](https://github.com/mkoldaev/BibleAndroid/tree/sr) | Даничић–Караџић |
| 74 | Slovakia | [Tiếng Slovak (Slovenčina)](https://github.com/mkoldaev/BibleAndroid/tree/sk) | `sk` | ~5.4 triệu | 1197 / 31 711 | [`sk`](https://github.com/mkoldaev/BibleAndroid/tree/sk) | Katolícky preklad SSV |
| 75 | Slovenia | [Tiếng Slovenia (Slovenščina)](https://github.com/mkoldaev/BibleAndroid/tree/sl) | `sl` | ~2.5 triệu | 1189 / 31 102 | [`sl`](https://github.com/mkoldaev/BibleAndroid/tree/sl) | Slovenski standardni prevod |
| 76 | Somalia, Ethiopia, Djibouti | [Tiếng Somali (Soomaali)](https://github.com/mkoldaev/BibleAndroid/tree/so) | `so` | ~22 triệu | 1189 / 31 103 | [`so`](https://github.com/mkoldaev/BibleAndroid/tree/so) | Kitaabka Quduuska ah (2018) |
| 77 | Sri Lanka | [Tiếng Sinhala (සිංහල)](https://github.com/mkoldaev/BibleAndroid/tree/si) | `si` | ~17 triệu | 1189 / 31 102 | [`si`](https://github.com/mkoldaev/BibleAndroid/tree/si) | Sinhala NRSV |
| 78 | Syria, Iraq, Li-băng | [Tiếng Syriac (ܣܘܪܝܝܐ)](https://github.com/mkoldaev/BibleAndroid/tree/syr) | `syr` | phụng vụ | 1199 / 33 546 | [`syr`](https://github.com/mkoldaev/BibleAndroid/tree/syr) | Peshitta |
| 79 | Séc | [Tiếng Séc (Čeština)](https://github.com/mkoldaev/BibleAndroid/tree/cs) | `cs` | ~10.7 triệu | 1189 / 31 353 | [`cs`](https://github.com/mkoldaev/BibleAndroid/tree/cs) | Bible kralická (BKR) |
| 80 | Tajikistan | [Tiếng Tajik (Тоҷикӣ)](https://github.com/mkoldaev/BibleAndroid/tree/tg) | `tg` | ~10 triệu | 1189 / 31 164 | [`tg`](https://github.com/mkoldaev/BibleAndroid/tree/tg) | Китоби Муқаддас (1992) |
| 81 | Tanzania, Kenya, Uganda, Congo - Kinshasa | [Tiếng Swahili (Kiswahili)](https://github.com/mkoldaev/BibleAndroid/tree/sw) | `sw` | ~100 triệu | 1189 / 31 052 | [`sw`](https://github.com/mkoldaev/BibleAndroid/tree/sw) | Swahili Union Version (SUV) |
| 82 | Thành Vatican | [Tiếng La-tinh (Latina)](https://github.com/mkoldaev/BibleAndroid/tree/la) | `la` | phụng vụ | 1191 / 31 320 | [`la`](https://github.com/mkoldaev/BibleAndroid/tree/la) | Vulgata |
| 83 | Thái Lan | [Tiếng Thái (ไทย)](https://github.com/mkoldaev/BibleAndroid/tree/th) | `th` | ~61 triệu | 1189 / 31 375 | [`th`](https://github.com/mkoldaev/BibleAndroid/tree/th) | Thai KJV |
| 84 | Thổ Nhĩ Kỳ, Iraq, Iran, Syria | [Tiếng Kurd (Kurdî)](https://github.com/mkoldaev/BibleAndroid/tree/ku) | `ku` | ~30 triệu | 1189 / 31 103 | [`ku`](https://github.com/mkoldaev/BibleAndroid/tree/ku) | Kitêba Pîroz |
| 85 | Thổ Nhĩ Kỳ, Síp | [Tiếng Thổ Nhĩ Kỳ (Türkçe)](https://github.com/mkoldaev/BibleAndroid/tree/tr) | `tr` | ~88 triệu | 1189 / 29 688 | [`tr`](https://github.com/mkoldaev/BibleAndroid/tree/tr) | Kutsal Kitap (Yeni Çeviri) |
| 86 | Thụy Điển, Phần Lan | [Tiếng Thụy Điển (Svenska)](https://github.com/mkoldaev/BibleAndroid/tree/sv) | `sv` | ~10.5 triệu | 1189 / 31 424 | [`sv`](https://github.com/mkoldaev/BibleAndroid/tree/sv) | Svenska 1917 |
| 87 | Trung Quốc, Kazakhstan | [Tiếng Uyghur (ئۇيغۇرچە)](https://github.com/mkoldaev/BibleAndroid/tree/ug) | `ug` | ~13 triệu | 1189 / 30 779 | [`ug`](https://github.com/mkoldaev/BibleAndroid/tree/ug) | Муқәддәс Китап |
| 88 | Trung Quốc, Đài Loan, Singapore | [Tiếng Trung (中文)](https://github.com/mkoldaev/BibleAndroid/tree/zh) | `zh` | ~1 140 triệu | 1189 / 31 032 | [`zh`](https://github.com/mkoldaev/BibleAndroid/tree/zh) | 和合本 (CUV) |
| 89 | Turkmenistan | [Tiếng Turkmen (Türkmençe)](https://github.com/mkoldaev/BibleAndroid/tree/tk) | `tk` | ~7 triệu | 1189 / 30 540 | [`tk`](https://github.com/mkoldaev/BibleAndroid/tree/tk) | Mukaddes Kitap (2016) |
| 90 | Tây Ban Nha, Andorra | [Tiếng Catalan (Català)](https://github.com/mkoldaev/BibleAndroid/tree/ca) | `ca` | ~10 triệu | 1189 / 31 012 | [`ca`](https://github.com/mkoldaev/BibleAndroid/tree/ca) | Bíblia Catalana Interconfessional |
| 91 | Tây Ban Nha, Mexico, Argentina, Colombia | [Tiếng Tây Ban Nha (Español)](https://github.com/mkoldaev/BibleAndroid/tree/es) | `es` | ~560 triệu | 1189 / 31 056 | [`es`](https://github.com/mkoldaev/BibleAndroid/tree/es) | Reina-Valera |
| 92 | Tây Ban Nha, Pháp | [Tiếng Basque (Euskara)](https://github.com/mkoldaev/BibleAndroid/tree/eu) | `eu` | ~0.8 triệu | 1189 / 30 846 | [`eu`](https://github.com/mkoldaev/BibleAndroid/tree/eu) | Elizen Arteko Biblia (2008) |
| 93 | Tây Ban Nha | [Tiếng Galician (Galego)](https://github.com/mkoldaev/BibleAndroid/tree/gl) | `gl` | ~2.4 triệu | 1188 / 31 280 | [`gl`](https://github.com/mkoldaev/BibleAndroid/tree/gl) | A Biblia Galega (SEPT) |
| 94 | Ukraina | [Tiếng Ukraina (Українська)](https://github.com/mkoldaev/BibleAndroid/tree/uk) | `uk` | ~35 triệu | 1190 / 31 171 | [`uk`](https://github.com/mkoldaev/BibleAndroid/tree/uk) | Переклад Івана Огієнка |
| 95 | Uzbekistan, Afghanistan | [Tiếng Uzbek (Oʻzbekcha)](https://github.com/mkoldaev/BibleAndroid/tree/uz) | `uz` | ~45 triệu | 1189 / 31 161 | [`uz`](https://github.com/mkoldaev/BibleAndroid/tree/uz) | Muqaddas Kitob (UZB) |
| 96 | Việt Nam | **▶ Tiếng Việt** | `vi` | ~86 triệu | 1189 / 31 375 | [`vi`](https://github.com/mkoldaev/BibleAndroid/tree/vi) | Bản Truyền Thống (1934) |
| 97 | Vương quốc Anh | [Tiếng Wales (Cymraeg)](https://github.com/mkoldaev/BibleAndroid/tree/cy) | `cy` | ~0.9 triệu | 1189 / 30 764 | [`cy`](https://github.com/mkoldaev/BibleAndroid/tree/cy) | Beibl Cymraeg (2015) |
| 98 | Vương quốc Anh | [Tiếng Gael Scotland (Gàidhlig)](https://github.com/mkoldaev/BibleAndroid/tree/gd) | `gd` | ~0.1 triệu | 1189 / 31 104 | [`gd`](https://github.com/mkoldaev/BibleAndroid/tree/gd) | Am Bìoball Gàidhlig |
| 99 | Zimbabwe, Mozambique | [Tiếng Shona (chiShona)](https://github.com/mkoldaev/BibleAndroid/tree/sn) | `sn` | ~14 triệu | 1189 / 31 104 | [`sn`](https://github.com/mkoldaev/BibleAndroid/tree/sn) | Bhaibheri Dzvene (1949) |
| 100 | Đan Mạch, Greenland | [Tiếng Đan Mạch (Dansk)](https://github.com/mkoldaev/BibleAndroid/tree/da) | `da` | ~6 triệu | 1189 / 31 375 | [`da`](https://github.com/mkoldaev/BibleAndroid/tree/da) | Dansk Bibel (1931/1933) |
| 101 | Đức, Áo, Thụy Sĩ | [Tiếng Đức (Deutsch)](https://github.com/mkoldaev/BibleAndroid/tree/de) | `de` | ~130 triệu | 1189 / 31 077 | [`de`](https://github.com/mkoldaev/BibleAndroid/tree/de) | Lutherbibel |
| 102 | Ấn Độ | [Tiếng Marathi (मराठी)](https://github.com/mkoldaev/BibleAndroid/tree/mr) | `mr` | ~95 triệu | 1189 / 30 441 | [`mr`](https://github.com/mkoldaev/BibleAndroid/tree/mr) | Marathi OV (BSI) |
| 103 | Ấn Độ | [Tiếng Hindi (हिन्दी)](https://github.com/mkoldaev/BibleAndroid/tree/hin) | `hin` | ~610 triệu | 1189 / 31 066 | [`hin`](https://github.com/mkoldaev/BibleAndroid/tree/hin) | Hindi OV (BSI) |
| 104 | Ấn Độ | [Tiếng Assam (অসমীয়া)](https://github.com/mkoldaev/BibleAndroid/tree/as) | `as` | ~15 triệu | 1189 / 31 093 | [`as`](https://github.com/mkoldaev/BibleAndroid/tree/as) | Assamese OV (BSI) |
| 105 | Ấn Độ | [Tiếng Gujarati (ગુજરાતી)](https://github.com/mkoldaev/BibleAndroid/tree/gu) | `gu` | ~60 triệu | 1189 / 30 928 | [`gu`](https://github.com/mkoldaev/BibleAndroid/tree/gu) | Gujarati OV (BSI) |
| 106 | Ấn Độ | [Tiếng Odia (ଓଡ଼ିଆ)](https://github.com/mkoldaev/BibleAndroid/tree/or) | `or` | ~35 triệu | 1189 / 31 102 | [`or`](https://github.com/mkoldaev/BibleAndroid/tree/or) | Odia OV (BSI) |
| 107 | Ấn Độ, Sri Lanka, Singapore | [Tiếng Tamil (தமிழ்)](https://github.com/mkoldaev/BibleAndroid/tree/tam) | `tam` | ~85 triệu | 1189 / 31 303 | [`tam`](https://github.com/mkoldaev/BibleAndroid/tree/tam) | Tamil OV (BSI) |
| 108 | Ấn Độ | [Tiếng Telugu (తెలుగు)](https://github.com/mkoldaev/BibleAndroid/tree/te) | `te` | ~95 triệu | 1189 / 31 100 | [`te`](https://github.com/mkoldaev/BibleAndroid/tree/te) | Telugu OV (BSI) |
| 109 | Ấn Độ | [Tiếng Kannada (ಕನ್ನಡ)](https://github.com/mkoldaev/BibleAndroid/tree/kn) | `kn` | ~55 triệu | 1189 / 31 103 | [`kn`](https://github.com/mkoldaev/BibleAndroid/tree/kn) | Kannada BSI |
| 110 | Ấn Độ | [Tiếng Malayalam (മലയാളം)](https://github.com/mkoldaev/BibleAndroid/tree/ml) | `ml` | ~38 triệu | 1189 / 31 098 | [`ml`](https://github.com/mkoldaev/BibleAndroid/tree/ml) | Satyavedapustakam (1910) |
