# ພຣະຄຳພີ (Android) — ພາສາລາວ (`lo`)

ແອັບພະຄຳພີແບບອອຟໄລສຳລັບ Android (Kotlin + Jetpack Compose + SQLite FTS5) ສ້າງຈາກ BibleXML.

- **ລະຫັດພາສາ**: `lo`
- **ແພັກເກັດ Android**: `site.theholybible.lobible`
- **ສາຂາ Git**: [`lo`](https://github.com/mkoldaev/BibleAndroid/tree/lo)
- **ປະເທດ**: ລາວ
- **ຜູ້ເວົ້າ**: ~7 ລ້ານ
- **ການແປ**: Lao Revised Version (2012)
- **ເນື້ອໃນ**: **66 ພຣະທຳ**, **1189 ບົດ**, **30 468 ຂໍ້**
- **ເວັບໄຊ**: [theholybible.site](https://theholybible.site)
- **ນະໂຍບາຍຄວາມເປັນສ່ວນຕົວ**: [theholybible.site/privacy.html](https://theholybible.site/privacy.html)

## ຄຸນສົມບັດຫຼັກ

- ໜ້າຕາອ່ານແບບປຶ້ມທີ່ລຽບງ່າຍ: 4 ທີມ (ອັດຕະໂນມັດ, ເຈ້ຍ `#FAF8F4`, ສະຫວ່າງ `#FFFFFF`, ມືດ `#141414`), ຂະໜາດຕົວອັກສອນ `21 pt` (`14..40 pt`), ບຸກມາກ, ສຳເນົາ ແລະ ແບ່ງປັນ, ບັນທຶກຕຳແໜ່ງອ່ານ, ຮອງຮັບ RTL.
- ຄົ້ນຫາຂໍ້ຄວາມທັງໝົດແບບອອຟໄລທັນທີ (SQLite FTS5 + BM25): ດັດຊະນີສ້າງໄວ້ລ່ວງໜ້າ (`0 ms`), ຮອງຮັບ `trigram`, ກັ່ນຕອງຕາມປຶ້ມ ຫຼື ພັນທະສັນຍາ.
- ອອຟໄລ 100% ແລະ ເປັນສ່ວນຕົວ: **0 ສິດອະນຸຍາດ** ໃນ `AndroidManifest.xml`, Android 16 (`targetSdk = 36`, `minSdk = 24`), 16 KB page size, Edge-to-edge, AAB.

## ທ່າທາງການອ່ານ

| ທ່າທາງ | ການເຮັດວຽກ |
|---|---|
| ປັດ 1 ນິ້ວໄປທາງຊ້າຍ (`←`) | ບົດຕໍ່ໄປ |
| ປັດ 1 ນິ້ວໄປທາງຂວາ (`→`) | ບົດກ່ອນໜ້າ |
| ປັດ 2 ນິ້ວໄປທາງຊ້າຍ (`←`) | ປຶ້ມຕໍ່ໄປ |
| ປັດ 2 ນິ້ວໄປທາງຂວາ (`→`) | ປຶ້ມກ່ອນໜ້າ |
| ຖ່າງ / ຫຍິບ 2 ນິ້ວ | ຂະຫຍາຍ / ຫຍໍ້ຂະໜາດຕົວອັກສອນ (`14..40 pt`) |

## ການສ້າງແບບໄວ (Android)

ຕ້ອງການ JDK 17, Android SDK (`platforms;android-36`, `build-tools;36.0.0`) ແລະ Python 3 ພ້ອມ `pillow`.

```bash
git clone -b lo --single-branch https://github.com/mkoldaev/BibleAndroid.git
cd BibleAndroid
./gradlew assembleRelease bundleRelease
```

## ແຜນທີ່ຄອບຄຸມທົ່ວໂລກ (110 ພາສາ)

![ແຜນທີ່ຄອບຄຸມທົ່ວໂລກ (110 ພາສາ)](./world_coverage_110.svg)

## ທັງໝົດ 110 ພາສາຂອງໂຄງການ (ຕາມປະເທດ)

| # | ປະເທດ | ພາສາ | ລະຫັດພາສາ | ຜູ້ເວົ້າ | ບົດ / ຂໍ້ | ສາຂາ | ການແປ |
|---:|---|---|---|---:|---:|---|---|
| 1 | ກຣີຊ, ໄຊປຣັສ | [ກຣີກ (Ελληνικά)](https://github.com/mkoldaev/BibleAndroid/tree/gr) | `gr` | ~13.5 ລ້ານ | 1189 / 31 102 | [`gr`](https://github.com/mkoldaev/BibleAndroid/tree/gr) | Vamvas |
| 2 | ກຳປູເຈຍ | [ຂະເໝນ (ភាសាខ្មែរ)](https://github.com/mkoldaev/BibleAndroid/tree/km) | `km` | ~18 ລ້ານ | 1189 / 31 102 | [`km`](https://github.com/mkoldaev/BibleAndroid/tree/km) | Khmer Standard Version (2005) |
| 3 | ຄອງໂກ - ຄິນຊາຊາ, ຄອງໂກ - ບຣາຊາວິວ | [ລິງກາລາ (Lingála)](https://github.com/mkoldaev/BibleAndroid/tree/ln) | `ln` | ~40 ລ້ານ | 1188 / 31 148 | [`ln`](https://github.com/mkoldaev/BibleAndroid/tree/ln) | Biblia Lingala (2020) |
| 4 | ຄາຊັກສະຖານ | [ຄາຊັກ (Қазақша)](https://github.com/mkoldaev/BibleAndroid/tree/kk) | `kk` | ~16 ລ້ານ | 1189 / 31 062 | [`kk`](https://github.com/mkoldaev/BibleAndroid/tree/kk) | Киелі Кітап |
| 5 | ຄຽກກິດສະຖານ | [ເກຍກີສ (Кыргызча)](https://github.com/mkoldaev/BibleAndroid/tree/ky) | `ky` | ~5 ລ້ານ | 1189 / 31 129 | [`ky`](https://github.com/mkoldaev/BibleAndroid/tree/ky) | Ыйык Китеп (2004) |
| 6 | ຈີນ, ຄາຊັກສະຖານ | [ອຸຍເຄີ (ئۇيغۇرچە)](https://github.com/mkoldaev/BibleAndroid/tree/ug) | `ug` | ~13 ລ້ານ | 1189 / 30 779 | [`ug`](https://github.com/mkoldaev/BibleAndroid/tree/ug) | Муқәддәс Китап |
| 7 | ຈີນ, ໄຕ້ຫວັນ, ສິງກະໂປ | [ຈີນ (中文)](https://github.com/mkoldaev/BibleAndroid/tree/zh) | `zh` | ~1 140 ລ້ານ | 1189 / 31 032 | [`zh`](https://github.com/mkoldaev/BibleAndroid/tree/zh) | 和合本 (CUV) |
| 8 | ຈໍເຈຍ | [ຈໍຈຽນ (ქართული)](https://github.com/mkoldaev/BibleAndroid/tree/ka) | `ka` | ~4 ລ້ານ | 1191 / 31 319 | [`ka`](https://github.com/mkoldaev/BibleAndroid/tree/ka) | Georgian Patriarchate |
| 9 | ຊິມບັບເວ, ໂມແຊມບິກ | [ໂຊນາ (chiShona)](https://github.com/mkoldaev/BibleAndroid/tree/sn) | `sn` | ~14 ລ້ານ | 1189 / 31 104 | [`sn`](https://github.com/mkoldaev/BibleAndroid/tree/sn) | Bhaibheri Dzvene (1949) |
| 10 | ຊີເຣຍ, ອີຣັກ, ເລບານອນ | [ຊີເລຍ (ܣܘܪܝܝܐ)](https://github.com/mkoldaev/BibleAndroid/tree/syr) | `syr` | ສາສະໜາ | 1199 / 33 546 | [`syr`](https://github.com/mkoldaev/BibleAndroid/tree/syr) | Peshitta |
| 11 | ຍີ່ປຸ່ນ | [ຍີ່ປຸ່ນ (日本語)](https://github.com/mkoldaev/BibleAndroid/tree/jap) | `jap` | ~125 ລ້ານ | 1189 / 31 387 | [`jap`](https://github.com/mkoldaev/BibleAndroid/tree/jap) | 口語訳聖書 (Kougo-yaku) |
| 12 | ທາຈິກິດສະຖານ | [ທາຈິກ (Тоҷикӣ)](https://github.com/mkoldaev/BibleAndroid/tree/tg) | `tg` | ~10 ລ້ານ | 1189 / 31 164 | [`tg`](https://github.com/mkoldaev/BibleAndroid/tree/tg) | Китоби Муқаддас (1992) |
| 13 | ທານຊາເນຍ, ເຄນຢາ, ອູການດາ, ຄອງໂກ - ຄິນຊາຊາ | [ຊວາຮີລິ (Kiswahili)](https://github.com/mkoldaev/BibleAndroid/tree/sw) | `sw` | ~100 ລ້ານ | 1189 / 31 052 | [`sw`](https://github.com/mkoldaev/BibleAndroid/tree/sw) | Swahili Union Version (SUV) |
| 14 | ນະຄອນ ວາຕິກັນ | [ລາຕິນ (Latina)](https://github.com/mkoldaev/BibleAndroid/tree/la) | `la` | ສາສະໜາ | 1191 / 31 320 | [`la`](https://github.com/mkoldaev/BibleAndroid/tree/la) | Vulgata |
| 15 | ນິວຊີແລນ | [ມາວຣິ (Te Reo Māori)](https://github.com/mkoldaev/BibleAndroid/tree/mi) | `mi` | ~0.2 ລ້ານ | 1189 / 31 102 | [`mi`](https://github.com/mkoldaev/BibleAndroid/tree/mi) | Te Paipera Tapu |
| 16 | ນໍເວ | [ນໍເວຍ (Norsk)](https://github.com/mkoldaev/BibleAndroid/tree/no) | `no` | ~5.5 ລ້ານ | 1189 / 31 836 | [`no`](https://github.com/mkoldaev/BibleAndroid/tree/no) | Det Norsk Bibelselskap (1930) |
| 17 | ບຣາຊິວ, ພອລທູໂກ, ແອງໂກລາ, ໂມແຊມບິກ | [ປອກຕຸຍກິສ (Português)](https://github.com/mkoldaev/BibleAndroid/tree/pt) | `pt` | ~265 ລ້ານ | 1189 / 31 100 | [`pt`](https://github.com/mkoldaev/BibleAndroid/tree/pt) | João Ferreira de Almeida |
| 18 | ບອດສະເນຍ ແລະ ແຮສໂກວີນາ | [ບອສນຽນ (Bosanski)](https://github.com/mkoldaev/BibleAndroid/tree/bs) | `bs` | ~2.5 ລ້ານ | 1189 / 31 103 | [`bs`](https://github.com/mkoldaev/BibleAndroid/tree/bs) | Biblija (Bosanski) |
| 19 | ບັງກະລາເທດ, ອິນເດຍ | [ເບັງກາລີ (বাংলা)](https://github.com/mkoldaev/BibleAndroid/tree/bn) | `bn` | ~270 ລ້ານ | 1189 / 30 491 | [`bn`](https://github.com/mkoldaev/BibleAndroid/tree/bn) | Bengali ERV |
| 20 | ບັງກາເຣຍ | [ບັງກາຣຽນ (Български)](https://github.com/mkoldaev/BibleAndroid/tree/bg) | `bg` | ~8 ລ້ານ | 1189 / 31 101 | [`bg`](https://github.com/mkoldaev/BibleAndroid/tree/bg) | Българска Библия (1940) |
| 21 | ປາກິດສະຖານ, ອິນເດຍ | [ອູຣດູ (اردو)](https://github.com/mkoldaev/BibleAndroid/tree/ur) | `ur` | ~230 ລ້ານ | 1189 / 30 679 | [`ur`](https://github.com/mkoldaev/BibleAndroid/tree/ur) | Urdu Revised Version (OV) |
| 22 | ປາກິດສະຖານ, ອິນເດຍ | [ສິນທິ (سنڌي)](https://github.com/mkoldaev/BibleAndroid/tree/sd) | `sd` | ~35 ລ້ານ | 1189 / 31 103 | [`sd`](https://github.com/mkoldaev/BibleAndroid/tree/sd) | Sindhi Bible |
| 23 | ປາກິດສະຖານ, ອິນເດຍ | [ປັນຈາບີ (ਪੰਜਾਬੀ)](https://github.com/mkoldaev/BibleAndroid/tree/pa) | `pa` | ~120 ລ້ານ | 1189 / 31 104 | [`pa`](https://github.com/mkoldaev/BibleAndroid/tree/pa) | Punjabi IRV |
| 24 | ຝຣັ່ງ, ເບວຢຽມ, ສະວິດເຊີແລນ, ແຄນາດາ | [ຝຣັ່ງ (Français)](https://github.com/mkoldaev/BibleAndroid/tree/fr) | `fr` | ~310 ລ້ານ | 1189 / 31 102 | [`fr`](https://github.com/mkoldaev/BibleAndroid/tree/fr) | Louis Segond (1910) |
| 25 | ພາຣາກວຍ, ອາເຈນທິນາ | [ກົວຣານີ (Avañe'ẽ)](https://github.com/mkoldaev/BibleAndroid/tree/gn) | `gn` | ~6.5 ລ້ານ | 1189 / 31 101 | [`gn`](https://github.com/mkoldaev/BibleAndroid/tree/gn) | Ñandejára Ñe'ẽ |
| 26 | ຟິນແລນ | [ຟິນນິຊ (Suomi)](https://github.com/mkoldaev/BibleAndroid/tree/fi) | `fi` | ~5.5 ລ້ານ | 1189 / 31 360 | [`fi`](https://github.com/mkoldaev/BibleAndroid/tree/fi) | Pyhä Raamattu (1933/1938) |
| 27 | ຟິລິບປິນ | [ຊີບູໂນ (Cebuano)](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | `ceb` | ~25 ລ້ານ | 1189 / 31 102 | [`ceb`](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | Ang Biblia (PBS) |
| 28 | ຟິລິບປິນ | [ຟີລິປີໂນ (Tagalog)](https://github.com/mkoldaev/BibleAndroid/tree/tl) | `tl` | ~83 ລ້ານ | 1189 / 31 102 | [`tl`](https://github.com/mkoldaev/BibleAndroid/tree/tl) | Ang Dating Biblia (1905) |
| 29 | ມອງໂກເລຍ, ຈີນ | [ມອງໂກເລຍ (Монгол)](https://github.com/mkoldaev/BibleAndroid/tree/mn) | `mn` | ~6 ລ້ານ | 1189 / 31 104 | [`mn`](https://github.com/mkoldaev/BibleAndroid/tree/mn) | Ариун Библи (2013) |
| 30 | ມອນທາ | [ມອລທີສ (Malti)](https://github.com/mkoldaev/BibleAndroid/tree/mt) | `mt` | ~0.5 ລ້ານ | 1191 / 31 416 | [`mt`](https://github.com/mkoldaev/BibleAndroid/tree/mt) | Il-Bibbja (GBM) |
| 31 | ມາດາກາສະກາ | [ມາລາກາສຊີ (Malagasy)](https://github.com/mkoldaev/BibleAndroid/tree/mg) | `mg` | ~25 ລ້ານ | 1188 / 30 951 | [`mg`](https://github.com/mkoldaev/BibleAndroid/tree/mg) | Ny Baiboly (1865) |
| 32 | ມາເລເຊຍ, ບຣູໄນ, ສິງກະໂປ | [ມາເລ (Bahasa Melayu)](https://github.com/mkoldaev/BibleAndroid/tree/ms) | `ms` | ~30 ລ້ານ | 1189 / 31 074 | [`ms`](https://github.com/mkoldaev/BibleAndroid/tree/ms) | Alkitab Berita Baik (1996) |
| 33 | ມຽນມາ (ເບີມາ) | [ມຽນມາ (မြန်မာဘာသာ)](https://github.com/mkoldaev/BibleAndroid/tree/my) | `my` | ~43 ລ້ານ | 1189 / 29 046 | [`my`](https://github.com/mkoldaev/BibleAndroid/tree/my) | Judson Bible (1928) |
| 34 | ຢູເຄຣນ | [ຢູເຄຣນຽນ (Українська)](https://github.com/mkoldaev/BibleAndroid/tree/uk) | `uk` | ~35 ລ້ານ | 1190 / 31 171 | [`uk`](https://github.com/mkoldaev/BibleAndroid/tree/uk) | Переклад Івана Огієнка |
| 35 | ຣວັນດາ, ອູການດາ, ຄອງໂກ - ຄິນຊາຊາ | [ຄິນຢາວານດາ (Ikinyarwanda)](https://github.com/mkoldaev/BibleAndroid/tree/rw) | `rw` | ~15 ລ້ານ | 1189 / 31 145 | [`rw`](https://github.com/mkoldaev/BibleAndroid/tree/rw) | Bibiliya Yera (2001) |
| 36 | ຣັດເຊຍ | [ບາຣກີ (Башҡортса)](https://github.com/mkoldaev/BibleAndroid/tree/ba) | `ba` | ~1.2 ລ້ານ | 1189 / 30 909 | [`ba`](https://github.com/mkoldaev/BibleAndroid/tree/ba) | Изге Яҙма (2023) |
| 37 | ຣັດເຊຍ | [ຊີເຄນ (Нохчийн)](https://github.com/mkoldaev/BibleAndroid/tree/ce) | `ce` | ~1.5 ລ້ານ | 1189 / 31 160 | [`ce`](https://github.com/mkoldaev/BibleAndroid/tree/ce) | Делан Йозанаш |
| 38 | ຣັດເຊຍ, ເບລາຣຸສ, ຄາຊັກສະຖານ | [ລັດເຊຍ (Русский)](https://github.com/mkoldaev/BibleAndroid/tree/ru) | `ru` | ~255 ລ້ານ | 1191 / 31 274 | [`ru`](https://github.com/mkoldaev/BibleAndroid/tree/ru) | Синодальный перевод |
| 39 | ຣັດເຊຍ, ເບລາຣຸສ, ຢູເຄຣນ, ເຊີເບຍ | [ໂບດສລາວິກ (Словѣ́ньскъ)](https://github.com/mkoldaev/BibleAndroid/tree/cu) | `cu` | ສາສະໜາ | 1192 / 31 307 | [`cu`](https://github.com/mkoldaev/BibleAndroid/tree/cu) | Елизаветинская Библия (1757) |
| 40 | ຣັດເຊຍ | [ທາທາ (Татарча)](https://github.com/mkoldaev/BibleAndroid/tree/tt) | `tt` | ~5 ລ້ານ | 1189 / 31 078 | [`tt`](https://github.com/mkoldaev/BibleAndroid/tree/tt) | Изге Язма (2015) |
| 41 | ຣັດເຊຍ | [ຊູວາຊ (Чӑвашла)](https://github.com/mkoldaev/BibleAndroid/tree/cv) | `cv` | ~1 ລ້ານ | 1189 / 31 054 | [`cv`](https://github.com/mkoldaev/BibleAndroid/tree/cv) | Сӑваплӑ Ҫыру |
| 42 | ລັດເວຍ | [ລັດວຽນ (Latviešu)](https://github.com/mkoldaev/BibleAndroid/tree/lv) | `lv` | ~1.8 ລ້ານ | 1188 / 31 146 | [`lv`](https://github.com/mkoldaev/BibleAndroid/tree/lv) | Latviešu Bībele (1965) |
| 43 | ລາວ | **▶ ລາວ (ພາສາລາວ)** | `lo` | ~7 ລ້ານ | 1189 / 30 468 | [`lo`](https://github.com/mkoldaev/BibleAndroid/tree/lo) | Lao Revised Version (2012) |
| 44 | ລິທົວເນຍ | [ລິທົວນຽນ (Lietuvių)](https://github.com/mkoldaev/BibleAndroid/tree/lt) | `lt` | ~3 ລ້ານ | 1189 / 31 374 | [`lt`](https://github.com/mkoldaev/BibleAndroid/tree/lt) | Lietuviška Biblija |
| 45 | ສະວີເດັນ, ຟິນແລນ | [ສະວີດິຊ (Svenska)](https://github.com/mkoldaev/BibleAndroid/tree/sv) | `sv` | ~10.5 ລ້ານ | 1189 / 31 424 | [`sv`](https://github.com/mkoldaev/BibleAndroid/tree/sv) | Svenska 1917 |
| 46 | ສະຫະລັດ, ສະຫະລາດຊະອະນາຈັກ, ແຄນາດາ, ອອສເຕຣເລຍ | [ອັງກິດ (English)](https://github.com/mkoldaev/BibleAndroid/tree/en) | `en` | ~1 500 ລ້ານ | 1189 / 31 094 | [`en`](https://github.com/mkoldaev/BibleAndroid/tree/en) | King James Version (KJV) |
| 47 | ສະຫະລາດຊະອະນາຈັກ | [ເວວ (Cymraeg)](https://github.com/mkoldaev/BibleAndroid/tree/cy) | `cy` | ~0.9 ລ້ານ | 1189 / 30 764 | [`cy`](https://github.com/mkoldaev/BibleAndroid/tree/cy) | Beibl Cymraeg (2015) |
| 48 | ສະຫະລາດຊະອະນາຈັກ | [ສະກັອດເກລິກ (Gàidhlig)](https://github.com/mkoldaev/BibleAndroid/tree/gd) | `gd` | ~0.1 ລ້ານ | 1189 / 31 104 | [`gd`](https://github.com/mkoldaev/BibleAndroid/tree/gd) | Am Bìoball Gàidhlig |
| 49 | ສະເປນ, ອັນດໍຣາ | [ຄາຕາລານ (Català)](https://github.com/mkoldaev/BibleAndroid/tree/ca) | `ca` | ~10 ລ້ານ | 1189 / 31 012 | [`ca`](https://github.com/mkoldaev/BibleAndroid/tree/ca) | Bíblia Catalana Interconfessional |
| 50 | ສະເປນ, ເມັກຊິໂກ, ອາເຈນທິນາ, ໂຄລົມເບຍ | [ສະແປນນິຊ (Español)](https://github.com/mkoldaev/BibleAndroid/tree/es) | `es` | ~560 ລ້ານ | 1189 / 31 056 | [`es`](https://github.com/mkoldaev/BibleAndroid/tree/es) | Reina-Valera |
| 51 | ສະເປນ, ຝຣັ່ງ | [ບັສກີ (Euskara)](https://github.com/mkoldaev/BibleAndroid/tree/eu) | `eu` | ~0.8 ລ້ານ | 1189 / 30 846 | [`eu`](https://github.com/mkoldaev/BibleAndroid/tree/eu) | Elizen Arteko Biblia (2008) |
| 52 | ສະເປນ | [ກາລິຊຽນ (Galego)](https://github.com/mkoldaev/BibleAndroid/tree/gl) | `gl` | ~2.4 ລ້ານ | 1188 / 31 280 | [`gl`](https://github.com/mkoldaev/BibleAndroid/tree/gl) | A Biblia Galega (SEPT) |
| 53 | ສະໂລວາເກຍ | [ສະໂລແວັກ (Slovenčina)](https://github.com/mkoldaev/BibleAndroid/tree/sk) | `sk` | ~5.4 ລ້ານ | 1197 / 31 711 | [`sk`](https://github.com/mkoldaev/BibleAndroid/tree/sk) | Katolícky preklad SSV |
| 54 | ສະໂລເວເນຍ | [ສະໂລເວນຽນ (Slovenščina)](https://github.com/mkoldaev/BibleAndroid/tree/sl) | `sl` | ~2.5 ລ້ານ | 1189 / 31 102 | [`sl`](https://github.com/mkoldaev/BibleAndroid/tree/sl) | Slovenski standardni prevod |
| 55 | ສາກົນ | [ເອສປາຍ (Esperanto)](https://github.com/mkoldaev/BibleAndroid/tree/eo) | `eo` | ~2 ລ້ານ | 1189 / 31 102 | [`eo`](https://github.com/mkoldaev/BibleAndroid/tree/eo) | Londona Biblio (1926) |
| 56 | ສີລັງກາ | [ສິນຫາລາ (සිංහල)](https://github.com/mkoldaev/BibleAndroid/tree/si) | `si` | ~17 ລ້ານ | 1189 / 31 102 | [`si`](https://github.com/mkoldaev/BibleAndroid/tree/si) | Sinhala NRSV |
| 57 | ຫວຽດນາມ | [ຫວຽດນາມ (Tiếng Việt)](https://github.com/mkoldaev/BibleAndroid/tree/vi) | `vi` | ~86 ລ້ານ | 1189 / 31 375 | [`vi`](https://github.com/mkoldaev/BibleAndroid/tree/vi) | Bản Truyền Thống (1934) |
| 58 | ອາຟການິດສະຖານ, ປາກິດສະຖານ | [ປາສໂຕ (پښتو)](https://github.com/mkoldaev/BibleAndroid/tree/ps) | `ps` | ~55 ລ້ານ | 1189 / 30 280 | [`ps`](https://github.com/mkoldaev/BibleAndroid/tree/ps) | Pashto Bible (2019) |
| 59 | ອາຟຣິກາໃຕ້, ນາມີເບຍ | [ອາຟຣິການ (Afrikaans)](https://github.com/mkoldaev/BibleAndroid/tree/af) | `af` | ~17 ລ້ານ | 1189 / 31 203 | [`af`](https://github.com/mkoldaev/BibleAndroid/tree/af) | Afrikaans 1933/1953 |
| 60 | ອາຟຣິກາໃຕ້ | [ໂຮຊາ (isiXhosa)](https://github.com/mkoldaev/BibleAndroid/tree/xh) | `xh` | ~20 ລ້ານ | 1189 / 30 698 | [`xh`](https://github.com/mkoldaev/BibleAndroid/tree/xh) | IBhayibhile (1996) |
| 61 | ອາຟຣິກາໃຕ້ | [ຊູລູ (isiZulu)](https://github.com/mkoldaev/BibleAndroid/tree/zu) | `zu` | ~28 ລ້ານ | 1189 / 31 103 | [`zu`](https://github.com/mkoldaev/BibleAndroid/tree/zu) | IBhayibheli Elingcwele (2020) |
| 62 | ອາເຊີໄບຈານ | [ອາເຊີໄບຈານິ (Azərbaycan)](https://github.com/mkoldaev/BibleAndroid/tree/az) | `az` | ~35 ລ້ານ | 1189 / 31 057 | [`az`](https://github.com/mkoldaev/BibleAndroid/tree/az) | Müqəddəs Kitab |
| 63 | ອາເມເນຍ | [ອາເມນຽນ (Հայերեն)](https://github.com/mkoldaev/BibleAndroid/tree/hy) | `hy` | ~6 ລ້ານ | 1195 / 31 544 | [`hy`](https://github.com/mkoldaev/BibleAndroid/tree/hy) | Etchmiadzin (1994) |
| 64 | ອິຕາລີ, ສະວິດເຊີແລນ | [ອິຕາລຽນ (Italiano)](https://github.com/mkoldaev/BibleAndroid/tree/it) | `it` | ~68 ລ້ານ | 1189 / 31 102 | [`it`](https://github.com/mkoldaev/BibleAndroid/tree/it) | Riveduta / Diodati |
| 65 | ອິນໂດເນເຊຍ | [ອິນໂດເນຊຽນ (Bahasa Indonesia)](https://github.com/mkoldaev/BibleAndroid/tree/id) | `id` | ~200 ລ້ານ | 1189 / 31 172 | [`id`](https://github.com/mkoldaev/BibleAndroid/tree/id) | Alkitab Indonesia (TL) |
| 66 | ອິນໂດເນເຊຍ | [ຈາແວນີສ (Basa Jawa)](https://github.com/mkoldaev/BibleAndroid/tree/jv) | `jv` | ~80 ລ້ານ | 1189 / 31 172 | [`jv`](https://github.com/mkoldaev/BibleAndroid/tree/jv) | Kitab Suci (LAI) |
| 67 | ອິນໂດເນເຊຍ | [ຊຸນແດນນີສ (Basa Sunda)](https://github.com/mkoldaev/BibleAndroid/tree/su) | `su` | ~42 ລ້ານ | 1189 / 30 247 | [`su`](https://github.com/mkoldaev/BibleAndroid/tree/su) | Kitab Suci (LAI) |
| 68 | ອິສຣາເອວ | [ຮີບຣິວ (עברית)](https://github.com/mkoldaev/BibleAndroid/tree/heb) | `heb` | ~9.5 ລ້ານ | 1189 / 31 102 | [`heb`](https://github.com/mkoldaev/BibleAndroid/tree/heb) | Masoretic OT + NT |
| 69 | ອີທິໂອເປຍ, ເຄນຢາ | [ໂອໂຣໂມ (Afaan Oromoo)](https://github.com/mkoldaev/BibleAndroid/tree/om) | `om` | ~40 ລ້ານ | 1189 / 31 068 | [`om`](https://github.com/mkoldaev/BibleAndroid/tree/om) | Macaafa Qulqulluu |
| 70 | ອີທິໂອເປຍ | [ອຳຮາຣິກ (አማርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/am) | `am` | ~57 ລ້ານ | 1189 / 30 356 | [`am`](https://github.com/mkoldaev/BibleAndroid/tree/am) | Haile Selassie 1962 |
| 71 | ອີຢິບ, ຊາອຸດິ ອາຣາເບຍ, ອີຣັກ, ໂມຣັອກໂຄ | [ອາຣັບ (العربية)](https://github.com/mkoldaev/BibleAndroid/tree/ara) | `ara` | ~380 ລ້ານ | 1189 / 31 102 | [`ara`](https://github.com/mkoldaev/BibleAndroid/tree/ara) | Smith & Van Dyke |
| 72 | ອີຣານ, ອາຟການິດສະຖານ | [ເປີຊຽນ (فارسی)](https://github.com/mkoldaev/BibleAndroid/tree/fa) | `fa` | ~110 ລ້ານ | 1189 / 31 052 | [`fa`](https://github.com/mkoldaev/BibleAndroid/tree/fa) | Tarjumeh-ye Qadim |
| 73 | ອຸສເບກິສະຖານ, ອາຟການິດສະຖານ | [ອຸສເບກ (Oʻzbekcha)](https://github.com/mkoldaev/BibleAndroid/tree/uz) | `uz` | ~45 ລ້ານ | 1189 / 31 161 | [`uz`](https://github.com/mkoldaev/BibleAndroid/tree/uz) | Muqaddas Kitob (UZB) |
| 74 | ຮັງກາຣີ | [ຮັງກາຣຽນ (Magyar)](https://github.com/mkoldaev/BibleAndroid/tree/hu) | `hu` | ~13 ລ້ານ | 1189 / 31 340 | [`hu`](https://github.com/mkoldaev/BibleAndroid/tree/hu) | Károli Gáspár |
| 75 | ເກົາຫລີໃຕ້, ເກົາຫລີເໜືອ | [ເກົາຫລີ (한국어)](https://github.com/mkoldaev/BibleAndroid/tree/ko) | `ko` | ~82 ລ້ານ | 1189 / 31 287 | [`ko`](https://github.com/mkoldaev/BibleAndroid/tree/ko) | 개역한글판 (KRV 1961) |
| 76 | ເຊັກເຊຍ | [ເຊກ (Čeština)](https://github.com/mkoldaev/BibleAndroid/tree/cs) | `cs` | ~10.7 ລ້ານ | 1189 / 31 353 | [`cs`](https://github.com/mkoldaev/BibleAndroid/tree/cs) | Bible kralická (BKR) |
| 77 | ເຊີເບຍ, ມອນເຕເນໂກຣ, ບອດສະເນຍ ແລະ ແຮສໂກວີນາ | [ເຊີບຽນ (Српски)](https://github.com/mkoldaev/BibleAndroid/tree/sr) | `sr` | ~9 ລ້ານ | 1189 / 31 375 | [`sr`](https://github.com/mkoldaev/BibleAndroid/tree/sr) | Даничић–Караџић |
| 78 | ເດນມາກ, ກຣີນແລນ | [ແດນິຊ (Dansk)](https://github.com/mkoldaev/BibleAndroid/tree/da) | `da` | ~6 ລ້ານ | 1189 / 31 375 | [`da`](https://github.com/mkoldaev/BibleAndroid/tree/da) | Dansk Bibel (1931/1933) |
| 79 | ເທີກເມນິສະຖານ | [ເທີກເມັນ (Türkmençe)](https://github.com/mkoldaev/BibleAndroid/tree/tk) | `tk` | ~7 ລ້ານ | 1189 / 30 540 | [`tk`](https://github.com/mkoldaev/BibleAndroid/tree/tk) | Mukaddes Kitap (2016) |
| 80 | ເທີຄີ, ອີຣັກ, ອີຣານ, ຊີເຣຍ | [ເຄີດິສ (Kurdî)](https://github.com/mkoldaev/BibleAndroid/tree/ku) | `ku` | ~30 ລ້ານ | 1189 / 31 103 | [`ku`](https://github.com/mkoldaev/BibleAndroid/tree/ku) | Kitêba Pîroz |
| 81 | ເທີຄີ, ໄຊປຣັສ | [ເທີຄິຊ (Türkçe)](https://github.com/mkoldaev/BibleAndroid/tree/tr) | `tr` | ~88 ລ້ານ | 1189 / 29 688 | [`tr`](https://github.com/mkoldaev/BibleAndroid/tree/tr) | Kutsal Kitap (Yeni Çeviri) |
| 82 | ເນປານ, ອິນເດຍ, ພູຖານ | [ເນປາລີ (नेपाली)](https://github.com/mkoldaev/BibleAndroid/tree/ne) | `ne` | ~25 ລ້ານ | 1189 / 30 548 | [`ne`](https://github.com/mkoldaev/BibleAndroid/tree/ne) | Nepali Bible (NBS) |
| 83 | ເນເທີແລນ, ເບວຢຽມ, ຊູຣິນາມ | [ດັຊ (Nederlands)](https://github.com/mkoldaev/BibleAndroid/tree/du) | `du` | ~25 ລ້ານ | 1189 / 31 352 | [`du`](https://github.com/mkoldaev/BibleAndroid/tree/du) | Statenvertaling |
| 84 | ເບລາຣຸສ | [ເບລາຣັສຊຽນ (Беларуская)](https://github.com/mkoldaev/BibleAndroid/tree/be) | `be` | ~6 ລ້ານ | 1190 / 31 151 | [`be`](https://github.com/mkoldaev/BibleAndroid/tree/be) | Пераклад Васіля Сёмухі |
| 85 | ເປຣູ, ໂບລິເວຍ, ເອກວາດໍ | [ຄີຊົວ (Runasimi)](https://github.com/mkoldaev/BibleAndroid/tree/qu) | `qu` | ~8 ລ້ານ | 1189 / 30 871 | [`qu`](https://github.com/mkoldaev/BibleAndroid/tree/qu) | Diospa Simin Qellqa (2010) |
| 86 | ເຢຍລະມັນ, ອອສເທຣຍ, ສະວິດເຊີແລນ | [ເຢຍລະມັນ (Deutsch)](https://github.com/mkoldaev/BibleAndroid/tree/de) | `de` | ~130 ລ້ານ | 1189 / 31 077 | [`de`](https://github.com/mkoldaev/BibleAndroid/tree/de) | Lutherbibel |
| 87 | ເອຣິເທຣຍ, ອີທິໂອເປຍ | [ຕິກຣິນຢາ (ትግርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/ti) | `ti` | ~9 ລ້ານ | 1189 / 30 740 | [`ti`](https://github.com/mkoldaev/BibleAndroid/tree/ti) | መጽሓፍ ቅዱስ (Tigrinya) |
| 88 | ເອສໂຕເນຍ | [ເອສໂຕນຽນ (Eesti)](https://github.com/mkoldaev/BibleAndroid/tree/et) | `et` | ~1.1 ລ້ານ | 1189 / 31 458 | [`et`](https://github.com/mkoldaev/BibleAndroid/tree/et) | Eesti Piibel (1997) |
| 89 | ແມຊິໂດເນຍເໜືອ | [ແມຊິໂດນຽນ (Македонски)](https://github.com/mkoldaev/BibleAndroid/tree/mk) | `mk` | ~2 ລ້ານ | 1189 / 31 373 | [`mk`](https://github.com/mkoldaev/BibleAndroid/tree/mk) | Македонска Библија |
| 90 | ແອວເບເນຍ, ໂຄໂຊໂວ | [ອານບານຽນ (Shqip)](https://github.com/mkoldaev/BibleAndroid/tree/sq) | `sq` | ~7.5 ລ້ານ | 1189 / 31 375 | [`sq`](https://github.com/mkoldaev/BibleAndroid/tree/sq) | Bibla Shqip |
| 91 | ໂຄຣເອເທຍ, ບອດສະເນຍ ແລະ ແຮສໂກວີນາ | [ໂຄຣເອທຽນ (Hrvatski)](https://github.com/mkoldaev/BibleAndroid/tree/hr) | `hr` | ~5.5 ລ້ານ | 1191 / 31 607 | [`hr`](https://github.com/mkoldaev/BibleAndroid/tree/hr) | Biblija (Hrvatski) |
| 92 | ໂຊມາເລຍ, ອີທິໂອເປຍ, ຈິບູຕິ | [ໂຊມາລີ (Soomaali)](https://github.com/mkoldaev/BibleAndroid/tree/so) | `so` | ~22 ລ້ານ | 1189 / 31 103 | [`so`](https://github.com/mkoldaev/BibleAndroid/tree/so) | Kitaabka Quduuska ah (2018) |
| 93 | ໂປແລນ | [ໂປລິຊ (Polski)](https://github.com/mkoldaev/BibleAndroid/tree/pl) | `pl` | ~40 ລ້ານ | 1189 / 62 419 | [`pl`](https://github.com/mkoldaev/BibleAndroid/tree/pl) | Biblia Gdańska (1881) |
| 94 | ໂຣແມເນຍ, ໂມນໂດວາ | [ໂຣແມນຽນ (Română)](https://github.com/mkoldaev/BibleAndroid/tree/ro) | `ro` | ~24 ລ້ານ | 1189 / 31 375 | [`ro`](https://github.com/mkoldaev/BibleAndroid/tree/ro) | Dumitru Cornilescu |
| 95 | ໄທ | [ໄທ (ไทย)](https://github.com/mkoldaev/BibleAndroid/tree/th) | `th` | ~61 ລ້ານ | 1189 / 31 375 | [`th`](https://github.com/mkoldaev/BibleAndroid/tree/th) | Thai KJV |
| 96 | ໄນຈີເຣຍ, ນິເຈີ, ການາ | [ເຮົາຊາ (Hausa)](https://github.com/mkoldaev/BibleAndroid/tree/ha) | `ha` | ~75 ລ້ານ | 1189 / 31 087 | [`ha`](https://github.com/mkoldaev/BibleAndroid/tree/ha) | Littafi Mai-tsarki (2013) |
| 97 | ໄນຈີເຣຍ | [ອິກໂບ (Igbo)](https://github.com/mkoldaev/BibleAndroid/tree/ig) | `ig` | ~30 ລ້ານ | 1189 / 31 103 | [`ig`](https://github.com/mkoldaev/BibleAndroid/tree/ig) | Baịbụl Nsọ (2006) |
| 98 | ໄນຈີເຣຍ, ເບນິນ, ໂຕໂກ | [ໂຢຣູບາ (Yorùbá)](https://github.com/mkoldaev/BibleAndroid/tree/yo) | `yo` | ~45 ລ້ານ | 1189 / 31 101 | [`yo`](https://github.com/mkoldaev/BibleAndroid/tree/yo) | Bíbélì Mímọ́ (2010) |
| 99 | ໄອສແລນ | [ໄອສແລນດິກ (Íslenska)](https://github.com/mkoldaev/BibleAndroid/tree/is) | `is` | ~0.38 ລ້ານ | 1189 / 31 383 | [`is`](https://github.com/mkoldaev/BibleAndroid/tree/is) | Íslenska Biblían (1981) |
| 100 | ໄອແລນ | [ໄອຣິສ (Gaeilge)](https://github.com/mkoldaev/BibleAndroid/tree/ga) | `ga` | ~1.8 ລ້ານ | 1189 / 31 102 | [`ga`](https://github.com/mkoldaev/BibleAndroid/tree/ga) | An Bíobla Naofa (1817) |
| 101 | ໄຮຕິ | [ໄຮຕຽນ (Kreyòl)](https://github.com/mkoldaev/BibleAndroid/tree/ht) | `ht` | ~12 ລ້ານ | 1189 / 31 103 | [`ht`](https://github.com/mkoldaev/BibleAndroid/tree/ht) | Bib La (BSA) |
| 102 | ອິນເດຍ | [ມາຣາທີ (मराठी)](https://github.com/mkoldaev/BibleAndroid/tree/mr) | `mr` | ~95 ລ້ານ | 1189 / 30 441 | [`mr`](https://github.com/mkoldaev/BibleAndroid/tree/mr) | Marathi OV (BSI) |
| 103 | ອິນເດຍ | [ຮິນດິ (हिन्दी)](https://github.com/mkoldaev/BibleAndroid/tree/hin) | `hin` | ~610 ລ້ານ | 1189 / 31 066 | [`hin`](https://github.com/mkoldaev/BibleAndroid/tree/hin) | Hindi OV (BSI) |
| 104 | ອິນເດຍ | [ອັສຊາມີສ (অসমীয়া)](https://github.com/mkoldaev/BibleAndroid/tree/as) | `as` | ~15 ລ້ານ | 1189 / 31 093 | [`as`](https://github.com/mkoldaev/BibleAndroid/tree/as) | Assamese OV (BSI) |
| 105 | ອິນເດຍ | [ກູຈາຣາຕິ (ગુજરાતી)](https://github.com/mkoldaev/BibleAndroid/tree/gu) | `gu` | ~60 ລ້ານ | 1189 / 30 928 | [`gu`](https://github.com/mkoldaev/BibleAndroid/tree/gu) | Gujarati OV (BSI) |
| 106 | ອິນເດຍ | [ໂອຣິຢາ (ଓଡ଼ିଆ)](https://github.com/mkoldaev/BibleAndroid/tree/or) | `or` | ~35 ລ້ານ | 1189 / 31 102 | [`or`](https://github.com/mkoldaev/BibleAndroid/tree/or) | Odia OV (BSI) |
| 107 | ອິນເດຍ, ສີລັງກາ, ສິງກະໂປ | [ທາມິລ (தமிழ்)](https://github.com/mkoldaev/BibleAndroid/tree/tam) | `tam` | ~85 ລ້ານ | 1189 / 31 303 | [`tam`](https://github.com/mkoldaev/BibleAndroid/tree/tam) | Tamil OV (BSI) |
| 108 | ອິນເດຍ | [ເຕລູກູ (తెలుగు)](https://github.com/mkoldaev/BibleAndroid/tree/te) | `te` | ~95 ລ້ານ | 1189 / 31 100 | [`te`](https://github.com/mkoldaev/BibleAndroid/tree/te) | Telugu OV (BSI) |
| 109 | ອິນເດຍ | [ຄັນນາດາ (ಕನ್ನಡ)](https://github.com/mkoldaev/BibleAndroid/tree/kn) | `kn` | ~55 ລ້ານ | 1189 / 31 103 | [`kn`](https://github.com/mkoldaev/BibleAndroid/tree/kn) | Kannada BSI |
| 110 | ອິນເດຍ | [ມາເລອາລຳ (മലയാളം)](https://github.com/mkoldaev/BibleAndroid/tree/ml) | `ml` | ~38 ລ້ານ | 1189 / 31 098 | [`ml`](https://github.com/mkoldaev/BibleAndroid/tree/ml) | Satyavedapustakam (1910) |
