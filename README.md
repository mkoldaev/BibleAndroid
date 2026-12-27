# พระคัมภีร์ (Android) — ไทย (`th`)

แอปพระคัมภีร์แบบออฟไลน์สำหรับ Android (Kotlin + Jetpack Compose + SQLite FTS5) สร้างจาก BibleXML

- **รหัสภาษา**: `th`
- **แพ็กเกจ Android**: `site.theholybible.thbible`
- **สาขา Git**: [`th`](https://github.com/mkoldaev/BibleAndroid/tree/th)
- **ประเทศ**: ไทย
- **ผู้พูด**: ~61 ล้าน
- **ฉบับแปล**: Thai KJV
- **เนื้อหา**: **66 เล่ม**, **1189 บท**, **31 375 ข้อ**
- **เว็บไซต์**: [theholybible.site](https://theholybible.site)
- **นโยบายความเป็นส่วนตัว**: [theholybible.site/privacy.html](https://theholybible.site/privacy.html)

## คุณสมบัติหลัก

- หน้าจออ่านสไตล์หนังสือเรียบง่าย: 4 ธีม (อัตโนมัติ, กระดาษ `#FAF8F4`, สว่าง `#FFFFFF`, มืด `#141414`), ขนาดฟอนต์เริ่มต้น `21 pt` (`14..40 pt`), ที่คั่นหน้า, คัดลอกและแชร์, จดจำตำแหน่งการอ่าน, รองรับ RTL
- ค้นหาข้อความเต็มแบบออฟไลน์ทันที (SQLite FTS5 + BM25): ดัชนีสร้างไว้ล่วงหน้า (`0 ms`), รองรับ `trigram` สำหรับภาษาไทย, กรองตามพระธรรมหรือพันธสัญญา
- ออฟไลน์ 100% และเป็นส่วนตัว: **0 สิทธิ์การเข้าถึง** ใน `AndroidManifest.xml`, Android 16 (`targetSdk = 36`, `minSdk = 24`), 16 KB page size, Edge-to-edge, AAB

## ท่าทางการอ่าน

| ท่าทาง | การทำงาน |
|---|---|
| ปัด 1 นิ้วไปทางซ้าย (`←`) | บทถัดไป |
| ปัด 1 นิ้วไปทางขวา (`→`) | บทก่อนหน้า |
| ปัด 2 นิ้วไปทางซ้าย (`←`) | พระธรรมถัดไป |
| ปัด 2 นิ้วไปทางขวา (`→`) | พระธรรมก่อนหน้า |
| กาง / หุบ 2 นิ้ว | ขยาย / ย่อขนาดตัวอักษร (`14..40 pt`) |

## บิลด์อย่างรวดเร็ว (Android)

ต้องใช้ JDK 17, Android SDK (`platforms;android-36`, `build-tools;36.0.0`) และ Python 3 พร้อม `pillow`

```bash
git clone -b th --single-branch https://github.com/mkoldaev/BibleAndroid.git
cd BibleAndroid
./gradlew assembleRelease bundleRelease
```

## แผนที่ครอบคลุมทั่วโลก (110 ภาษา)

![แผนที่ครอบคลุมทั่วโลก (110 ภาษา)](./world_coverage_110.svg)

## ทั้ง 110 ภาษาในโครงการ (จัดกลุ่มตามประเทศ)

| # | ประเทศ | ภาษา | รหัสภาษา | ผู้พูด | บท / ข้อ | สาขา | ฉบับแปล |
|---:|---|---|---|---:|---:|---|---|
| 1 | กรีซ, ไซปรัส | [กรีก (Ελληνικά)](https://github.com/mkoldaev/BibleAndroid/tree/gr) | `gr` | ~13.5 ล้าน | 1189 / 31 102 | [`gr`](https://github.com/mkoldaev/BibleAndroid/tree/gr) | Vamvas |
| 2 | กัมพูชา | [เขมร (ភាសាខ្មែរ)](https://github.com/mkoldaev/BibleAndroid/tree/km) | `km` | ~18 ล้าน | 1189 / 31 102 | [`km`](https://github.com/mkoldaev/BibleAndroid/tree/km) | Khmer Standard Version (2005) |
| 3 | คองโก - กินชาซา, คองโก - บราซซาวิล | [ลิงกาลา (Lingála)](https://github.com/mkoldaev/BibleAndroid/tree/ln) | `ln` | ~40 ล้าน | 1188 / 31 148 | [`ln`](https://github.com/mkoldaev/BibleAndroid/tree/ln) | Biblia Lingala (2020) |
| 4 | คาซัคสถาน | [คาซัค (Қазақша)](https://github.com/mkoldaev/BibleAndroid/tree/kk) | `kk` | ~16 ล้าน | 1189 / 31 062 | [`kk`](https://github.com/mkoldaev/BibleAndroid/tree/kk) | Киелі Кітап |
| 5 | คีร์กีซสถาน | [คีร์กีซ (Кыргызча)](https://github.com/mkoldaev/BibleAndroid/tree/ky) | `ky` | ~5 ล้าน | 1189 / 31 129 | [`ky`](https://github.com/mkoldaev/BibleAndroid/tree/ky) | Ыйык Китеп (2004) |
| 6 | จอร์เจีย | [จอร์เจีย (ქართული)](https://github.com/mkoldaev/BibleAndroid/tree/ka) | `ka` | ~4 ล้าน | 1191 / 31 319 | [`ka`](https://github.com/mkoldaev/BibleAndroid/tree/ka) | Georgian Patriarchate |
| 7 | จีน, คาซัคสถาน | [อุยกูร์ (ئۇيغۇرچە)](https://github.com/mkoldaev/BibleAndroid/tree/ug) | `ug` | ~13 ล้าน | 1189 / 30 779 | [`ug`](https://github.com/mkoldaev/BibleAndroid/tree/ug) | Муқәддәс Китап |
| 8 | จีน, ไต้หวัน, สิงคโปร์ | [จีน (中文)](https://github.com/mkoldaev/BibleAndroid/tree/zh) | `zh` | ~1 140 ล้าน | 1189 / 31 032 | [`zh`](https://github.com/mkoldaev/BibleAndroid/tree/zh) | 和合本 (CUV) |
| 9 | ซิมบับเว, โมซัมบิก | [โชนา (chiShona)](https://github.com/mkoldaev/BibleAndroid/tree/sn) | `sn` | ~14 ล้าน | 1189 / 31 104 | [`sn`](https://github.com/mkoldaev/BibleAndroid/tree/sn) | Bhaibheri Dzvene (1949) |
| 10 | ซีเรีย, อิรัก, เลบานอน | [ซีเรีย (ܣܘܪܝܝܐ)](https://github.com/mkoldaev/BibleAndroid/tree/syr) | `syr` | พิธีกรรม | 1199 / 33 546 | [`syr`](https://github.com/mkoldaev/BibleAndroid/tree/syr) | Peshitta |
| 11 | ญี่ปุ่น | [ญี่ปุ่น (日本語)](https://github.com/mkoldaev/BibleAndroid/tree/jap) | `jap` | ~125 ล้าน | 1189 / 31 387 | [`jap`](https://github.com/mkoldaev/BibleAndroid/tree/jap) | 口語訳聖書 (Kougo-yaku) |
| 12 | ตุรกี, อิรัก, อิหร่าน, ซีเรีย | [เคิร์ด (Kurdî)](https://github.com/mkoldaev/BibleAndroid/tree/ku) | `ku` | ~30 ล้าน | 1189 / 31 103 | [`ku`](https://github.com/mkoldaev/BibleAndroid/tree/ku) | Kitêba Pîroz |
| 13 | ตุรกี, ไซปรัส | [ตุรกี (Türkçe)](https://github.com/mkoldaev/BibleAndroid/tree/tr) | `tr` | ~88 ล้าน | 1189 / 29 688 | [`tr`](https://github.com/mkoldaev/BibleAndroid/tree/tr) | Kutsal Kitap (Yeni Çeviri) |
| 14 | ทาจิกิสถาน | [ทาจิก (Тоҷикӣ)](https://github.com/mkoldaev/BibleAndroid/tree/tg) | `tg` | ~10 ล้าน | 1189 / 31 164 | [`tg`](https://github.com/mkoldaev/BibleAndroid/tree/tg) | Китоби Муқаддас (1992) |
| 15 | นครวาติกัน | [ละติน (Latina)](https://github.com/mkoldaev/BibleAndroid/tree/la) | `la` | พิธีกรรม | 1191 / 31 320 | [`la`](https://github.com/mkoldaev/BibleAndroid/tree/la) | Vulgata |
| 16 | นอร์เวย์ | [นอร์เวย์ (Norsk)](https://github.com/mkoldaev/BibleAndroid/tree/no) | `no` | ~5.5 ล้าน | 1189 / 31 836 | [`no`](https://github.com/mkoldaev/BibleAndroid/tree/no) | Det Norsk Bibelselskap (1930) |
| 17 | นานาชาติ | [เอสเปรันโต (Esperanto)](https://github.com/mkoldaev/BibleAndroid/tree/eo) | `eo` | ~2 ล้าน | 1189 / 31 102 | [`eo`](https://github.com/mkoldaev/BibleAndroid/tree/eo) | Londona Biblio (1926) |
| 18 | นิวซีแลนด์ | [เมารี (Te Reo Māori)](https://github.com/mkoldaev/BibleAndroid/tree/mi) | `mi` | ~0.2 ล้าน | 1189 / 31 102 | [`mi`](https://github.com/mkoldaev/BibleAndroid/tree/mi) | Te Paipera Tapu |
| 19 | บราซิล, โปรตุเกส, แองโกลา, โมซัมบิก | [โปรตุเกส (Português)](https://github.com/mkoldaev/BibleAndroid/tree/pt) | `pt` | ~265 ล้าน | 1189 / 31 100 | [`pt`](https://github.com/mkoldaev/BibleAndroid/tree/pt) | João Ferreira de Almeida |
| 20 | บอสเนียและเฮอร์เซโกวีนา | [บอสเนีย (Bosanski)](https://github.com/mkoldaev/BibleAndroid/tree/bs) | `bs` | ~2.5 ล้าน | 1189 / 31 103 | [`bs`](https://github.com/mkoldaev/BibleAndroid/tree/bs) | Biblija (Bosanski) |
| 21 | บังกลาเทศ, อินเดีย | [บังกลา (বাংলা)](https://github.com/mkoldaev/BibleAndroid/tree/bn) | `bn` | ~270 ล้าน | 1189 / 30 491 | [`bn`](https://github.com/mkoldaev/BibleAndroid/tree/bn) | Bengali ERV |
| 22 | บัลแกเรีย | [บัลแกเรีย (Български)](https://github.com/mkoldaev/BibleAndroid/tree/bg) | `bg` | ~8 ล้าน | 1189 / 31 101 | [`bg`](https://github.com/mkoldaev/BibleAndroid/tree/bg) | Българска Библия (1940) |
| 23 | ปากีสถาน, อินเดีย | [อูรดู (اردو)](https://github.com/mkoldaev/BibleAndroid/tree/ur) | `ur` | ~230 ล้าน | 1189 / 30 679 | [`ur`](https://github.com/mkoldaev/BibleAndroid/tree/ur) | Urdu Revised Version (OV) |
| 24 | ปากีสถาน, อินเดีย | [สินธิ (سنڌي)](https://github.com/mkoldaev/BibleAndroid/tree/sd) | `sd` | ~35 ล้าน | 1189 / 31 103 | [`sd`](https://github.com/mkoldaev/BibleAndroid/tree/sd) | Sindhi Bible |
| 25 | ปากีสถาน, อินเดีย | [ปัญจาบ (ਪੰਜਾਬੀ)](https://github.com/mkoldaev/BibleAndroid/tree/pa) | `pa` | ~120 ล้าน | 1189 / 31 104 | [`pa`](https://github.com/mkoldaev/BibleAndroid/tree/pa) | Punjabi IRV |
| 26 | ปารากวัย, อาร์เจนตินา | [กัวรานี (Avañe'ẽ)](https://github.com/mkoldaev/BibleAndroid/tree/gn) | `gn` | ~6.5 ล้าน | 1189 / 31 101 | [`gn`](https://github.com/mkoldaev/BibleAndroid/tree/gn) | Ñandejára Ñe'ẽ |
| 27 | ฝรั่งเศส, เบลเยียม, สวิตเซอร์แลนด์, แคนาดา | [ฝรั่งเศส (Français)](https://github.com/mkoldaev/BibleAndroid/tree/fr) | `fr` | ~310 ล้าน | 1189 / 31 102 | [`fr`](https://github.com/mkoldaev/BibleAndroid/tree/fr) | Louis Segond (1910) |
| 28 | ฟินแลนด์ | [ฟินแลนด์ (Suomi)](https://github.com/mkoldaev/BibleAndroid/tree/fi) | `fi` | ~5.5 ล้าน | 1189 / 31 360 | [`fi`](https://github.com/mkoldaev/BibleAndroid/tree/fi) | Pyhä Raamattu (1933/1938) |
| 29 | ฟิลิปปินส์ | [เซบู (Cebuano)](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | `ceb` | ~25 ล้าน | 1189 / 31 102 | [`ceb`](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | Ang Biblia (PBS) |
| 30 | ฟิลิปปินส์ | [ฟิลิปปินส์ (Tagalog)](https://github.com/mkoldaev/BibleAndroid/tree/tl) | `tl` | ~83 ล้าน | 1189 / 31 102 | [`tl`](https://github.com/mkoldaev/BibleAndroid/tree/tl) | Ang Dating Biblia (1905) |
| 31 | มองโกเลีย, จีน | [มองโกเลีย (Монгол)](https://github.com/mkoldaev/BibleAndroid/tree/mn) | `mn` | ~6 ล้าน | 1189 / 31 104 | [`mn`](https://github.com/mkoldaev/BibleAndroid/tree/mn) | Ариун Библи (2013) |
| 32 | มอลตา | [มอลตา (Malti)](https://github.com/mkoldaev/BibleAndroid/tree/mt) | `mt` | ~0.5 ล้าน | 1191 / 31 416 | [`mt`](https://github.com/mkoldaev/BibleAndroid/tree/mt) | Il-Bibbja (GBM) |
| 33 | มาซิโดเนียเหนือ | [มาซิโดเนีย (Македонски)](https://github.com/mkoldaev/BibleAndroid/tree/mk) | `mk` | ~2 ล้าน | 1189 / 31 373 | [`mk`](https://github.com/mkoldaev/BibleAndroid/tree/mk) | Македонска Библија |
| 34 | มาดากัสการ์ | [มาลากาซี (Malagasy)](https://github.com/mkoldaev/BibleAndroid/tree/mg) | `mg` | ~25 ล้าน | 1188 / 30 951 | [`mg`](https://github.com/mkoldaev/BibleAndroid/tree/mg) | Ny Baiboly (1865) |
| 35 | มาเลเซีย, บรูไน, สิงคโปร์ | [มาเลย์ (Bahasa Melayu)](https://github.com/mkoldaev/BibleAndroid/tree/ms) | `ms` | ~30 ล้าน | 1189 / 31 074 | [`ms`](https://github.com/mkoldaev/BibleAndroid/tree/ms) | Alkitab Berita Baik (1996) |
| 36 | ยูเครน | [ยูเครน (Українська)](https://github.com/mkoldaev/BibleAndroid/tree/uk) | `uk` | ~35 ล้าน | 1190 / 31 171 | [`uk`](https://github.com/mkoldaev/BibleAndroid/tree/uk) | Переклад Івана Огієнка |
| 37 | รวันดา, ยูกันดา, คองโก - กินชาซา | [รวันดา (Ikinyarwanda)](https://github.com/mkoldaev/BibleAndroid/tree/rw) | `rw` | ~15 ล้าน | 1189 / 31 145 | [`rw`](https://github.com/mkoldaev/BibleAndroid/tree/rw) | Bibiliya Yera (2001) |
| 38 | รัสเซีย | [บัชคีร์ (Башҡортса)](https://github.com/mkoldaev/BibleAndroid/tree/ba) | `ba` | ~1.2 ล้าน | 1189 / 30 909 | [`ba`](https://github.com/mkoldaev/BibleAndroid/tree/ba) | Изге Яҙма (2023) |
| 39 | รัสเซีย | [เชเชน (Нохчийн)](https://github.com/mkoldaev/BibleAndroid/tree/ce) | `ce` | ~1.5 ล้าน | 1189 / 31 160 | [`ce`](https://github.com/mkoldaev/BibleAndroid/tree/ce) | Делан Йозанаш |
| 40 | รัสเซีย, เบลารุส, คาซัคสถาน | [รัสเซีย (Русский)](https://github.com/mkoldaev/BibleAndroid/tree/ru) | `ru` | ~255 ล้าน | 1191 / 31 274 | [`ru`](https://github.com/mkoldaev/BibleAndroid/tree/ru) | Синодальный перевод |
| 41 | รัสเซีย, เบลารุส, ยูเครน, เซอร์เบีย | [เชอร์ชสลาวิก (Словѣ́ньскъ)](https://github.com/mkoldaev/BibleAndroid/tree/cu) | `cu` | พิธีกรรม | 1192 / 31 307 | [`cu`](https://github.com/mkoldaev/BibleAndroid/tree/cu) | Елизаветинская Библия (1757) |
| 42 | รัสเซีย | [ตาตาร์ (Татарча)](https://github.com/mkoldaev/BibleAndroid/tree/tt) | `tt` | ~5 ล้าน | 1189 / 31 078 | [`tt`](https://github.com/mkoldaev/BibleAndroid/tree/tt) | Изге Язма (2015) |
| 43 | รัสเซีย | [ชูวัช (Чӑвашла)](https://github.com/mkoldaev/BibleAndroid/tree/cv) | `cv` | ~1 ล้าน | 1189 / 31 054 | [`cv`](https://github.com/mkoldaev/BibleAndroid/tree/cv) | Сӑваплӑ Ҫыру |
| 44 | ลัตเวีย | [ลัตเวีย (Latviešu)](https://github.com/mkoldaev/BibleAndroid/tree/lv) | `lv` | ~1.8 ล้าน | 1188 / 31 146 | [`lv`](https://github.com/mkoldaev/BibleAndroid/tree/lv) | Latviešu Bībele (1965) |
| 45 | ลาว | [ลาว (ພາສາລາວ)](https://github.com/mkoldaev/BibleAndroid/tree/lo) | `lo` | ~7 ล้าน | 1189 / 30 468 | [`lo`](https://github.com/mkoldaev/BibleAndroid/tree/lo) | Lao Revised Version (2012) |
| 46 | ลิทัวเนีย | [ลิทัวเนีย (Lietuvių)](https://github.com/mkoldaev/BibleAndroid/tree/lt) | `lt` | ~3 ล้าน | 1189 / 31 374 | [`lt`](https://github.com/mkoldaev/BibleAndroid/tree/lt) | Lietuviška Biblija |
| 47 | ศรีลังกา | [สิงหล (සිංහල)](https://github.com/mkoldaev/BibleAndroid/tree/si) | `si` | ~17 ล้าน | 1189 / 31 102 | [`si`](https://github.com/mkoldaev/BibleAndroid/tree/si) | Sinhala NRSV |
| 48 | สวีเดน, ฟินแลนด์ | [สวีเดน (Svenska)](https://github.com/mkoldaev/BibleAndroid/tree/sv) | `sv` | ~10.5 ล้าน | 1189 / 31 424 | [`sv`](https://github.com/mkoldaev/BibleAndroid/tree/sv) | Svenska 1917 |
| 49 | สหรัฐอเมริกา, สหราชอาณาจักร, แคนาดา, ออสเตรเลีย | [อังกฤษ (English)](https://github.com/mkoldaev/BibleAndroid/tree/en) | `en` | ~1 500 ล้าน | 1189 / 31 094 | [`en`](https://github.com/mkoldaev/BibleAndroid/tree/en) | King James Version (KJV) |
| 50 | สหราชอาณาจักร | [เวลส์ (Cymraeg)](https://github.com/mkoldaev/BibleAndroid/tree/cy) | `cy` | ~0.9 ล้าน | 1189 / 30 764 | [`cy`](https://github.com/mkoldaev/BibleAndroid/tree/cy) | Beibl Cymraeg (2015) |
| 51 | สหราชอาณาจักร | [เกลิกสกอต (Gàidhlig)](https://github.com/mkoldaev/BibleAndroid/tree/gd) | `gd` | ~0.1 ล้าน | 1189 / 31 104 | [`gd`](https://github.com/mkoldaev/BibleAndroid/tree/gd) | Am Bìoball Gàidhlig |
| 52 | สเปน, อันดอร์รา | [คาตาลัน (Català)](https://github.com/mkoldaev/BibleAndroid/tree/ca) | `ca` | ~10 ล้าน | 1189 / 31 012 | [`ca`](https://github.com/mkoldaev/BibleAndroid/tree/ca) | Bíblia Catalana Interconfessional |
| 53 | สเปน, เม็กซิโก, อาร์เจนตินา, โคลอมเบีย | [สเปน (Español)](https://github.com/mkoldaev/BibleAndroid/tree/es) | `es` | ~560 ล้าน | 1189 / 31 056 | [`es`](https://github.com/mkoldaev/BibleAndroid/tree/es) | Reina-Valera |
| 54 | สเปน, ฝรั่งเศส | [บาสก์ (Euskara)](https://github.com/mkoldaev/BibleAndroid/tree/eu) | `eu` | ~0.8 ล้าน | 1189 / 30 846 | [`eu`](https://github.com/mkoldaev/BibleAndroid/tree/eu) | Elizen Arteko Biblia (2008) |
| 55 | สเปน | [กาลิเซีย (Galego)](https://github.com/mkoldaev/BibleAndroid/tree/gl) | `gl` | ~2.4 ล้าน | 1188 / 31 280 | [`gl`](https://github.com/mkoldaev/BibleAndroid/tree/gl) | A Biblia Galega (SEPT) |
| 56 | สโลวะเกีย | [สโลวัก (Slovenčina)](https://github.com/mkoldaev/BibleAndroid/tree/sk) | `sk` | ~5.4 ล้าน | 1197 / 31 711 | [`sk`](https://github.com/mkoldaev/BibleAndroid/tree/sk) | Katolícky preklad SSV |
| 57 | สโลวีเนีย | [สโลวีเนีย (Slovenščina)](https://github.com/mkoldaev/BibleAndroid/tree/sl) | `sl` | ~2.5 ล้าน | 1189 / 31 102 | [`sl`](https://github.com/mkoldaev/BibleAndroid/tree/sl) | Slovenski standardni prevod |
| 58 | อัฟกานิสถาน, ปากีสถาน | [พัชโต (پښتو)](https://github.com/mkoldaev/BibleAndroid/tree/ps) | `ps` | ~55 ล้าน | 1189 / 30 280 | [`ps`](https://github.com/mkoldaev/BibleAndroid/tree/ps) | Pashto Bible (2019) |
| 59 | อาร์เมเนีย | [อาร์เมเนีย (Հայերեն)](https://github.com/mkoldaev/BibleAndroid/tree/hy) | `hy` | ~6 ล้าน | 1195 / 31 544 | [`hy`](https://github.com/mkoldaev/BibleAndroid/tree/hy) | Etchmiadzin (1994) |
| 60 | อาเซอร์ไบจาน | [อาเซอร์ไบจาน (Azərbaycan)](https://github.com/mkoldaev/BibleAndroid/tree/az) | `az` | ~35 ล้าน | 1189 / 31 057 | [`az`](https://github.com/mkoldaev/BibleAndroid/tree/az) | Müqəddəs Kitab |
| 61 | อิตาลี, สวิตเซอร์แลนด์ | [อิตาลี (Italiano)](https://github.com/mkoldaev/BibleAndroid/tree/it) | `it` | ~68 ล้าน | 1189 / 31 102 | [`it`](https://github.com/mkoldaev/BibleAndroid/tree/it) | Riveduta / Diodati |
| 62 | อินโดนีเซีย | [อินโดนีเซีย (Bahasa Indonesia)](https://github.com/mkoldaev/BibleAndroid/tree/id) | `id` | ~200 ล้าน | 1189 / 31 172 | [`id`](https://github.com/mkoldaev/BibleAndroid/tree/id) | Alkitab Indonesia (TL) |
| 63 | อินโดนีเซีย | [ชวา (Basa Jawa)](https://github.com/mkoldaev/BibleAndroid/tree/jv) | `jv` | ~80 ล้าน | 1189 / 31 172 | [`jv`](https://github.com/mkoldaev/BibleAndroid/tree/jv) | Kitab Suci (LAI) |
| 64 | อินโดนีเซีย | [ซุนดา (Basa Sunda)](https://github.com/mkoldaev/BibleAndroid/tree/su) | `su` | ~42 ล้าน | 1189 / 30 247 | [`su`](https://github.com/mkoldaev/BibleAndroid/tree/su) | Kitab Suci (LAI) |
| 65 | อิสราเอล | [ฮิบรู (עברית)](https://github.com/mkoldaev/BibleAndroid/tree/heb) | `heb` | ~9.5 ล้าน | 1189 / 31 102 | [`heb`](https://github.com/mkoldaev/BibleAndroid/tree/heb) | Masoretic OT + NT |
| 66 | อิหร่าน, อัฟกานิสถาน | [เปอร์เซีย (فارسی)](https://github.com/mkoldaev/BibleAndroid/tree/fa) | `fa` | ~110 ล้าน | 1189 / 31 052 | [`fa`](https://github.com/mkoldaev/BibleAndroid/tree/fa) | Tarjumeh-ye Qadim |
| 67 | อียิปต์, ซาอุดีอาระเบีย, อิรัก, โมร็อกโก | [อาหรับ (العربية)](https://github.com/mkoldaev/BibleAndroid/tree/ara) | `ara` | ~380 ล้าน | 1189 / 31 102 | [`ara`](https://github.com/mkoldaev/BibleAndroid/tree/ara) | Smith & Van Dyke |
| 68 | อุซเบกิสถาน, อัฟกานิสถาน | [อุซเบก (Oʻzbekcha)](https://github.com/mkoldaev/BibleAndroid/tree/uz) | `uz` | ~45 ล้าน | 1189 / 31 161 | [`uz`](https://github.com/mkoldaev/BibleAndroid/tree/uz) | Muqaddas Kitob (UZB) |
| 69 | ฮังการี | [ฮังการี (Magyar)](https://github.com/mkoldaev/BibleAndroid/tree/hu) | `hu` | ~13 ล้าน | 1189 / 31 340 | [`hu`](https://github.com/mkoldaev/BibleAndroid/tree/hu) | Károli Gáspár |
| 70 | เกาหลีใต้, เกาหลีเหนือ | [เกาหลี (한국어)](https://github.com/mkoldaev/BibleAndroid/tree/ko) | `ko` | ~82 ล้าน | 1189 / 31 287 | [`ko`](https://github.com/mkoldaev/BibleAndroid/tree/ko) | 개역한글판 (KRV 1961) |
| 71 | เช็ก | [เช็ก (Čeština)](https://github.com/mkoldaev/BibleAndroid/tree/cs) | `cs` | ~10.7 ล้าน | 1189 / 31 353 | [`cs`](https://github.com/mkoldaev/BibleAndroid/tree/cs) | Bible kralická (BKR) |
| 72 | เซอร์เบีย, มอนเตเนโกร, บอสเนียและเฮอร์เซโกวีนา | [เซอร์เบีย (Српски)](https://github.com/mkoldaev/BibleAndroid/tree/sr) | `sr` | ~9 ล้าน | 1189 / 31 375 | [`sr`](https://github.com/mkoldaev/BibleAndroid/tree/sr) | Даничић–Караџић |
| 73 | เดนมาร์ก, กรีนแลนด์ | [เดนมาร์ก (Dansk)](https://github.com/mkoldaev/BibleAndroid/tree/da) | `da` | ~6 ล้าน | 1189 / 31 375 | [`da`](https://github.com/mkoldaev/BibleAndroid/tree/da) | Dansk Bibel (1931/1933) |
| 74 | เติร์กเมนิสถาน | [เติร์กเมน (Türkmençe)](https://github.com/mkoldaev/BibleAndroid/tree/tk) | `tk` | ~7 ล้าน | 1189 / 30 540 | [`tk`](https://github.com/mkoldaev/BibleAndroid/tree/tk) | Mukaddes Kitap (2016) |
| 75 | เนปาล, อินเดีย, ภูฏาน | [เนปาล (नेपाली)](https://github.com/mkoldaev/BibleAndroid/tree/ne) | `ne` | ~25 ล้าน | 1189 / 30 548 | [`ne`](https://github.com/mkoldaev/BibleAndroid/tree/ne) | Nepali Bible (NBS) |
| 76 | เนเธอร์แลนด์, เบลเยียม, ซูรินาเม | [ดัตช์ (Nederlands)](https://github.com/mkoldaev/BibleAndroid/tree/du) | `du` | ~25 ล้าน | 1189 / 31 352 | [`du`](https://github.com/mkoldaev/BibleAndroid/tree/du) | Statenvertaling |
| 77 | เบลารุส | [เบลารุส (Беларуская)](https://github.com/mkoldaev/BibleAndroid/tree/be) | `be` | ~6 ล้าน | 1190 / 31 151 | [`be`](https://github.com/mkoldaev/BibleAndroid/tree/be) | Пераклад Васіля Сёмухі |
| 78 | เปรู, โบลิเวีย, เอกวาดอร์ | [เคชวา (Runasimi)](https://github.com/mkoldaev/BibleAndroid/tree/qu) | `qu` | ~8 ล้าน | 1189 / 30 871 | [`qu`](https://github.com/mkoldaev/BibleAndroid/tree/qu) | Diospa Simin Qellqa (2010) |
| 79 | เมียนมา (พม่า) | [พม่า (မြန်မာဘာသာ)](https://github.com/mkoldaev/BibleAndroid/tree/my) | `my` | ~43 ล้าน | 1189 / 29 046 | [`my`](https://github.com/mkoldaev/BibleAndroid/tree/my) | Judson Bible (1928) |
| 80 | เยอรมนี, ออสเตรีย, สวิตเซอร์แลนด์ | [เยอรมัน (Deutsch)](https://github.com/mkoldaev/BibleAndroid/tree/de) | `de` | ~130 ล้าน | 1189 / 31 077 | [`de`](https://github.com/mkoldaev/BibleAndroid/tree/de) | Lutherbibel |
| 81 | เวียดนาม | [เวียดนาม (Tiếng Việt)](https://github.com/mkoldaev/BibleAndroid/tree/vi) | `vi` | ~86 ล้าน | 1189 / 31 375 | [`vi`](https://github.com/mkoldaev/BibleAndroid/tree/vi) | Bản Truyền Thống (1934) |
| 82 | เอธิโอเปีย, เคนยา | [โอโรโม (Afaan Oromoo)](https://github.com/mkoldaev/BibleAndroid/tree/om) | `om` | ~40 ล้าน | 1189 / 31 068 | [`om`](https://github.com/mkoldaev/BibleAndroid/tree/om) | Macaafa Qulqulluu |
| 83 | เอธิโอเปีย | [อัมฮารา (አማርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/am) | `am` | ~57 ล้าน | 1189 / 30 356 | [`am`](https://github.com/mkoldaev/BibleAndroid/tree/am) | Haile Selassie 1962 |
| 84 | เอริเทรีย, เอธิโอเปีย | [ติกริญญา (ትግርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/ti) | `ti` | ~9 ล้าน | 1189 / 30 740 | [`ti`](https://github.com/mkoldaev/BibleAndroid/tree/ti) | መጽሓፍ ቅዱስ (Tigrinya) |
| 85 | เอสโตเนีย | [เอสโตเนีย (Eesti)](https://github.com/mkoldaev/BibleAndroid/tree/et) | `et` | ~1.1 ล้าน | 1189 / 31 458 | [`et`](https://github.com/mkoldaev/BibleAndroid/tree/et) | Eesti Piibel (1997) |
| 86 | เฮติ | [เฮติครีโอล (Kreyòl)](https://github.com/mkoldaev/BibleAndroid/tree/ht) | `ht` | ~12 ล้าน | 1189 / 31 103 | [`ht`](https://github.com/mkoldaev/BibleAndroid/tree/ht) | Bib La (BSA) |
| 87 | แทนซาเนีย, เคนยา, ยูกันดา, คองโก - กินชาซา | [สวาฮีลี (Kiswahili)](https://github.com/mkoldaev/BibleAndroid/tree/sw) | `sw` | ~100 ล้าน | 1189 / 31 052 | [`sw`](https://github.com/mkoldaev/BibleAndroid/tree/sw) | Swahili Union Version (SUV) |
| 88 | แอฟริกาใต้, นามิเบีย | [แอฟริกานส์ (Afrikaans)](https://github.com/mkoldaev/BibleAndroid/tree/af) | `af` | ~17 ล้าน | 1189 / 31 203 | [`af`](https://github.com/mkoldaev/BibleAndroid/tree/af) | Afrikaans 1933/1953 |
| 89 | แอฟริกาใต้ | [คะห์โอซา (isiXhosa)](https://github.com/mkoldaev/BibleAndroid/tree/xh) | `xh` | ~20 ล้าน | 1189 / 30 698 | [`xh`](https://github.com/mkoldaev/BibleAndroid/tree/xh) | IBhayibhile (1996) |
| 90 | แอฟริกาใต้ | [ซูลู (isiZulu)](https://github.com/mkoldaev/BibleAndroid/tree/zu) | `zu` | ~28 ล้าน | 1189 / 31 103 | [`zu`](https://github.com/mkoldaev/BibleAndroid/tree/zu) | IBhayibheli Elingcwele (2020) |
| 91 | แอลเบเนีย, โคโซโว | [แอลเบเนีย (Shqip)](https://github.com/mkoldaev/BibleAndroid/tree/sq) | `sq` | ~7.5 ล้าน | 1189 / 31 375 | [`sq`](https://github.com/mkoldaev/BibleAndroid/tree/sq) | Bibla Shqip |
| 92 | โครเอเชีย, บอสเนียและเฮอร์เซโกวีนา | [โครเอเชีย (Hrvatski)](https://github.com/mkoldaev/BibleAndroid/tree/hr) | `hr` | ~5.5 ล้าน | 1191 / 31 607 | [`hr`](https://github.com/mkoldaev/BibleAndroid/tree/hr) | Biblija (Hrvatski) |
| 93 | โซมาเลีย, เอธิโอเปีย, จิบูตี | [โซมาลี (Soomaali)](https://github.com/mkoldaev/BibleAndroid/tree/so) | `so` | ~22 ล้าน | 1189 / 31 103 | [`so`](https://github.com/mkoldaev/BibleAndroid/tree/so) | Kitaabka Quduuska ah (2018) |
| 94 | โปแลนด์ | [โปแลนด์ (Polski)](https://github.com/mkoldaev/BibleAndroid/tree/pl) | `pl` | ~40 ล้าน | 1189 / 62 419 | [`pl`](https://github.com/mkoldaev/BibleAndroid/tree/pl) | Biblia Gdańska (1881) |
| 95 | โรมาเนีย, มอลโดวา | [โรมาเนีย (Română)](https://github.com/mkoldaev/BibleAndroid/tree/ro) | `ro` | ~24 ล้าน | 1189 / 31 375 | [`ro`](https://github.com/mkoldaev/BibleAndroid/tree/ro) | Dumitru Cornilescu |
| 96 | ไทย | **▶ ไทย** | `th` | ~61 ล้าน | 1189 / 31 375 | [`th`](https://github.com/mkoldaev/BibleAndroid/tree/th) | Thai KJV |
| 97 | ไนจีเรีย, ไนเจอร์, กานา | [เฮาซา (Hausa)](https://github.com/mkoldaev/BibleAndroid/tree/ha) | `ha` | ~75 ล้าน | 1189 / 31 087 | [`ha`](https://github.com/mkoldaev/BibleAndroid/tree/ha) | Littafi Mai-tsarki (2013) |
| 98 | ไนจีเรีย | [อิกโบ (Igbo)](https://github.com/mkoldaev/BibleAndroid/tree/ig) | `ig` | ~30 ล้าน | 1189 / 31 103 | [`ig`](https://github.com/mkoldaev/BibleAndroid/tree/ig) | Baịbụl Nsọ (2006) |
| 99 | ไนจีเรีย, เบนิน, โตโก | [โยรูบา (Yorùbá)](https://github.com/mkoldaev/BibleAndroid/tree/yo) | `yo` | ~45 ล้าน | 1189 / 31 101 | [`yo`](https://github.com/mkoldaev/BibleAndroid/tree/yo) | Bíbélì Mímọ́ (2010) |
| 100 | ไอซ์แลนด์ | [ไอซ์แลนด์ (Íslenska)](https://github.com/mkoldaev/BibleAndroid/tree/is) | `is` | ~0.38 ล้าน | 1189 / 31 383 | [`is`](https://github.com/mkoldaev/BibleAndroid/tree/is) | Íslenska Biblían (1981) |
| 101 | ไอร์แลนด์ | [ไอริช (Gaeilge)](https://github.com/mkoldaev/BibleAndroid/tree/ga) | `ga` | ~1.8 ล้าน | 1189 / 31 102 | [`ga`](https://github.com/mkoldaev/BibleAndroid/tree/ga) | An Bíobla Naofa (1817) |
| 102 | อินเดีย | [มราฐี (मराठी)](https://github.com/mkoldaev/BibleAndroid/tree/mr) | `mr` | ~95 ล้าน | 1189 / 30 441 | [`mr`](https://github.com/mkoldaev/BibleAndroid/tree/mr) | Marathi OV (BSI) |
| 103 | อินเดีย | [ฮินดี (हिन्दी)](https://github.com/mkoldaev/BibleAndroid/tree/hin) | `hin` | ~610 ล้าน | 1189 / 31 066 | [`hin`](https://github.com/mkoldaev/BibleAndroid/tree/hin) | Hindi OV (BSI) |
| 104 | อินเดีย | [อัสสัม (অসমীয়া)](https://github.com/mkoldaev/BibleAndroid/tree/as) | `as` | ~15 ล้าน | 1189 / 31 093 | [`as`](https://github.com/mkoldaev/BibleAndroid/tree/as) | Assamese OV (BSI) |
| 105 | อินเดีย | [คุชราต (ગુજરાતી)](https://github.com/mkoldaev/BibleAndroid/tree/gu) | `gu` | ~60 ล้าน | 1189 / 30 928 | [`gu`](https://github.com/mkoldaev/BibleAndroid/tree/gu) | Gujarati OV (BSI) |
| 106 | อินเดีย | [โอดิยา (ଓଡ଼ିଆ)](https://github.com/mkoldaev/BibleAndroid/tree/or) | `or` | ~35 ล้าน | 1189 / 31 102 | [`or`](https://github.com/mkoldaev/BibleAndroid/tree/or) | Odia OV (BSI) |
| 107 | อินเดีย, ศรีลังกา, สิงคโปร์ | [ทมิฬ (தமிழ்)](https://github.com/mkoldaev/BibleAndroid/tree/tam) | `tam` | ~85 ล้าน | 1189 / 31 303 | [`tam`](https://github.com/mkoldaev/BibleAndroid/tree/tam) | Tamil OV (BSI) |
| 108 | อินเดีย | [เตลูกู (తెలుగు)](https://github.com/mkoldaev/BibleAndroid/tree/te) | `te` | ~95 ล้าน | 1189 / 31 100 | [`te`](https://github.com/mkoldaev/BibleAndroid/tree/te) | Telugu OV (BSI) |
| 109 | อินเดีย | [กันนาดา (ಕನ್ನಡ)](https://github.com/mkoldaev/BibleAndroid/tree/kn) | `kn` | ~55 ล้าน | 1189 / 31 103 | [`kn`](https://github.com/mkoldaev/BibleAndroid/tree/kn) | Kannada BSI |
| 110 | อินเดีย | [มาลายาลัม (മലയാളം)](https://github.com/mkoldaev/BibleAndroid/tree/ml) | `ml` | ~38 ล้าน | 1189 / 31 098 | [`ml`](https://github.com/mkoldaev/BibleAndroid/tree/ml) | Satyavedapustakam (1910) |
