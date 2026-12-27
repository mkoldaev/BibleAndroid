# သမ္မာကျမ်းစာ (Android) — မြန်မာဘာသာ (`my`)

BibleXML မှ တည်ဆောက်ထားသော Android အတွက် အော့ဖ်လိုင်း သမ္မာကျမ်းစာ အက်ပ် (Kotlin + Jetpack Compose + SQLite FTS5)။

- **ဘာသာစကားကုဒ်**: `my`
- **Android ပက်ကေ့ဂျ်**: `site.theholybible.mybible`
- **Git ဌာနခွဲ**: [`my`](https://github.com/mkoldaev/BibleAndroid/tree/my)
- **နိုင်ငံများ**: မြန်မာ
- **ပြောဆိုသူများ**: ~43 သန်း
- **ဘာသာပြန်**: Judson Bible (1928)
- **ပါဝင်မှု**: **66 ကျမ်း**, **1189 အခန်း**, **29 046 အငယ်**
- **ဝဘ်ဆိုဒ်**: [theholybible.site](https://theholybible.site)
- **ကိုယ်ရေးအချက်အလက် မူဝါဒ**: [theholybible.site/privacy.html](https://theholybible.site/privacy.html)

## အဓိက အင်္ဂါရပ်များ

- ရိုးရှင်းသော စာအုပ်ပုံစံ UI- အပြင်အဆင် ၄ မျိုး (Auto, စက္ကူ `#FAF8F4`, အလင်း `#FFFFFF`, အမှောင် `#141414`), မူလဖောင့် `21 pt` (`14..40 pt`), မှတ်သားချက်, ကူးယူမျှဝေခြင်း, ဖတ်လက်စနေရာ သိမ်းဆည်းခြင်း, RTL ပံ့ပိုးမှု။
- ချက်ချင်း အော့ဖ်လိုင်း စာသားအပြည့် ရှာဖွေမှု (SQLite FTS5 + BM25)- ကြိုတင်တည်ဆောက်ထားသော အညွှန်း (`0 ms`), `trigram` ပံ့ပိုးမှု, ကျမ်းစာအုပ်/ဓမ္မသစ်·ဟောင်း စစ်ထုတ်မှု။
- 100% အော့ဖ်လိုင်းနှင့် ကိုယ်ပိုင်လုံခြုံမှု- `AndroidManifest.xml` တွင် **ခွင့်ပြုချက် 0**, Android 16 (`targetSdk = 36`, `minSdk = 24`), 16 KB page size, Edge-to-edge, AAB။

## စာဖတ် လက်ဟန်များ

| လက်ဟန် | လုပ်ဆောင်ချက် |
|---|---|
| လက် ၁ ချောင်း ဘယ်သို့ပွတ်ဆွဲ (`←`) | နောက်အခန်းကြီး |
| လက် ၁ ချောင်း ညာသို့ပွတ်ဆွဲ (`→`) | ယခင်အခန်းကြီး |
| လက် ၂ ချောင်း ဘယ်သို့ပွတ်ဆွဲ (`←`) | နောက်ကျမ်းစာအုပ် |
| လက် ၂ ချောင်း ညာသို့ပွတ်ဆွဲ (`→`) | ယခင်ကျမ်းစာအုပ် |
| လက် ၂ ချောင်း ချဲ့ / ချုံ့ | ဖောင့်အရွယ်အစား ကြီး / သေး (`14..40 pt`) |

## အမြန် တည်ဆောက်ရန် (Android)

JDK 17, Android SDK (`platforms;android-36`, `build-tools;36.0.0`) နှင့် `pillow` ပါသော Python 3 လိုအပ်သည်။

```bash
git clone -b my --single-branch https://github.com/mkoldaev/BibleAndroid.git
cd BibleAndroid
./gradlew assembleRelease bundleRelease
```

## ကမ္ဘာ့လွှမ်းခြုံမှုမြေပုံ (ဘာသာစကား ၁၁၀)

![ကမ္ဘာ့လွှမ်းခြုံမှုမြေပုံ (ဘာသာစကား ၁၁၀)](./world_coverage_110.svg)

## ပရောဂျက်၏ ဘာသာစကား ၁၁၀ လုံး (နိုင်ငံအလိုက်)

| # | နိုင်ငံ | ဘာသာစကား | ဘာသာစကားကုဒ် | ပြောဆိုသူများ | အခန်း / အငယ် | ဌာနခွဲ | ဘာသာပြန် |
|---:|---|---|---|---:|---:|---|---|
| 1 | ကမ္ဘောဒီးယား | [ခမာ (ភាសាខ្មែរ)](https://github.com/mkoldaev/BibleAndroid/tree/km) | `km` | ~18 သန်း | 1189 / 31 102 | [`km`](https://github.com/mkoldaev/BibleAndroid/tree/km) | Khmer Standard Version (2005) |
| 2 | ကာဂျစ္စတန် | [ကာဂျစ် (Кыргызча)](https://github.com/mkoldaev/BibleAndroid/tree/ky) | `ky` | ~5 သန်း | 1189 / 31 129 | [`ky`](https://github.com/mkoldaev/BibleAndroid/tree/ky) | Ыйык Китеп (2004) |
| 3 | ကာဇက်စတန် | [ကာဇာချ (Қазақша)](https://github.com/mkoldaev/BibleAndroid/tree/kk) | `kk` | ~16 သန်း | 1189 / 31 062 | [`kk`](https://github.com/mkoldaev/BibleAndroid/tree/kk) | Киелі Кітап |
| 4 | ကွန်ဂို, ကွန်ဂို-ဘရာဇာဗီးလ် | [လင်ဂါလာ (Lingála)](https://github.com/mkoldaev/BibleAndroid/tree/ln) | `ln` | ~40 သန်း | 1188 / 31 148 | [`ln`](https://github.com/mkoldaev/BibleAndroid/tree/ln) | Biblia Lingala (2020) |
| 5 | ခရိုအေးရှား, ဘော့စနီးယားနှင့် ဟာဇီဂိုဗီနား | [ခရိုအေးရှား (Hrvatski)](https://github.com/mkoldaev/BibleAndroid/tree/hr) | `hr` | ~5.5 သန်း | 1191 / 31 607 | [`hr`](https://github.com/mkoldaev/BibleAndroid/tree/hr) | Biblija (Hrvatski) |
| 6 | ချက်ကီယား | [ချက် (Čeština)](https://github.com/mkoldaev/BibleAndroid/tree/cs) | `cs` | ~10.7 သန်း | 1189 / 31 353 | [`cs`](https://github.com/mkoldaev/BibleAndroid/tree/cs) | Bible kralická (BKR) |
| 7 | ဂရိ, ဆိုက်ပရပ်စ် | [ဂရိ (Ελληνικά)](https://github.com/mkoldaev/BibleAndroid/tree/gr) | `gr` | ~13.5 သန်း | 1189 / 31 102 | [`gr`](https://github.com/mkoldaev/BibleAndroid/tree/gr) | Vamvas |
| 8 | ဂျပန် | [ဂျပန် (日本語)](https://github.com/mkoldaev/BibleAndroid/tree/jap) | `jap` | ~125 သန်း | 1189 / 31 387 | [`jap`](https://github.com/mkoldaev/BibleAndroid/tree/jap) | 口語訳聖書 (Kougo-yaku) |
| 9 | ဂျာမနီ, ဩစတြီးယား, ဆွစ်ဇာလန် | [ဂျာမန် (Deutsch)](https://github.com/mkoldaev/BibleAndroid/tree/de) | `de` | ~130 သန်း | 1189 / 31 077 | [`de`](https://github.com/mkoldaev/BibleAndroid/tree/de) | Lutherbibel |
| 10 | ဂျော်ဂျီယာ | [ဂျော်ဂျီယာ (ქართული)](https://github.com/mkoldaev/BibleAndroid/tree/ka) | `ka` | ~4 သန်း | 1191 / 31 319 | [`ka`](https://github.com/mkoldaev/BibleAndroid/tree/ka) | Georgian Patriarchate |
| 11 | စပိန်, အန်ဒိုရာ | [ကတ်တလန် (Català)](https://github.com/mkoldaev/BibleAndroid/tree/ca) | `ca` | ~10 သန်း | 1189 / 31 012 | [`ca`](https://github.com/mkoldaev/BibleAndroid/tree/ca) | Bíblia Catalana Interconfessional |
| 12 | စပိန်, မက်ကဆီကို, အာဂျင်တီးနား, ကိုလံဘီယာ | [စပိန် (Español)](https://github.com/mkoldaev/BibleAndroid/tree/es) | `es` | ~560 သန်း | 1189 / 31 056 | [`es`](https://github.com/mkoldaev/BibleAndroid/tree/es) | Reina-Valera |
| 13 | စပိန်, ပြင်သစ် | [ဘာစ်ခ် (Euskara)](https://github.com/mkoldaev/BibleAndroid/tree/eu) | `eu` | ~0.8 သန်း | 1189 / 30 846 | [`eu`](https://github.com/mkoldaev/BibleAndroid/tree/eu) | Elizen Arteko Biblia (2008) |
| 14 | စပိန် | [ဂါလီစီယာ (Galego)](https://github.com/mkoldaev/BibleAndroid/tree/gl) | `gl` | ~2.4 သန်း | 1188 / 31 280 | [`gl`](https://github.com/mkoldaev/BibleAndroid/tree/gl) | A Biblia Galega (SEPT) |
| 15 | ဆလိုဗက်ကီးယား | [ဆလိုဗက် (Slovenčina)](https://github.com/mkoldaev/BibleAndroid/tree/sk) | `sk` | ~5.4 သန်း | 1197 / 31 711 | [`sk`](https://github.com/mkoldaev/BibleAndroid/tree/sk) | Katolícky preklad SSV |
| 16 | ဆလိုဗေးနီးယား | [ဆလိုဗေးနီးယား (Slovenščina)](https://github.com/mkoldaev/BibleAndroid/tree/sl) | `sl` | ~2.5 သန်း | 1189 / 31 102 | [`sl`](https://github.com/mkoldaev/BibleAndroid/tree/sl) | Slovenski standardni prevod |
| 17 | ဆားဘီးယား, မွန်တီနိဂရိုး, ဘော့စနီးယားနှင့် ဟာဇီဂိုဗီနား | [ဆားဘီးယား (Српски)](https://github.com/mkoldaev/BibleAndroid/tree/sr) | `sr` | ~9 သန်း | 1189 / 31 375 | [`sr`](https://github.com/mkoldaev/BibleAndroid/tree/sr) | Даничић–Караџић |
| 18 | ဆိုမာလီယာ, အီသီယိုးပီးယား, ဂျီဘူတီ | [ဆိုမာလီ (Soomaali)](https://github.com/mkoldaev/BibleAndroid/tree/so) | `so` | ~22 သန်း | 1189 / 31 103 | [`so`](https://github.com/mkoldaev/BibleAndroid/tree/so) | Kitaabka Quduuska ah (2018) |
| 19 | ဆီးရီးယား, အီရတ်, လက်ဘနွန် | [ဆီးရီးယား (ܣܘܪܝܝܐ)](https://github.com/mkoldaev/BibleAndroid/tree/syr) | `syr` | ဘာသာရေး | 1199 / 33 546 | [`syr`](https://github.com/mkoldaev/BibleAndroid/tree/syr) | Peshitta |
| 20 | ဆွီဒင်, ဖင်လန် | [ဆွီဒင် (Svenska)](https://github.com/mkoldaev/BibleAndroid/tree/sv) | `sv` | ~10.5 သန်း | 1189 / 31 424 | [`sv`](https://github.com/mkoldaev/BibleAndroid/tree/sv) | Svenska 1917 |
| 21 | ဇင်ဘာဘွေ, မိုဇမ်ဘစ် | [ရှိုနာ (chiShona)](https://github.com/mkoldaev/BibleAndroid/tree/sn) | `sn` | ~14 သန်း | 1189 / 31 104 | [`sn`](https://github.com/mkoldaev/BibleAndroid/tree/sn) | Bhaibheri Dzvene (1949) |
| 22 | တန်ဇန်းနီးယား, ကင်ညာ, ယူဂန်းဒါး, ကွန်ဂို | [ဆွာဟီလီ (Kiswahili)](https://github.com/mkoldaev/BibleAndroid/tree/sw) | `sw` | ~100 သန်း | 1189 / 31 052 | [`sw`](https://github.com/mkoldaev/BibleAndroid/tree/sw) | Swahili Union Version (SUV) |
| 23 | တရုတ်, ကာဇက်စတန် | [ဝီဂါ (ئۇيغۇرچە)](https://github.com/mkoldaev/BibleAndroid/tree/ug) | `ug` | ~13 သန်း | 1189 / 30 779 | [`ug`](https://github.com/mkoldaev/BibleAndroid/tree/ug) | Муқәддәс Китап |
| 24 | တရုတ်, ထိုင်ဝမ်, စင်္ကာပူ | [တရုတ် (中文)](https://github.com/mkoldaev/BibleAndroid/tree/zh) | `zh` | ~1 140 သန်း | 1189 / 31 032 | [`zh`](https://github.com/mkoldaev/BibleAndroid/tree/zh) | 和合本 (CUV) |
| 25 | တာဂျီကစ္စတန် | [တာဂျစ် (Тоҷикӣ)](https://github.com/mkoldaev/BibleAndroid/tree/tg) | `tg` | ~10 သန်း | 1189 / 31 164 | [`tg`](https://github.com/mkoldaev/BibleAndroid/tree/tg) | Китоби Муқаддас (1992) |
| 26 | တာ့ခ်မင်နစ္စတန် | [တာ့ခ်မင်နစ္စတန် (Türkmençe)](https://github.com/mkoldaev/BibleAndroid/tree/tk) | `tk` | ~7 သန်း | 1189 / 30 540 | [`tk`](https://github.com/mkoldaev/BibleAndroid/tree/tk) | Mukaddes Kitap (2016) |
| 27 | တူရကီ, အီရတ်, အီရန်, ဆီးရီးယား | [ကဒ် (Kurdî)](https://github.com/mkoldaev/BibleAndroid/tree/ku) | `ku` | ~30 သန်း | 1189 / 31 103 | [`ku`](https://github.com/mkoldaev/BibleAndroid/tree/ku) | Kitêba Pîroz |
| 28 | တူရကီ, ဆိုက်ပရပ်စ် | [တူရကီ (Türkçe)](https://github.com/mkoldaev/BibleAndroid/tree/tr) | `tr` | ~88 သန်း | 1189 / 29 688 | [`tr`](https://github.com/mkoldaev/BibleAndroid/tree/tr) | Kutsal Kitap (Yeni Çeviri) |
| 29 | တောင်ကိုရီးယား, မြောက်ကိုရီးယား | [ကိုရီးယား (한국어)](https://github.com/mkoldaev/BibleAndroid/tree/ko) | `ko` | ~82 သန်း | 1189 / 31 287 | [`ko`](https://github.com/mkoldaev/BibleAndroid/tree/ko) | 개역한글판 (KRV 1961) |
| 30 | တောင်အာဖရိက, နမီးဘီးယား | [တောင်အာဖရိက (Afrikaans)](https://github.com/mkoldaev/BibleAndroid/tree/af) | `af` | ~17 သန်း | 1189 / 31 203 | [`af`](https://github.com/mkoldaev/BibleAndroid/tree/af) | Afrikaans 1933/1953 |
| 31 | တောင်အာဖရိက | [ဇိုစာ (isiXhosa)](https://github.com/mkoldaev/BibleAndroid/tree/xh) | `xh` | ~20 သန်း | 1189 / 30 698 | [`xh`](https://github.com/mkoldaev/BibleAndroid/tree/xh) | IBhayibhile (1996) |
| 32 | တောင်အာဖရိက | [ဇူးလူး (isiZulu)](https://github.com/mkoldaev/BibleAndroid/tree/zu) | `zu` | ~28 သန်း | 1189 / 31 103 | [`zu`](https://github.com/mkoldaev/BibleAndroid/tree/zu) | IBhayibheli Elingcwele (2020) |
| 33 | ထိုင်း | [ထိုင်း (ไทย)](https://github.com/mkoldaev/BibleAndroid/tree/th) | `th` | ~61 သန်း | 1189 / 31 375 | [`th`](https://github.com/mkoldaev/BibleAndroid/tree/th) | Thai KJV |
| 34 | ဒိန်းမတ်, ဂရင်းလန်း | [ဒိန်းမတ် (Dansk)](https://github.com/mkoldaev/BibleAndroid/tree/da) | `da` | ~6 သန်း | 1189 / 31 375 | [`da`](https://github.com/mkoldaev/BibleAndroid/tree/da) | Dansk Bibel (1931/1933) |
| 35 | နယူးဇီလန် | [မာအိုရီ (Te Reo Māori)](https://github.com/mkoldaev/BibleAndroid/tree/mi) | `mi` | ~0.2 သန်း | 1189 / 31 102 | [`mi`](https://github.com/mkoldaev/BibleAndroid/tree/mi) | Te Paipera Tapu |
| 36 | နယ်သာလန်, ဘယ်လ်ဂျီယမ်, ဆူရာနမ် | [ဒတ်ခ်ျ (Nederlands)](https://github.com/mkoldaev/BibleAndroid/tree/du) | `du` | ~25 သန်း | 1189 / 31 352 | [`du`](https://github.com/mkoldaev/BibleAndroid/tree/du) | Statenvertaling |
| 37 | နိုင်ဂျီးရီးယား, နိုင်ဂျာ, ဂါနာ | [ဟာဥစာ (Hausa)](https://github.com/mkoldaev/BibleAndroid/tree/ha) | `ha` | ~75 သန်း | 1189 / 31 087 | [`ha`](https://github.com/mkoldaev/BibleAndroid/tree/ha) | Littafi Mai-tsarki (2013) |
| 38 | နိုင်ဂျီးရီးယား | [အစ္ဂဘို (Igbo)](https://github.com/mkoldaev/BibleAndroid/tree/ig) | `ig` | ~30 သန်း | 1189 / 31 103 | [`ig`](https://github.com/mkoldaev/BibleAndroid/tree/ig) | Baịbụl Nsọ (2006) |
| 39 | နိုင်ဂျီးရီးယား, ဘီနင်, တိုဂို | [ယိုရူဘာ (Yorùbá)](https://github.com/mkoldaev/BibleAndroid/tree/yo) | `yo` | ~45 သန်း | 1189 / 31 101 | [`yo`](https://github.com/mkoldaev/BibleAndroid/tree/yo) | Bíbélì Mímọ́ (2010) |
| 40 | နိုင်ငံတကာ | [အက်စ်ပရန်တို (Esperanto)](https://github.com/mkoldaev/BibleAndroid/tree/eo) | `eo` | ~2 သန်း | 1189 / 31 102 | [`eo`](https://github.com/mkoldaev/BibleAndroid/tree/eo) | Londona Biblio (1926) |
| 41 | နီပေါ, အိန္ဒိယ, ဘူတန် | [နီပေါ (नेपाली)](https://github.com/mkoldaev/BibleAndroid/tree/ne) | `ne` | ~25 သန်း | 1189 / 30 548 | [`ne`](https://github.com/mkoldaev/BibleAndroid/tree/ne) | Nepali Bible (NBS) |
| 42 | နော်ဝေ | [နော်ဝေး (Norsk)](https://github.com/mkoldaev/BibleAndroid/tree/no) | `no` | ~5.5 သန်း | 1189 / 31 836 | [`no`](https://github.com/mkoldaev/BibleAndroid/tree/no) | Det Norsk Bibelselskap (1930) |
| 43 | ပါကစ္စတန်, အိန္ဒိယ | [အူရ်ဒူ (اردو)](https://github.com/mkoldaev/BibleAndroid/tree/ur) | `ur` | ~230 သန်း | 1189 / 30 679 | [`ur`](https://github.com/mkoldaev/BibleAndroid/tree/ur) | Urdu Revised Version (OV) |
| 44 | ပါကစ္စတန်, အိန္ဒိယ | [စင်ဒီ (سنڌي)](https://github.com/mkoldaev/BibleAndroid/tree/sd) | `sd` | ~35 သန်း | 1189 / 31 103 | [`sd`](https://github.com/mkoldaev/BibleAndroid/tree/sd) | Sindhi Bible |
| 45 | ပါကစ္စတန်, အိန္ဒိယ | [ပန်ချာပီ (ਪੰਜਾਬੀ)](https://github.com/mkoldaev/BibleAndroid/tree/pa) | `pa` | ~120 သန်း | 1189 / 31 104 | [`pa`](https://github.com/mkoldaev/BibleAndroid/tree/pa) | Punjabi IRV |
| 46 | ပါရာဂွေး, အာဂျင်တီးနား | [ဂူအာရာနီ (Avañe'ẽ)](https://github.com/mkoldaev/BibleAndroid/tree/gn) | `gn` | ~6.5 သန်း | 1189 / 31 101 | [`gn`](https://github.com/mkoldaev/BibleAndroid/tree/gn) | Ñandejára Ñe'ẽ |
| 47 | ပိုလန် | [ပိုလန် (Polski)](https://github.com/mkoldaev/BibleAndroid/tree/pl) | `pl` | ~40 သန်း | 1189 / 62 419 | [`pl`](https://github.com/mkoldaev/BibleAndroid/tree/pl) | Biblia Gdańska (1881) |
| 48 | ပီရူး, ဘိုလီးဗီးယား, အီကွေဒေါ | [ခီချူဝါအိုဝါ (Runasimi)](https://github.com/mkoldaev/BibleAndroid/tree/qu) | `qu` | ~8 သန်း | 1189 / 30 871 | [`qu`](https://github.com/mkoldaev/BibleAndroid/tree/qu) | Diospa Simin Qellqa (2010) |
| 49 | ပြင်သစ်, ဘယ်လ်ဂျီယမ်, ဆွစ်ဇာလန်, ကနေဒါ | [ပြင်သစ် (Français)](https://github.com/mkoldaev/BibleAndroid/tree/fr) | `fr` | ~310 သန်း | 1189 / 31 102 | [`fr`](https://github.com/mkoldaev/BibleAndroid/tree/fr) | Louis Segond (1910) |
| 50 | ဖင်လန် | [ဖင်လန် (Suomi)](https://github.com/mkoldaev/BibleAndroid/tree/fi) | `fi` | ~5.5 သန်း | 1189 / 31 360 | [`fi`](https://github.com/mkoldaev/BibleAndroid/tree/fi) | Pyhä Raamattu (1933/1938) |
| 51 | ဖိလစ်ပိုင် | [စီဗူအာနို (Cebuano)](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | `ceb` | ~25 သန်း | 1189 / 31 102 | [`ceb`](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | Ang Biblia (PBS) |
| 52 | ဖိလစ်ပိုင် | [ဖိလစ်ပိုင် (Tagalog)](https://github.com/mkoldaev/BibleAndroid/tree/tl) | `tl` | ~83 သန်း | 1189 / 31 102 | [`tl`](https://github.com/mkoldaev/BibleAndroid/tree/tl) | Ang Dating Biblia (1905) |
| 53 | ဗာတီကန်စီးတီး | [လက်တင် (Latina)](https://github.com/mkoldaev/BibleAndroid/tree/la) | `la` | ဘာသာရေး | 1191 / 31 320 | [`la`](https://github.com/mkoldaev/BibleAndroid/tree/la) | Vulgata |
| 54 | ဗီယက်နမ် | [ဗီယက်နမ် (Tiếng Việt)](https://github.com/mkoldaev/BibleAndroid/tree/vi) | `vi` | ~86 သန်း | 1189 / 31 375 | [`vi`](https://github.com/mkoldaev/BibleAndroid/tree/vi) | Bản Truyền Thống (1934) |
| 55 | ဘင်္ဂလားဒေ့ရှ်, အိန္ဒိယ | [ဘင်္ဂါလီ (বাংলা)](https://github.com/mkoldaev/BibleAndroid/tree/bn) | `bn` | ~270 သန်း | 1189 / 30 491 | [`bn`](https://github.com/mkoldaev/BibleAndroid/tree/bn) | Bengali ERV |
| 56 | ဘရာဇီး, ပေါ်တူဂီ, အန်ဂိုလာ, မိုဇမ်ဘစ် | [ပေါ်တူဂီ (Português)](https://github.com/mkoldaev/BibleAndroid/tree/pt) | `pt` | ~265 သန်း | 1189 / 31 100 | [`pt`](https://github.com/mkoldaev/BibleAndroid/tree/pt) | João Ferreira de Almeida |
| 57 | ဘီလာရုစ် | [ဘီလာရုစ် (Беларуская)](https://github.com/mkoldaev/BibleAndroid/tree/be) | `be` | ~6 သန်း | 1190 / 31 151 | [`be`](https://github.com/mkoldaev/BibleAndroid/tree/be) | Пераклад Васіля Сёмухі |
| 58 | ဘူလ်ဂေးရီးယား | [ဘူလ်ဂေးရီးယား (Български)](https://github.com/mkoldaev/BibleAndroid/tree/bg) | `bg` | ~8 သန်း | 1189 / 31 101 | [`bg`](https://github.com/mkoldaev/BibleAndroid/tree/bg) | Българска Библия (1940) |
| 59 | ဘော့စနီးယားနှင့် ဟာဇီဂိုဗီနား | [ဘော့စ်နီးယား (Bosanski)](https://github.com/mkoldaev/BibleAndroid/tree/bs) | `bs` | ~2.5 သန်း | 1189 / 31 103 | [`bs`](https://github.com/mkoldaev/BibleAndroid/tree/bs) | Biblija (Bosanski) |
| 60 | မဒါဂတ်စကား | [မာလဂက်စီ (Malagasy)](https://github.com/mkoldaev/BibleAndroid/tree/mg) | `mg` | ~25 သန်း | 1188 / 30 951 | [`mg`](https://github.com/mkoldaev/BibleAndroid/tree/mg) | Ny Baiboly (1865) |
| 61 | မလေးရှား, ဘရူနိုင်း, စင်္ကာပူ | [မလေး (Bahasa Melayu)](https://github.com/mkoldaev/BibleAndroid/tree/ms) | `ms` | ~30 သန်း | 1189 / 31 074 | [`ms`](https://github.com/mkoldaev/BibleAndroid/tree/ms) | Alkitab Berita Baik (1996) |
| 62 | မောလ်တာ | [မော်လ်တာ (Malti)](https://github.com/mkoldaev/BibleAndroid/tree/mt) | `mt` | ~0.5 သန်း | 1191 / 31 416 | [`mt`](https://github.com/mkoldaev/BibleAndroid/tree/mt) | Il-Bibbja (GBM) |
| 63 | မြန်မာ | **▶ မြန်မာ (မြန်မာဘာသာ)** | `my` | ~43 သန်း | 1189 / 29 046 | [`my`](https://github.com/mkoldaev/BibleAndroid/tree/my) | Judson Bible (1928) |
| 64 | မြောက် မက်ဆီဒိုးနီးယား | [မက်ဆီဒိုးနီးယား (Македонски)](https://github.com/mkoldaev/BibleAndroid/tree/mk) | `mk` | ~2 သန်း | 1189 / 31 373 | [`mk`](https://github.com/mkoldaev/BibleAndroid/tree/mk) | Македонска Библија |
| 65 | မွန်ဂိုးလီးယား, တရုတ် | [မွန်ဂိုလီးယား (Монгол)](https://github.com/mkoldaev/BibleAndroid/tree/mn) | `mn` | ~6 သန်း | 1189 / 31 104 | [`mn`](https://github.com/mkoldaev/BibleAndroid/tree/mn) | Ариун Библи (2013) |
| 66 | ယူကရိန်း | [ယူကရိန်း (Українська)](https://github.com/mkoldaev/BibleAndroid/tree/uk) | `uk` | ~35 သန်း | 1190 / 31 171 | [`uk`](https://github.com/mkoldaev/BibleAndroid/tree/uk) | Переклад Івана Огієнка |
| 67 | ယူနိုက်တက်ကင်းဒမ်း | [ဝေလ (Cymraeg)](https://github.com/mkoldaev/BibleAndroid/tree/cy) | `cy` | ~0.9 သန်း | 1189 / 30 764 | [`cy`](https://github.com/mkoldaev/BibleAndroid/tree/cy) | Beibl Cymraeg (2015) |
| 68 | ယူနိုက်တက်ကင်းဒမ်း | [စကော့တစ်ရှ် ဂေးလစ်ခ် (Gàidhlig)](https://github.com/mkoldaev/BibleAndroid/tree/gd) | `gd` | ~0.1 သန်း | 1189 / 31 104 | [`gd`](https://github.com/mkoldaev/BibleAndroid/tree/gd) | Am Bìoball Gàidhlig |
| 69 | ရဝန်ဒါ, ယူဂန်းဒါး, ကွန်ဂို | [ကင်ရာဝန်ဒါ (Ikinyarwanda)](https://github.com/mkoldaev/BibleAndroid/tree/rw) | `rw` | ~15 သန်း | 1189 / 31 145 | [`rw`](https://github.com/mkoldaev/BibleAndroid/tree/rw) | Bibiliya Yera (2001) |
| 70 | ရိုမေးနီးယား, မောလ်ဒိုဗာ | [ရိုမေနီယား (Română)](https://github.com/mkoldaev/BibleAndroid/tree/ro) | `ro` | ~24 သန်း | 1189 / 31 375 | [`ro`](https://github.com/mkoldaev/BibleAndroid/tree/ro) | Dumitru Cornilescu |
| 71 | ရုရှား | [ဘက်ရှ်ကာ (Башҡортса)](https://github.com/mkoldaev/BibleAndroid/tree/ba) | `ba` | ~1.2 သန်း | 1189 / 30 909 | [`ba`](https://github.com/mkoldaev/BibleAndroid/tree/ba) | Изге Яҙма (2023) |
| 72 | ရုရှား | [ချက်ချန်း (Нохчийн)](https://github.com/mkoldaev/BibleAndroid/tree/ce) | `ce` | ~1.5 သန်း | 1189 / 31 160 | [`ce`](https://github.com/mkoldaev/BibleAndroid/tree/ce) | Делан Йозанаш |
| 73 | ရုရှား, ဘီလာရုစ်, ကာဇက်စတန် | [ရုရှ (Русский)](https://github.com/mkoldaev/BibleAndroid/tree/ru) | `ru` | ~255 သန်း | 1191 / 31 274 | [`ru`](https://github.com/mkoldaev/BibleAndroid/tree/ru) | Синодальный перевод |
| 74 | ရုရှား, ဘီလာရုစ်, ယူကရိန်း, ဆားဘီးယား | [ချပ်ချ် စလာဗစ် (Словѣ́ньскъ)](https://github.com/mkoldaev/BibleAndroid/tree/cu) | `cu` | ဘာသာရေး | 1192 / 31 307 | [`cu`](https://github.com/mkoldaev/BibleAndroid/tree/cu) | Елизаветинская Библия (1757) |
| 75 | ရုရှား | [တာတာ (Татарча)](https://github.com/mkoldaev/BibleAndroid/tree/tt) | `tt` | ~5 သန်း | 1189 / 31 078 | [`tt`](https://github.com/mkoldaev/BibleAndroid/tree/tt) | Изге Язма (2015) |
| 76 | ရုရှား | [ချူဗက်ရှ် (Чӑвашла)](https://github.com/mkoldaev/BibleAndroid/tree/cv) | `cv` | ~1 သန်း | 1189 / 31 054 | [`cv`](https://github.com/mkoldaev/BibleAndroid/tree/cv) | Сӑваплӑ Ҫыру |
| 77 | လစ်သူဝေးနီးယား | [လစ်သူဝေးနီးယား (Lietuvių)](https://github.com/mkoldaev/BibleAndroid/tree/lt) | `lt` | ~3 သန်း | 1189 / 31 374 | [`lt`](https://github.com/mkoldaev/BibleAndroid/tree/lt) | Lietuviška Biblija |
| 78 | လတ်ဗီးယား | [လတ်ဗီးယား (Latviešu)](https://github.com/mkoldaev/BibleAndroid/tree/lv) | `lv` | ~1.8 သန်း | 1188 / 31 146 | [`lv`](https://github.com/mkoldaev/BibleAndroid/tree/lv) | Latviešu Bībele (1965) |
| 79 | လာအို | [လာအို (ພາສາລາວ)](https://github.com/mkoldaev/BibleAndroid/tree/lo) | `lo` | ~7 သန်း | 1189 / 30 468 | [`lo`](https://github.com/mkoldaev/BibleAndroid/tree/lo) | Lao Revised Version (2012) |
| 80 | သီရိလင်္ကာ | [စင်ဟာလာ (සිංහල)](https://github.com/mkoldaev/BibleAndroid/tree/si) | `si` | ~17 သန်း | 1189 / 31 102 | [`si`](https://github.com/mkoldaev/BibleAndroid/tree/si) | Sinhala NRSV |
| 81 | ဟန်ဂေရီ | [ဟန်ဂေရီ (Magyar)](https://github.com/mkoldaev/BibleAndroid/tree/hu) | `hu` | ~13 သန်း | 1189 / 31 340 | [`hu`](https://github.com/mkoldaev/BibleAndroid/tree/hu) | Károli Gáspár |
| 82 | ဟေတီ | [ဟေတီ (Kreyòl)](https://github.com/mkoldaev/BibleAndroid/tree/ht) | `ht` | ~12 သန်း | 1189 / 31 103 | [`ht`](https://github.com/mkoldaev/BibleAndroid/tree/ht) | Bib La (BSA) |
| 83 | အက်စတိုးနီးယား | [အက်စ်တိုးနီးယား (Eesti)](https://github.com/mkoldaev/BibleAndroid/tree/et) | `et` | ~1.1 သန်း | 1189 / 31 458 | [`et`](https://github.com/mkoldaev/BibleAndroid/tree/et) | Eesti Piibel (1997) |
| 84 | အင်ဒိုနီးရှား | [အင်ဒိုနီးရှား (Bahasa Indonesia)](https://github.com/mkoldaev/BibleAndroid/tree/id) | `id` | ~200 သန်း | 1189 / 31 172 | [`id`](https://github.com/mkoldaev/BibleAndroid/tree/id) | Alkitab Indonesia (TL) |
| 85 | အင်ဒိုနီးရှား | [ဂျာဗား (Basa Jawa)](https://github.com/mkoldaev/BibleAndroid/tree/jv) | `jv` | ~80 သန်း | 1189 / 31 172 | [`jv`](https://github.com/mkoldaev/BibleAndroid/tree/jv) | Kitab Suci (LAI) |
| 86 | အင်ဒိုနီးရှား | [ဆူဒန် (Basa Sunda)](https://github.com/mkoldaev/BibleAndroid/tree/su) | `su` | ~42 သန်း | 1189 / 30 247 | [`su`](https://github.com/mkoldaev/BibleAndroid/tree/su) | Kitab Suci (LAI) |
| 87 | အစ္စရေး | [ဟီးဘရူး (עברית)](https://github.com/mkoldaev/BibleAndroid/tree/heb) | `heb` | ~9.5 သန်း | 1189 / 31 102 | [`heb`](https://github.com/mkoldaev/BibleAndroid/tree/heb) | Masoretic OT + NT |
| 88 | အဇာဘိုင်ဂျန် | [အဇာဘိုင်ဂျန် (Azərbaycan)](https://github.com/mkoldaev/BibleAndroid/tree/az) | `az` | ~35 သန်း | 1189 / 31 057 | [`az`](https://github.com/mkoldaev/BibleAndroid/tree/az) | Müqəddəs Kitab |
| 89 | အမေရိကန် ပြည်ထောင်စု, ယူနိုက်တက်ကင်းဒမ်း, ကနေဒါ, ဩစတြေးလျ | [အင်္ဂလိပ် (English)](https://github.com/mkoldaev/BibleAndroid/tree/en) | `en` | ~1 500 သန်း | 1189 / 31 094 | [`en`](https://github.com/mkoldaev/BibleAndroid/tree/en) | King James Version (KJV) |
| 90 | အယ်လ်ဘေးနီးယား, ကိုဆိုဗို | [အယ်လ်ဘေးနီးယား (Shqip)](https://github.com/mkoldaev/BibleAndroid/tree/sq) | `sq` | ~7.5 သန်း | 1189 / 31 375 | [`sq`](https://github.com/mkoldaev/BibleAndroid/tree/sq) | Bibla Shqip |
| 91 | အာဖဂန်နစ္စတန်, ပါကစ္စတန် | [ပက်ရှ်တွန်း (پښتو)](https://github.com/mkoldaev/BibleAndroid/tree/ps) | `ps` | ~55 သန်း | 1189 / 30 280 | [`ps`](https://github.com/mkoldaev/BibleAndroid/tree/ps) | Pashto Bible (2019) |
| 92 | အာမေးနီးယား | [အာမေးနီးယား (Հայերեն)](https://github.com/mkoldaev/BibleAndroid/tree/hy) | `hy` | ~6 သန်း | 1195 / 31 544 | [`hy`](https://github.com/mkoldaev/BibleAndroid/tree/hy) | Etchmiadzin (1994) |
| 93 | အိုက်စလန် | [အိုက်စ်လန် (Íslenska)](https://github.com/mkoldaev/BibleAndroid/tree/is) | `is` | ~0.38 သန်း | 1189 / 31 383 | [`is`](https://github.com/mkoldaev/BibleAndroid/tree/is) | Íslenska Biblían (1981) |
| 94 | အိုင်ယာလန် | [အိုင်းရစ်ရှ် (Gaeilge)](https://github.com/mkoldaev/BibleAndroid/tree/ga) | `ga` | ~1.8 သန်း | 1189 / 31 102 | [`ga`](https://github.com/mkoldaev/BibleAndroid/tree/ga) | An Bíobla Naofa (1817) |
| 95 | အီဂျစ်, ဆော်ဒီအာရေးဘီးယား, အီရတ်, မော်ရိုကို | [အာရဗီ (العربية)](https://github.com/mkoldaev/BibleAndroid/tree/ara) | `ara` | ~380 သန်း | 1189 / 31 102 | [`ara`](https://github.com/mkoldaev/BibleAndroid/tree/ara) | Smith & Van Dyke |
| 96 | အီတလီ, ဆွစ်ဇာလန် | [အီတလီ (Italiano)](https://github.com/mkoldaev/BibleAndroid/tree/it) | `it` | ~68 သန်း | 1189 / 31 102 | [`it`](https://github.com/mkoldaev/BibleAndroid/tree/it) | Riveduta / Diodati |
| 97 | အီရန်, အာဖဂန်နစ္စတန် | [ပါရှန် (فارسی)](https://github.com/mkoldaev/BibleAndroid/tree/fa) | `fa` | ~110 သန်း | 1189 / 31 052 | [`fa`](https://github.com/mkoldaev/BibleAndroid/tree/fa) | Tarjumeh-ye Qadim |
| 98 | အီရီထရီးယား, အီသီယိုးပီးယား | [တီဂ်ရင်ယာ (ትግርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/ti) | `ti` | ~9 သန်း | 1189 / 30 740 | [`ti`](https://github.com/mkoldaev/BibleAndroid/tree/ti) | መጽሓፍ ቅዱስ (Tigrinya) |
| 99 | အီသီယိုးပီးယား, ကင်ညာ | [အိုရိုမို (Afaan Oromoo)](https://github.com/mkoldaev/BibleAndroid/tree/om) | `om` | ~40 သန်း | 1189 / 31 068 | [`om`](https://github.com/mkoldaev/BibleAndroid/tree/om) | Macaafa Qulqulluu |
| 100 | အီသီယိုးပီးယား | [အမ်ဟာရစ်ခ် (አማርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/am) | `am` | ~57 သန်း | 1189 / 30 356 | [`am`](https://github.com/mkoldaev/BibleAndroid/tree/am) | Haile Selassie 1962 |
| 101 | ဥဇဘက်ကစ္စတန်, အာဖဂန်နစ္စတန် | [ဥဇဘတ် (Oʻzbekcha)](https://github.com/mkoldaev/BibleAndroid/tree/uz) | `uz` | ~45 သန်း | 1189 / 31 161 | [`uz`](https://github.com/mkoldaev/BibleAndroid/tree/uz) | Muqaddas Kitob (UZB) |
| 102 | အိန္ဒိယ | [မာရသီ (मराठी)](https://github.com/mkoldaev/BibleAndroid/tree/mr) | `mr` | ~95 သန်း | 1189 / 30 441 | [`mr`](https://github.com/mkoldaev/BibleAndroid/tree/mr) | Marathi OV (BSI) |
| 103 | အိန္ဒိယ | [ဟိန်ဒူ (हिन्दी)](https://github.com/mkoldaev/BibleAndroid/tree/hin) | `hin` | ~610 သန်း | 1189 / 31 066 | [`hin`](https://github.com/mkoldaev/BibleAndroid/tree/hin) | Hindi OV (BSI) |
| 104 | အိန္ဒိယ | [အာသံ (অসমীয়া)](https://github.com/mkoldaev/BibleAndroid/tree/as) | `as` | ~15 သန်း | 1189 / 31 093 | [`as`](https://github.com/mkoldaev/BibleAndroid/tree/as) | Assamese OV (BSI) |
| 105 | အိန္ဒိယ | [ဂူဂျာရသီ (ગુજરાતી)](https://github.com/mkoldaev/BibleAndroid/tree/gu) | `gu` | ~60 သန်း | 1189 / 30 928 | [`gu`](https://github.com/mkoldaev/BibleAndroid/tree/gu) | Gujarati OV (BSI) |
| 106 | အိန္ဒိယ | [အိုရီရာ (ଓଡ଼ିଆ)](https://github.com/mkoldaev/BibleAndroid/tree/or) | `or` | ~35 သန်း | 1189 / 31 102 | [`or`](https://github.com/mkoldaev/BibleAndroid/tree/or) | Odia OV (BSI) |
| 107 | အိန္ဒိယ, သီရိလင်္ကာ, စင်္ကာပူ | [တမီးလ် (தமிழ்)](https://github.com/mkoldaev/BibleAndroid/tree/tam) | `tam` | ~85 သန်း | 1189 / 31 303 | [`tam`](https://github.com/mkoldaev/BibleAndroid/tree/tam) | Tamil OV (BSI) |
| 108 | အိန္ဒိယ | [တီလီဂူ (తెలుగు)](https://github.com/mkoldaev/BibleAndroid/tree/te) | `te` | ~95 သန်း | 1189 / 31 100 | [`te`](https://github.com/mkoldaev/BibleAndroid/tree/te) | Telugu OV (BSI) |
| 109 | အိန္ဒိယ | [ကန်နာဒါ (ಕನ್ನಡ)](https://github.com/mkoldaev/BibleAndroid/tree/kn) | `kn` | ~55 သန်း | 1189 / 31 103 | [`kn`](https://github.com/mkoldaev/BibleAndroid/tree/kn) | Kannada BSI |
| 110 | အိန္ဒိယ | [မလေယာလမ် (മലയാളം)](https://github.com/mkoldaev/BibleAndroid/tree/ml) | `ml` | ~38 သန်း | 1189 / 31 098 | [`ml`](https://github.com/mkoldaev/BibleAndroid/tree/ml) | Satyavedapustakam (1910) |
