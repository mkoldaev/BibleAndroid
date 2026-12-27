# বাইবেল (Android) — বাংলা (`bn`)

Android-এর জন্য অফলাইন বাইবেল অ্যাপ (Kotlin + Jetpack Compose + SQLite FTS5), BibleXML থেকে নির্মিত।

- **ভাষার কোড**: `bn`
- **Android প্যাকেজ**: `site.theholybible.bnbible`
- **Git শাখা**: [`bn`](https://github.com/mkoldaev/BibleAndroid/tree/bn)
- **দেশসমূহ**: বাংলাদেশ, ভারত
- **ভাষাভাষী**: ~270 মিলিয়ন
- **অনুবাদ**: Bengali ERV
- **বিষয়বস্তু**: **66 টি পুস্তক**, **1189 টি অধ্যায়**, **30 491 টি পদ**
- **ওয়েবসাইট**: [theholybible.site](https://theholybible.site)
- **গোপনীয়তা নীতি**: [theholybible.site/privacy.html](https://theholybible.site/privacy.html)

## মূল বৈশিষ্ট্য

- বইয়ের মতো পরিচ্ছন্ন UI: ৪টি থিম (অটো, কাগজ `#FAF8F4`, লাইট `#FFFFFF`, ডার্ক `#141414`), ডিফল্ট ফন্ট `21 pt` (`14..40 pt`), Sans-Serif / Serif, বুকমার্ক, কপি ও শেয়ার, পড়ার অবস্থান সংরক্ষণ, RTL সমর্থন।
- তাৎক্ষণিক অফলাইন পূর্ণ-পাঠ অনুসন্ধান (SQLite FTS5 + BM25): পূর্ব-নির্মিত সূচী (`0 ms`), সঠিক বাক্যাংশ, উপসর্গ, পুস্তক বা নিয়ম অনুযায়ী ফিল্টার।
- ১০০% অফলাইন ও ব্যক্তিগত: `AndroidManifest.xml`-এ **0 অনুমতি**, Android 16 (`targetSdk = 36`, `minSdk = 24`), 16 KB page size, Edge-to-edge, AAB।

## পড়ার জেসচার

| জেসচার | কাজ |
|---|---|
| ১ আঙুল বামে সোয়াইপ (`←`) | পরবর্তী অধ্যায় |
| ১ আঙুল ডানে সোয়াইপ (`→`) | পূর্ববর্তী অধ্যায় |
| ২ আঙুল বামে সোয়াইপ (`←`) | পরবর্তী পুস্তক |
| ২ আঙুল ডানে সোয়াইপ (`→`) | পূর্ববর্তী পুস্তক |
| ২ আঙুল প্রসারিত / সংকুচিত করা | ফন্টের আকার বড় / ছোট করা (`14..40 pt`) |

## দ্রুত বিল্ড (Android)

JDK 17, Android SDK (`platforms;android-36`, `build-tools;36.0.0`) এবং `pillow`-সহ Python 3 প্রয়োজন।

```bash
git clone -b bn --single-branch https://github.com/mkoldaev/BibleAndroid.git
cd BibleAndroid
./gradlew assembleRelease bundleRelease
```

## বিশ্বব্যাপী বিস্তৃতির মানচিত্র (১১০টি ভাষা)

![বিশ্বব্যাপী বিস্তৃতির মানচিত্র (১১০টি ভাষা)](./world_coverage_110.svg)

## প্রকল্পের সকল ১১০টি ভাষা (দেশ অনুযায়ী সাজানো)

| # | দেশ | ভাষা | ভাষার কোড | ভাষাভাষী | অধ্যায় / পদ | শাখা | অনুবাদ |
|---:|---|---|---|---:|---:|---|---|
| 1 | আইসল্যান্ড | [আইসল্যান্ডীয় (Íslenska)](https://github.com/mkoldaev/BibleAndroid/tree/is) | `is` | ~0.38 মিলিয়ন | 1189 / 31 383 | [`is`](https://github.com/mkoldaev/BibleAndroid/tree/is) | Íslenska Biblían (1981) |
| 2 | আজারবাইজান | [আজারবাইজানী (Azərbaycan)](https://github.com/mkoldaev/BibleAndroid/tree/az) | `az` | ~35 মিলিয়ন | 1189 / 31 057 | [`az`](https://github.com/mkoldaev/BibleAndroid/tree/az) | Müqəddəs Kitab |
| 3 | আন্তর্জাতিক | [এস্পেরান্তো (Esperanto)](https://github.com/mkoldaev/BibleAndroid/tree/eo) | `eo` | ~2 মিলিয়ন | 1189 / 31 102 | [`eo`](https://github.com/mkoldaev/BibleAndroid/tree/eo) | Londona Biblio (1926) |
| 4 | আফগানিস্তান, পাকিস্তান | [পুশতু (پښتو)](https://github.com/mkoldaev/BibleAndroid/tree/ps) | `ps` | ~55 মিলিয়ন | 1189 / 30 280 | [`ps`](https://github.com/mkoldaev/BibleAndroid/tree/ps) | Pashto Bible (2019) |
| 5 | আয়ারল্যান্ড | [আইরিশ (Gaeilge)](https://github.com/mkoldaev/BibleAndroid/tree/ga) | `ga` | ~1.8 মিলিয়ন | 1189 / 31 102 | [`ga`](https://github.com/mkoldaev/BibleAndroid/tree/ga) | An Bíobla Naofa (1817) |
| 6 | আর্মেনিয়া | [আর্মেনিয় (Հայերեն)](https://github.com/mkoldaev/BibleAndroid/tree/hy) | `hy` | ~6 মিলিয়ন | 1195 / 31 544 | [`hy`](https://github.com/mkoldaev/BibleAndroid/tree/hy) | Etchmiadzin (1994) |
| 7 | আলবেনিয়া, কসোভো | [আলবেনীয় (Shqip)](https://github.com/mkoldaev/BibleAndroid/tree/sq) | `sq` | ~7.5 মিলিয়ন | 1189 / 31 375 | [`sq`](https://github.com/mkoldaev/BibleAndroid/tree/sq) | Bibla Shqip |
| 8 | ইউক্রেন | [ইউক্রেনীয় (Українська)](https://github.com/mkoldaev/BibleAndroid/tree/uk) | `uk` | ~35 মিলিয়ন | 1190 / 31 171 | [`uk`](https://github.com/mkoldaev/BibleAndroid/tree/uk) | Переклад Івана Огієнка |
| 9 | ইজরায়েল | [হিব্রু (עברית)](https://github.com/mkoldaev/BibleAndroid/tree/heb) | `heb` | ~9.5 মিলিয়ন | 1189 / 31 102 | [`heb`](https://github.com/mkoldaev/BibleAndroid/tree/heb) | Masoretic OT + NT |
| 10 | ইতালি, সুইজারল্যান্ড | [ইতালিয় (Italiano)](https://github.com/mkoldaev/BibleAndroid/tree/it) | `it` | ~68 মিলিয়ন | 1189 / 31 102 | [`it`](https://github.com/mkoldaev/BibleAndroid/tree/it) | Riveduta / Diodati |
| 11 | ইথিওপিয়া, কেনিয়া | [অরোমো (Afaan Oromoo)](https://github.com/mkoldaev/BibleAndroid/tree/om) | `om` | ~40 মিলিয়ন | 1189 / 31 068 | [`om`](https://github.com/mkoldaev/BibleAndroid/tree/om) | Macaafa Qulqulluu |
| 12 | ইথিওপিয়া | [আমহারিক (አማርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/am) | `am` | ~57 মিলিয়ন | 1189 / 30 356 | [`am`](https://github.com/mkoldaev/BibleAndroid/tree/am) | Haile Selassie 1962 |
| 13 | ইন্দোনেশিয়া | [ইন্দোনেশীয় (Bahasa Indonesia)](https://github.com/mkoldaev/BibleAndroid/tree/id) | `id` | ~200 মিলিয়ন | 1189 / 31 172 | [`id`](https://github.com/mkoldaev/BibleAndroid/tree/id) | Alkitab Indonesia (TL) |
| 14 | ইন্দোনেশিয়া | [জাভানিজ (Basa Jawa)](https://github.com/mkoldaev/BibleAndroid/tree/jv) | `jv` | ~80 মিলিয়ন | 1189 / 31 172 | [`jv`](https://github.com/mkoldaev/BibleAndroid/tree/jv) | Kitab Suci (LAI) |
| 15 | ইন্দোনেশিয়া | [সুদানী (Basa Sunda)](https://github.com/mkoldaev/BibleAndroid/tree/su) | `su` | ~42 মিলিয়ন | 1189 / 30 247 | [`su`](https://github.com/mkoldaev/BibleAndroid/tree/su) | Kitab Suci (LAI) |
| 16 | ইরান, আফগানিস্তান | [ফার্সি (فارسی)](https://github.com/mkoldaev/BibleAndroid/tree/fa) | `fa` | ~110 মিলিয়ন | 1189 / 31 052 | [`fa`](https://github.com/mkoldaev/BibleAndroid/tree/fa) | Tarjumeh-ye Qadim |
| 17 | ইরিত্রিয়া, ইথিওপিয়া | [তিগরিনিয়া (ትግርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/ti) | `ti` | ~9 মিলিয়ন | 1189 / 30 740 | [`ti`](https://github.com/mkoldaev/BibleAndroid/tree/ti) | መጽሓፍ ቅዱስ (Tigrinya) |
| 18 | উজবেকিস্তান, আফগানিস্তান | [উজবেকীয় (Oʻzbekcha)](https://github.com/mkoldaev/BibleAndroid/tree/uz) | `uz` | ~45 মিলিয়ন | 1189 / 31 161 | [`uz`](https://github.com/mkoldaev/BibleAndroid/tree/uz) | Muqaddas Kitob (UZB) |
| 19 | উত্তর ম্যাসেডোনিয়া | [ম্যাসিডোনীয় (Македонски)](https://github.com/mkoldaev/BibleAndroid/tree/mk) | `mk` | ~2 মিলিয়ন | 1189 / 31 373 | [`mk`](https://github.com/mkoldaev/BibleAndroid/tree/mk) | Македонска Библија |
| 20 | এস্তোনিয়া | [এস্তোনীয় (Eesti)](https://github.com/mkoldaev/BibleAndroid/tree/et) | `et` | ~1.1 মিলিয়ন | 1189 / 31 458 | [`et`](https://github.com/mkoldaev/BibleAndroid/tree/et) | Eesti Piibel (1997) |
| 21 | কঙ্গো-কিনশাসা, কঙ্গো - ব্রাজাভিল | [লিঙ্গালা (Lingála)](https://github.com/mkoldaev/BibleAndroid/tree/ln) | `ln` | ~40 মিলিয়ন | 1188 / 31 148 | [`ln`](https://github.com/mkoldaev/BibleAndroid/tree/ln) | Biblia Lingala (2020) |
| 22 | কম্বোডিয়া | [খমের (ភាសាខ្មែរ)](https://github.com/mkoldaev/BibleAndroid/tree/km) | `km` | ~18 মিলিয়ন | 1189 / 31 102 | [`km`](https://github.com/mkoldaev/BibleAndroid/tree/km) | Khmer Standard Version (2005) |
| 23 | কাজাখস্তান | [কাজাখ (Қазақша)](https://github.com/mkoldaev/BibleAndroid/tree/kk) | `kk` | ~16 মিলিয়ন | 1189 / 31 062 | [`kk`](https://github.com/mkoldaev/BibleAndroid/tree/kk) | Киелі Кітап |
| 24 | কিরগিজিস্তান | [কির্গিজ (Кыргызча)](https://github.com/mkoldaev/BibleAndroid/tree/ky) | `ky` | ~5 মিলিয়ন | 1189 / 31 129 | [`ky`](https://github.com/mkoldaev/BibleAndroid/tree/ky) | Ыйык Китеп (2004) |
| 25 | ক্রোয়েশিয়া, বসনিয়া ও হার্জেগোভিনা | [ক্রোয়েশীয় (Hrvatski)](https://github.com/mkoldaev/BibleAndroid/tree/hr) | `hr` | ~5.5 মিলিয়ন | 1191 / 31 607 | [`hr`](https://github.com/mkoldaev/BibleAndroid/tree/hr) | Biblija (Hrvatski) |
| 26 | গ্রীস, সাইপ্রাস | [গ্রিক (Ελληνικά)](https://github.com/mkoldaev/BibleAndroid/tree/gr) | `gr` | ~13.5 মিলিয়ন | 1189 / 31 102 | [`gr`](https://github.com/mkoldaev/BibleAndroid/tree/gr) | Vamvas |
| 27 | চীন, কাজাখস্তান | [উইঘুর (ئۇيغۇرچە)](https://github.com/mkoldaev/BibleAndroid/tree/ug) | `ug` | ~13 মিলিয়ন | 1189 / 30 779 | [`ug`](https://github.com/mkoldaev/BibleAndroid/tree/ug) | Муқәддәс Китап |
| 28 | চীন, তাইওয়ান, সিঙ্গাপুর | [চীনা (中文)](https://github.com/mkoldaev/BibleAndroid/tree/zh) | `zh` | ~1 140 মিলিয়ন | 1189 / 31 032 | [`zh`](https://github.com/mkoldaev/BibleAndroid/tree/zh) | 和合本 (CUV) |
| 29 | চেচিয়া | [চেক (Čeština)](https://github.com/mkoldaev/BibleAndroid/tree/cs) | `cs` | ~10.7 মিলিয়ন | 1189 / 31 353 | [`cs`](https://github.com/mkoldaev/BibleAndroid/tree/cs) | Bible kralická (BKR) |
| 30 | জর্জিয়া | [জর্জিয়ান (ქართული)](https://github.com/mkoldaev/BibleAndroid/tree/ka) | `ka` | ~4 মিলিয়ন | 1191 / 31 319 | [`ka`](https://github.com/mkoldaev/BibleAndroid/tree/ka) | Georgian Patriarchate |
| 31 | জাপান | [জাপানি (日本語)](https://github.com/mkoldaev/BibleAndroid/tree/jap) | `jap` | ~125 মিলিয়ন | 1189 / 31 387 | [`jap`](https://github.com/mkoldaev/BibleAndroid/tree/jap) | 口語訳聖書 (Kougo-yaku) |
| 32 | জার্মানি, অস্ট্রিয়া, সুইজারল্যান্ড | [জার্মান (Deutsch)](https://github.com/mkoldaev/BibleAndroid/tree/de) | `de` | ~130 মিলিয়ন | 1189 / 31 077 | [`de`](https://github.com/mkoldaev/BibleAndroid/tree/de) | Lutherbibel |
| 33 | জিম্বাবোয়ে, মোজাম্বিক | [শোনা (chiShona)](https://github.com/mkoldaev/BibleAndroid/tree/sn) | `sn` | ~14 মিলিয়ন | 1189 / 31 104 | [`sn`](https://github.com/mkoldaev/BibleAndroid/tree/sn) | Bhaibheri Dzvene (1949) |
| 34 | ডেনমার্ক, গ্রীনল্যান্ড | [ডেনিশ (Dansk)](https://github.com/mkoldaev/BibleAndroid/tree/da) | `da` | ~6 মিলিয়ন | 1189 / 31 375 | [`da`](https://github.com/mkoldaev/BibleAndroid/tree/da) | Dansk Bibel (1931/1933) |
| 35 | তাজিকিস্তান | [তাজিক (Тоҷикӣ)](https://github.com/mkoldaev/BibleAndroid/tree/tg) | `tg` | ~10 মিলিয়ন | 1189 / 31 164 | [`tg`](https://github.com/mkoldaev/BibleAndroid/tree/tg) | Китоби Муқаддас (1992) |
| 36 | তাঞ্জানিয়া, কেনিয়া, উগান্ডা, কঙ্গো-কিনশাসা | [সোয়াহিলি (Kiswahili)](https://github.com/mkoldaev/BibleAndroid/tree/sw) | `sw` | ~100 মিলিয়ন | 1189 / 31 052 | [`sw`](https://github.com/mkoldaev/BibleAndroid/tree/sw) | Swahili Union Version (SUV) |
| 37 | তুরস্ক, ইরাক, ইরান, সিরিয়া | [কুর্দিশ (Kurdî)](https://github.com/mkoldaev/BibleAndroid/tree/ku) | `ku` | ~30 মিলিয়ন | 1189 / 31 103 | [`ku`](https://github.com/mkoldaev/BibleAndroid/tree/ku) | Kitêba Pîroz |
| 38 | তুরস্ক, সাইপ্রাস | [তুর্কী (Türkçe)](https://github.com/mkoldaev/BibleAndroid/tree/tr) | `tr` | ~88 মিলিয়ন | 1189 / 29 688 | [`tr`](https://github.com/mkoldaev/BibleAndroid/tree/tr) | Kutsal Kitap (Yeni Çeviri) |
| 39 | তুর্কমেনিস্তান | [তুর্কমেনী (Türkmençe)](https://github.com/mkoldaev/BibleAndroid/tree/tk) | `tk` | ~7 মিলিয়ন | 1189 / 30 540 | [`tk`](https://github.com/mkoldaev/BibleAndroid/tree/tk) | Mukaddes Kitap (2016) |
| 40 | থাইল্যান্ড | [থাই (ไทย)](https://github.com/mkoldaev/BibleAndroid/tree/th) | `th` | ~61 মিলিয়ন | 1189 / 31 375 | [`th`](https://github.com/mkoldaev/BibleAndroid/tree/th) | Thai KJV |
| 41 | দক্ষিণ আফ্রিকা, নামিবিয়া | [আফ্রিকান (Afrikaans)](https://github.com/mkoldaev/BibleAndroid/tree/af) | `af` | ~17 মিলিয়ন | 1189 / 31 203 | [`af`](https://github.com/mkoldaev/BibleAndroid/tree/af) | Afrikaans 1933/1953 |
| 42 | দক্ষিণ আফ্রিকা | [জোসা (isiXhosa)](https://github.com/mkoldaev/BibleAndroid/tree/xh) | `xh` | ~20 মিলিয়ন | 1189 / 30 698 | [`xh`](https://github.com/mkoldaev/BibleAndroid/tree/xh) | IBhayibhile (1996) |
| 43 | দক্ষিণ আফ্রিকা | [জুলু (isiZulu)](https://github.com/mkoldaev/BibleAndroid/tree/zu) | `zu` | ~28 মিলিয়ন | 1189 / 31 103 | [`zu`](https://github.com/mkoldaev/BibleAndroid/tree/zu) | IBhayibheli Elingcwele (2020) |
| 44 | দক্ষিণ কোরিয়া, উত্তর কোরিয়া | [কোরিয়ান (한국어)](https://github.com/mkoldaev/BibleAndroid/tree/ko) | `ko` | ~82 মিলিয়ন | 1189 / 31 287 | [`ko`](https://github.com/mkoldaev/BibleAndroid/tree/ko) | 개역한글판 (KRV 1961) |
| 45 | নরওয়ে | [নরওয়েজীয় (Norsk)](https://github.com/mkoldaev/BibleAndroid/tree/no) | `no` | ~5.5 মিলিয়ন | 1189 / 31 836 | [`no`](https://github.com/mkoldaev/BibleAndroid/tree/no) | Det Norsk Bibelselskap (1930) |
| 46 | নাইজেরিয়া, নাইজার, ঘানা | [হাউসা (Hausa)](https://github.com/mkoldaev/BibleAndroid/tree/ha) | `ha` | ~75 মিলিয়ন | 1189 / 31 087 | [`ha`](https://github.com/mkoldaev/BibleAndroid/tree/ha) | Littafi Mai-tsarki (2013) |
| 47 | নাইজেরিয়া | [ইগ্‌বো (Igbo)](https://github.com/mkoldaev/BibleAndroid/tree/ig) | `ig` | ~30 মিলিয়ন | 1189 / 31 103 | [`ig`](https://github.com/mkoldaev/BibleAndroid/tree/ig) | Baịbụl Nsọ (2006) |
| 48 | নাইজেরিয়া, বেনিন, টোগো | [ইওরুবা (Yorùbá)](https://github.com/mkoldaev/BibleAndroid/tree/yo) | `yo` | ~45 মিলিয়ন | 1189 / 31 101 | [`yo`](https://github.com/mkoldaev/BibleAndroid/tree/yo) | Bíbélì Mímọ́ (2010) |
| 49 | নিউজিল্যান্ড | [মাওরি (Te Reo Māori)](https://github.com/mkoldaev/BibleAndroid/tree/mi) | `mi` | ~0.2 মিলিয়ন | 1189 / 31 102 | [`mi`](https://github.com/mkoldaev/BibleAndroid/tree/mi) | Te Paipera Tapu |
| 50 | নেদারল্যান্ডস, বেলজিয়াম, সুরিনাম | [ওলন্দাজ (Nederlands)](https://github.com/mkoldaev/BibleAndroid/tree/du) | `du` | ~25 মিলিয়ন | 1189 / 31 352 | [`du`](https://github.com/mkoldaev/BibleAndroid/tree/du) | Statenvertaling |
| 51 | নেপাল, ভারত, ভুটান | [নেপালী (नेपाली)](https://github.com/mkoldaev/BibleAndroid/tree/ne) | `ne` | ~25 মিলিয়ন | 1189 / 30 548 | [`ne`](https://github.com/mkoldaev/BibleAndroid/tree/ne) | Nepali Bible (NBS) |
| 52 | পাকিস্তান, ভারত | [উর্দু (اردو)](https://github.com/mkoldaev/BibleAndroid/tree/ur) | `ur` | ~230 মিলিয়ন | 1189 / 30 679 | [`ur`](https://github.com/mkoldaev/BibleAndroid/tree/ur) | Urdu Revised Version (OV) |
| 53 | পাকিস্তান, ভারত | [সিন্ধি (سنڌي)](https://github.com/mkoldaev/BibleAndroid/tree/sd) | `sd` | ~35 মিলিয়ন | 1189 / 31 103 | [`sd`](https://github.com/mkoldaev/BibleAndroid/tree/sd) | Sindhi Bible |
| 54 | পাকিস্তান, ভারত | [পাঞ্জাবী (ਪੰਜਾਬੀ)](https://github.com/mkoldaev/BibleAndroid/tree/pa) | `pa` | ~120 মিলিয়ন | 1189 / 31 104 | [`pa`](https://github.com/mkoldaev/BibleAndroid/tree/pa) | Punjabi IRV |
| 55 | পেরু, বলিভিয়া, ইকুয়েডর | [কেচুয়া (Runasimi)](https://github.com/mkoldaev/BibleAndroid/tree/qu) | `qu` | ~8 মিলিয়ন | 1189 / 30 871 | [`qu`](https://github.com/mkoldaev/BibleAndroid/tree/qu) | Diospa Simin Qellqa (2010) |
| 56 | পোল্যান্ড | [পোলিশ (Polski)](https://github.com/mkoldaev/BibleAndroid/tree/pl) | `pl` | ~40 মিলিয়ন | 1189 / 62 419 | [`pl`](https://github.com/mkoldaev/BibleAndroid/tree/pl) | Biblia Gdańska (1881) |
| 57 | প্যারাগুয়ে, আর্জেন্টিনা | [গুয়ারানি (Avañe'ẽ)](https://github.com/mkoldaev/BibleAndroid/tree/gn) | `gn` | ~6.5 মিলিয়ন | 1189 / 31 101 | [`gn`](https://github.com/mkoldaev/BibleAndroid/tree/gn) | Ñandejára Ñe'ẽ |
| 58 | ফিনল্যান্ড | [ফিনিশ (Suomi)](https://github.com/mkoldaev/BibleAndroid/tree/fi) | `fi` | ~5.5 মিলিয়ন | 1189 / 31 360 | [`fi`](https://github.com/mkoldaev/BibleAndroid/tree/fi) | Pyhä Raamattu (1933/1938) |
| 59 | ফিলিপাইন | [চেবুয়ানো (Cebuano)](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | `ceb` | ~25 মিলিয়ন | 1189 / 31 102 | [`ceb`](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | Ang Biblia (PBS) |
| 60 | ফিলিপাইন | [ফিলিপিনো (Tagalog)](https://github.com/mkoldaev/BibleAndroid/tree/tl) | `tl` | ~83 মিলিয়ন | 1189 / 31 102 | [`tl`](https://github.com/mkoldaev/BibleAndroid/tree/tl) | Ang Dating Biblia (1905) |
| 61 | ফ্রান্স, বেলজিয়াম, সুইজারল্যান্ড, কানাডা | [ফরাসি (Français)](https://github.com/mkoldaev/BibleAndroid/tree/fr) | `fr` | ~310 মিলিয়ন | 1189 / 31 102 | [`fr`](https://github.com/mkoldaev/BibleAndroid/tree/fr) | Louis Segond (1910) |
| 62 | বসনিয়া ও হার্জেগোভিনা | [বসনীয়ান (Bosanski)](https://github.com/mkoldaev/BibleAndroid/tree/bs) | `bs` | ~2.5 মিলিয়ন | 1189 / 31 103 | [`bs`](https://github.com/mkoldaev/BibleAndroid/tree/bs) | Biblija (Bosanski) |
| 63 | বাংলাদেশ, ভারত | **▶ বাংলা** | `bn` | ~270 মিলিয়ন | 1189 / 30 491 | [`bn`](https://github.com/mkoldaev/BibleAndroid/tree/bn) | Bengali ERV |
| 64 | বুলগেরিয়া | [বুলগেরিয় (Български)](https://github.com/mkoldaev/BibleAndroid/tree/bg) | `bg` | ~8 মিলিয়ন | 1189 / 31 101 | [`bg`](https://github.com/mkoldaev/BibleAndroid/tree/bg) | Българска Библия (1940) |
| 65 | বেলারুশ | [বেলারুশিয় (Беларуская)](https://github.com/mkoldaev/BibleAndroid/tree/be) | `be` | ~6 মিলিয়ন | 1190 / 31 151 | [`be`](https://github.com/mkoldaev/BibleAndroid/tree/be) | Пераклад Васіля Сёмухі |
| 66 | ব্রাজিল, পর্তুগাল, অ্যাঙ্গোলা, মোজাম্বিক | [পর্তুগীজ (Português)](https://github.com/mkoldaev/BibleAndroid/tree/pt) | `pt` | ~265 মিলিয়ন | 1189 / 31 100 | [`pt`](https://github.com/mkoldaev/BibleAndroid/tree/pt) | João Ferreira de Almeida |
| 67 | ভিয়েতনাম | [ভিয়েতনামী (Tiếng Việt)](https://github.com/mkoldaev/BibleAndroid/tree/vi) | `vi` | ~86 মিলিয়ন | 1189 / 31 375 | [`vi`](https://github.com/mkoldaev/BibleAndroid/tree/vi) | Bản Truyền Thống (1934) |
| 68 | ভ্যাটিকান সিটি | [লাতিন (Latina)](https://github.com/mkoldaev/BibleAndroid/tree/la) | `la` | ধর্মীয় | 1191 / 31 320 | [`la`](https://github.com/mkoldaev/BibleAndroid/tree/la) | Vulgata |
| 69 | মঙ্গোলিয়া, চীন | [মঙ্গোলিয় (Монгол)](https://github.com/mkoldaev/BibleAndroid/tree/mn) | `mn` | ~6 মিলিয়ন | 1189 / 31 104 | [`mn`](https://github.com/mkoldaev/BibleAndroid/tree/mn) | Ариун Библи (2013) |
| 70 | মাদাগাস্কার | [মালাগাসি (Malagasy)](https://github.com/mkoldaev/BibleAndroid/tree/mg) | `mg` | ~25 মিলিয়ন | 1188 / 30 951 | [`mg`](https://github.com/mkoldaev/BibleAndroid/tree/mg) | Ny Baiboly (1865) |
| 71 | মায়ানমার (বার্মা) | [বর্মি (မြန်မာဘာသာ)](https://github.com/mkoldaev/BibleAndroid/tree/my) | `my` | ~43 মিলিয়ন | 1189 / 29 046 | [`my`](https://github.com/mkoldaev/BibleAndroid/tree/my) | Judson Bible (1928) |
| 72 | মার্কিন যুক্তরাষ্ট্র, যুক্তরাজ্য, কানাডা, অস্ট্রেলিয়া | [ইংরেজি (English)](https://github.com/mkoldaev/BibleAndroid/tree/en) | `en` | ~1 500 মিলিয়ন | 1189 / 31 094 | [`en`](https://github.com/mkoldaev/BibleAndroid/tree/en) | King James Version (KJV) |
| 73 | মালয়েশিয়া, ব্রুনেই, সিঙ্গাপুর | [মালয় (Bahasa Melayu)](https://github.com/mkoldaev/BibleAndroid/tree/ms) | `ms` | ~30 মিলিয়ন | 1189 / 31 074 | [`ms`](https://github.com/mkoldaev/BibleAndroid/tree/ms) | Alkitab Berita Baik (1996) |
| 74 | মাল্টা | [মল্টিয় (Malti)](https://github.com/mkoldaev/BibleAndroid/tree/mt) | `mt` | ~0.5 মিলিয়ন | 1191 / 31 416 | [`mt`](https://github.com/mkoldaev/BibleAndroid/tree/mt) | Il-Bibbja (GBM) |
| 75 | মিশর, সৌদি আরব, ইরাক, মোরক্কো | [আরবী (العربية)](https://github.com/mkoldaev/BibleAndroid/tree/ara) | `ara` | ~380 মিলিয়ন | 1189 / 31 102 | [`ara`](https://github.com/mkoldaev/BibleAndroid/tree/ara) | Smith & Van Dyke |
| 76 | যুক্তরাজ্য | [ওয়েলশ (Cymraeg)](https://github.com/mkoldaev/BibleAndroid/tree/cy) | `cy` | ~0.9 মিলিয়ন | 1189 / 30 764 | [`cy`](https://github.com/mkoldaev/BibleAndroid/tree/cy) | Beibl Cymraeg (2015) |
| 77 | যুক্তরাজ্য | [স্কটস-গ্যেলিক (Gàidhlig)](https://github.com/mkoldaev/BibleAndroid/tree/gd) | `gd` | ~0.1 মিলিয়ন | 1189 / 31 104 | [`gd`](https://github.com/mkoldaev/BibleAndroid/tree/gd) | Am Bìoball Gàidhlig |
| 78 | রাশিয়া | [বাশকির (Башҡортса)](https://github.com/mkoldaev/BibleAndroid/tree/ba) | `ba` | ~1.2 মিলিয়ন | 1189 / 30 909 | [`ba`](https://github.com/mkoldaev/BibleAndroid/tree/ba) | Изге Яҙма (2023) |
| 79 | রাশিয়া | [চেচেন (Нохчийн)](https://github.com/mkoldaev/BibleAndroid/tree/ce) | `ce` | ~1.5 মিলিয়ন | 1189 / 31 160 | [`ce`](https://github.com/mkoldaev/BibleAndroid/tree/ce) | Делан Йозанаш |
| 80 | রাশিয়া, বেলারুশ, কাজাখস্তান | [রুশ (Русский)](https://github.com/mkoldaev/BibleAndroid/tree/ru) | `ru` | ~255 মিলিয়ন | 1191 / 31 274 | [`ru`](https://github.com/mkoldaev/BibleAndroid/tree/ru) | Синодальный перевод |
| 81 | রাশিয়া, বেলারুশ, ইউক্রেন, সার্বিয়া | [চার্চ স্লাভিক (Словѣ́ньскъ)](https://github.com/mkoldaev/BibleAndroid/tree/cu) | `cu` | ধর্মীয় | 1192 / 31 307 | [`cu`](https://github.com/mkoldaev/BibleAndroid/tree/cu) | Елизаветинская Библия (1757) |
| 82 | রাশিয়া | [তাতার (Татарча)](https://github.com/mkoldaev/BibleAndroid/tree/tt) | `tt` | ~5 মিলিয়ন | 1189 / 31 078 | [`tt`](https://github.com/mkoldaev/BibleAndroid/tree/tt) | Изге Язма (2015) |
| 83 | রাশিয়া | [চুবাস (Чӑвашла)](https://github.com/mkoldaev/BibleAndroid/tree/cv) | `cv` | ~1 মিলিয়ন | 1189 / 31 054 | [`cv`](https://github.com/mkoldaev/BibleAndroid/tree/cv) | Сӑваплӑ Ҫыру |
| 84 | রুয়ান্ডা, উগান্ডা, কঙ্গো-কিনশাসা | [কিনয়ারোয়ান্ডা (Ikinyarwanda)](https://github.com/mkoldaev/BibleAndroid/tree/rw) | `rw` | ~15 মিলিয়ন | 1189 / 31 145 | [`rw`](https://github.com/mkoldaev/BibleAndroid/tree/rw) | Bibiliya Yera (2001) |
| 85 | রোমানিয়া, মলডোভা | [রোমানীয় (Română)](https://github.com/mkoldaev/BibleAndroid/tree/ro) | `ro` | ~24 মিলিয়ন | 1189 / 31 375 | [`ro`](https://github.com/mkoldaev/BibleAndroid/tree/ro) | Dumitru Cornilescu |
| 86 | লাওস | [লাও (ພາສາລາວ)](https://github.com/mkoldaev/BibleAndroid/tree/lo) | `lo` | ~7 মিলিয়ন | 1189 / 30 468 | [`lo`](https://github.com/mkoldaev/BibleAndroid/tree/lo) | Lao Revised Version (2012) |
| 87 | লাত্ভিয়া | [লাত্‌ভীয় (Latviešu)](https://github.com/mkoldaev/BibleAndroid/tree/lv) | `lv` | ~1.8 মিলিয়ন | 1188 / 31 146 | [`lv`](https://github.com/mkoldaev/BibleAndroid/tree/lv) | Latviešu Bībele (1965) |
| 88 | লিথুয়ানিয়া | [লিথুয়েনীয় (Lietuvių)](https://github.com/mkoldaev/BibleAndroid/tree/lt) | `lt` | ~3 মিলিয়ন | 1189 / 31 374 | [`lt`](https://github.com/mkoldaev/BibleAndroid/tree/lt) | Lietuviška Biblija |
| 89 | শ্রীলঙ্কা | [সিংহলী (සිංහල)](https://github.com/mkoldaev/BibleAndroid/tree/si) | `si` | ~17 মিলিয়ন | 1189 / 31 102 | [`si`](https://github.com/mkoldaev/BibleAndroid/tree/si) | Sinhala NRSV |
| 90 | সার্বিয়া, মন্টিনিগ্রো, বসনিয়া ও হার্জেগোভিনা | [সার্বীয় (Српски)](https://github.com/mkoldaev/BibleAndroid/tree/sr) | `sr` | ~9 মিলিয়ন | 1189 / 31 375 | [`sr`](https://github.com/mkoldaev/BibleAndroid/tree/sr) | Даничић–Караџић |
| 91 | সিরিয়া, ইরাক, লেবানন | [সিরিয়াক (ܣܘܪܝܝܐ)](https://github.com/mkoldaev/BibleAndroid/tree/syr) | `syr` | ধর্মীয় | 1199 / 33 546 | [`syr`](https://github.com/mkoldaev/BibleAndroid/tree/syr) | Peshitta |
| 92 | সুইডেন, ফিনল্যান্ড | [সুইডিশ (Svenska)](https://github.com/mkoldaev/BibleAndroid/tree/sv) | `sv` | ~10.5 মিলিয়ন | 1189 / 31 424 | [`sv`](https://github.com/mkoldaev/BibleAndroid/tree/sv) | Svenska 1917 |
| 93 | সোমালিয়া, ইথিওপিয়া, জিবুতি | [সোমালি (Soomaali)](https://github.com/mkoldaev/BibleAndroid/tree/so) | `so` | ~22 মিলিয়ন | 1189 / 31 103 | [`so`](https://github.com/mkoldaev/BibleAndroid/tree/so) | Kitaabka Quduuska ah (2018) |
| 94 | স্পেন, আন্ডোরা | [কাতালান (Català)](https://github.com/mkoldaev/BibleAndroid/tree/ca) | `ca` | ~10 মিলিয়ন | 1189 / 31 012 | [`ca`](https://github.com/mkoldaev/BibleAndroid/tree/ca) | Bíblia Catalana Interconfessional |
| 95 | স্পেন, মেক্সিকো, আর্জেন্টিনা, কলম্বিয়া | [স্প্যানিশ (Español)](https://github.com/mkoldaev/BibleAndroid/tree/es) | `es` | ~560 মিলিয়ন | 1189 / 31 056 | [`es`](https://github.com/mkoldaev/BibleAndroid/tree/es) | Reina-Valera |
| 96 | স্পেন, ফ্রান্স | [বাস্ক (Euskara)](https://github.com/mkoldaev/BibleAndroid/tree/eu) | `eu` | ~0.8 মিলিয়ন | 1189 / 30 846 | [`eu`](https://github.com/mkoldaev/BibleAndroid/tree/eu) | Elizen Arteko Biblia (2008) |
| 97 | স্পেন | [গ্যালিশিয় (Galego)](https://github.com/mkoldaev/BibleAndroid/tree/gl) | `gl` | ~2.4 মিলিয়ন | 1188 / 31 280 | [`gl`](https://github.com/mkoldaev/BibleAndroid/tree/gl) | A Biblia Galega (SEPT) |
| 98 | স্লোভাকিয়া | [স্লোভাক (Slovenčina)](https://github.com/mkoldaev/BibleAndroid/tree/sk) | `sk` | ~5.4 মিলিয়ন | 1197 / 31 711 | [`sk`](https://github.com/mkoldaev/BibleAndroid/tree/sk) | Katolícky preklad SSV |
| 99 | স্লোভানিয়া | [স্লোভেনীয় (Slovenščina)](https://github.com/mkoldaev/BibleAndroid/tree/sl) | `sl` | ~2.5 মিলিয়ন | 1189 / 31 102 | [`sl`](https://github.com/mkoldaev/BibleAndroid/tree/sl) | Slovenski standardni prevod |
| 100 | হাইতি | [হাইতিয়ান ক্রেওল (Kreyòl)](https://github.com/mkoldaev/BibleAndroid/tree/ht) | `ht` | ~12 মিলিয়ন | 1189 / 31 103 | [`ht`](https://github.com/mkoldaev/BibleAndroid/tree/ht) | Bib La (BSA) |
| 101 | হাঙ্গেরি | [হাঙ্গেরীয় (Magyar)](https://github.com/mkoldaev/BibleAndroid/tree/hu) | `hu` | ~13 মিলিয়ন | 1189 / 31 340 | [`hu`](https://github.com/mkoldaev/BibleAndroid/tree/hu) | Károli Gáspár |
| 102 | ভারত | [মারাঠি (मराठी)](https://github.com/mkoldaev/BibleAndroid/tree/mr) | `mr` | ~95 মিলিয়ন | 1189 / 30 441 | [`mr`](https://github.com/mkoldaev/BibleAndroid/tree/mr) | Marathi OV (BSI) |
| 103 | ভারত | [হিন্দি (हिन्दी)](https://github.com/mkoldaev/BibleAndroid/tree/hin) | `hin` | ~610 মিলিয়ন | 1189 / 31 066 | [`hin`](https://github.com/mkoldaev/BibleAndroid/tree/hin) | Hindi OV (BSI) |
| 104 | ভারত | [অসমীয়া](https://github.com/mkoldaev/BibleAndroid/tree/as) | `as` | ~15 মিলিয়ন | 1189 / 31 093 | [`as`](https://github.com/mkoldaev/BibleAndroid/tree/as) | Assamese OV (BSI) |
| 105 | ভারত | [গুজরাটি (ગુજરાતી)](https://github.com/mkoldaev/BibleAndroid/tree/gu) | `gu` | ~60 মিলিয়ন | 1189 / 30 928 | [`gu`](https://github.com/mkoldaev/BibleAndroid/tree/gu) | Gujarati OV (BSI) |
| 106 | ভারত | [ওড়িয়া (ଓଡ଼ିଆ)](https://github.com/mkoldaev/BibleAndroid/tree/or) | `or` | ~35 মিলিয়ন | 1189 / 31 102 | [`or`](https://github.com/mkoldaev/BibleAndroid/tree/or) | Odia OV (BSI) |
| 107 | ভারত, শ্রীলঙ্কা, সিঙ্গাপুর | [তামিল (தமிழ்)](https://github.com/mkoldaev/BibleAndroid/tree/tam) | `tam` | ~85 মিলিয়ন | 1189 / 31 303 | [`tam`](https://github.com/mkoldaev/BibleAndroid/tree/tam) | Tamil OV (BSI) |
| 108 | ভারত | [তেলুগু (తెలుగు)](https://github.com/mkoldaev/BibleAndroid/tree/te) | `te` | ~95 মিলিয়ন | 1189 / 31 100 | [`te`](https://github.com/mkoldaev/BibleAndroid/tree/te) | Telugu OV (BSI) |
| 109 | ভারত | [কন্নড় (ಕನ್ನಡ)](https://github.com/mkoldaev/BibleAndroid/tree/kn) | `kn` | ~55 মিলিয়ন | 1189 / 31 103 | [`kn`](https://github.com/mkoldaev/BibleAndroid/tree/kn) | Kannada BSI |
| 110 | ভারত | [মালায়ালাম (മലയാളം)](https://github.com/mkoldaev/BibleAndroid/tree/ml) | `ml` | ~38 মিলিয়ন | 1189 / 31 098 | [`ml`](https://github.com/mkoldaev/BibleAndroid/tree/ml) | Satyavedapustakam (1910) |
