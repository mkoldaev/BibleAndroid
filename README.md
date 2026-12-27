# ბიბლია (Android) — ქართული (`ka`)

ოფლაინ ბიბლიის აპლიკაცია Android-ისთვის (Kotlin + Jetpack Compose + SQLite FTS5), აგებული BibleXML-დან.

- **ენის კოდი**: `ka`
- **Android პაკეტი**: `site.theholybible.kabible`
- **Git ტოტი**: [`ka`](https://github.com/mkoldaev/BibleAndroid/tree/ka)
- **ქვეყნები**: საქართველო
- **მოსაუბრეები**: ~4 მლნ
- **თარგმანი**: Georgian Patriarchate
- **შემადგენლობა**: **66 წიგნი**, **1191 თავი**, **31 319 მუხლი**
- **ვებსაიტი**: [theholybible.site](https://theholybible.site)
- **კონფიდენციალურობის პოლიტიკა**: [theholybible.site/privacy.html](https://theholybible.site/privacy.html)

## ძირითადი მახასიათებლები

- მინიმალისტური წიგნის ინტერფეისი: 4 თემა (ავტო, ქაღალდი `#FAF8F4`, ღია `#FFFFFF`, მუქი `#141414`), ნაგულისხმევი შრიფტი `21 pt` (`14..40 pt`), სანიშნეები, კოპირება და გაზიარება, კითხვის ზუსტი პოზიციის შენახვა, RTL მხარდაჭერა.
- მყისიერი ოფლაინ სრული ტექსტის ძიება (SQLite FTS5 + BM25): წინასწარ აგებული ინდექსი (`0 მწ`), ზუსტი ფრაზები, პრეფიქსები, ფილტრი წიგნის ან აღთქმის მიხედვით.
- 100% ოფლაინ და კონფიდენციალური: **0 ნებართვა** `AndroidManifest.xml`-ში, Android 16 (`targetSdk = 36`, `minSdk = 24`), 16 KB page size, Edge-to-edge, AAB.

## კითხვის ჟესტები

| ჟესტი | მოქმედება |
|---|---|
| 1 თითით გადაფურცვლა მარცხნივ (`←`) | შემდეგი თავი |
| 1 თითით გადაფურცვლა მარჯვნივ (`→`) | წინა თავი |
| 2 თითით გადაფურცვლა მარცხნივ (`←`) | შემდეგი წიგნი |
| 2 თითით გადაფურცვლა მარჯვნივ (`→`) | წინა წიგნი |
| 2 თითის გაშლა / შეერთება | შრიფტის გადიდება / დაპატარავება (`14..40 pt`) |

## სწრაფი აწყობა (Android)

საჭიროებს JDK 17, Android SDK (`platforms;android-36`, `build-tools;36.0.0`) და Python 3 `pillow`-ით.

```bash
git clone -b ka --single-branch https://github.com/mkoldaev/BibleAndroid.git
cd BibleAndroid
./gradlew assembleRelease bundleRelease
```

## მსოფლიო დაფარვის რუკა (110 ენა)

![მსოფლიო დაფარვის რუკა (110 ენა)](./world_coverage_110.svg)

## პროექტის ყველა 110 ენა (ქვეყნების მიხედვით)

| # | ქვეყანა | ენა | ენის კოდი | მოსაუბრეები | თავები / მუხლები | ტოტი | თარგმანი |
|---:|---|---|---|---:|---:|---|---|
| 1 | ავღანეთი, პაკისტანი | [Პუშტუ (پښتو)](https://github.com/mkoldaev/BibleAndroid/tree/ps) | `ps` | ~55 მლნ | 1189 / 30 280 | [`ps`](https://github.com/mkoldaev/BibleAndroid/tree/ps) | Pashto Bible (2019) |
| 2 | აზერბაიჯანი | [Აზერბაიჯანული (Azərbaycan)](https://github.com/mkoldaev/BibleAndroid/tree/az) | `az` | ~35 მლნ | 1189 / 31 057 | [`az`](https://github.com/mkoldaev/BibleAndroid/tree/az) | Müqəddəs Kitab |
| 3 | ალბანეთი, კოსოვო | [Ალბანური (Shqip)](https://github.com/mkoldaev/BibleAndroid/tree/sq) | `sq` | ~7.5 მლნ | 1189 / 31 375 | [`sq`](https://github.com/mkoldaev/BibleAndroid/tree/sq) | Bibla Shqip |
| 4 | ამერიკის შეერთებული შტატები, გაერთიანებული სამეფო, კანადა, ავსტრალია | [Ინგლისური (English)](https://github.com/mkoldaev/BibleAndroid/tree/en) | `en` | ~1 500 მლნ | 1189 / 31 094 | [`en`](https://github.com/mkoldaev/BibleAndroid/tree/en) | King James Version (KJV) |
| 5 | ახალი ზელანდია | [Მაორი (Te Reo Māori)](https://github.com/mkoldaev/BibleAndroid/tree/mi) | `mi` | ~0.2 მლნ | 1189 / 31 102 | [`mi`](https://github.com/mkoldaev/BibleAndroid/tree/mi) | Te Paipera Tapu |
| 6 | ბანგლადეში, ინდოეთი | [Ბენგალური (বাংলা)](https://github.com/mkoldaev/BibleAndroid/tree/bn) | `bn` | ~270 მლნ | 1189 / 30 491 | [`bn`](https://github.com/mkoldaev/BibleAndroid/tree/bn) | Bengali ERV |
| 7 | ბელარუსი | [Ბელარუსული (Беларуская)](https://github.com/mkoldaev/BibleAndroid/tree/be) | `be` | ~6 მლნ | 1190 / 31 151 | [`be`](https://github.com/mkoldaev/BibleAndroid/tree/be) | Пераклад Васіля Сёмухі |
| 8 | ბოსნია და ჰერცეგოვინა | [Ბოსნიური (Bosanski)](https://github.com/mkoldaev/BibleAndroid/tree/bs) | `bs` | ~2.5 მლნ | 1189 / 31 103 | [`bs`](https://github.com/mkoldaev/BibleAndroid/tree/bs) | Biblija (Bosanski) |
| 9 | ბრაზილია, პორტუგალია, ანგოლა, მოზამბიკი | [Პორტუგალიური (Português)](https://github.com/mkoldaev/BibleAndroid/tree/pt) | `pt` | ~265 მლნ | 1189 / 31 100 | [`pt`](https://github.com/mkoldaev/BibleAndroid/tree/pt) | João Ferreira de Almeida |
| 10 | ბულგარეთი | [Ბულგარული (Български)](https://github.com/mkoldaev/BibleAndroid/tree/bg) | `bg` | ~8 მლნ | 1189 / 31 101 | [`bg`](https://github.com/mkoldaev/BibleAndroid/tree/bg) | Българска Библия (1940) |
| 11 | გაერთიანებული სამეფო | [Უელსური (Cymraeg)](https://github.com/mkoldaev/BibleAndroid/tree/cy) | `cy` | ~0.9 მლნ | 1189 / 30 764 | [`cy`](https://github.com/mkoldaev/BibleAndroid/tree/cy) | Beibl Cymraeg (2015) |
| 12 | გაერთიანებული სამეფო | [Შოტლანდიური გელური (Gàidhlig)](https://github.com/mkoldaev/BibleAndroid/tree/gd) | `gd` | ~0.1 მლნ | 1189 / 31 104 | [`gd`](https://github.com/mkoldaev/BibleAndroid/tree/gd) | Am Bìoball Gàidhlig |
| 13 | გერმანია, ავსტრია, შვეიცარია | [Გერმანული (Deutsch)](https://github.com/mkoldaev/BibleAndroid/tree/de) | `de` | ~130 მლნ | 1189 / 31 077 | [`de`](https://github.com/mkoldaev/BibleAndroid/tree/de) | Lutherbibel |
| 14 | დანია, გრენლანდია | [Დანიური (Dansk)](https://github.com/mkoldaev/BibleAndroid/tree/da) | `da` | ~6 მლნ | 1189 / 31 375 | [`da`](https://github.com/mkoldaev/BibleAndroid/tree/da) | Dansk Bibel (1931/1933) |
| 15 | ეგვიპტე, საუდის არაბეთი, ერაყი, მაროკო | [Არაბული (العربية)](https://github.com/mkoldaev/BibleAndroid/tree/ara) | `ara` | ~380 მლნ | 1189 / 31 102 | [`ara`](https://github.com/mkoldaev/BibleAndroid/tree/ara) | Smith & Van Dyke |
| 16 | ეთიოპია, კენია | [Ორომო (Afaan Oromoo)](https://github.com/mkoldaev/BibleAndroid/tree/om) | `om` | ~40 მლნ | 1189 / 31 068 | [`om`](https://github.com/mkoldaev/BibleAndroid/tree/om) | Macaafa Qulqulluu |
| 17 | ეთიოპია | [Ამჰარული (አማርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/am) | `am` | ~57 მლნ | 1189 / 30 356 | [`am`](https://github.com/mkoldaev/BibleAndroid/tree/am) | Haile Selassie 1962 |
| 18 | ერიტრეა, ეთიოპია | [Ტიგრინია (ትግርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/ti) | `ti` | ~9 მლნ | 1189 / 30 740 | [`ti`](https://github.com/mkoldaev/BibleAndroid/tree/ti) | መጽሓፍ ቅዱስ (Tigrinya) |
| 19 | ესპანეთი, ანდორა | [Კატალანური (Català)](https://github.com/mkoldaev/BibleAndroid/tree/ca) | `ca` | ~10 მლნ | 1189 / 31 012 | [`ca`](https://github.com/mkoldaev/BibleAndroid/tree/ca) | Bíblia Catalana Interconfessional |
| 20 | ესპანეთი, მექსიკა, არგენტინა, კოლუმბია | [Ესპანური (Español)](https://github.com/mkoldaev/BibleAndroid/tree/es) | `es` | ~560 მლნ | 1189 / 31 056 | [`es`](https://github.com/mkoldaev/BibleAndroid/tree/es) | Reina-Valera |
| 21 | ესპანეთი, საფრანგეთი | [Ბასკური (Euskara)](https://github.com/mkoldaev/BibleAndroid/tree/eu) | `eu` | ~0.8 მლნ | 1189 / 30 846 | [`eu`](https://github.com/mkoldaev/BibleAndroid/tree/eu) | Elizen Arteko Biblia (2008) |
| 22 | ესპანეთი | [Გალისიური (Galego)](https://github.com/mkoldaev/BibleAndroid/tree/gl) | `gl` | ~2.4 მლნ | 1188 / 31 280 | [`gl`](https://github.com/mkoldaev/BibleAndroid/tree/gl) | A Biblia Galega (SEPT) |
| 23 | ესტონეთი | [Ესტონური (Eesti)](https://github.com/mkoldaev/BibleAndroid/tree/et) | `et` | ~1.1 მლნ | 1189 / 31 458 | [`et`](https://github.com/mkoldaev/BibleAndroid/tree/et) | Eesti Piibel (1997) |
| 24 | ვიეტნამი | [Ვიეტნამური (Tiếng Việt)](https://github.com/mkoldaev/BibleAndroid/tree/vi) | `vi` | ~86 მლნ | 1189 / 31 375 | [`vi`](https://github.com/mkoldaev/BibleAndroid/tree/vi) | Bản Truyền Thống (1934) |
| 25 | ზიმბაბვე, მოზამბიკი | [Შონა (chiShona)](https://github.com/mkoldaev/BibleAndroid/tree/sn) | `sn` | ~14 მლნ | 1189 / 31 104 | [`sn`](https://github.com/mkoldaev/BibleAndroid/tree/sn) | Bhaibheri Dzvene (1949) |
| 26 | თურქეთი, ერაყი, ირანი, სირია | [Ქურთული (Kurdî)](https://github.com/mkoldaev/BibleAndroid/tree/ku) | `ku` | ~30 მლნ | 1189 / 31 103 | [`ku`](https://github.com/mkoldaev/BibleAndroid/tree/ku) | Kitêba Pîroz |
| 27 | თურქეთი, კვიპროსი | [Თურქული (Türkçe)](https://github.com/mkoldaev/BibleAndroid/tree/tr) | `tr` | ~88 მლნ | 1189 / 29 688 | [`tr`](https://github.com/mkoldaev/BibleAndroid/tree/tr) | Kutsal Kitap (Yeni Çeviri) |
| 28 | თურქმენეთი | [Თურქმენული (Türkmençe)](https://github.com/mkoldaev/BibleAndroid/tree/tk) | `tk` | ~7 მლნ | 1189 / 30 540 | [`tk`](https://github.com/mkoldaev/BibleAndroid/tree/tk) | Mukaddes Kitap (2016) |
| 29 | იაპონია | [Იაპონური (日本語)](https://github.com/mkoldaev/BibleAndroid/tree/jap) | `jap` | ~125 მლნ | 1189 / 31 387 | [`jap`](https://github.com/mkoldaev/BibleAndroid/tree/jap) | 口語訳聖書 (Kougo-yaku) |
| 30 | ინდონეზია | [Ინდონეზიური (Bahasa Indonesia)](https://github.com/mkoldaev/BibleAndroid/tree/id) | `id` | ~200 მლნ | 1189 / 31 172 | [`id`](https://github.com/mkoldaev/BibleAndroid/tree/id) | Alkitab Indonesia (TL) |
| 31 | ინდონეზია | [Იავური (Basa Jawa)](https://github.com/mkoldaev/BibleAndroid/tree/jv) | `jv` | ~80 მლნ | 1189 / 31 172 | [`jv`](https://github.com/mkoldaev/BibleAndroid/tree/jv) | Kitab Suci (LAI) |
| 32 | ინდონეზია | [Სუნდური (Basa Sunda)](https://github.com/mkoldaev/BibleAndroid/tree/su) | `su` | ~42 მლნ | 1189 / 30 247 | [`su`](https://github.com/mkoldaev/BibleAndroid/tree/su) | Kitab Suci (LAI) |
| 33 | ირანი, ავღანეთი | [Სპარსული (فارسی)](https://github.com/mkoldaev/BibleAndroid/tree/fa) | `fa` | ~110 მლნ | 1189 / 31 052 | [`fa`](https://github.com/mkoldaev/BibleAndroid/tree/fa) | Tarjumeh-ye Qadim |
| 34 | ირლანდია | [Ირლანდიური (Gaeilge)](https://github.com/mkoldaev/BibleAndroid/tree/ga) | `ga` | ~1.8 მლნ | 1189 / 31 102 | [`ga`](https://github.com/mkoldaev/BibleAndroid/tree/ga) | An Bíobla Naofa (1817) |
| 35 | ისლანდია | [Ისლანდიური (Íslenska)](https://github.com/mkoldaev/BibleAndroid/tree/is) | `is` | ~0.38 მლნ | 1189 / 31 383 | [`is`](https://github.com/mkoldaev/BibleAndroid/tree/is) | Íslenska Biblían (1981) |
| 36 | ისრაელი | [Ებრაული (עברית)](https://github.com/mkoldaev/BibleAndroid/tree/heb) | `heb` | ~9.5 მლნ | 1189 / 31 102 | [`heb`](https://github.com/mkoldaev/BibleAndroid/tree/heb) | Masoretic OT + NT |
| 37 | იტალია, შვეიცარია | [Იტალიური (Italiano)](https://github.com/mkoldaev/BibleAndroid/tree/it) | `it` | ~68 მლნ | 1189 / 31 102 | [`it`](https://github.com/mkoldaev/BibleAndroid/tree/it) | Riveduta / Diodati |
| 38 | კამბოჯა | [Ქმერული (ភាសាខ្មែរ)](https://github.com/mkoldaev/BibleAndroid/tree/km) | `km` | ~18 მლნ | 1189 / 31 102 | [`km`](https://github.com/mkoldaev/BibleAndroid/tree/km) | Khmer Standard Version (2005) |
| 39 | კონგო - კინშასა, კონგო - ბრაზავილი | [Ლინგალა (Lingála)](https://github.com/mkoldaev/BibleAndroid/tree/ln) | `ln` | ~40 მლნ | 1188 / 31 148 | [`ln`](https://github.com/mkoldaev/BibleAndroid/tree/ln) | Biblia Lingala (2020) |
| 40 | ლაოსი | [Ლაოსური (ພາສາລາວ)](https://github.com/mkoldaev/BibleAndroid/tree/lo) | `lo` | ~7 მლნ | 1189 / 30 468 | [`lo`](https://github.com/mkoldaev/BibleAndroid/tree/lo) | Lao Revised Version (2012) |
| 41 | ლატვია | [Ლატვიური (Latviešu)](https://github.com/mkoldaev/BibleAndroid/tree/lv) | `lv` | ~1.8 მლნ | 1188 / 31 146 | [`lv`](https://github.com/mkoldaev/BibleAndroid/tree/lv) | Latviešu Bībele (1965) |
| 42 | ლიეტუვა | [Ლიეტუვური (Lietuvių)](https://github.com/mkoldaev/BibleAndroid/tree/lt) | `lt` | ~3 მლნ | 1189 / 31 374 | [`lt`](https://github.com/mkoldaev/BibleAndroid/tree/lt) | Lietuviška Biblija |
| 43 | მადაგასკარი | [Მალაგასიური (Malagasy)](https://github.com/mkoldaev/BibleAndroid/tree/mg) | `mg` | ~25 მლნ | 1188 / 30 951 | [`mg`](https://github.com/mkoldaev/BibleAndroid/tree/mg) | Ny Baiboly (1865) |
| 44 | მალაიზია, ბრუნეი, სინგაპური | [Მალაიური (Bahasa Melayu)](https://github.com/mkoldaev/BibleAndroid/tree/ms) | `ms` | ~30 მლნ | 1189 / 31 074 | [`ms`](https://github.com/mkoldaev/BibleAndroid/tree/ms) | Alkitab Berita Baik (1996) |
| 45 | მალტა | [Მალტური (Malti)](https://github.com/mkoldaev/BibleAndroid/tree/mt) | `mt` | ~0.5 მლნ | 1191 / 31 416 | [`mt`](https://github.com/mkoldaev/BibleAndroid/tree/mt) | Il-Bibbja (GBM) |
| 46 | მიანმარი (ბირმა) | [Ბირმული (မြန်မာဘာသာ)](https://github.com/mkoldaev/BibleAndroid/tree/my) | `my` | ~43 მლნ | 1189 / 29 046 | [`my`](https://github.com/mkoldaev/BibleAndroid/tree/my) | Judson Bible (1928) |
| 47 | მონღოლეთი, ჩინეთი | [Მონღოლური (Монгол)](https://github.com/mkoldaev/BibleAndroid/tree/mn) | `mn` | ~6 მლნ | 1189 / 31 104 | [`mn`](https://github.com/mkoldaev/BibleAndroid/tree/mn) | Ариун Библи (2013) |
| 48 | ნეპალი, ინდოეთი, ბუტანი | [Ნეპალური (नेपाली)](https://github.com/mkoldaev/BibleAndroid/tree/ne) | `ne` | ~25 მლნ | 1189 / 30 548 | [`ne`](https://github.com/mkoldaev/BibleAndroid/tree/ne) | Nepali Bible (NBS) |
| 49 | ნიგერია, ნიგერი, განა | [Ჰაუსა (Hausa)](https://github.com/mkoldaev/BibleAndroid/tree/ha) | `ha` | ~75 მლნ | 1189 / 31 087 | [`ha`](https://github.com/mkoldaev/BibleAndroid/tree/ha) | Littafi Mai-tsarki (2013) |
| 50 | ნიგერია | [Იგბო (Igbo)](https://github.com/mkoldaev/BibleAndroid/tree/ig) | `ig` | ~30 მლნ | 1189 / 31 103 | [`ig`](https://github.com/mkoldaev/BibleAndroid/tree/ig) | Baịbụl Nsọ (2006) |
| 51 | ნიგერია, ბენინი, ტოგო | [Იორუბა (Yorùbá)](https://github.com/mkoldaev/BibleAndroid/tree/yo) | `yo` | ~45 მლნ | 1189 / 31 101 | [`yo`](https://github.com/mkoldaev/BibleAndroid/tree/yo) | Bíbélì Mímọ́ (2010) |
| 52 | ნიდერლანდები, ბელგია, სურინამი | [Ნიდერლანდური (Nederlands)](https://github.com/mkoldaev/BibleAndroid/tree/du) | `du` | ~25 მლნ | 1189 / 31 352 | [`du`](https://github.com/mkoldaev/BibleAndroid/tree/du) | Statenvertaling |
| 53 | ნორვეგია | [Ნორვეგიული (Norsk)](https://github.com/mkoldaev/BibleAndroid/tree/no) | `no` | ~5.5 მლნ | 1189 / 31 836 | [`no`](https://github.com/mkoldaev/BibleAndroid/tree/no) | Det Norsk Bibelselskap (1930) |
| 54 | პაკისტანი, ინდოეთი | [Ურდუ (اردو)](https://github.com/mkoldaev/BibleAndroid/tree/ur) | `ur` | ~230 მლნ | 1189 / 30 679 | [`ur`](https://github.com/mkoldaev/BibleAndroid/tree/ur) | Urdu Revised Version (OV) |
| 55 | პაკისტანი, ინდოეთი | [Სინდჰური (سنڌي)](https://github.com/mkoldaev/BibleAndroid/tree/sd) | `sd` | ~35 მლნ | 1189 / 31 103 | [`sd`](https://github.com/mkoldaev/BibleAndroid/tree/sd) | Sindhi Bible |
| 56 | პაკისტანი, ინდოეთი | [Პენჯაბური (ਪੰਜਾਬੀ)](https://github.com/mkoldaev/BibleAndroid/tree/pa) | `pa` | ~120 მლნ | 1189 / 31 104 | [`pa`](https://github.com/mkoldaev/BibleAndroid/tree/pa) | Punjabi IRV |
| 57 | პარაგვაი, არგენტინა | [Გუარანი (Avañe'ẽ)](https://github.com/mkoldaev/BibleAndroid/tree/gn) | `gn` | ~6.5 მლნ | 1189 / 31 101 | [`gn`](https://github.com/mkoldaev/BibleAndroid/tree/gn) | Ñandejára Ñe'ẽ |
| 58 | პერუ, ბოლივია, ეკვადორი | [Კეჩუა (Runasimi)](https://github.com/mkoldaev/BibleAndroid/tree/qu) | `qu` | ~8 მლნ | 1189 / 30 871 | [`qu`](https://github.com/mkoldaev/BibleAndroid/tree/qu) | Diospa Simin Qellqa (2010) |
| 59 | პოლონეთი | [Პოლონური (Polski)](https://github.com/mkoldaev/BibleAndroid/tree/pl) | `pl` | ~40 მლნ | 1189 / 62 419 | [`pl`](https://github.com/mkoldaev/BibleAndroid/tree/pl) | Biblia Gdańska (1881) |
| 60 | რუანდა, უგანდა, კონგო - კინშასა | [Კინიარუანდა (Ikinyarwanda)](https://github.com/mkoldaev/BibleAndroid/tree/rw) | `rw` | ~15 მლნ | 1189 / 31 145 | [`rw`](https://github.com/mkoldaev/BibleAndroid/tree/rw) | Bibiliya Yera (2001) |
| 61 | რუმინეთი, მოლდოვა | [Რუმინული (Română)](https://github.com/mkoldaev/BibleAndroid/tree/ro) | `ro` | ~24 მლნ | 1189 / 31 375 | [`ro`](https://github.com/mkoldaev/BibleAndroid/tree/ro) | Dumitru Cornilescu |
| 62 | რუსეთი | [Ბაშკირული (Башҡортса)](https://github.com/mkoldaev/BibleAndroid/tree/ba) | `ba` | ~1.2 მლნ | 1189 / 30 909 | [`ba`](https://github.com/mkoldaev/BibleAndroid/tree/ba) | Изге Яҙма (2023) |
| 63 | რუსეთი | [Ჩეჩნური (Нохчийн)](https://github.com/mkoldaev/BibleAndroid/tree/ce) | `ce` | ~1.5 მლნ | 1189 / 31 160 | [`ce`](https://github.com/mkoldaev/BibleAndroid/tree/ce) | Делан Йозанаш |
| 64 | რუსეთი, ბელარუსი, ყაზახეთი | [Რუსული (Русский)](https://github.com/mkoldaev/BibleAndroid/tree/ru) | `ru` | ~255 მლნ | 1191 / 31 274 | [`ru`](https://github.com/mkoldaev/BibleAndroid/tree/ru) | Синодальный перевод |
| 65 | რუსეთი, ბელარუსი, უკრაინა, სერბეთი | [Საეკლესიო სლავური (Словѣ́ньскъ)](https://github.com/mkoldaev/BibleAndroid/tree/cu) | `cu` | საეკლესიო | 1192 / 31 307 | [`cu`](https://github.com/mkoldaev/BibleAndroid/tree/cu) | Елизаветинская Библия (1757) |
| 66 | რუსეთი | [Თათრული (Татарча)](https://github.com/mkoldaev/BibleAndroid/tree/tt) | `tt` | ~5 მლნ | 1189 / 31 078 | [`tt`](https://github.com/mkoldaev/BibleAndroid/tree/tt) | Изге Язма (2015) |
| 67 | რუსეთი | [Ჩუვაშური (Чӑвашла)](https://github.com/mkoldaev/BibleAndroid/tree/cv) | `cv` | ~1 მლნ | 1189 / 31 054 | [`cv`](https://github.com/mkoldaev/BibleAndroid/tree/cv) | Сӑваплӑ Ҫыру |
| 68 | საბერძნეთი, კვიპროსი | [Ბერძნული (Ελληνικά)](https://github.com/mkoldaev/BibleAndroid/tree/gr) | `gr` | ~13.5 მლნ | 1189 / 31 102 | [`gr`](https://github.com/mkoldaev/BibleAndroid/tree/gr) | Vamvas |
| 69 | საერთაშორისო | [Ესპერანტო (Esperanto)](https://github.com/mkoldaev/BibleAndroid/tree/eo) | `eo` | ~2 მლნ | 1189 / 31 102 | [`eo`](https://github.com/mkoldaev/BibleAndroid/tree/eo) | Londona Biblio (1926) |
| 70 | სამხრეთ აფრიკის რესპუბლიკა, ნამიბია | [Აფრიკაანსი (Afrikaans)](https://github.com/mkoldaev/BibleAndroid/tree/af) | `af` | ~17 მლნ | 1189 / 31 203 | [`af`](https://github.com/mkoldaev/BibleAndroid/tree/af) | Afrikaans 1933/1953 |
| 71 | სამხრეთ აფრიკის რესპუბლიკა | [Ქჰოსა (isiXhosa)](https://github.com/mkoldaev/BibleAndroid/tree/xh) | `xh` | ~20 მლნ | 1189 / 30 698 | [`xh`](https://github.com/mkoldaev/BibleAndroid/tree/xh) | IBhayibhile (1996) |
| 72 | სამხრეთ აფრიკის რესპუბლიკა | [Ზულუ (isiZulu)](https://github.com/mkoldaev/BibleAndroid/tree/zu) | `zu` | ~28 მლნ | 1189 / 31 103 | [`zu`](https://github.com/mkoldaev/BibleAndroid/tree/zu) | IBhayibheli Elingcwele (2020) |
| 73 | სამხრეთ კორეა, ჩრდილოეთ კორეა | [Კორეული (한국어)](https://github.com/mkoldaev/BibleAndroid/tree/ko) | `ko` | ~82 მლნ | 1189 / 31 287 | [`ko`](https://github.com/mkoldaev/BibleAndroid/tree/ko) | 개역한글판 (KRV 1961) |
| 74 | საფრანგეთი, ბელგია, შვეიცარია, კანადა | [Ფრანგული (Français)](https://github.com/mkoldaev/BibleAndroid/tree/fr) | `fr` | ~310 მლნ | 1189 / 31 102 | [`fr`](https://github.com/mkoldaev/BibleAndroid/tree/fr) | Louis Segond (1910) |
| 75 | საქართველო | **▶ ქართული** | `ka` | ~4 მლნ | 1191 / 31 319 | [`ka`](https://github.com/mkoldaev/BibleAndroid/tree/ka) | Georgian Patriarchate |
| 76 | სერბეთი, მონტენეგრო, ბოსნია და ჰერცეგოვინა | [Სერბული (Српски)](https://github.com/mkoldaev/BibleAndroid/tree/sr) | `sr` | ~9 მლნ | 1189 / 31 375 | [`sr`](https://github.com/mkoldaev/BibleAndroid/tree/sr) | Даничић–Караџић |
| 77 | სირია, ერაყი, ლიბანი | [Სირიული (ܣܘܪܝܝܐ)](https://github.com/mkoldaev/BibleAndroid/tree/syr) | `syr` | საეკლესიო | 1199 / 33 546 | [`syr`](https://github.com/mkoldaev/BibleAndroid/tree/syr) | Peshitta |
| 78 | სლოვაკეთი | [Სლოვაკური (Slovenčina)](https://github.com/mkoldaev/BibleAndroid/tree/sk) | `sk` | ~5.4 მლნ | 1197 / 31 711 | [`sk`](https://github.com/mkoldaev/BibleAndroid/tree/sk) | Katolícky preklad SSV |
| 79 | სლოვენია | [Სლოვენური (Slovenščina)](https://github.com/mkoldaev/BibleAndroid/tree/sl) | `sl` | ~2.5 მლნ | 1189 / 31 102 | [`sl`](https://github.com/mkoldaev/BibleAndroid/tree/sl) | Slovenski standardni prevod |
| 80 | სომალი, ეთიოპია, ჯიბუტი | [Სომალიური (Soomaali)](https://github.com/mkoldaev/BibleAndroid/tree/so) | `so` | ~22 მლნ | 1189 / 31 103 | [`so`](https://github.com/mkoldaev/BibleAndroid/tree/so) | Kitaabka Quduuska ah (2018) |
| 81 | სომხეთი | [Სომხური (Հայերեն)](https://github.com/mkoldaev/BibleAndroid/tree/hy) | `hy` | ~6 მლნ | 1195 / 31 544 | [`hy`](https://github.com/mkoldaev/BibleAndroid/tree/hy) | Etchmiadzin (1994) |
| 82 | ტაილანდი | [Ტაი (ไทย)](https://github.com/mkoldaev/BibleAndroid/tree/th) | `th` | ~61 მლნ | 1189 / 31 375 | [`th`](https://github.com/mkoldaev/BibleAndroid/tree/th) | Thai KJV |
| 83 | ტანზანია, კენია, უგანდა, კონგო - კინშასა | [Სუაჰილი (Kiswahili)](https://github.com/mkoldaev/BibleAndroid/tree/sw) | `sw` | ~100 მლნ | 1189 / 31 052 | [`sw`](https://github.com/mkoldaev/BibleAndroid/tree/sw) | Swahili Union Version (SUV) |
| 84 | ტაჯიკეთი | [Ტაჯიკური (Тоҷикӣ)](https://github.com/mkoldaev/BibleAndroid/tree/tg) | `tg` | ~10 მლნ | 1189 / 31 164 | [`tg`](https://github.com/mkoldaev/BibleAndroid/tree/tg) | Китоби Муқаддас (1992) |
| 85 | უზბეკეთი, ავღანეთი | [Უზბეკური (Oʻzbekcha)](https://github.com/mkoldaev/BibleAndroid/tree/uz) | `uz` | ~45 მლნ | 1189 / 31 161 | [`uz`](https://github.com/mkoldaev/BibleAndroid/tree/uz) | Muqaddas Kitob (UZB) |
| 86 | უკრაინა | [Უკრაინული (Українська)](https://github.com/mkoldaev/BibleAndroid/tree/uk) | `uk` | ~35 მლნ | 1190 / 31 171 | [`uk`](https://github.com/mkoldaev/BibleAndroid/tree/uk) | Переклад Івана Огієнка |
| 87 | უნგრეთი | [Უნგრული (Magyar)](https://github.com/mkoldaev/BibleAndroid/tree/hu) | `hu` | ~13 მლნ | 1189 / 31 340 | [`hu`](https://github.com/mkoldaev/BibleAndroid/tree/hu) | Károli Gáspár |
| 88 | ფილიპინები | [Სებუანო (Cebuano)](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | `ceb` | ~25 მლნ | 1189 / 31 102 | [`ceb`](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | Ang Biblia (PBS) |
| 89 | ფილიპინები | [Ფილიპინური (Tagalog)](https://github.com/mkoldaev/BibleAndroid/tree/tl) | `tl` | ~83 მლნ | 1189 / 31 102 | [`tl`](https://github.com/mkoldaev/BibleAndroid/tree/tl) | Ang Dating Biblia (1905) |
| 90 | ფინეთი | [Ფინური (Suomi)](https://github.com/mkoldaev/BibleAndroid/tree/fi) | `fi` | ~5.5 მლნ | 1189 / 31 360 | [`fi`](https://github.com/mkoldaev/BibleAndroid/tree/fi) | Pyhä Raamattu (1933/1938) |
| 91 | ქალაქი ვატიკანი | [Ლათინური (Latina)](https://github.com/mkoldaev/BibleAndroid/tree/la) | `la` | საეკლესიო | 1191 / 31 320 | [`la`](https://github.com/mkoldaev/BibleAndroid/tree/la) | Vulgata |
| 92 | ყაზახეთი | [Ყაზახური (Қазақша)](https://github.com/mkoldaev/BibleAndroid/tree/kk) | `kk` | ~16 მლნ | 1189 / 31 062 | [`kk`](https://github.com/mkoldaev/BibleAndroid/tree/kk) | Киелі Кітап |
| 93 | ყირგიზეთი | [Ყირგიზული (Кыргызча)](https://github.com/mkoldaev/BibleAndroid/tree/ky) | `ky` | ~5 მლნ | 1189 / 31 129 | [`ky`](https://github.com/mkoldaev/BibleAndroid/tree/ky) | Ыйык Китеп (2004) |
| 94 | შვედეთი, ფინეთი | [Შვედური (Svenska)](https://github.com/mkoldaev/BibleAndroid/tree/sv) | `sv` | ~10.5 მლნ | 1189 / 31 424 | [`sv`](https://github.com/mkoldaev/BibleAndroid/tree/sv) | Svenska 1917 |
| 95 | შრი-ლანკა | [Სინჰალური (සිංහල)](https://github.com/mkoldaev/BibleAndroid/tree/si) | `si` | ~17 მლნ | 1189 / 31 102 | [`si`](https://github.com/mkoldaev/BibleAndroid/tree/si) | Sinhala NRSV |
| 96 | ჩეხეთი | [Ჩეხური (Čeština)](https://github.com/mkoldaev/BibleAndroid/tree/cs) | `cs` | ~10.7 მლნ | 1189 / 31 353 | [`cs`](https://github.com/mkoldaev/BibleAndroid/tree/cs) | Bible kralická (BKR) |
| 97 | ჩინეთი, ყაზახეთი | [Უიღურული (ئۇيغۇرچە)](https://github.com/mkoldaev/BibleAndroid/tree/ug) | `ug` | ~13 მლნ | 1189 / 30 779 | [`ug`](https://github.com/mkoldaev/BibleAndroid/tree/ug) | Муқәддәс Китап |
| 98 | ჩინეთი, ტაივანი, სინგაპური | [Ჩინური (中文)](https://github.com/mkoldaev/BibleAndroid/tree/zh) | `zh` | ~1 140 მლნ | 1189 / 31 032 | [`zh`](https://github.com/mkoldaev/BibleAndroid/tree/zh) | 和合本 (CUV) |
| 99 | ჩრდილოეთ მაკედონია | [Მაკედონური (Македонски)](https://github.com/mkoldaev/BibleAndroid/tree/mk) | `mk` | ~2 მლნ | 1189 / 31 373 | [`mk`](https://github.com/mkoldaev/BibleAndroid/tree/mk) | Македонска Библија |
| 100 | ხორვატია, ბოსნია და ჰერცეგოვინა | [Ხორვატული (Hrvatski)](https://github.com/mkoldaev/BibleAndroid/tree/hr) | `hr` | ~5.5 მლნ | 1191 / 31 607 | [`hr`](https://github.com/mkoldaev/BibleAndroid/tree/hr) | Biblija (Hrvatski) |
| 101 | ჰაიტი | [Ჰაიტიური კრეოლი (Kreyòl)](https://github.com/mkoldaev/BibleAndroid/tree/ht) | `ht` | ~12 მლნ | 1189 / 31 103 | [`ht`](https://github.com/mkoldaev/BibleAndroid/tree/ht) | Bib La (BSA) |
| 102 | ინდოეთი | [Მარათჰი (मराठी)](https://github.com/mkoldaev/BibleAndroid/tree/mr) | `mr` | ~95 მლნ | 1189 / 30 441 | [`mr`](https://github.com/mkoldaev/BibleAndroid/tree/mr) | Marathi OV (BSI) |
| 103 | ინდოეთი | [Ჰინდი (हिन्दी)](https://github.com/mkoldaev/BibleAndroid/tree/hin) | `hin` | ~610 მლნ | 1189 / 31 066 | [`hin`](https://github.com/mkoldaev/BibleAndroid/tree/hin) | Hindi OV (BSI) |
| 104 | ინდოეთი | [Ასამური (অসমীয়া)](https://github.com/mkoldaev/BibleAndroid/tree/as) | `as` | ~15 მლნ | 1189 / 31 093 | [`as`](https://github.com/mkoldaev/BibleAndroid/tree/as) | Assamese OV (BSI) |
| 105 | ინდოეთი | [Გუჯარათი (ગુજરાતી)](https://github.com/mkoldaev/BibleAndroid/tree/gu) | `gu` | ~60 მლნ | 1189 / 30 928 | [`gu`](https://github.com/mkoldaev/BibleAndroid/tree/gu) | Gujarati OV (BSI) |
| 106 | ინდოეთი | [Ორია (ଓଡ଼ିଆ)](https://github.com/mkoldaev/BibleAndroid/tree/or) | `or` | ~35 მლნ | 1189 / 31 102 | [`or`](https://github.com/mkoldaev/BibleAndroid/tree/or) | Odia OV (BSI) |
| 107 | ინდოეთი, შრი-ლანკა, სინგაპური | [Ტამილური (தமிழ்)](https://github.com/mkoldaev/BibleAndroid/tree/tam) | `tam` | ~85 მლნ | 1189 / 31 303 | [`tam`](https://github.com/mkoldaev/BibleAndroid/tree/tam) | Tamil OV (BSI) |
| 108 | ინდოეთი | [Ტელუგუ (తెలుగు)](https://github.com/mkoldaev/BibleAndroid/tree/te) | `te` | ~95 მლნ | 1189 / 31 100 | [`te`](https://github.com/mkoldaev/BibleAndroid/tree/te) | Telugu OV (BSI) |
| 109 | ინდოეთი | [Კანადა (ಕನ್ನಡ)](https://github.com/mkoldaev/BibleAndroid/tree/kn) | `kn` | ~55 მლნ | 1189 / 31 103 | [`kn`](https://github.com/mkoldaev/BibleAndroid/tree/kn) | Kannada BSI |
| 110 | ინდოეთი | [Მალაიალამური (മലയാളം)](https://github.com/mkoldaev/BibleAndroid/tree/ml) | `ml` | ~38 მლნ | 1189 / 31 098 | [`ml`](https://github.com/mkoldaev/BibleAndroid/tree/ml) | Satyavedapustakam (1910) |
