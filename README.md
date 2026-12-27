# பரிசுத்த வேதாகமம் (Android) — தமிழ் (`tam`)

Android-க்கான ஆஃப்லைன் பரிசுத்த வேதாகமம் செயலி (Kotlin + Jetpack Compose + SQLite FTS5), BibleXML-இலிருந்து உருவாக்கப்பட்டது.

- **மொழி குறியீடு**: `tam`
- **Android தொகுப்பு**: `site.theholybible.tambible`
- **Git கிளை**: [`tam`](https://github.com/mkoldaev/BibleAndroid/tree/tam)
- **நாடுகள்**: இந்தியா, இலங்கை, சிங்கப்பூர்
- **பேசுவோர்**: ~85 மில்லியன்
- **மொழிபெயர்ப்பு**: Tamil OV (BSI)
- **உள்ளடக்கம்**: **66 புத்தகங்கள்**, **1189 அதிகாரங்கள்**, **31 303 வசனங்கள்**
- **இணையதளம்**: [theholybible.site](https://theholybible.site)
- **தனியுரிமைக் கொள்கை**: [theholybible.site/privacy.html](https://theholybible.site/privacy.html)

## முக்கிய அம்சங்கள்

- எளிய புத்தக வடிவ UI: 4 தீம்கள் (ஆட்டோ, காகிதம் `#FAF8F4`, ஒளி `#FFFFFF`, இருள் `#141414`), இயல்புநிலை எழுத்துரு `21 pt` (`14..40 pt`), புத்தகக்குறிகள், நகலெடு & பகிர், வாசிப்பு இடத்தை சேமித்தல், RTL ஆதரவு.
- உடனடி ஆஃப்லைன் முழு-உரை தேடல் (SQLite FTS5 + BM25): முன்கூட்டியே உருவாக்கப்பட்ட அட்டவணை (`0 ms`), துல்லியமான சொற்றொடர்கள், புத்தகம் அல்லது ஏற்பாடு வடிகட்டி.
- 100% ஆஃப்லைன் & தனியுரிமை: `AndroidManifest.xml`-இல் **0 அனுமதிகள்**, Android 16 (`targetSdk = 36`, `minSdk = 24`), 16 KB page size, Edge-to-edge, AAB.

## வாசிப்பு சைகைகள்

| சைகை | செயல் |
|---|---|
| 1 விரல் இடதுபுறம் ஸ்வைப் (`←`) | அடுத்த அதிகாரம் |
| 1 விரல் வலதுபுறம் ஸ்வைப் (`→`) | முந்தைய அதிகாரம் |
| 2 விரல்கள் இடதுபுறம் ஸ்வைப் (`←`) | அடுத்த புத்தகம் |
| 2 விரல்கள் வலதுபுறம் ஸ்வைப் (`→`) | முந்தைய புத்தகம் |
| 2 விரல்களை விரித்தல் / சுருக்குதல் | எழுத்துரு அளவை பெரிதாக்கு / சிறிதாக்கு (`14..40 pt`) |

## விரைவு உருவாக்கம் (Android)

JDK 17, Android SDK (`platforms;android-36`, `build-tools;36.0.0`) மற்றும் `pillow` உடன் Python 3 தேவை.

```bash
git clone -b tam --single-branch https://github.com/mkoldaev/BibleAndroid.git
cd BibleAndroid
./gradlew assembleRelease bundleRelease
```

## உலகளாவிய வரைபடம் (110 மொழிகள்)

![உலகளாவிய வரைபடம் (110 மொழிகள்)](./world_coverage_110.svg)

## திட்டத்தின் அனைத்து 110 மொழிகள் (நாடுகள் வாரியாக)

| # | நாடு | மொழி | மொழி குறியீடு | பேசுவோர் | அதிகாரங்கள் / வசனங்கள் | கிளை | மொழிபெயர்ப்பு |
|---:|---|---|---|---:|---:|---|---|
| 1 | அசர்பைஜான் | [அசர்பைஜானி (Azərbaycan)](https://github.com/mkoldaev/BibleAndroid/tree/az) | `az` | ~35 மில்லியன் | 1189 / 31 057 | [`az`](https://github.com/mkoldaev/BibleAndroid/tree/az) | Müqəddəs Kitab |
| 2 | அமெரிக்கா, யுனைடெட் கிங்டம், கனடா, ஆஸ்திரேலியா | [ஆங்கிலம் (English)](https://github.com/mkoldaev/BibleAndroid/tree/en) | `en` | ~1 500 மில்லியன் | 1189 / 31 094 | [`en`](https://github.com/mkoldaev/BibleAndroid/tree/en) | King James Version (KJV) |
| 3 | அயர்லாந்து | [ஐரிஷ் (Gaeilge)](https://github.com/mkoldaev/BibleAndroid/tree/ga) | `ga` | ~1.8 மில்லியன் | 1189 / 31 102 | [`ga`](https://github.com/mkoldaev/BibleAndroid/tree/ga) | An Bíobla Naofa (1817) |
| 4 | அர்மேனியா | [ஆர்மேனியன் (Հայերեն)](https://github.com/mkoldaev/BibleAndroid/tree/hy) | `hy` | ~6 மில்லியன் | 1195 / 31 544 | [`hy`](https://github.com/mkoldaev/BibleAndroid/tree/hy) | Etchmiadzin (1994) |
| 5 | அல்பேனியா, கொசோவோ | [அல்பேனியன் (Shqip)](https://github.com/mkoldaev/BibleAndroid/tree/sq) | `sq` | ~7.5 மில்லியன் | 1189 / 31 375 | [`sq`](https://github.com/mkoldaev/BibleAndroid/tree/sq) | Bibla Shqip |
| 6 | ஆஃப்கானிஸ்தான், பாகிஸ்தான் | [பஷ்தோ (پښتو)](https://github.com/mkoldaev/BibleAndroid/tree/ps) | `ps` | ~55 மில்லியன் | 1189 / 30 280 | [`ps`](https://github.com/mkoldaev/BibleAndroid/tree/ps) | Pashto Bible (2019) |
| 7 | இத்தாலி, ஸ்விட்சர்லாந்து | [இத்தாலியன் (Italiano)](https://github.com/mkoldaev/BibleAndroid/tree/it) | `it` | ~68 மில்லியன் | 1189 / 31 102 | [`it`](https://github.com/mkoldaev/BibleAndroid/tree/it) | Riveduta / Diodati |
| 8 | இந்தோனேசியா | [இந்தோனேஷியன் (Bahasa Indonesia)](https://github.com/mkoldaev/BibleAndroid/tree/id) | `id` | ~200 மில்லியன் | 1189 / 31 172 | [`id`](https://github.com/mkoldaev/BibleAndroid/tree/id) | Alkitab Indonesia (TL) |
| 9 | இந்தோனேசியா | [ஜாவனீஸ் (Basa Jawa)](https://github.com/mkoldaev/BibleAndroid/tree/jv) | `jv` | ~80 மில்லியன் | 1189 / 31 172 | [`jv`](https://github.com/mkoldaev/BibleAndroid/tree/jv) | Kitab Suci (LAI) |
| 10 | இந்தோனேசியா | [சுண்டானீஸ் (Basa Sunda)](https://github.com/mkoldaev/BibleAndroid/tree/su) | `su` | ~42 மில்லியன் | 1189 / 30 247 | [`su`](https://github.com/mkoldaev/BibleAndroid/tree/su) | Kitab Suci (LAI) |
| 11 | இலங்கை | [சிங்களம் (සිංහල)](https://github.com/mkoldaev/BibleAndroid/tree/si) | `si` | ~17 மில்லியன் | 1189 / 31 102 | [`si`](https://github.com/mkoldaev/BibleAndroid/tree/si) | Sinhala NRSV |
| 12 | இஸ்ரேல் | [ஹீப்ரூ (עברית)](https://github.com/mkoldaev/BibleAndroid/tree/heb) | `heb` | ~9.5 மில்லியன் | 1189 / 31 102 | [`heb`](https://github.com/mkoldaev/BibleAndroid/tree/heb) | Masoretic OT + NT |
| 13 | ஈரான், ஆஃப்கானிஸ்தான் | [பெர்ஷியன் (فارسی)](https://github.com/mkoldaev/BibleAndroid/tree/fa) | `fa` | ~110 மில்லியன் | 1189 / 31 052 | [`fa`](https://github.com/mkoldaev/BibleAndroid/tree/fa) | Tarjumeh-ye Qadim |
| 14 | உக்ரைன் | [உக்ரைனியன் (Українська)](https://github.com/mkoldaev/BibleAndroid/tree/uk) | `uk` | ~35 மில்லியன் | 1190 / 31 171 | [`uk`](https://github.com/mkoldaev/BibleAndroid/tree/uk) | Переклад Івана Огієнка |
| 15 | உஸ்பெகிஸ்தான், ஆஃப்கானிஸ்தான் | [உஸ்பெக் (Oʻzbekcha)](https://github.com/mkoldaev/BibleAndroid/tree/uz) | `uz` | ~45 மில்லியன் | 1189 / 31 161 | [`uz`](https://github.com/mkoldaev/BibleAndroid/tree/uz) | Muqaddas Kitob (UZB) |
| 16 | எகிப்து, சவூதி அரேபியா, ஈராக், மொராக்கோ | [அரபிக் (العربية)](https://github.com/mkoldaev/BibleAndroid/tree/ara) | `ara` | ~380 மில்லியன் | 1189 / 31 102 | [`ara`](https://github.com/mkoldaev/BibleAndroid/tree/ara) | Smith & Van Dyke |
| 17 | எத்தியோப்பியா, கென்யா | [ஒரோமோ (Afaan Oromoo)](https://github.com/mkoldaev/BibleAndroid/tree/om) | `om` | ~40 மில்லியன் | 1189 / 31 068 | [`om`](https://github.com/mkoldaev/BibleAndroid/tree/om) | Macaafa Qulqulluu |
| 18 | எத்தியோப்பியா | [அம்ஹாரிக் (አማርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/am) | `am` | ~57 மில்லியன் | 1189 / 30 356 | [`am`](https://github.com/mkoldaev/BibleAndroid/tree/am) | Haile Selassie 1962 |
| 19 | எரிட்ரியா, எத்தியோப்பியா | [டிக்ரின்யா (ትግርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/ti) | `ti` | ~9 மில்லியன் | 1189 / 30 740 | [`ti`](https://github.com/mkoldaev/BibleAndroid/tree/ti) | መጽሓፍ ቅዱስ (Tigrinya) |
| 20 | எஸ்டோனியா | [எஸ்டோனியன் (Eesti)](https://github.com/mkoldaev/BibleAndroid/tree/et) | `et` | ~1.1 மில்லியன் | 1189 / 31 458 | [`et`](https://github.com/mkoldaev/BibleAndroid/tree/et) | Eesti Piibel (1997) |
| 21 | ஐஸ்லாந்து | [ஐஸ்லேண்டிக் (Íslenska)](https://github.com/mkoldaev/BibleAndroid/tree/is) | `is` | ~0.38 மில்லியன் | 1189 / 31 383 | [`is`](https://github.com/mkoldaev/BibleAndroid/tree/is) | Íslenska Biblían (1981) |
| 22 | கம்போடியா | [கெமெர் (ភាសាខ្មែរ)](https://github.com/mkoldaev/BibleAndroid/tree/km) | `km` | ~18 மில்லியன் | 1189 / 31 102 | [`km`](https://github.com/mkoldaev/BibleAndroid/tree/km) | Khmer Standard Version (2005) |
| 23 | கஸகஸ்தான் | [கசாக் (Қазақша)](https://github.com/mkoldaev/BibleAndroid/tree/kk) | `kk` | ~16 மில்லியன் | 1189 / 31 062 | [`kk`](https://github.com/mkoldaev/BibleAndroid/tree/kk) | Киелі Кітап |
| 24 | காங்கோ - கின்ஷாசா, காங்கோ - ப்ராஸாவில்லே | [லிங்காலா (Lingála)](https://github.com/mkoldaev/BibleAndroid/tree/ln) | `ln` | ~40 மில்லியன் | 1188 / 31 148 | [`ln`](https://github.com/mkoldaev/BibleAndroid/tree/ln) | Biblia Lingala (2020) |
| 25 | கிரீஸ், சைப்ரஸ் | [கிரேக்கம் (Ελληνικά)](https://github.com/mkoldaev/BibleAndroid/tree/gr) | `gr` | ~13.5 மில்லியன் | 1189 / 31 102 | [`gr`](https://github.com/mkoldaev/BibleAndroid/tree/gr) | Vamvas |
| 26 | கிர்கிஸ்தான் | [கிர்கிஸ் (Кыргызча)](https://github.com/mkoldaev/BibleAndroid/tree/ky) | `ky` | ~5 மில்லியன் | 1189 / 31 129 | [`ky`](https://github.com/mkoldaev/BibleAndroid/tree/ky) | Ыйык Китеп (2004) |
| 27 | குரோஷியா, போஸ்னியா & ஹெர்ஸகோவினா | [குரோஷியன் (Hrvatski)](https://github.com/mkoldaev/BibleAndroid/tree/hr) | `hr` | ~5.5 மில்லியன் | 1191 / 31 607 | [`hr`](https://github.com/mkoldaev/BibleAndroid/tree/hr) | Biblija (Hrvatski) |
| 28 | சர்வதேச | [எஸ்பரேன்டோ (Esperanto)](https://github.com/mkoldaev/BibleAndroid/tree/eo) | `eo` | ~2 மில்லியன் | 1189 / 31 102 | [`eo`](https://github.com/mkoldaev/BibleAndroid/tree/eo) | Londona Biblio (1926) |
| 29 | சிரியா, ஈராக், லெபனான் | [சிரியாக் (ܣܘܪܝܝܐ)](https://github.com/mkoldaev/BibleAndroid/tree/syr) | `syr` | வழிபாட்டு | 1199 / 33 546 | [`syr`](https://github.com/mkoldaev/BibleAndroid/tree/syr) | Peshitta |
| 30 | சீனா, கஸகஸ்தான் | [உய்குர் (ئۇيغۇرچە)](https://github.com/mkoldaev/BibleAndroid/tree/ug) | `ug` | ~13 மில்லியன் | 1189 / 30 779 | [`ug`](https://github.com/mkoldaev/BibleAndroid/tree/ug) | Муқәддәс Китап |
| 31 | சீனா, தைவான், சிங்கப்பூர் | [சீனம் (中文)](https://github.com/mkoldaev/BibleAndroid/tree/zh) | `zh` | ~1 140 மில்லியன் | 1189 / 31 032 | [`zh`](https://github.com/mkoldaev/BibleAndroid/tree/zh) | 和合本 (CUV) |
| 32 | செசியா | [செக் (Čeština)](https://github.com/mkoldaev/BibleAndroid/tree/cs) | `cs` | ~10.7 மில்லியன் | 1189 / 31 353 | [`cs`](https://github.com/mkoldaev/BibleAndroid/tree/cs) | Bible kralická (BKR) |
| 33 | செர்பியா, மான்டேனெக்ரோ, போஸ்னியா & ஹெர்ஸகோவினா | [செர்பியன் (Српски)](https://github.com/mkoldaev/BibleAndroid/tree/sr) | `sr` | ~9 மில்லியன் | 1189 / 31 375 | [`sr`](https://github.com/mkoldaev/BibleAndroid/tree/sr) | Даничић–Караџић |
| 34 | சோமாலியா, எத்தியோப்பியா, ஜிபௌட்டி | [சோமாலி (Soomaali)](https://github.com/mkoldaev/BibleAndroid/tree/so) | `so` | ~22 மில்லியன் | 1189 / 31 103 | [`so`](https://github.com/mkoldaev/BibleAndroid/tree/so) | Kitaabka Quduuska ah (2018) |
| 35 | ஜப்பான் | [ஜப்பானியம் (日本語)](https://github.com/mkoldaev/BibleAndroid/tree/jap) | `jap` | ~125 மில்லியன் | 1189 / 31 387 | [`jap`](https://github.com/mkoldaev/BibleAndroid/tree/jap) | 口語訳聖書 (Kougo-yaku) |
| 36 | ஜார்ஜியா | [ஜார்ஜியன் (ქართული)](https://github.com/mkoldaev/BibleAndroid/tree/ka) | `ka` | ~4 மில்லியன் | 1191 / 31 319 | [`ka`](https://github.com/mkoldaev/BibleAndroid/tree/ka) | Georgian Patriarchate |
| 37 | ஜிம்பாப்வே, மொசாம்பிக் | [ஷோனா (chiShona)](https://github.com/mkoldaev/BibleAndroid/tree/sn) | `sn` | ~14 மில்லியன் | 1189 / 31 104 | [`sn`](https://github.com/mkoldaev/BibleAndroid/tree/sn) | Bhaibheri Dzvene (1949) |
| 38 | ஜெர்மனி, ஆஸ்திரியா, ஸ்விட்சர்லாந்து | [ஜெர்மன் (Deutsch)](https://github.com/mkoldaev/BibleAndroid/tree/de) | `de` | ~130 மில்லியன் | 1189 / 31 077 | [`de`](https://github.com/mkoldaev/BibleAndroid/tree/de) | Lutherbibel |
| 39 | டென்மார்க், கிரீன்லாந்து | [டேனிஷ் (Dansk)](https://github.com/mkoldaev/BibleAndroid/tree/da) | `da` | ~6 மில்லியன் | 1189 / 31 375 | [`da`](https://github.com/mkoldaev/BibleAndroid/tree/da) | Dansk Bibel (1931/1933) |
| 40 | தஜிகிஸ்தான் | [தஜிக் (Тоҷикӣ)](https://github.com/mkoldaev/BibleAndroid/tree/tg) | `tg` | ~10 மில்லியன் | 1189 / 31 164 | [`tg`](https://github.com/mkoldaev/BibleAndroid/tree/tg) | Китоби Муқаддас (1992) |
| 41 | தான்சானியா, கென்யா, உகாண்டா, காங்கோ - கின்ஷாசா | [ஸ்வாஹிலி (Kiswahili)](https://github.com/mkoldaev/BibleAndroid/tree/sw) | `sw` | ~100 மில்லியன் | 1189 / 31 052 | [`sw`](https://github.com/mkoldaev/BibleAndroid/tree/sw) | Swahili Union Version (SUV) |
| 42 | தாய்லாந்து | [தாய் (ไทย)](https://github.com/mkoldaev/BibleAndroid/tree/th) | `th` | ~61 மில்லியன் | 1189 / 31 375 | [`th`](https://github.com/mkoldaev/BibleAndroid/tree/th) | Thai KJV |
| 43 | துருக்கி, ஈராக், ஈரான், சிரியா | [குர்திஷ் (Kurdî)](https://github.com/mkoldaev/BibleAndroid/tree/ku) | `ku` | ~30 மில்லியன் | 1189 / 31 103 | [`ku`](https://github.com/mkoldaev/BibleAndroid/tree/ku) | Kitêba Pîroz |
| 44 | துருக்கி, சைப்ரஸ் | [துருக்கிஷ் (Türkçe)](https://github.com/mkoldaev/BibleAndroid/tree/tr) | `tr` | ~88 மில்லியன் | 1189 / 29 688 | [`tr`](https://github.com/mkoldaev/BibleAndroid/tree/tr) | Kutsal Kitap (Yeni Çeviri) |
| 45 | துர்க்மெனிஸ்தான் | [துருக்மென் (Türkmençe)](https://github.com/mkoldaev/BibleAndroid/tree/tk) | `tk` | ~7 மில்லியன் | 1189 / 30 540 | [`tk`](https://github.com/mkoldaev/BibleAndroid/tree/tk) | Mukaddes Kitap (2016) |
| 46 | தென் ஆப்பிரிக்கா, நமீபியா | [ஆஃப்ரிகான்ஸ் (Afrikaans)](https://github.com/mkoldaev/BibleAndroid/tree/af) | `af` | ~17 மில்லியன் | 1189 / 31 203 | [`af`](https://github.com/mkoldaev/BibleAndroid/tree/af) | Afrikaans 1933/1953 |
| 47 | தென் ஆப்பிரிக்கா | [ஹோசா (isiXhosa)](https://github.com/mkoldaev/BibleAndroid/tree/xh) | `xh` | ~20 மில்லியன் | 1189 / 30 698 | [`xh`](https://github.com/mkoldaev/BibleAndroid/tree/xh) | IBhayibhile (1996) |
| 48 | தென் ஆப்பிரிக்கா | [ஜுலு (isiZulu)](https://github.com/mkoldaev/BibleAndroid/tree/zu) | `zu` | ~28 மில்லியன் | 1189 / 31 103 | [`zu`](https://github.com/mkoldaev/BibleAndroid/tree/zu) | IBhayibheli Elingcwele (2020) |
| 49 | தென் கொரியா, வட கொரியா | [கொரியன் (한국어)](https://github.com/mkoldaev/BibleAndroid/tree/ko) | `ko` | ~82 மில்லியன் | 1189 / 31 287 | [`ko`](https://github.com/mkoldaev/BibleAndroid/tree/ko) | 개역한글판 (KRV 1961) |
| 50 | நார்வே | [நார்வேஜியன் (Norsk)](https://github.com/mkoldaev/BibleAndroid/tree/no) | `no` | ~5.5 மில்லியன் | 1189 / 31 836 | [`no`](https://github.com/mkoldaev/BibleAndroid/tree/no) | Det Norsk Bibelselskap (1930) |
| 51 | நியூசிலாந்து | [மௌரி (Te Reo Māori)](https://github.com/mkoldaev/BibleAndroid/tree/mi) | `mi` | ~0.2 மில்லியன் | 1189 / 31 102 | [`mi`](https://github.com/mkoldaev/BibleAndroid/tree/mi) | Te Paipera Tapu |
| 52 | நெதர்லாந்து, பெல்ஜியம், சுரினாம் | [டச்சு (Nederlands)](https://github.com/mkoldaev/BibleAndroid/tree/du) | `du` | ~25 மில்லியன் | 1189 / 31 352 | [`du`](https://github.com/mkoldaev/BibleAndroid/tree/du) | Statenvertaling |
| 53 | நேபாளம், இந்தியா, பூடான் | [நேபாளி (नेपाली)](https://github.com/mkoldaev/BibleAndroid/tree/ne) | `ne` | ~25 மில்லியன் | 1189 / 30 548 | [`ne`](https://github.com/mkoldaev/BibleAndroid/tree/ne) | Nepali Bible (NBS) |
| 54 | நைஜீரியா, நைஜர், கானா | [ஹௌஸா (Hausa)](https://github.com/mkoldaev/BibleAndroid/tree/ha) | `ha` | ~75 மில்லியன் | 1189 / 31 087 | [`ha`](https://github.com/mkoldaev/BibleAndroid/tree/ha) | Littafi Mai-tsarki (2013) |
| 55 | நைஜீரியா | [இக்போ (Igbo)](https://github.com/mkoldaev/BibleAndroid/tree/ig) | `ig` | ~30 மில்லியன் | 1189 / 31 103 | [`ig`](https://github.com/mkoldaev/BibleAndroid/tree/ig) | Baịbụl Nsọ (2006) |
| 56 | நைஜீரியா, பெனின், டோகோ | [யோருபா (Yorùbá)](https://github.com/mkoldaev/BibleAndroid/tree/yo) | `yo` | ~45 மில்லியன் | 1189 / 31 101 | [`yo`](https://github.com/mkoldaev/BibleAndroid/tree/yo) | Bíbélì Mímọ́ (2010) |
| 57 | பங்களாதேஷ், இந்தியா | [வங்காளம் (বাংলা)](https://github.com/mkoldaev/BibleAndroid/tree/bn) | `bn` | ~270 மில்லியன் | 1189 / 30 491 | [`bn`](https://github.com/mkoldaev/BibleAndroid/tree/bn) | Bengali ERV |
| 58 | பராகுவே, அர்ஜென்டினா | [க்வாரனி (Avañe'ẽ)](https://github.com/mkoldaev/BibleAndroid/tree/gn) | `gn` | ~6.5 மில்லியன் | 1189 / 31 101 | [`gn`](https://github.com/mkoldaev/BibleAndroid/tree/gn) | Ñandejára Ñe'ẽ |
| 59 | பல்கேரியா | [பல்கேரியன் (Български)](https://github.com/mkoldaev/BibleAndroid/tree/bg) | `bg` | ~8 மில்லியன் | 1189 / 31 101 | [`bg`](https://github.com/mkoldaev/BibleAndroid/tree/bg) | Българска Библия (1940) |
| 60 | பாகிஸ்தான், இந்தியா | [உருது (اردو)](https://github.com/mkoldaev/BibleAndroid/tree/ur) | `ur` | ~230 மில்லியன் | 1189 / 30 679 | [`ur`](https://github.com/mkoldaev/BibleAndroid/tree/ur) | Urdu Revised Version (OV) |
| 61 | பாகிஸ்தான், இந்தியா | [சிந்தி (سنڌي)](https://github.com/mkoldaev/BibleAndroid/tree/sd) | `sd` | ~35 மில்லியன் | 1189 / 31 103 | [`sd`](https://github.com/mkoldaev/BibleAndroid/tree/sd) | Sindhi Bible |
| 62 | பாகிஸ்தான், இந்தியா | [பஞ்சாபி (ਪੰਜਾਬੀ)](https://github.com/mkoldaev/BibleAndroid/tree/pa) | `pa` | ~120 மில்லியன் | 1189 / 31 104 | [`pa`](https://github.com/mkoldaev/BibleAndroid/tree/pa) | Punjabi IRV |
| 63 | பின்லாந்து | [ஃபின்னிஷ் (Suomi)](https://github.com/mkoldaev/BibleAndroid/tree/fi) | `fi` | ~5.5 மில்லியன் | 1189 / 31 360 | [`fi`](https://github.com/mkoldaev/BibleAndroid/tree/fi) | Pyhä Raamattu (1933/1938) |
| 64 | பிரான்ஸ், பெல்ஜியம், ஸ்விட்சர்லாந்து, கனடா | [பிரெஞ்சு (Français)](https://github.com/mkoldaev/BibleAndroid/tree/fr) | `fr` | ~310 மில்லியன் | 1189 / 31 102 | [`fr`](https://github.com/mkoldaev/BibleAndroid/tree/fr) | Louis Segond (1910) |
| 65 | பிரேசில், போர்ச்சுக்கல், அங்கோலா, மொசாம்பிக் | [போர்ச்சுக்கீஸ் (Português)](https://github.com/mkoldaev/BibleAndroid/tree/pt) | `pt` | ~265 மில்லியன் | 1189 / 31 100 | [`pt`](https://github.com/mkoldaev/BibleAndroid/tree/pt) | João Ferreira de Almeida |
| 66 | பிலிப்பைன்ஸ் | [செபுவானோ (Cebuano)](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | `ceb` | ~25 மில்லியன் | 1189 / 31 102 | [`ceb`](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | Ang Biblia (PBS) |
| 67 | பிலிப்பைன்ஸ் | [ஃபிலிபினோ (Tagalog)](https://github.com/mkoldaev/BibleAndroid/tree/tl) | `tl` | ~83 மில்லியன் | 1189 / 31 102 | [`tl`](https://github.com/mkoldaev/BibleAndroid/tree/tl) | Ang Dating Biblia (1905) |
| 68 | பெரு, பொலிவியா, ஈக்வடார் | [க்வெச்சுவா (Runasimi)](https://github.com/mkoldaev/BibleAndroid/tree/qu) | `qu` | ~8 மில்லியன் | 1189 / 30 871 | [`qu`](https://github.com/mkoldaev/BibleAndroid/tree/qu) | Diospa Simin Qellqa (2010) |
| 69 | பெலாரஸ் | [பெலாருஷியன் (Беларуская)](https://github.com/mkoldaev/BibleAndroid/tree/be) | `be` | ~6 மில்லியன் | 1190 / 31 151 | [`be`](https://github.com/mkoldaev/BibleAndroid/tree/be) | Пераклад Васіля Сёмухі |
| 70 | போலந்து | [போலிஷ் (Polski)](https://github.com/mkoldaev/BibleAndroid/tree/pl) | `pl` | ~40 மில்லியன் | 1189 / 62 419 | [`pl`](https://github.com/mkoldaev/BibleAndroid/tree/pl) | Biblia Gdańska (1881) |
| 71 | போஸ்னியா & ஹெர்ஸகோவினா | [போஸ்னியன் (Bosanski)](https://github.com/mkoldaev/BibleAndroid/tree/bs) | `bs` | ~2.5 மில்லியன் | 1189 / 31 103 | [`bs`](https://github.com/mkoldaev/BibleAndroid/tree/bs) | Biblija (Bosanski) |
| 72 | மங்கோலியா, சீனா | [மங்கோலியன் (Монгол)](https://github.com/mkoldaev/BibleAndroid/tree/mn) | `mn` | ~6 மில்லியன் | 1189 / 31 104 | [`mn`](https://github.com/mkoldaev/BibleAndroid/tree/mn) | Ариун Библи (2013) |
| 73 | மடகாஸ்கர் | [மலகாஸி (Malagasy)](https://github.com/mkoldaev/BibleAndroid/tree/mg) | `mg` | ~25 மில்லியன் | 1188 / 30 951 | [`mg`](https://github.com/mkoldaev/BibleAndroid/tree/mg) | Ny Baiboly (1865) |
| 74 | மலேசியா, புருனே, சிங்கப்பூர் | [மலாய் (Bahasa Melayu)](https://github.com/mkoldaev/BibleAndroid/tree/ms) | `ms` | ~30 மில்லியன் | 1189 / 31 074 | [`ms`](https://github.com/mkoldaev/BibleAndroid/tree/ms) | Alkitab Berita Baik (1996) |
| 75 | மால்டா | [மால்டிஸ் (Malti)](https://github.com/mkoldaev/BibleAndroid/tree/mt) | `mt` | ~0.5 மில்லியன் | 1191 / 31 416 | [`mt`](https://github.com/mkoldaev/BibleAndroid/tree/mt) | Il-Bibbja (GBM) |
| 76 | மியான்மார் (பர்மா) | [பர்மீஸ் (မြန်မာဘာသာ)](https://github.com/mkoldaev/BibleAndroid/tree/my) | `my` | ~43 மில்லியன் | 1189 / 29 046 | [`my`](https://github.com/mkoldaev/BibleAndroid/tree/my) | Judson Bible (1928) |
| 77 | யுனைடெட் கிங்டம் | [வேல்ஷ் (Cymraeg)](https://github.com/mkoldaev/BibleAndroid/tree/cy) | `cy` | ~0.9 மில்லியன் | 1189 / 30 764 | [`cy`](https://github.com/mkoldaev/BibleAndroid/tree/cy) | Beibl Cymraeg (2015) |
| 78 | யுனைடெட் கிங்டம் | [ஸ்காட்ஸ் கேலிக் (Gàidhlig)](https://github.com/mkoldaev/BibleAndroid/tree/gd) | `gd` | ~0.1 மில்லியன் | 1189 / 31 104 | [`gd`](https://github.com/mkoldaev/BibleAndroid/tree/gd) | Am Bìoball Gàidhlig |
| 79 | ரஷ்யா | [பஷ்கிர் (Башҡортса)](https://github.com/mkoldaev/BibleAndroid/tree/ba) | `ba` | ~1.2 மில்லியன் | 1189 / 30 909 | [`ba`](https://github.com/mkoldaev/BibleAndroid/tree/ba) | Изге Яҙма (2023) |
| 80 | ரஷ்யா | [செச்சென் (Нохчийн)](https://github.com/mkoldaev/BibleAndroid/tree/ce) | `ce` | ~1.5 மில்லியன் | 1189 / 31 160 | [`ce`](https://github.com/mkoldaev/BibleAndroid/tree/ce) | Делан Йозанаш |
| 81 | ரஷ்யா, பெலாரஸ், கஸகஸ்தான் | [ரஷியன் (Русский)](https://github.com/mkoldaev/BibleAndroid/tree/ru) | `ru` | ~255 மில்லியன் | 1191 / 31 274 | [`ru`](https://github.com/mkoldaev/BibleAndroid/tree/ru) | Синодальный перевод |
| 82 | ரஷ்யா, பெலாரஸ், உக்ரைன், செர்பியா | [சர்ச் ஸ்லாவிக் (Словѣ́ньскъ)](https://github.com/mkoldaev/BibleAndroid/tree/cu) | `cu` | வழிபாட்டு | 1192 / 31 307 | [`cu`](https://github.com/mkoldaev/BibleAndroid/tree/cu) | Елизаветинская Библия (1757) |
| 83 | ரஷ்யா | [டாடர் (Татарча)](https://github.com/mkoldaev/BibleAndroid/tree/tt) | `tt` | ~5 மில்லியன் | 1189 / 31 078 | [`tt`](https://github.com/mkoldaev/BibleAndroid/tree/tt) | Изге Язма (2015) |
| 84 | ரஷ்யா | [சுவாஷ் (Чӑвашла)](https://github.com/mkoldaev/BibleAndroid/tree/cv) | `cv` | ~1 மில்லியன் | 1189 / 31 054 | [`cv`](https://github.com/mkoldaev/BibleAndroid/tree/cv) | Сӑваплӑ Ҫыру |
| 85 | ருமேனியா, மால்டோவா | [ரோமேனியன் (Română)](https://github.com/mkoldaev/BibleAndroid/tree/ro) | `ro` | ~24 மில்லியன் | 1189 / 31 375 | [`ro`](https://github.com/mkoldaev/BibleAndroid/tree/ro) | Dumitru Cornilescu |
| 86 | ருவாண்டா, உகாண்டா, காங்கோ - கின்ஷாசா | [கின்யாருவான்டா (Ikinyarwanda)](https://github.com/mkoldaev/BibleAndroid/tree/rw) | `rw` | ~15 மில்லியன் | 1189 / 31 145 | [`rw`](https://github.com/mkoldaev/BibleAndroid/tree/rw) | Bibiliya Yera (2001) |
| 87 | லாட்வியா | [லாட்வியன் (Latviešu)](https://github.com/mkoldaev/BibleAndroid/tree/lv) | `lv` | ~1.8 மில்லியன் | 1188 / 31 146 | [`lv`](https://github.com/mkoldaev/BibleAndroid/tree/lv) | Latviešu Bībele (1965) |
| 88 | லாவோஸ் | [லாவோ (ພາສາລາວ)](https://github.com/mkoldaev/BibleAndroid/tree/lo) | `lo` | ~7 மில்லியன் | 1189 / 30 468 | [`lo`](https://github.com/mkoldaev/BibleAndroid/tree/lo) | Lao Revised Version (2012) |
| 89 | லிதுவேனியா | [லிதுவேனியன் (Lietuvių)](https://github.com/mkoldaev/BibleAndroid/tree/lt) | `lt` | ~3 மில்லியன் | 1189 / 31 374 | [`lt`](https://github.com/mkoldaev/BibleAndroid/tree/lt) | Lietuviška Biblija |
| 90 | வடக்கு மாசிடோனியா | [மாஸிடோனியன் (Македонски)](https://github.com/mkoldaev/BibleAndroid/tree/mk) | `mk` | ~2 மில்லியன் | 1189 / 31 373 | [`mk`](https://github.com/mkoldaev/BibleAndroid/tree/mk) | Македонска Библија |
| 91 | வாடிகன் நகரம் | [லத்தின் (Latina)](https://github.com/mkoldaev/BibleAndroid/tree/la) | `la` | வழிபாட்டு | 1191 / 31 320 | [`la`](https://github.com/mkoldaev/BibleAndroid/tree/la) | Vulgata |
| 92 | வியட்நாம் | [வியட்நாமீஸ் (Tiếng Việt)](https://github.com/mkoldaev/BibleAndroid/tree/vi) | `vi` | ~86 மில்லியன் | 1189 / 31 375 | [`vi`](https://github.com/mkoldaev/BibleAndroid/tree/vi) | Bản Truyền Thống (1934) |
| 93 | ஸ்பெயின், அன்டோரா | [கேட்டலான் (Català)](https://github.com/mkoldaev/BibleAndroid/tree/ca) | `ca` | ~10 மில்லியன் | 1189 / 31 012 | [`ca`](https://github.com/mkoldaev/BibleAndroid/tree/ca) | Bíblia Catalana Interconfessional |
| 94 | ஸ்பெயின், மெக்சிகோ, அர்ஜென்டினா, கொலம்பியா | [ஸ்பானிஷ் (Español)](https://github.com/mkoldaev/BibleAndroid/tree/es) | `es` | ~560 மில்லியன் | 1189 / 31 056 | [`es`](https://github.com/mkoldaev/BibleAndroid/tree/es) | Reina-Valera |
| 95 | ஸ்பெயின், பிரான்ஸ் | [பாஸ்க் (Euskara)](https://github.com/mkoldaev/BibleAndroid/tree/eu) | `eu` | ~0.8 மில்லியன் | 1189 / 30 846 | [`eu`](https://github.com/mkoldaev/BibleAndroid/tree/eu) | Elizen Arteko Biblia (2008) |
| 96 | ஸ்பெயின் | [காலிஸியன் (Galego)](https://github.com/mkoldaev/BibleAndroid/tree/gl) | `gl` | ~2.4 மில்லியன் | 1188 / 31 280 | [`gl`](https://github.com/mkoldaev/BibleAndroid/tree/gl) | A Biblia Galega (SEPT) |
| 97 | ஸ்லோவாகியா | [ஸ்லோவாக் (Slovenčina)](https://github.com/mkoldaev/BibleAndroid/tree/sk) | `sk` | ~5.4 மில்லியன் | 1197 / 31 711 | [`sk`](https://github.com/mkoldaev/BibleAndroid/tree/sk) | Katolícky preklad SSV |
| 98 | ஸ்லோவேனியா | [ஸ்லோவேனியன் (Slovenščina)](https://github.com/mkoldaev/BibleAndroid/tree/sl) | `sl` | ~2.5 மில்லியன் | 1189 / 31 102 | [`sl`](https://github.com/mkoldaev/BibleAndroid/tree/sl) | Slovenski standardni prevod |
| 99 | ஸ்வீடன், பின்லாந்து | [ஸ்வீடிஷ் (Svenska)](https://github.com/mkoldaev/BibleAndroid/tree/sv) | `sv` | ~10.5 மில்லியன் | 1189 / 31 424 | [`sv`](https://github.com/mkoldaev/BibleAndroid/tree/sv) | Svenska 1917 |
| 100 | ஹங்கேரி | [ஹங்கேரியன் (Magyar)](https://github.com/mkoldaev/BibleAndroid/tree/hu) | `hu` | ~13 மில்லியன் | 1189 / 31 340 | [`hu`](https://github.com/mkoldaev/BibleAndroid/tree/hu) | Károli Gáspár |
| 101 | ஹைட்டி | [ஹைத்தியன் க்ரியோலி (Kreyòl)](https://github.com/mkoldaev/BibleAndroid/tree/ht) | `ht` | ~12 மில்லியன் | 1189 / 31 103 | [`ht`](https://github.com/mkoldaev/BibleAndroid/tree/ht) | Bib La (BSA) |
| 102 | இந்தியா | [மராத்தி (मराठी)](https://github.com/mkoldaev/BibleAndroid/tree/mr) | `mr` | ~95 மில்லியன் | 1189 / 30 441 | [`mr`](https://github.com/mkoldaev/BibleAndroid/tree/mr) | Marathi OV (BSI) |
| 103 | இந்தியா | [இந்தி (हिन्दी)](https://github.com/mkoldaev/BibleAndroid/tree/hin) | `hin` | ~610 மில்லியன் | 1189 / 31 066 | [`hin`](https://github.com/mkoldaev/BibleAndroid/tree/hin) | Hindi OV (BSI) |
| 104 | இந்தியா | [அஸ்ஸாமீஸ் (অসমীয়া)](https://github.com/mkoldaev/BibleAndroid/tree/as) | `as` | ~15 மில்லியன் | 1189 / 31 093 | [`as`](https://github.com/mkoldaev/BibleAndroid/tree/as) | Assamese OV (BSI) |
| 105 | இந்தியா | [குஜராத்தி (ગુજરાતી)](https://github.com/mkoldaev/BibleAndroid/tree/gu) | `gu` | ~60 மில்லியன் | 1189 / 30 928 | [`gu`](https://github.com/mkoldaev/BibleAndroid/tree/gu) | Gujarati OV (BSI) |
| 106 | இந்தியா | [ஒடியா (ଓଡ଼ିଆ)](https://github.com/mkoldaev/BibleAndroid/tree/or) | `or` | ~35 மில்லியன் | 1189 / 31 102 | [`or`](https://github.com/mkoldaev/BibleAndroid/tree/or) | Odia OV (BSI) |
| 107 | இந்தியா, இலங்கை, சிங்கப்பூர் | **▶ தமிழ்** | `tam` | ~85 மில்லியன் | 1189 / 31 303 | [`tam`](https://github.com/mkoldaev/BibleAndroid/tree/tam) | Tamil OV (BSI) |
| 108 | இந்தியா | [தெலுங்கு (తెలుగు)](https://github.com/mkoldaev/BibleAndroid/tree/te) | `te` | ~95 மில்லியன் | 1189 / 31 100 | [`te`](https://github.com/mkoldaev/BibleAndroid/tree/te) | Telugu OV (BSI) |
| 109 | இந்தியா | [கன்னடம் (ಕನ್ನಡ)](https://github.com/mkoldaev/BibleAndroid/tree/kn) | `kn` | ~55 மில்லியன் | 1189 / 31 103 | [`kn`](https://github.com/mkoldaev/BibleAndroid/tree/kn) | Kannada BSI |
| 110 | இந்தியா | [மலையாளம் (മലയാളം)](https://github.com/mkoldaev/BibleAndroid/tree/ml) | `ml` | ~38 மில்லியன் | 1189 / 31 098 | [`ml`](https://github.com/mkoldaev/BibleAndroid/tree/ml) | Satyavedapustakam (1910) |
