# બાઇબલ (Android) — ગુજરાતી (`gu`)

Android માટે ઓફલાઇન પવિત્ર બાઇબલ એપ (Kotlin + Jetpack Compose + SQLite FTS5), BibleXML માંથી બનાવેલ.

- **ભાષા કોડ**: `gu`
- **Android પેકેજ**: `site.theholybible.gubible`
- **Git બ્રાન્ચ**: [`gu`](https://github.com/mkoldaev/BibleAndroid/tree/gu)
- **દેશો**: ભારત
- **બોલનારા**: ~60 મિલિયન
- **અનુવાદ**: Gujarati OV (BSI)
- **વિગત**: **66 પુસ્તકો**, **1189 પ્રકરણો**, **30 928 કલમો**
- **વેબસાઇટ**: [theholybible.site](https://theholybible.site)
- **ગોપનીયતા નીતિ**: [theholybible.site/privacy.html](https://theholybible.site/privacy.html)

## મુખ્ય વિશેષતાઓ

- સરળ પુસ્તક જેવું UI: 4 થીમ (ઓટો, પેપર `#FAF8F4`, લાઇટ `#FFFFFF`, ડાર્ક `#141414`), ડિફોલ્ટ ફોન્ટ `21 pt` (`14..40 pt`), બુકમાર્ક, કોપી અને શેર, વાંચવાની જગ્યા યાદ રાખવી, RTL સપોર્ટ.
- ત્વરિત ઓફલાઇન સંપૂર્ણ-ટેક્સ્ટ શોધ (SQLite FTS5 + BM25): પૂર્વ-નિર્મિત ઇન્ડેક્સ (`0 ms`), ચોક્કસ શબ્દસમૂહો, પુસ્તક અથવા કરાર મુજબ ફિલ્ટર.
- 100% ઓફલાઇન અને ખાનગી: `AndroidManifest.xml` માં **0 પરવાનગી**, Android 16 (`targetSdk = 36`, `minSdk = 24`), 16 KB page size, Edge-to-edge, AAB.

## વાંચવાના હાવભાવ

| હાવભાવ | ક્રિયા |
|---|---|
| 1 આંગળી ડાબી બાજુ સ્વાઇપ (`←`) | આગળનો અધ્યાય |
| 1 આંગળી જમણી બાજુ સ્વાઇપ (`→`) | પાછળનો અધ્યાય |
| 2 આંગળી ડાબી બાજુ સ્વાઇપ (`←`) | આગળનું પુસ્તક |
| 2 આંગળી જમણી બાજુ સ્વાઇપ (`→`) | પાછળનું પુસ્તક |
| 2 આંગળીઓ ફેલાવો / નજીક લાવો | ફોન્ટનું કદ વધારો / ઘટાડો (`14..40 pt`) |

## ઝડપી બિલ્ડ (Android)

JDK 17, Android SDK (`platforms;android-36`, `build-tools;36.0.0`) અને `pillow` સાથે Python 3 જરૂરી છે.

```bash
git clone -b gu --single-branch https://github.com/mkoldaev/BibleAndroid.git
cd BibleAndroid
./gradlew assembleRelease bundleRelease
```

## વિશ્વ વ્યાપ નકશો (110 ભાષાઓ)

![વિશ્વ વ્યાપ નકશો (110 ભાષાઓ)](./world_coverage_110.svg)

## પ્રોજેક્ટની તમામ 110 ભાષાઓ (દેશ મુજબ)

| # | દેશ | ભાષા | ભાષા કોડ | બોલનારા | પ્રકરણો / કલમો | બ્રાન્ચ | અનુવાદ |
|---:|---|---|---|---:|---:|---|---|
| 1 | અઝરબૈજાન | [અઝરબૈજાની (Azərbaycan)](https://github.com/mkoldaev/BibleAndroid/tree/az) | `az` | ~35 મિલિયન | 1189 / 31 057 | [`az`](https://github.com/mkoldaev/BibleAndroid/tree/az) | Müqəddəs Kitab |
| 2 | અફઘાનિસ્તાન, પાકિસ્તાન | [પશ્તો (پښتو)](https://github.com/mkoldaev/BibleAndroid/tree/ps) | `ps` | ~55 મિલિયન | 1189 / 30 280 | [`ps`](https://github.com/mkoldaev/BibleAndroid/tree/ps) | Pashto Bible (2019) |
| 3 | અલ્બેનિયા, કોસોવો | [અલ્બેનિયન (Shqip)](https://github.com/mkoldaev/BibleAndroid/tree/sq) | `sq` | ~7.5 મિલિયન | 1189 / 31 375 | [`sq`](https://github.com/mkoldaev/BibleAndroid/tree/sq) | Bibla Shqip |
| 4 | આંતરરાષ્ટ્રીય | [એસ્પેરાન્ટો (Esperanto)](https://github.com/mkoldaev/BibleAndroid/tree/eo) | `eo` | ~2 મિલિયન | 1189 / 31 102 | [`eo`](https://github.com/mkoldaev/BibleAndroid/tree/eo) | Londona Biblio (1926) |
| 5 | આઇસલેન્ડ | [આઇસલેન્ડિક (Íslenska)](https://github.com/mkoldaev/BibleAndroid/tree/is) | `is` | ~0.38 મિલિયન | 1189 / 31 383 | [`is`](https://github.com/mkoldaev/BibleAndroid/tree/is) | Íslenska Biblían (1981) |
| 6 | આયર્લેન્ડ | [આઇરિશ (Gaeilge)](https://github.com/mkoldaev/BibleAndroid/tree/ga) | `ga` | ~1.8 મિલિયન | 1189 / 31 102 | [`ga`](https://github.com/mkoldaev/BibleAndroid/tree/ga) | An Bíobla Naofa (1817) |
| 7 | આર્મેનિયા | [આર્મેનિયન (Հայերեն)](https://github.com/mkoldaev/BibleAndroid/tree/hy) | `hy` | ~6 મિલિયન | 1195 / 31 544 | [`hy`](https://github.com/mkoldaev/BibleAndroid/tree/hy) | Etchmiadzin (1994) |
| 8 | ઇજિપ્ત, સાઉદી અરેબિયા, ઇરાક, મોરોક્કો | [અરબી (العربية)](https://github.com/mkoldaev/BibleAndroid/tree/ara) | `ara` | ~380 મિલિયન | 1189 / 31 102 | [`ara`](https://github.com/mkoldaev/BibleAndroid/tree/ara) | Smith & Van Dyke |
| 9 | ઇઝરાઇલ | [હીબ્રુ (עברית)](https://github.com/mkoldaev/BibleAndroid/tree/heb) | `heb` | ~9.5 મિલિયન | 1189 / 31 102 | [`heb`](https://github.com/mkoldaev/BibleAndroid/tree/heb) | Masoretic OT + NT |
| 10 | ઇટાલી, સ્વિટ્ઝર્લૅન્ડ | [ઇટાલિયન (Italiano)](https://github.com/mkoldaev/BibleAndroid/tree/it) | `it` | ~68 મિલિયન | 1189 / 31 102 | [`it`](https://github.com/mkoldaev/BibleAndroid/tree/it) | Riveduta / Diodati |
| 11 | ઇથિઓપિયા, કેન્યા | [ઓરોમો (Afaan Oromoo)](https://github.com/mkoldaev/BibleAndroid/tree/om) | `om` | ~40 મિલિયન | 1189 / 31 068 | [`om`](https://github.com/mkoldaev/BibleAndroid/tree/om) | Macaafa Qulqulluu |
| 12 | ઇથિઓપિયા | [એમ્હારિક (አማርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/am) | `am` | ~57 મિલિયન | 1189 / 30 356 | [`am`](https://github.com/mkoldaev/BibleAndroid/tree/am) | Haile Selassie 1962 |
| 13 | ઇન્ડોનેશિયા | [ઇન્ડોનેશિયન (Bahasa Indonesia)](https://github.com/mkoldaev/BibleAndroid/tree/id) | `id` | ~200 મિલિયન | 1189 / 31 172 | [`id`](https://github.com/mkoldaev/BibleAndroid/tree/id) | Alkitab Indonesia (TL) |
| 14 | ઇન્ડોનેશિયા | [જાવાનીસ (Basa Jawa)](https://github.com/mkoldaev/BibleAndroid/tree/jv) | `jv` | ~80 મિલિયન | 1189 / 31 172 | [`jv`](https://github.com/mkoldaev/BibleAndroid/tree/jv) | Kitab Suci (LAI) |
| 15 | ઇન્ડોનેશિયા | [સંડેનીઝ (Basa Sunda)](https://github.com/mkoldaev/BibleAndroid/tree/su) | `su` | ~42 મિલિયન | 1189 / 30 247 | [`su`](https://github.com/mkoldaev/BibleAndroid/tree/su) | Kitab Suci (LAI) |
| 16 | ઈરાન, અફઘાનિસ્તાન | [ફારસી (فارسی)](https://github.com/mkoldaev/BibleAndroid/tree/fa) | `fa` | ~110 મિલિયન | 1189 / 31 052 | [`fa`](https://github.com/mkoldaev/BibleAndroid/tree/fa) | Tarjumeh-ye Qadim |
| 17 | ઉઝ્બેકિસ્તાન, અફઘાનિસ્તાન | [ઉઝ્બેક (Oʻzbekcha)](https://github.com/mkoldaev/BibleAndroid/tree/uz) | `uz` | ~45 મિલિયન | 1189 / 31 161 | [`uz`](https://github.com/mkoldaev/BibleAndroid/tree/uz) | Muqaddas Kitob (UZB) |
| 18 | ઉત્તર મેસેડોનિયા | [મેસેડોનિયન (Македонски)](https://github.com/mkoldaev/BibleAndroid/tree/mk) | `mk` | ~2 મિલિયન | 1189 / 31 373 | [`mk`](https://github.com/mkoldaev/BibleAndroid/tree/mk) | Македонска Библија |
| 19 | એરિટ્રિયા, ઇથિઓપિયા | [ટાઇગ્રિનિયા (ትግርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/ti) | `ti` | ~9 મિલિયન | 1189 / 30 740 | [`ti`](https://github.com/mkoldaev/BibleAndroid/tree/ti) | መጽሓፍ ቅዱስ (Tigrinya) |
| 20 | એસ્ટોનિયા | [એસ્ટોનિયન (Eesti)](https://github.com/mkoldaev/BibleAndroid/tree/et) | `et` | ~1.1 મિલિયન | 1189 / 31 458 | [`et`](https://github.com/mkoldaev/BibleAndroid/tree/et) | Eesti Piibel (1997) |
| 21 | કંબોડિયા | [ખ્મેર (ភាសាខ្មែរ)](https://github.com/mkoldaev/BibleAndroid/tree/km) | `km` | ~18 મિલિયન | 1189 / 31 102 | [`km`](https://github.com/mkoldaev/BibleAndroid/tree/km) | Khmer Standard Version (2005) |
| 22 | કઝાકિસ્તાન | [કઝાખ (Қазақша)](https://github.com/mkoldaev/BibleAndroid/tree/kk) | `kk` | ~16 મિલિયન | 1189 / 31 062 | [`kk`](https://github.com/mkoldaev/BibleAndroid/tree/kk) | Киелі Кітап |
| 23 | કિર્ગિઝ્સ્તાન | [કિર્ગીઝ (Кыргызча)](https://github.com/mkoldaev/BibleAndroid/tree/ky) | `ky` | ~5 મિલિયન | 1189 / 31 129 | [`ky`](https://github.com/mkoldaev/BibleAndroid/tree/ky) | Ыйык Китеп (2004) |
| 24 | કોંગો - કિંશાસા, કોંગો - બ્રાઝાવિલે | [લિંગાલા (Lingála)](https://github.com/mkoldaev/BibleAndroid/tree/ln) | `ln` | ~40 મિલિયન | 1188 / 31 148 | [`ln`](https://github.com/mkoldaev/BibleAndroid/tree/ln) | Biblia Lingala (2020) |
| 25 | ક્રોએશિયા, બોસ્નિયા અને હર્ઝેગોવિના | [ક્રોએશિયન (Hrvatski)](https://github.com/mkoldaev/BibleAndroid/tree/hr) | `hr` | ~5.5 મિલિયન | 1191 / 31 607 | [`hr`](https://github.com/mkoldaev/BibleAndroid/tree/hr) | Biblija (Hrvatski) |
| 26 | ગ્રીસ, સાયપ્રસ | [ગ્રીક (Ελληνικά)](https://github.com/mkoldaev/BibleAndroid/tree/gr) | `gr` | ~13.5 મિલિયન | 1189 / 31 102 | [`gr`](https://github.com/mkoldaev/BibleAndroid/tree/gr) | Vamvas |
| 27 | ચીન, કઝાકિસ્તાન | [ઉઇગુર (ئۇيغۇرچە)](https://github.com/mkoldaev/BibleAndroid/tree/ug) | `ug` | ~13 મિલિયન | 1189 / 30 779 | [`ug`](https://github.com/mkoldaev/BibleAndroid/tree/ug) | Муқәддәс Китап |
| 28 | ચીન, તાઇવાન, સિંગાપુર | [ચાઇનીઝ (中文)](https://github.com/mkoldaev/BibleAndroid/tree/zh) | `zh` | ~1 140 મિલિયન | 1189 / 31 032 | [`zh`](https://github.com/mkoldaev/BibleAndroid/tree/zh) | 和合本 (CUV) |
| 29 | ચેકીયા | [ચેક (Čeština)](https://github.com/mkoldaev/BibleAndroid/tree/cs) | `cs` | ~10.7 મિલિયન | 1189 / 31 353 | [`cs`](https://github.com/mkoldaev/BibleAndroid/tree/cs) | Bible kralická (BKR) |
| 30 | જર્મની, ઑસ્ટ્રિયા, સ્વિટ્ઝર્લૅન્ડ | [જર્મન (Deutsch)](https://github.com/mkoldaev/BibleAndroid/tree/de) | `de` | ~130 મિલિયન | 1189 / 31 077 | [`de`](https://github.com/mkoldaev/BibleAndroid/tree/de) | Lutherbibel |
| 31 | જાપાન | [જાપાનીઝ (日本語)](https://github.com/mkoldaev/BibleAndroid/tree/jap) | `jap` | ~125 મિલિયન | 1189 / 31 387 | [`jap`](https://github.com/mkoldaev/BibleAndroid/tree/jap) | 口語訳聖書 (Kougo-yaku) |
| 32 | જ્યોર્જિયા | [જ્યોર્જિયન (ქართული)](https://github.com/mkoldaev/BibleAndroid/tree/ka) | `ka` | ~4 મિલિયન | 1191 / 31 319 | [`ka`](https://github.com/mkoldaev/BibleAndroid/tree/ka) | Georgian Patriarchate |
| 33 | ઝિમ્બાબ્વે, મોઝામ્બિક | [શોના (chiShona)](https://github.com/mkoldaev/BibleAndroid/tree/sn) | `sn` | ~14 મિલિયન | 1189 / 31 104 | [`sn`](https://github.com/mkoldaev/BibleAndroid/tree/sn) | Bhaibheri Dzvene (1949) |
| 34 | ડેનમાર્ક, ગ્રીનલેન્ડ | [ડેનિશ (Dansk)](https://github.com/mkoldaev/BibleAndroid/tree/da) | `da` | ~6 મિલિયન | 1189 / 31 375 | [`da`](https://github.com/mkoldaev/BibleAndroid/tree/da) | Dansk Bibel (1931/1933) |
| 35 | તાંઝાનિયા, કેન્યા, યુગાંડા, કોંગો - કિંશાસા | [સ્વાહિલી (Kiswahili)](https://github.com/mkoldaev/BibleAndroid/tree/sw) | `sw` | ~100 મિલિયન | 1189 / 31 052 | [`sw`](https://github.com/mkoldaev/BibleAndroid/tree/sw) | Swahili Union Version (SUV) |
| 36 | તાજીકિસ્તાન | [તાજીક (Тоҷикӣ)](https://github.com/mkoldaev/BibleAndroid/tree/tg) | `tg` | ~10 મિલિયન | 1189 / 31 164 | [`tg`](https://github.com/mkoldaev/BibleAndroid/tree/tg) | Китоби Муқаддас (1992) |
| 37 | તુર્કમેનિસ્તાન | [તુર્કમેન (Türkmençe)](https://github.com/mkoldaev/BibleAndroid/tree/tk) | `tk` | ~7 મિલિયન | 1189 / 30 540 | [`tk`](https://github.com/mkoldaev/BibleAndroid/tree/tk) | Mukaddes Kitap (2016) |
| 38 | તુર્કી, ઇરાક, ઈરાન, સીરિયા | [કુર્દિશ (Kurdî)](https://github.com/mkoldaev/BibleAndroid/tree/ku) | `ku` | ~30 મિલિયન | 1189 / 31 103 | [`ku`](https://github.com/mkoldaev/BibleAndroid/tree/ku) | Kitêba Pîroz |
| 39 | તુર્કી, સાયપ્રસ | [ટર્કિશ (Türkçe)](https://github.com/mkoldaev/BibleAndroid/tree/tr) | `tr` | ~88 મિલિયન | 1189 / 29 688 | [`tr`](https://github.com/mkoldaev/BibleAndroid/tree/tr) | Kutsal Kitap (Yeni Çeviri) |
| 40 | થાઇલેંડ | [થાઈ (ไทย)](https://github.com/mkoldaev/BibleAndroid/tree/th) | `th` | ~61 મિલિયન | 1189 / 31 375 | [`th`](https://github.com/mkoldaev/BibleAndroid/tree/th) | Thai KJV |
| 41 | દક્ષિણ આફ્રિકા, નામિબિયા | [આફ્રિકન્સ (Afrikaans)](https://github.com/mkoldaev/BibleAndroid/tree/af) | `af` | ~17 મિલિયન | 1189 / 31 203 | [`af`](https://github.com/mkoldaev/BibleAndroid/tree/af) | Afrikaans 1933/1953 |
| 42 | દક્ષિણ આફ્રિકા | [ખોસા (isiXhosa)](https://github.com/mkoldaev/BibleAndroid/tree/xh) | `xh` | ~20 મિલિયન | 1189 / 30 698 | [`xh`](https://github.com/mkoldaev/BibleAndroid/tree/xh) | IBhayibhile (1996) |
| 43 | દક્ષિણ આફ્રિકા | [ઝુલુ (isiZulu)](https://github.com/mkoldaev/BibleAndroid/tree/zu) | `zu` | ~28 મિલિયન | 1189 / 31 103 | [`zu`](https://github.com/mkoldaev/BibleAndroid/tree/zu) | IBhayibheli Elingcwele (2020) |
| 44 | દક્ષિણ કોરિયા, ઉત્તર કોરિયા | [કોરિયન (한국어)](https://github.com/mkoldaev/BibleAndroid/tree/ko) | `ko` | ~82 મિલિયન | 1189 / 31 287 | [`ko`](https://github.com/mkoldaev/BibleAndroid/tree/ko) | 개역한글판 (KRV 1961) |
| 45 | નાઇજેરિયા, નાઇજર, ઘાના | [હૌસા (Hausa)](https://github.com/mkoldaev/BibleAndroid/tree/ha) | `ha` | ~75 મિલિયન | 1189 / 31 087 | [`ha`](https://github.com/mkoldaev/BibleAndroid/tree/ha) | Littafi Mai-tsarki (2013) |
| 46 | નાઇજેરિયા | [ઇગ્બો (Igbo)](https://github.com/mkoldaev/BibleAndroid/tree/ig) | `ig` | ~30 મિલિયન | 1189 / 31 103 | [`ig`](https://github.com/mkoldaev/BibleAndroid/tree/ig) | Baịbụl Nsọ (2006) |
| 47 | નાઇજેરિયા, બેનિન, ટોગો | [યોરૂબા (Yorùbá)](https://github.com/mkoldaev/BibleAndroid/tree/yo) | `yo` | ~45 મિલિયન | 1189 / 31 101 | [`yo`](https://github.com/mkoldaev/BibleAndroid/tree/yo) | Bíbélì Mímọ́ (2010) |
| 48 | નેધરલેન્ડ્સ, બેલ્જીયમ, સુરીનામ | [ડચ (Nederlands)](https://github.com/mkoldaev/BibleAndroid/tree/du) | `du` | ~25 મિલિયન | 1189 / 31 352 | [`du`](https://github.com/mkoldaev/BibleAndroid/tree/du) | Statenvertaling |
| 49 | નેપાળ, ભારત, ભૂટાન | [નેપાળી (नेपाली)](https://github.com/mkoldaev/BibleAndroid/tree/ne) | `ne` | ~25 મિલિયન | 1189 / 30 548 | [`ne`](https://github.com/mkoldaev/BibleAndroid/tree/ne) | Nepali Bible (NBS) |
| 50 | નૉર્વે | [નૉર્વેજીયન (Norsk)](https://github.com/mkoldaev/BibleAndroid/tree/no) | `no` | ~5.5 મિલિયન | 1189 / 31 836 | [`no`](https://github.com/mkoldaev/BibleAndroid/tree/no) | Det Norsk Bibelselskap (1930) |
| 51 | ન્યુઝીલેન્ડ | [માઓરી (Te Reo Māori)](https://github.com/mkoldaev/BibleAndroid/tree/mi) | `mi` | ~0.2 મિલિયન | 1189 / 31 102 | [`mi`](https://github.com/mkoldaev/BibleAndroid/tree/mi) | Te Paipera Tapu |
| 52 | પાકિસ્તાન, ભારત | [ઉર્દૂ (اردو)](https://github.com/mkoldaev/BibleAndroid/tree/ur) | `ur` | ~230 મિલિયન | 1189 / 30 679 | [`ur`](https://github.com/mkoldaev/BibleAndroid/tree/ur) | Urdu Revised Version (OV) |
| 53 | પાકિસ્તાન, ભારત | [સિંધી (سنڌي)](https://github.com/mkoldaev/BibleAndroid/tree/sd) | `sd` | ~35 મિલિયન | 1189 / 31 103 | [`sd`](https://github.com/mkoldaev/BibleAndroid/tree/sd) | Sindhi Bible |
| 54 | પાકિસ્તાન, ભારત | [પંજાબી (ਪੰਜਾਬੀ)](https://github.com/mkoldaev/BibleAndroid/tree/pa) | `pa` | ~120 મિલિયન | 1189 / 31 104 | [`pa`](https://github.com/mkoldaev/BibleAndroid/tree/pa) | Punjabi IRV |
| 55 | પેરાગ્વે, આર્જેન્ટીના | [ગુઆરાની (Avañe'ẽ)](https://github.com/mkoldaev/BibleAndroid/tree/gn) | `gn` | ~6.5 મિલિયન | 1189 / 31 101 | [`gn`](https://github.com/mkoldaev/BibleAndroid/tree/gn) | Ñandejára Ñe'ẽ |
| 56 | પેરુ, બોલિવિયા, એક્વાડોર | [ક્વેચુઆ (Runasimi)](https://github.com/mkoldaev/BibleAndroid/tree/qu) | `qu` | ~8 મિલિયન | 1189 / 30 871 | [`qu`](https://github.com/mkoldaev/BibleAndroid/tree/qu) | Diospa Simin Qellqa (2010) |
| 57 | પોલેંડ | [પોલીશ (Polski)](https://github.com/mkoldaev/BibleAndroid/tree/pl) | `pl` | ~40 મિલિયન | 1189 / 62 419 | [`pl`](https://github.com/mkoldaev/BibleAndroid/tree/pl) | Biblia Gdańska (1881) |
| 58 | ફિનલેન્ડ | [ફિનિશ (Suomi)](https://github.com/mkoldaev/BibleAndroid/tree/fi) | `fi` | ~5.5 મિલિયન | 1189 / 31 360 | [`fi`](https://github.com/mkoldaev/BibleAndroid/tree/fi) | Pyhä Raamattu (1933/1938) |
| 59 | ફિલિપિન્સ | [સિબુઆનો (Cebuano)](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | `ceb` | ~25 મિલિયન | 1189 / 31 102 | [`ceb`](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | Ang Biblia (PBS) |
| 60 | ફિલિપિન્સ | [ફિલિપિનો (Tagalog)](https://github.com/mkoldaev/BibleAndroid/tree/tl) | `tl` | ~83 મિલિયન | 1189 / 31 102 | [`tl`](https://github.com/mkoldaev/BibleAndroid/tree/tl) | Ang Dating Biblia (1905) |
| 61 | ફ્રાંસ, બેલ્જીયમ, સ્વિટ્ઝર્લૅન્ડ, કેનેડા | [ફ્રેન્ચ (Français)](https://github.com/mkoldaev/BibleAndroid/tree/fr) | `fr` | ~310 મિલિયન | 1189 / 31 102 | [`fr`](https://github.com/mkoldaev/BibleAndroid/tree/fr) | Louis Segond (1910) |
| 62 | બલ્ગેરિયા | [બલ્ગેરિયન (Български)](https://github.com/mkoldaev/BibleAndroid/tree/bg) | `bg` | ~8 મિલિયન | 1189 / 31 101 | [`bg`](https://github.com/mkoldaev/BibleAndroid/tree/bg) | Българска Библия (1940) |
| 63 | બાંગ્લાદેશ, ભારત | [બાંગ્લા (বাংলা)](https://github.com/mkoldaev/BibleAndroid/tree/bn) | `bn` | ~270 મિલિયન | 1189 / 30 491 | [`bn`](https://github.com/mkoldaev/BibleAndroid/tree/bn) | Bengali ERV |
| 64 | બેલારુસ | [બેલારુશિયન (Беларуская)](https://github.com/mkoldaev/BibleAndroid/tree/be) | `be` | ~6 મિલિયન | 1190 / 31 151 | [`be`](https://github.com/mkoldaev/BibleAndroid/tree/be) | Пераклад Васіля Сёмухі |
| 65 | બોસ્નિયા અને હર્ઝેગોવિના | [બોસ્નિયન (Bosanski)](https://github.com/mkoldaev/BibleAndroid/tree/bs) | `bs` | ~2.5 મિલિયન | 1189 / 31 103 | [`bs`](https://github.com/mkoldaev/BibleAndroid/tree/bs) | Biblija (Bosanski) |
| 66 | બ્રાઝિલ, પોર્ટુગલ, અંગોલા, મોઝામ્બિક | [પોર્ટુગીઝ (Português)](https://github.com/mkoldaev/BibleAndroid/tree/pt) | `pt` | ~265 મિલિયન | 1189 / 31 100 | [`pt`](https://github.com/mkoldaev/BibleAndroid/tree/pt) | João Ferreira de Almeida |
| 67 | મંગોલિયા, ચીન | [મોંગોલિયન (Монгол)](https://github.com/mkoldaev/BibleAndroid/tree/mn) | `mn` | ~6 મિલિયન | 1189 / 31 104 | [`mn`](https://github.com/mkoldaev/BibleAndroid/tree/mn) | Ариун Библи (2013) |
| 68 | મલેશિયા, બ્રુનેઇ, સિંગાપુર | [મલય (Bahasa Melayu)](https://github.com/mkoldaev/BibleAndroid/tree/ms) | `ms` | ~30 મિલિયન | 1189 / 31 074 | [`ms`](https://github.com/mkoldaev/BibleAndroid/tree/ms) | Alkitab Berita Baik (1996) |
| 69 | માલ્ટા | [માલ્ટિઝ (Malti)](https://github.com/mkoldaev/BibleAndroid/tree/mt) | `mt` | ~0.5 મિલિયન | 1191 / 31 416 | [`mt`](https://github.com/mkoldaev/BibleAndroid/tree/mt) | Il-Bibbja (GBM) |
| 70 | મેડાગાસ્કર | [મલાગસી (Malagasy)](https://github.com/mkoldaev/BibleAndroid/tree/mg) | `mg` | ~25 મિલિયન | 1188 / 30 951 | [`mg`](https://github.com/mkoldaev/BibleAndroid/tree/mg) | Ny Baiboly (1865) |
| 71 | મ્યાંમાર (બર્મા) | [બર્મીઝ (မြန်မာဘာသာ)](https://github.com/mkoldaev/BibleAndroid/tree/my) | `my` | ~43 મિલિયન | 1189 / 29 046 | [`my`](https://github.com/mkoldaev/BibleAndroid/tree/my) | Judson Bible (1928) |
| 72 | યુક્રેન | [યુક્રેનિયન (Українська)](https://github.com/mkoldaev/BibleAndroid/tree/uk) | `uk` | ~35 મિલિયન | 1190 / 31 171 | [`uk`](https://github.com/mkoldaev/BibleAndroid/tree/uk) | Переклад Івана Огієнка |
| 73 | યુનાઇટેડ કિંગડમ | [વેલ્શ (Cymraeg)](https://github.com/mkoldaev/BibleAndroid/tree/cy) | `cy` | ~0.9 મિલિયન | 1189 / 30 764 | [`cy`](https://github.com/mkoldaev/BibleAndroid/tree/cy) | Beibl Cymraeg (2015) |
| 74 | યુનાઇટેડ કિંગડમ | [સ્કોટીસ ગેલિક (Gàidhlig)](https://github.com/mkoldaev/BibleAndroid/tree/gd) | `gd` | ~0.1 મિલિયન | 1189 / 31 104 | [`gd`](https://github.com/mkoldaev/BibleAndroid/tree/gd) | Am Bìoball Gàidhlig |
| 75 | યુનાઇટેડ સ્ટેટ્સ, યુનાઇટેડ કિંગડમ, કેનેડા, ઑસ્ટ્રેલિયા | [અંગ્રેજી (English)](https://github.com/mkoldaev/BibleAndroid/tree/en) | `en` | ~1 500 મિલિયન | 1189 / 31 094 | [`en`](https://github.com/mkoldaev/BibleAndroid/tree/en) | King James Version (KJV) |
| 76 | રવાંડા, યુગાંડા, કોંગો - કિંશાસા | [કિન્યારવાન્ડા (Ikinyarwanda)](https://github.com/mkoldaev/BibleAndroid/tree/rw) | `rw` | ~15 મિલિયન | 1189 / 31 145 | [`rw`](https://github.com/mkoldaev/BibleAndroid/tree/rw) | Bibiliya Yera (2001) |
| 77 | રશિયા | [બશ્કીર (Башҡортса)](https://github.com/mkoldaev/BibleAndroid/tree/ba) | `ba` | ~1.2 મિલિયન | 1189 / 30 909 | [`ba`](https://github.com/mkoldaev/BibleAndroid/tree/ba) | Изге Яҙма (2023) |
| 78 | રશિયા | [ચેચન (Нохчийн)](https://github.com/mkoldaev/BibleAndroid/tree/ce) | `ce` | ~1.5 મિલિયન | 1189 / 31 160 | [`ce`](https://github.com/mkoldaev/BibleAndroid/tree/ce) | Делан Йозанаш |
| 79 | રશિયા, બેલારુસ, કઝાકિસ્તાન | [રશિયન (Русский)](https://github.com/mkoldaev/BibleAndroid/tree/ru) | `ru` | ~255 મિલિયન | 1191 / 31 274 | [`ru`](https://github.com/mkoldaev/BibleAndroid/tree/ru) | Синодальный перевод |
| 80 | રશિયા, બેલારુસ, યુક્રેન, સર્બિયા | [ચર્ચ સ્લાવિક (Словѣ́ньскъ)](https://github.com/mkoldaev/BibleAndroid/tree/cu) | `cu` | ધાર્મિક | 1192 / 31 307 | [`cu`](https://github.com/mkoldaev/BibleAndroid/tree/cu) | Елизаветинская Библия (1757) |
| 81 | રશિયા | [તતાર (Татарча)](https://github.com/mkoldaev/BibleAndroid/tree/tt) | `tt` | ~5 મિલિયન | 1189 / 31 078 | [`tt`](https://github.com/mkoldaev/BibleAndroid/tree/tt) | Изге Язма (2015) |
| 82 | રશિયા | [ચૂવાશ (Чӑвашла)](https://github.com/mkoldaev/BibleAndroid/tree/cv) | `cv` | ~1 મિલિયન | 1189 / 31 054 | [`cv`](https://github.com/mkoldaev/BibleAndroid/tree/cv) | Сӑваплӑ Ҫыру |
| 83 | રોમાનિયા, મોલડોવા | [રોમાનિયન (Română)](https://github.com/mkoldaev/BibleAndroid/tree/ro) | `ro` | ~24 મિલિયન | 1189 / 31 375 | [`ro`](https://github.com/mkoldaev/BibleAndroid/tree/ro) | Dumitru Cornilescu |
| 84 | લાઓસ | [લાઓ (ພາສາລາວ)](https://github.com/mkoldaev/BibleAndroid/tree/lo) | `lo` | ~7 મિલિયન | 1189 / 30 468 | [`lo`](https://github.com/mkoldaev/BibleAndroid/tree/lo) | Lao Revised Version (2012) |
| 85 | લાત્વિયા | [લાતવિયન (Latviešu)](https://github.com/mkoldaev/BibleAndroid/tree/lv) | `lv` | ~1.8 મિલિયન | 1188 / 31 146 | [`lv`](https://github.com/mkoldaev/BibleAndroid/tree/lv) | Latviešu Bībele (1965) |
| 86 | લિથુઆનિયા | [લિથુઆનિયન (Lietuvių)](https://github.com/mkoldaev/BibleAndroid/tree/lt) | `lt` | ~3 મિલિયન | 1189 / 31 374 | [`lt`](https://github.com/mkoldaev/BibleAndroid/tree/lt) | Lietuviška Biblija |
| 87 | વિયેતનામ | [વિયેતનામીસ (Tiếng Việt)](https://github.com/mkoldaev/BibleAndroid/tree/vi) | `vi` | ~86 મિલિયન | 1189 / 31 375 | [`vi`](https://github.com/mkoldaev/BibleAndroid/tree/vi) | Bản Truyền Thống (1934) |
| 88 | વેટિકન સિટી | [લેટિન (Latina)](https://github.com/mkoldaev/BibleAndroid/tree/la) | `la` | ધાર્મિક | 1191 / 31 320 | [`la`](https://github.com/mkoldaev/BibleAndroid/tree/la) | Vulgata |
| 89 | શ્રીલંકા | [સિંહાલી (සිංහල)](https://github.com/mkoldaev/BibleAndroid/tree/si) | `si` | ~17 મિલિયન | 1189 / 31 102 | [`si`](https://github.com/mkoldaev/BibleAndroid/tree/si) | Sinhala NRSV |
| 90 | સર્બિયા, મૉન્ટેનેગ્રો, બોસ્નિયા અને હર્ઝેગોવિના | [સર્બિયન (Српски)](https://github.com/mkoldaev/BibleAndroid/tree/sr) | `sr` | ~9 મિલિયન | 1189 / 31 375 | [`sr`](https://github.com/mkoldaev/BibleAndroid/tree/sr) | Даничић–Караџић |
| 91 | સીરિયા, ઇરાક, લેબનોન | [સિરિએક (ܣܘܪܝܝܐ)](https://github.com/mkoldaev/BibleAndroid/tree/syr) | `syr` | ધાર્મિક | 1199 / 33 546 | [`syr`](https://github.com/mkoldaev/BibleAndroid/tree/syr) | Peshitta |
| 92 | સોમાલિયા, ઇથિઓપિયા, જીબૌટી | [સોમાલી (Soomaali)](https://github.com/mkoldaev/BibleAndroid/tree/so) | `so` | ~22 મિલિયન | 1189 / 31 103 | [`so`](https://github.com/mkoldaev/BibleAndroid/tree/so) | Kitaabka Quduuska ah (2018) |
| 93 | સ્પેન, ઍંડોરા | [કતલાન (Català)](https://github.com/mkoldaev/BibleAndroid/tree/ca) | `ca` | ~10 મિલિયન | 1189 / 31 012 | [`ca`](https://github.com/mkoldaev/BibleAndroid/tree/ca) | Bíblia Catalana Interconfessional |
| 94 | સ્પેન, મેક્સિકો, આર્જેન્ટીના, કોલમ્બિયા | [સ્પેનિશ (Español)](https://github.com/mkoldaev/BibleAndroid/tree/es) | `es` | ~560 મિલિયન | 1189 / 31 056 | [`es`](https://github.com/mkoldaev/BibleAndroid/tree/es) | Reina-Valera |
| 95 | સ્પેન, ફ્રાંસ | [બાસ્ક (Euskara)](https://github.com/mkoldaev/BibleAndroid/tree/eu) | `eu` | ~0.8 મિલિયન | 1189 / 30 846 | [`eu`](https://github.com/mkoldaev/BibleAndroid/tree/eu) | Elizen Arteko Biblia (2008) |
| 96 | સ્પેન | [ગેલિશિયન (Galego)](https://github.com/mkoldaev/BibleAndroid/tree/gl) | `gl` | ~2.4 મિલિયન | 1188 / 31 280 | [`gl`](https://github.com/mkoldaev/BibleAndroid/tree/gl) | A Biblia Galega (SEPT) |
| 97 | સ્લોવેકિયા | [સ્લોવૅક (Slovenčina)](https://github.com/mkoldaev/BibleAndroid/tree/sk) | `sk` | ~5.4 મિલિયન | 1197 / 31 711 | [`sk`](https://github.com/mkoldaev/BibleAndroid/tree/sk) | Katolícky preklad SSV |
| 98 | સ્લોવેનિયા | [સ્લોવેનિયન (Slovenščina)](https://github.com/mkoldaev/BibleAndroid/tree/sl) | `sl` | ~2.5 મિલિયન | 1189 / 31 102 | [`sl`](https://github.com/mkoldaev/BibleAndroid/tree/sl) | Slovenski standardni prevod |
| 99 | સ્વીડન, ફિનલેન્ડ | [સ્વીડિશ (Svenska)](https://github.com/mkoldaev/BibleAndroid/tree/sv) | `sv` | ~10.5 મિલિયન | 1189 / 31 424 | [`sv`](https://github.com/mkoldaev/BibleAndroid/tree/sv) | Svenska 1917 |
| 100 | હંગેરી | [હંગેરિયન (Magyar)](https://github.com/mkoldaev/BibleAndroid/tree/hu) | `hu` | ~13 મિલિયન | 1189 / 31 340 | [`hu`](https://github.com/mkoldaev/BibleAndroid/tree/hu) | Károli Gáspár |
| 101 | હૈતિ | [હૈતિઅન ક્રેઓલે (Kreyòl)](https://github.com/mkoldaev/BibleAndroid/tree/ht) | `ht` | ~12 મિલિયન | 1189 / 31 103 | [`ht`](https://github.com/mkoldaev/BibleAndroid/tree/ht) | Bib La (BSA) |
| 102 | ભારત | [મરાઠી (मराठी)](https://github.com/mkoldaev/BibleAndroid/tree/mr) | `mr` | ~95 મિલિયન | 1189 / 30 441 | [`mr`](https://github.com/mkoldaev/BibleAndroid/tree/mr) | Marathi OV (BSI) |
| 103 | ભારત | [હિન્દી (हिन्दी)](https://github.com/mkoldaev/BibleAndroid/tree/hin) | `hin` | ~610 મિલિયન | 1189 / 31 066 | [`hin`](https://github.com/mkoldaev/BibleAndroid/tree/hin) | Hindi OV (BSI) |
| 104 | ભારત | [આસામી (অসমীয়া)](https://github.com/mkoldaev/BibleAndroid/tree/as) | `as` | ~15 મિલિયન | 1189 / 31 093 | [`as`](https://github.com/mkoldaev/BibleAndroid/tree/as) | Assamese OV (BSI) |
| 105 | ભારત | **▶ ગુજરાતી** | `gu` | ~60 મિલિયન | 1189 / 30 928 | [`gu`](https://github.com/mkoldaev/BibleAndroid/tree/gu) | Gujarati OV (BSI) |
| 106 | ભારત | [ઉડિયા (ଓଡ଼ିଆ)](https://github.com/mkoldaev/BibleAndroid/tree/or) | `or` | ~35 મિલિયન | 1189 / 31 102 | [`or`](https://github.com/mkoldaev/BibleAndroid/tree/or) | Odia OV (BSI) |
| 107 | ભારત, શ્રીલંકા, સિંગાપુર | [તમિલ (தமிழ்)](https://github.com/mkoldaev/BibleAndroid/tree/tam) | `tam` | ~85 મિલિયન | 1189 / 31 303 | [`tam`](https://github.com/mkoldaev/BibleAndroid/tree/tam) | Tamil OV (BSI) |
| 108 | ભારત | [તેલુગુ (తెలుగు)](https://github.com/mkoldaev/BibleAndroid/tree/te) | `te` | ~95 મિલિયન | 1189 / 31 100 | [`te`](https://github.com/mkoldaev/BibleAndroid/tree/te) | Telugu OV (BSI) |
| 109 | ભારત | [કન્નડ (ಕನ್ನಡ)](https://github.com/mkoldaev/BibleAndroid/tree/kn) | `kn` | ~55 મિલિયન | 1189 / 31 103 | [`kn`](https://github.com/mkoldaev/BibleAndroid/tree/kn) | Kannada BSI |
| 110 | ભારત | [મલયાલમ (മലയാളം)](https://github.com/mkoldaev/BibleAndroid/tree/ml) | `ml` | ~38 મિલિયન | 1189 / 31 098 | [`ml`](https://github.com/mkoldaev/BibleAndroid/tree/ml) | Satyavedapustakam (1910) |
