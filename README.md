# ព្រះគម្ពីរ (Android) — ភាសាខ្មែរ (`km`)

កម្មវិធីព្រះគម្ពីរអហ្វឡាញសម្រាប់ Android (Kotlin + Jetpack Compose + SQLite FTS5) បង្កើតពី BibleXML។

- **កូដភាសា**: `km`
- **កញ្ចប់ Android**: `site.theholybible.kmbible`
- **សាខា Git**: [`km`](https://github.com/mkoldaev/BibleAndroid/tree/km)
- **ប្រទេស**: កម្ពុជា
- **អ្នកនិយាយ**: ~18 លាន
- **ការបកប្រែ**: Khmer Standard Version (2005)
- **ខ្លឹមសារ**: **66 គម្ពីរ**, **1189 ជំពូក**, **31 102 ខ**
- **គេហទំព័រ**: [theholybible.site](https://theholybible.site)
- **គោលការណ៍ឯកជនភាព**: [theholybible.site/privacy.html](https://theholybible.site/privacy.html)

## លក្ខណៈពិសេសសំខាន់ៗ

- ផ្ទាំងអានសាមញ្ញដូចសៀវភៅ៖ ៤ ស្បែក (ស្វ័យប្រវត្តិ, ក្រដាស `#FAF8F4`, ភ្លឺ `#FFFFFF`, ងងឹត `#141414`), ទំហំអក្សរ `21 pt` (`14..40 pt`), ចំណាំ, ចម្លង និងចែករំលែក, រក្សាទីតាំងអាន, គាំទ្រ RTL។
- ស្វែងរកអត្ថបទពេញអហ្វឡាញភ្លាមៗ (SQLite FTS5 + BM25)៖ លិបិក្រមបង្កើតទុកជាមុន (`0 ms`), គាំទ្រ `trigram`, ច្រោះតាមគម្ពីរ ឬសញ្ញា។
- អហ្វឡាញ 100% និងឯកជន៖ **គ្មានការអនុញ្ញាត (0)** ក្នុង `AndroidManifest.xml`, Android 16 (`targetSdk = 36`, `minSdk = 24`), 16 KB page size, Edge-to-edge, AAB។

## កាយវិការអាន

| កាយវិការ | សកម្មភាព |
|---|---|
| អូស ១ ម្រាមដៃទៅឆ្វេង (`←`) | ជំពូកបន្ទាប់ |
| អូស ១ ម្រាមដៃទៅស្តាំ (`→`) | ជំពូកមុន |
| អូស ២ ម្រាមដៃទៅឆ្វេង (`←`) | សៀវភៅបន្ទាប់ |
| អូស ២ ម្រាមដៃទៅស្តាំ (`→`) | សៀវភៅមុន |
| ពង្រីក / បង្រួម ២ ម្រាមដៃ | បង្កើន / បន្ថយទំហំអក្សរ (`14..40 pt`) |

## បង្កើតរហ័ស (Android)

ត្រូវការ JDK 17, Android SDK (`platforms;android-36`, `build-tools;36.0.0`) និង Python 3 ជាមួយ `pillow`។

```bash
git clone -b km --single-branch https://github.com/mkoldaev/BibleAndroid.git
cd BibleAndroid
./gradlew assembleRelease bundleRelease
```

## ផែនទីគ្របដណ្តប់ពិភពលោក (១១០ ភាសា)

![ផែនទីគ្របដណ្តប់ពិភពលោក (១១០ ភាសា)](./world_coverage_110.svg)

## ភាសាទាំង ១១០ នៃគម្រោង (តាមប្រទេស)

| # | ប្រទេស | ភាសា | កូដភាសា | អ្នកនិយាយ | ជំពូក / ខ | សាខា | ការបកប្រែ |
|---:|---|---|---|---:|---:|---|---|
| 1 | កម្ពុជា | **▶ ខ្មែរ (ភាសាខ្មែរ)** | `km` | ~18 លាន | 1189 / 31 102 | [`km`](https://github.com/mkoldaev/BibleAndroid/tree/km) | Khmer Standard Version (2005) |
| 2 | កាហ្សាក់ស្ថាន | [កាហ្សាក់ (Қазақша)](https://github.com/mkoldaev/BibleAndroid/tree/kk) | `kk` | ~16 លាន | 1189 / 31 062 | [`kk`](https://github.com/mkoldaev/BibleAndroid/tree/kk) | Киелі Кітап |
| 3 | កុងហ្គោ- គីនស្ហាសា, កុងហ្គោ - ប្រាហ្សាវីល | [លីនកាឡា (Lingála)](https://github.com/mkoldaev/BibleAndroid/tree/ln) | `ln` | ~40 លាន | 1188 / 31 148 | [`ln`](https://github.com/mkoldaev/BibleAndroid/tree/ln) | Biblia Lingala (2020) |
| 4 | កូរ៉េ​ខាង​ត្បូង, កូរ៉េ​ខាង​ជើង | [កូរ៉េ (한국어)](https://github.com/mkoldaev/BibleAndroid/tree/ko) | `ko` | ~82 លាន | 1189 / 31 287 | [`ko`](https://github.com/mkoldaev/BibleAndroid/tree/ko) | 개역한글판 (KRV 1961) |
| 5 | កៀហ្ស៊ីស៊ីស្ថាន | [​កៀហ្ស៊ីស (Кыргызча)](https://github.com/mkoldaev/BibleAndroid/tree/ky) | `ky` | ~5 លាន | 1189 / 31 129 | [`ky`](https://github.com/mkoldaev/BibleAndroid/tree/ky) | Ыйык Китеп (2004) |
| 6 | ក្រិក, ស៊ីប | [ក្រិក (Ελληνικά)](https://github.com/mkoldaev/BibleAndroid/tree/gr) | `gr` | ~13.5 លាន | 1189 / 31 102 | [`gr`](https://github.com/mkoldaev/BibleAndroid/tree/gr) | Vamvas |
| 7 | ក្រូអាស៊ី, បូស្ន៊ី និងហឺហ្ស៊ីហ្គូវីណា | [ក្រូអាត (Hrvatski)](https://github.com/mkoldaev/BibleAndroid/tree/hr) | `hr` | ~5.5 លាន | 1191 / 31 607 | [`hr`](https://github.com/mkoldaev/BibleAndroid/tree/hr) | Biblija (Hrvatski) |
| 8 | ចក្រភព​អង់គ្លេស | [វេល (Cymraeg)](https://github.com/mkoldaev/BibleAndroid/tree/cy) | `cy` | ~0.9 លាន | 1189 / 30 764 | [`cy`](https://github.com/mkoldaev/BibleAndroid/tree/cy) | Beibl Cymraeg (2015) |
| 9 | ចក្រភព​អង់គ្លេស | [ស្កុតហ្កែលិគ (Gàidhlig)](https://github.com/mkoldaev/BibleAndroid/tree/gd) | `gd` | ~0.1 លាន | 1189 / 31 104 | [`gd`](https://github.com/mkoldaev/BibleAndroid/tree/gd) | Am Bìoball Gàidhlig |
| 10 | ចិន, កាហ្សាក់ស្ថាន | [អ៊ុយហ្គឺរ (ئۇيغۇرچە)](https://github.com/mkoldaev/BibleAndroid/tree/ug) | `ug` | ~13 លាន | 1189 / 30 779 | [`ug`](https://github.com/mkoldaev/BibleAndroid/tree/ug) | Муқәддәс Китап |
| 11 | ចិន, តៃវ៉ាន់, សិង្ហបុរី | [ចិន (中文)](https://github.com/mkoldaev/BibleAndroid/tree/zh) | `zh` | ~1 140 លាន | 1189 / 31 032 | [`zh`](https://github.com/mkoldaev/BibleAndroid/tree/zh) | 和合本 (CUV) |
| 12 | ឆែក | [ឆែក (Čeština)](https://github.com/mkoldaev/BibleAndroid/tree/cs) | `cs` | ~10.7 លាន | 1189 / 31 353 | [`cs`](https://github.com/mkoldaev/BibleAndroid/tree/cs) | Bible kralická (BKR) |
| 13 | ជប៉ុន | [ជប៉ុន (日本語)](https://github.com/mkoldaev/BibleAndroid/tree/jap) | `jap` | ~125 លាន | 1189 / 31 387 | [`jap`](https://github.com/mkoldaev/BibleAndroid/tree/jap) | 口語訳聖書 (Kougo-yaku) |
| 14 | ដាណឺម៉ាក, ហ្គ្រោអង់ឡង់ | [ដាណឺម៉ាក (Dansk)](https://github.com/mkoldaev/BibleAndroid/tree/da) | `da` | ~6 លាន | 1189 / 31 375 | [`da`](https://github.com/mkoldaev/BibleAndroid/tree/da) | Dansk Bibel (1931/1933) |
| 15 | តង់សានី, កេនយ៉ា, អ៊ូហ្គង់ដា, កុងហ្គោ- គីនស្ហាសា | [ស្វាហ៊ីលី (Kiswahili)](https://github.com/mkoldaev/BibleAndroid/tree/sw) | `sw` | ~100 លាន | 1189 / 31 052 | [`sw`](https://github.com/mkoldaev/BibleAndroid/tree/sw) | Swahili Union Version (SUV) |
| 16 | តាហ្ស៊ីគីស្ថាន | [តាហ្ស៊ីគ (Тоҷикӣ)](https://github.com/mkoldaev/BibleAndroid/tree/tg) | `tg` | ~10 លាន | 1189 / 31 164 | [`tg`](https://github.com/mkoldaev/BibleAndroid/tree/tg) | Китоби Муқаддас (1992) |
| 17 | តួកគី, អ៊ីរ៉ាក់, អ៊ីរ៉ង់, ស៊ីរី | [ឃឺដ (Kurdî)](https://github.com/mkoldaev/BibleAndroid/tree/ku) | `ku` | ~30 លាន | 1189 / 31 103 | [`ku`](https://github.com/mkoldaev/BibleAndroid/tree/ku) | Kitêba Pîroz |
| 18 | តួកគី, ស៊ីប | [ទួរគី (Türkçe)](https://github.com/mkoldaev/BibleAndroid/tree/tr) | `tr` | ~88 លាន | 1189 / 29 688 | [`tr`](https://github.com/mkoldaev/BibleAndroid/tree/tr) | Kutsal Kitap (Yeni Çeviri) |
| 19 | តួកម៉េនីស្ថាន | [តួកម៉េន (Türkmençe)](https://github.com/mkoldaev/BibleAndroid/tree/tk) | `tk` | ~7 លាន | 1189 / 30 540 | [`tk`](https://github.com/mkoldaev/BibleAndroid/tree/tk) | Mukaddes Kitap (2016) |
| 20 | ថៃ | [ថៃ (ไทย)](https://github.com/mkoldaev/BibleAndroid/tree/th) | `th` | ~61 លាន | 1189 / 31 375 | [`th`](https://github.com/mkoldaev/BibleAndroid/tree/th) | Thai KJV |
| 21 | នីហ្សេរីយ៉ា, នីហ្សេ, ហ្គាណា | [ហូសា (Hausa)](https://github.com/mkoldaev/BibleAndroid/tree/ha) | `ha` | ~75 លាន | 1189 / 31 087 | [`ha`](https://github.com/mkoldaev/BibleAndroid/tree/ha) | Littafi Mai-tsarki (2013) |
| 22 | នីហ្សេរីយ៉ា | [អ៊ីកបូ (Igbo)](https://github.com/mkoldaev/BibleAndroid/tree/ig) | `ig` | ~30 លាន | 1189 / 31 103 | [`ig`](https://github.com/mkoldaev/BibleAndroid/tree/ig) | Baịbụl Nsọ (2006) |
| 23 | នីហ្សេរីយ៉ា, បេណាំង, តូហ្គោ | [យរូបា (Yorùbá)](https://github.com/mkoldaev/BibleAndroid/tree/yo) | `yo` | ~45 លាន | 1189 / 31 101 | [`yo`](https://github.com/mkoldaev/BibleAndroid/tree/yo) | Bíbélì Mímọ́ (2010) |
| 24 | នូវែល​សេឡង់ | [ម៉ោរី (Te Reo Māori)](https://github.com/mkoldaev/BibleAndroid/tree/mi) | `mi` | ~0.2 លាន | 1189 / 31 102 | [`mi`](https://github.com/mkoldaev/BibleAndroid/tree/mi) | Te Paipera Tapu |
| 25 | នេប៉ាល់, ឥណ្ឌា, ប៊ូតង់ | [នេប៉ាល់ (नेपाली)](https://github.com/mkoldaev/BibleAndroid/tree/ne) | `ne` | ~25 លាន | 1189 / 30 548 | [`ne`](https://github.com/mkoldaev/BibleAndroid/tree/ne) | Nepali Bible (NBS) |
| 26 | ន័រវែស | [ន័រវែស (Norsk)](https://github.com/mkoldaev/BibleAndroid/tree/no) | `no` | ~5.5 លាន | 1189 / 31 836 | [`no`](https://github.com/mkoldaev/BibleAndroid/tree/no) | Det Norsk Bibelselskap (1930) |
| 27 | បង់ក្លាដែស, ឥណ្ឌា | [បង់ក្លាដែស (বাংলা)](https://github.com/mkoldaev/BibleAndroid/tree/bn) | `bn` | ~270 លាន | 1189 / 30 491 | [`bn`](https://github.com/mkoldaev/BibleAndroid/tree/bn) | Bengali ERV |
| 28 | បារាំង, បែលហ្ស៊ិក, ស្វ៊ីស, កាណាដា | [បារាំង (Français)](https://github.com/mkoldaev/BibleAndroid/tree/fr) | `fr` | ~310 លាន | 1189 / 31 102 | [`fr`](https://github.com/mkoldaev/BibleAndroid/tree/fr) | Louis Segond (1910) |
| 29 | បុរី​វ៉ាទីកង់ | [ឡាតំាង (Latina)](https://github.com/mkoldaev/BibleAndroid/tree/la) | `la` | សាសនា | 1191 / 31 320 | [`la`](https://github.com/mkoldaev/BibleAndroid/tree/la) | Vulgata |
| 30 | បូស្ន៊ី និងហឺហ្ស៊ីហ្គូវីណា | [បូស្នី (Bosanski)](https://github.com/mkoldaev/BibleAndroid/tree/bs) | `bs` | ~2.5 លាន | 1189 / 31 103 | [`bs`](https://github.com/mkoldaev/BibleAndroid/tree/bs) | Biblija (Bosanski) |
| 31 | បេឡារុស | [បេឡារុស (Беларуская)](https://github.com/mkoldaev/BibleAndroid/tree/be) | `be` | ~6 លាន | 1190 / 31 151 | [`be`](https://github.com/mkoldaev/BibleAndroid/tree/be) | Пераклад Васіля Сёмухі |
| 32 | ប៉ាគីស្ថាន, ឥណ្ឌា | [អ៊ូរឌូ (اردو)](https://github.com/mkoldaev/BibleAndroid/tree/ur) | `ur` | ~230 លាន | 1189 / 30 679 | [`ur`](https://github.com/mkoldaev/BibleAndroid/tree/ur) | Urdu Revised Version (OV) |
| 33 | ប៉ាគីស្ថាន, ឥណ្ឌា | [ស៊ីនឌី (سنڌي)](https://github.com/mkoldaev/BibleAndroid/tree/sd) | `sd` | ~35 លាន | 1189 / 31 103 | [`sd`](https://github.com/mkoldaev/BibleAndroid/tree/sd) | Sindhi Bible |
| 34 | ប៉ាគីស្ថាន, ឥណ្ឌា | [បឹនជាពិ (ਪੰਜਾਬੀ)](https://github.com/mkoldaev/BibleAndroid/tree/pa) | `pa` | ~120 លាន | 1189 / 31 104 | [`pa`](https://github.com/mkoldaev/BibleAndroid/tree/pa) | Punjabi IRV |
| 35 | ប៉ារ៉ាហ្គាយ, អាហ្សង់ទីន | [ហ្គូរ៉ានី (Avañe'ẽ)](https://github.com/mkoldaev/BibleAndroid/tree/gn) | `gn` | ~6.5 លាន | 1189 / 31 101 | [`gn`](https://github.com/mkoldaev/BibleAndroid/tree/gn) | Ñandejára Ñe'ẽ |
| 36 | ប៉ូឡូញ | [ប៉ូឡូញ (Polski)](https://github.com/mkoldaev/BibleAndroid/tree/pl) | `pl` | ~40 លាន | 1189 / 62 419 | [`pl`](https://github.com/mkoldaev/BibleAndroid/tree/pl) | Biblia Gdańska (1881) |
| 37 | ប៉េរូ, បូលីវី, អេក្វាទ័រ | [ហ្គិកឈួ (Runasimi)](https://github.com/mkoldaev/BibleAndroid/tree/qu) | `qu` | ~8 លាន | 1189 / 30 871 | [`qu`](https://github.com/mkoldaev/BibleAndroid/tree/qu) | Diospa Simin Qellqa (2010) |
| 38 | ប៊ុលហ្ការី | [ប៊ុលហ្ការី (Български)](https://github.com/mkoldaev/BibleAndroid/tree/bg) | `bg` | ~8 លាន | 1189 / 31 101 | [`bg`](https://github.com/mkoldaev/BibleAndroid/tree/bg) | Българска Библия (1940) |
| 39 | ប្រេស៊ីល, ព័រទុយហ្កាល់, អង់ហ្គោឡា, ម៉ូសំប៊ិក | [ព័រទុយហ្គាល់ (Português)](https://github.com/mkoldaev/BibleAndroid/tree/pt) | `pt` | ~265 លាន | 1189 / 31 100 | [`pt`](https://github.com/mkoldaev/BibleAndroid/tree/pt) | João Ferreira de Almeida |
| 40 | មីយ៉ាន់ម៉ា (ភូមា) | [ភូមា (မြန်မာဘာသာ)](https://github.com/mkoldaev/BibleAndroid/tree/my) | `my` | ~43 លាន | 1189 / 29 046 | [`my`](https://github.com/mkoldaev/BibleAndroid/tree/my) | Judson Bible (1928) |
| 41 | ម៉ាដាហ្គាស្កា | [ម៉ាឡាហ្គាស៊ី (Malagasy)](https://github.com/mkoldaev/BibleAndroid/tree/mg) | `mg` | ~25 លាន | 1188 / 30 951 | [`mg`](https://github.com/mkoldaev/BibleAndroid/tree/mg) | Ny Baiboly (1865) |
| 42 | ម៉ាល់ត៍ | [ម៉ាល់តា (Malti)](https://github.com/mkoldaev/BibleAndroid/tree/mt) | `mt` | ~0.5 លាន | 1191 / 31 416 | [`mt`](https://github.com/mkoldaev/BibleAndroid/tree/mt) | Il-Bibbja (GBM) |
| 43 | ម៉ាសេដ្វានខាងជើង | [ម៉ាសេដូនី (Македонски)](https://github.com/mkoldaev/BibleAndroid/tree/mk) | `mk` | ~2 លាន | 1189 / 31 373 | [`mk`](https://github.com/mkoldaev/BibleAndroid/tree/mk) | Македонска Библија |
| 44 | ម៉ាឡេស៊ី, ព្រុយណេ, សិង្ហបុរី | [ម៉ាឡេ (Bahasa Melayu)](https://github.com/mkoldaev/BibleAndroid/tree/ms) | `ms` | ~30 លាន | 1189 / 31 074 | [`ms`](https://github.com/mkoldaev/BibleAndroid/tree/ms) | Alkitab Berita Baik (1996) |
| 45 | ម៉ុងហ្គោលី, ចិន | [ម៉ុងហ្គោលី (Монгол)](https://github.com/mkoldaev/BibleAndroid/tree/mn) | `mn` | ~6 លាន | 1189 / 31 104 | [`mn`](https://github.com/mkoldaev/BibleAndroid/tree/mn) | Ариун Библи (2013) |
| 46 | រវ៉ាន់ដា, អ៊ូហ្គង់ដា, កុងហ្គោ- គីនស្ហាសា | [គិនយ៉ាវ៉ាន់ដា (Ikinyarwanda)](https://github.com/mkoldaev/BibleAndroid/tree/rw) | `rw` | ~15 លាន | 1189 / 31 145 | [`rw`](https://github.com/mkoldaev/BibleAndroid/tree/rw) | Bibiliya Yera (2001) |
| 47 | រុស្ស៊ី | [បាស្គៀ (Башҡортса)](https://github.com/mkoldaev/BibleAndroid/tree/ba) | `ba` | ~1.2 លាន | 1189 / 30 909 | [`ba`](https://github.com/mkoldaev/BibleAndroid/tree/ba) | Изге Яҙма (2023) |
| 48 | រុស្ស៊ី | [ឈីឆេន (Нохчийн)](https://github.com/mkoldaev/BibleAndroid/tree/ce) | `ce` | ~1.5 លាន | 1189 / 31 160 | [`ce`](https://github.com/mkoldaev/BibleAndroid/tree/ce) | Делан Йозанаш |
| 49 | រុស្ស៊ី, បេឡារុស, កាហ្សាក់ស្ថាន | [រុស្ស៊ី (Русский)](https://github.com/mkoldaev/BibleAndroid/tree/ru) | `ru` | ~255 លាន | 1191 / 31 274 | [`ru`](https://github.com/mkoldaev/BibleAndroid/tree/ru) | Синодальный перевод |
| 50 | រុស្ស៊ី, បេឡារុស, អ៊ុយក្រែន, សែប៊ី | [ឈើជស្លាវិក (Словѣ́ньскъ)](https://github.com/mkoldaev/BibleAndroid/tree/cu) | `cu` | សាសនា | 1192 / 31 307 | [`cu`](https://github.com/mkoldaev/BibleAndroid/tree/cu) | Елизаветинская Библия (1757) |
| 51 | រុស្ស៊ី | [តាតា (Татарча)](https://github.com/mkoldaev/BibleAndroid/tree/tt) | `tt` | ~5 លាន | 1189 / 31 078 | [`tt`](https://github.com/mkoldaev/BibleAndroid/tree/tt) | Изге Язма (2015) |
| 52 | រុស្ស៊ី | [ឈូវ៉ាស (Чӑвашла)](https://github.com/mkoldaev/BibleAndroid/tree/cv) | `cv` | ~1 លាន | 1189 / 31 054 | [`cv`](https://github.com/mkoldaev/BibleAndroid/tree/cv) | Сӑваплӑ Ҫыру |
| 53 | រូម៉ានី, ម៉ុលដាវី | [រូម៉ានី (Română)](https://github.com/mkoldaev/BibleAndroid/tree/ro) | `ro` | ~24 លាន | 1189 / 31 375 | [`ro`](https://github.com/mkoldaev/BibleAndroid/tree/ro) | Dumitru Cornilescu |
| 54 | លីទុយអានី | [លីទុយអានី (Lietuvių)](https://github.com/mkoldaev/BibleAndroid/tree/lt) | `lt` | ~3 លាន | 1189 / 31 374 | [`lt`](https://github.com/mkoldaev/BibleAndroid/tree/lt) | Lietuviška Biblija |
| 55 | វៀតណាម | [វៀតណាម (Tiếng Việt)](https://github.com/mkoldaev/BibleAndroid/tree/vi) | `vi` | ~86 លាន | 1189 / 31 375 | [`vi`](https://github.com/mkoldaev/BibleAndroid/tree/vi) | Bản Truyền Thống (1934) |
| 56 | សហរដ្ឋអាមេរិក, ចក្រភព​អង់គ្លេស, កាណាដា, អូស្ត្រាលី | [អង់គ្លេស (English)](https://github.com/mkoldaev/BibleAndroid/tree/en) | `en` | ~1 500 លាន | 1189 / 31 094 | [`en`](https://github.com/mkoldaev/BibleAndroid/tree/en) | King James Version (KJV) |
| 57 | សូម៉ាលី, អេត្យូពី, ជីប៊ូទី | [សូម៉ាលី (Soomaali)](https://github.com/mkoldaev/BibleAndroid/tree/so) | `so` | ~22 លាន | 1189 / 31 103 | [`so`](https://github.com/mkoldaev/BibleAndroid/tree/so) | Kitaabka Quduuska ah (2018) |
| 58 | សែប៊ី, ម៉ុងតេណេហ្គ្រោ, បូស្ន៊ី និងហឺហ្ស៊ីហ្គូវីណា | [ស៊ែប (Српски)](https://github.com/mkoldaev/BibleAndroid/tree/sr) | `sr` | ~9 លាន | 1189 / 31 375 | [`sr`](https://github.com/mkoldaev/BibleAndroid/tree/sr) | Даничић–Караџић |
| 59 | ស៊ីមបាវ៉េ, ម៉ូសំប៊ិក | [សូណា (chiShona)](https://github.com/mkoldaev/BibleAndroid/tree/sn) | `sn` | ~14 លាន | 1189 / 31 104 | [`sn`](https://github.com/mkoldaev/BibleAndroid/tree/sn) | Bhaibheri Dzvene (1949) |
| 60 | ស៊ីរី, អ៊ីរ៉ាក់, លីបង់ | [ស៊ីរី (ܣܘܪܝܝܐ)](https://github.com/mkoldaev/BibleAndroid/tree/syr) | `syr` | សាសនា | 1199 / 33 546 | [`syr`](https://github.com/mkoldaev/BibleAndroid/tree/syr) | Peshitta |
| 61 | ស៊ុយអែត, ហ្វាំងឡង់ | [ស៊ុយអែត (Svenska)](https://github.com/mkoldaev/BibleAndroid/tree/sv) | `sv` | ~10.5 លាន | 1189 / 31 424 | [`sv`](https://github.com/mkoldaev/BibleAndroid/tree/sv) | Svenska 1917 |
| 62 | ស្រីលង្កា | [ស្រីលង្កា (සිංහල)](https://github.com/mkoldaev/BibleAndroid/tree/si) | `si` | ~17 លាន | 1189 / 31 102 | [`si`](https://github.com/mkoldaev/BibleAndroid/tree/si) | Sinhala NRSV |
| 63 | ស្លូវេនី | [ស្លូវ៉ានី (Slovenščina)](https://github.com/mkoldaev/BibleAndroid/tree/sl) | `sl` | ~2.5 លាន | 1189 / 31 102 | [`sl`](https://github.com/mkoldaev/BibleAndroid/tree/sl) | Slovenski standardni prevod |
| 64 | ស្លូវ៉ាគី | [ស្លូវ៉ាគី (Slovenčina)](https://github.com/mkoldaev/BibleAndroid/tree/sk) | `sk` | ~5.4 លាន | 1197 / 31 711 | [`sk`](https://github.com/mkoldaev/BibleAndroid/tree/sk) | Katolícky preklad SSV |
| 65 | ហុងគ្រី | [ហុងគ្រី (Magyar)](https://github.com/mkoldaev/BibleAndroid/tree/hu) | `hu` | ~13 លាន | 1189 / 31 340 | [`hu`](https://github.com/mkoldaev/BibleAndroid/tree/hu) | Károli Gáspár |
| 66 | ហូឡង់, បែលហ្ស៊ិក, សូរីណាម | [ហូឡង់ (Nederlands)](https://github.com/mkoldaev/BibleAndroid/tree/du) | `du` | ~25 លាន | 1189 / 31 352 | [`du`](https://github.com/mkoldaev/BibleAndroid/tree/du) | Statenvertaling |
| 67 | ហៃទី | [ហៃទី (Kreyòl)](https://github.com/mkoldaev/BibleAndroid/tree/ht) | `ht` | ~12 លាន | 1189 / 31 103 | [`ht`](https://github.com/mkoldaev/BibleAndroid/tree/ht) | Bib La (BSA) |
| 68 | ហ្វាំងឡង់ | [ហ្វាំងឡង់ (Suomi)](https://github.com/mkoldaev/BibleAndroid/tree/fi) | `fi` | ~5.5 លាន | 1189 / 31 360 | [`fi`](https://github.com/mkoldaev/BibleAndroid/tree/fi) | Pyhä Raamattu (1933/1938) |
| 69 | ហ្វ៊ីលីពីន | [ស៊ីប៊ូអាណូ (Cebuano)](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | `ceb` | ~25 លាន | 1189 / 31 102 | [`ceb`](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | Ang Biblia (PBS) |
| 70 | ហ្វ៊ីលីពីន | [ហ្វ៊ីលីពីន (Tagalog)](https://github.com/mkoldaev/BibleAndroid/tree/tl) | `tl` | ~83 លាន | 1189 / 31 102 | [`tl`](https://github.com/mkoldaev/BibleAndroid/tree/tl) | Ang Dating Biblia (1905) |
| 71 | ហ្សកហ្ស៊ី | [ហ្សក​ហ្ស៊ី (ქართული)](https://github.com/mkoldaev/BibleAndroid/tree/ka) | `ka` | ~4 លាន | 1191 / 31 319 | [`ka`](https://github.com/mkoldaev/BibleAndroid/tree/ka) | Georgian Patriarchate |
| 72 | ឡាវ | [ឡាវ (ພາສາລາວ)](https://github.com/mkoldaev/BibleAndroid/tree/lo) | `lo` | ~7 លាន | 1189 / 30 468 | [`lo`](https://github.com/mkoldaev/BibleAndroid/tree/lo) | Lao Revised Version (2012) |
| 73 | ឡេតូនី | [ឡាតវី (Latviešu)](https://github.com/mkoldaev/BibleAndroid/tree/lv) | `lv` | ~1.8 លាន | 1188 / 31 146 | [`lv`](https://github.com/mkoldaev/BibleAndroid/tree/lv) | Latviešu Bībele (1965) |
| 74 | អន្តរជាតិ | [អេស្ពេរ៉ាន់តូ (Esperanto)](https://github.com/mkoldaev/BibleAndroid/tree/eo) | `eo` | ~2 លាន | 1189 / 31 102 | [`eo`](https://github.com/mkoldaev/BibleAndroid/tree/eo) | Londona Biblio (1926) |
| 75 | អាមេនី | [អាមេនី (Հայերեն)](https://github.com/mkoldaev/BibleAndroid/tree/hy) | `hy` | ~6 លាន | 1195 / 31 544 | [`hy`](https://github.com/mkoldaev/BibleAndroid/tree/hy) | Etchmiadzin (1994) |
| 76 | អាល់បានី, កូសូវ៉ូ | [អាល់បានី (Shqip)](https://github.com/mkoldaev/BibleAndroid/tree/sq) | `sq` | ~7.5 លាន | 1189 / 31 375 | [`sq`](https://github.com/mkoldaev/BibleAndroid/tree/sq) | Bibla Shqip |
| 77 | អាល្លឺម៉ង់, អូទ្រីស, ស្វ៊ីស | [អាល្លឺម៉ង់ (Deutsch)](https://github.com/mkoldaev/BibleAndroid/tree/de) | `de` | ~130 លាន | 1189 / 31 077 | [`de`](https://github.com/mkoldaev/BibleAndroid/tree/de) | Lutherbibel |
| 78 | អាស៊ែបៃហ្សង់ | [អាស៊ែបៃហ្សង់ (Azərbaycan)](https://github.com/mkoldaev/BibleAndroid/tree/az) | `az` | ~35 លាន | 1189 / 31 057 | [`az`](https://github.com/mkoldaev/BibleAndroid/tree/az) | Müqəddəs Kitab |
| 79 | អាហ្វហ្កានីស្ថាន, ប៉ាគីស្ថាន | [បាស្តូ (پښتو)](https://github.com/mkoldaev/BibleAndroid/tree/ps) | `ps` | ~55 លាន | 1189 / 30 280 | [`ps`](https://github.com/mkoldaev/BibleAndroid/tree/ps) | Pashto Bible (2019) |
| 80 | អាហ្វ្រិកខាងត្បូង, ណាមីប៊ី | [អាហ្វ្រិកាន (Afrikaans)](https://github.com/mkoldaev/BibleAndroid/tree/af) | `af` | ~17 លាន | 1189 / 31 203 | [`af`](https://github.com/mkoldaev/BibleAndroid/tree/af) | Afrikaans 1933/1953 |
| 81 | អាហ្វ្រិកខាងត្បូង | [ឃសា (isiXhosa)](https://github.com/mkoldaev/BibleAndroid/tree/xh) | `xh` | ~20 លាន | 1189 / 30 698 | [`xh`](https://github.com/mkoldaev/BibleAndroid/tree/xh) | IBhayibhile (1996) |
| 82 | អាហ្វ្រិកខាងត្បូង | [ហ្សូលូ (isiZulu)](https://github.com/mkoldaev/BibleAndroid/tree/zu) | `zu` | ~28 លាន | 1189 / 31 103 | [`zu`](https://github.com/mkoldaev/BibleAndroid/tree/zu) | IBhayibheli Elingcwele (2020) |
| 83 | អៀរឡង់ | [អៀរឡង់ (Gaeilge)](https://github.com/mkoldaev/BibleAndroid/tree/ga) | `ga` | ~1.8 លាន | 1189 / 31 102 | [`ga`](https://github.com/mkoldaev/BibleAndroid/tree/ga) | An Bíobla Naofa (1817) |
| 84 | អេត្យូពី, កេនយ៉ា | [អូរ៉ូម៉ូ (Afaan Oromoo)](https://github.com/mkoldaev/BibleAndroid/tree/om) | `om` | ~40 លាន | 1189 / 31 068 | [`om`](https://github.com/mkoldaev/BibleAndroid/tree/om) | Macaafa Qulqulluu |
| 85 | អេត្យូពី | [អាំហារិក (አማርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/am) | `am` | ~57 លាន | 1189 / 30 356 | [`am`](https://github.com/mkoldaev/BibleAndroid/tree/am) | Haile Selassie 1962 |
| 86 | អេរីត្រេ, អេត្យូពី | [ទីហ្គ្រីញ៉ា (ትግርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/ti) | `ti` | ~9 លាន | 1189 / 30 740 | [`ti`](https://github.com/mkoldaev/BibleAndroid/tree/ti) | መጽሓፍ ቅዱስ (Tigrinya) |
| 87 | អេស្តូនី | [អេស្តូនី (Eesti)](https://github.com/mkoldaev/BibleAndroid/tree/et) | `et` | ~1.1 លាន | 1189 / 31 458 | [`et`](https://github.com/mkoldaev/BibleAndroid/tree/et) | Eesti Piibel (1997) |
| 88 | អេស្ប៉ាញ, អង់ដូរ៉ា | [កាតាឡាន (Català)](https://github.com/mkoldaev/BibleAndroid/tree/ca) | `ca` | ~10 លាន | 1189 / 31 012 | [`ca`](https://github.com/mkoldaev/BibleAndroid/tree/ca) | Bíblia Catalana Interconfessional |
| 89 | អេស្ប៉ាញ, ម៉ិកស៊ិក, អាហ្សង់ទីន, កូឡុំប៊ី | [អេស្ប៉ាញ (Español)](https://github.com/mkoldaev/BibleAndroid/tree/es) | `es` | ~560 លាន | 1189 / 31 056 | [`es`](https://github.com/mkoldaev/BibleAndroid/tree/es) | Reina-Valera |
| 90 | អេស្ប៉ាញ, បារាំង | [បាសខ៍ (Euskara)](https://github.com/mkoldaev/BibleAndroid/tree/eu) | `eu` | ~0.8 លាន | 1189 / 30 846 | [`eu`](https://github.com/mkoldaev/BibleAndroid/tree/eu) | Elizen Arteko Biblia (2008) |
| 91 | អេស្ប៉ាញ | [ហ្កាលីស្យាន (Galego)](https://github.com/mkoldaev/BibleAndroid/tree/gl) | `gl` | ~2.4 លាន | 1188 / 31 280 | [`gl`](https://github.com/mkoldaev/BibleAndroid/tree/gl) | A Biblia Galega (SEPT) |
| 92 | អេហ្ស៊ីប, អារ៉ាប៊ីសាអូឌីត, អ៊ីរ៉ាក់, ម៉ារ៉ុក | [អារ៉ាប់ (العربية)](https://github.com/mkoldaev/BibleAndroid/tree/ara) | `ara` | ~380 លាន | 1189 / 31 102 | [`ara`](https://github.com/mkoldaev/BibleAndroid/tree/ara) | Smith & Van Dyke |
| 93 | អ៊ីតាលី, ស្វ៊ីស | [អ៊ីតាលី (Italiano)](https://github.com/mkoldaev/BibleAndroid/tree/it) | `it` | ~68 លាន | 1189 / 31 102 | [`it`](https://github.com/mkoldaev/BibleAndroid/tree/it) | Riveduta / Diodati |
| 94 | អ៊ីរ៉ង់, អាហ្វហ្កានីស្ថាន | [ភឺសៀន (فارسی)](https://github.com/mkoldaev/BibleAndroid/tree/fa) | `fa` | ~110 លាន | 1189 / 31 052 | [`fa`](https://github.com/mkoldaev/BibleAndroid/tree/fa) | Tarjumeh-ye Qadim |
| 95 | អ៊ីស្រាអែល | [ហេប្រឺ (עברית)](https://github.com/mkoldaev/BibleAndroid/tree/heb) | `heb` | ~9.5 លាន | 1189 / 31 102 | [`heb`](https://github.com/mkoldaev/BibleAndroid/tree/heb) | Masoretic OT + NT |
| 96 | អ៊ីស្លង់ | [អ៊ីស្លង់ (Íslenska)](https://github.com/mkoldaev/BibleAndroid/tree/is) | `is` | ~0.38 លាន | 1189 / 31 383 | [`is`](https://github.com/mkoldaev/BibleAndroid/tree/is) | Íslenska Biblían (1981) |
| 97 | អ៊ុយក្រែន | [អ៊ុយក្រែន (Українська)](https://github.com/mkoldaev/BibleAndroid/tree/uk) | `uk` | ~35 លាន | 1190 / 31 171 | [`uk`](https://github.com/mkoldaev/BibleAndroid/tree/uk) | Переклад Івана Огієнка |
| 98 | អ៊ូសបេគីស្ថាន, អាហ្វហ្កានីស្ថាន | [អ៊ូសបេគ (Oʻzbekcha)](https://github.com/mkoldaev/BibleAndroid/tree/uz) | `uz` | ~45 លាន | 1189 / 31 161 | [`uz`](https://github.com/mkoldaev/BibleAndroid/tree/uz) | Muqaddas Kitob (UZB) |
| 99 | ឥណ្ឌូណេស៊ី | [ឥណ្ឌូណេស៊ី (Bahasa Indonesia)](https://github.com/mkoldaev/BibleAndroid/tree/id) | `id` | ~200 លាន | 1189 / 31 172 | [`id`](https://github.com/mkoldaev/BibleAndroid/tree/id) | Alkitab Indonesia (TL) |
| 100 | ឥណ្ឌូណេស៊ី | [ជ្វា (Basa Jawa)](https://github.com/mkoldaev/BibleAndroid/tree/jv) | `jv` | ~80 លាន | 1189 / 31 172 | [`jv`](https://github.com/mkoldaev/BibleAndroid/tree/jv) | Kitab Suci (LAI) |
| 101 | ឥណ្ឌូណេស៊ី | [ស៊ូដង់ (Basa Sunda)](https://github.com/mkoldaev/BibleAndroid/tree/su) | `su` | ~42 លាន | 1189 / 30 247 | [`su`](https://github.com/mkoldaev/BibleAndroid/tree/su) | Kitab Suci (LAI) |
| 102 | ឥណ្ឌា | [ម៉ារ៉ាធី (मराठी)](https://github.com/mkoldaev/BibleAndroid/tree/mr) | `mr` | ~95 លាន | 1189 / 30 441 | [`mr`](https://github.com/mkoldaev/BibleAndroid/tree/mr) | Marathi OV (BSI) |
| 103 | ឥណ្ឌា | [ហិណ្ឌី (हिन्दी)](https://github.com/mkoldaev/BibleAndroid/tree/hin) | `hin` | ~610 លាន | 1189 / 31 066 | [`hin`](https://github.com/mkoldaev/BibleAndroid/tree/hin) | Hindi OV (BSI) |
| 104 | ឥណ្ឌា | [អាសាមីស (অসমীয়া)](https://github.com/mkoldaev/BibleAndroid/tree/as) | `as` | ~15 លាន | 1189 / 31 093 | [`as`](https://github.com/mkoldaev/BibleAndroid/tree/as) | Assamese OV (BSI) |
| 105 | ឥណ្ឌា | [ហ្គុយ៉ារ៉ាទី (ગુજરાતી)](https://github.com/mkoldaev/BibleAndroid/tree/gu) | `gu` | ~60 លាន | 1189 / 30 928 | [`gu`](https://github.com/mkoldaev/BibleAndroid/tree/gu) | Gujarati OV (BSI) |
| 106 | ឥណ្ឌា | [អូឌៀ (ଓଡ଼ିଆ)](https://github.com/mkoldaev/BibleAndroid/tree/or) | `or` | ~35 លាន | 1189 / 31 102 | [`or`](https://github.com/mkoldaev/BibleAndroid/tree/or) | Odia OV (BSI) |
| 107 | ឥណ្ឌា, ស្រីលង្កា, សិង្ហបុរី | [តាមីល (தமிழ்)](https://github.com/mkoldaev/BibleAndroid/tree/tam) | `tam` | ~85 លាន | 1189 / 31 303 | [`tam`](https://github.com/mkoldaev/BibleAndroid/tree/tam) | Tamil OV (BSI) |
| 108 | ឥណ្ឌា | [តេលុគុ (తెలుగు)](https://github.com/mkoldaev/BibleAndroid/tree/te) | `te` | ~95 លាន | 1189 / 31 100 | [`te`](https://github.com/mkoldaev/BibleAndroid/tree/te) | Telugu OV (BSI) |
| 109 | ឥណ្ឌា | [ខាណាដា (ಕನ್ನಡ)](https://github.com/mkoldaev/BibleAndroid/tree/kn) | `kn` | ~55 លាន | 1189 / 31 103 | [`kn`](https://github.com/mkoldaev/BibleAndroid/tree/kn) | Kannada BSI |
| 110 | ឥណ្ឌា | [ម៉ាឡាយ៉ាឡាម (മലയാളം)](https://github.com/mkoldaev/BibleAndroid/tree/ml) | `ml` | ~38 លាន | 1189 / 31 098 | [`ml`](https://github.com/mkoldaev/BibleAndroid/tree/ml) | Satyavedapustakam (1910) |
