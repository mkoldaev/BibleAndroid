# Kutsal Kitap (Android) — Türkçe (`tr`)

BibleXML tabanlı Android için çevrimdışı Kutsal Kitap uygulaması (Kotlin + Jetpack Compose + SQLite FTS5).

- **Dil kodu**: `tr`
- **Android paketi**: `site.theholybible.trbible`
- **Git dalı**: [`tr`](https://github.com/mkoldaev/BibleAndroid/tree/tr)
- **Ülkeler**: Türkiye, Kıbrıs
- **Konuşanlar**: ~88 milyon
- **Çeviri**: Kutsal Kitap (Yeni Çeviri)
- **İçerik**: **66 kitap**, **1189 bölüm**, **29 688 ayet**
- **Web sitesi**: [theholybible.site](https://theholybible.site)
- **Gizlilik Politikası**: [theholybible.site/privacy.html](https://theholybible.site/privacy.html)

## Temel Özellikler

- Minimalist kitap arayüzü: 4 tema (Otomatik, Kağıt `#FAF8F4`, Açık `#FFFFFF`, Koyu `#141414`), varsayılan yazı tipi `21 pt` (`14..40 pt`), Sans-Serif / Serif, yer imleri, kopyala ve paylaş, okuma konumunu tam kaydetme, RTL desteği.
- Anında çevrimdışı tam metin arama (SQLite FTS5 + BM25): önceden oluşturulmuş dizin (`0 ms`), tam ifadeler, önekler, kitap veya Antlaşmaya göre filtreleme.
- %100 çevrimdışı ve gizli: `AndroidManifest.xml` içinde **0 izin**, Android 16 (`targetSdk = 36`, `minSdk = 24`), 16 KB page size, Edge-to-edge, AAB.

## Okuma Hareketleri

| Hareket | İşlem |
|---|---|
| 1 parmakla sola kaydırma (`←`) | Sonraki bölüm |
| 1 parmakla sağa kaydırma (`→`) | Önceki bölüm |
| 2 parmakla sola kaydırma (`←`) | Sonraki kitap |
| 2 parmakla sağa kaydırma (`→`) | Önceki kitap |
| 2 parmağı açma / birleştirme | Yazı tipi boyutunu büyütme / küçültme (`14..40 pt`) |

## Hızlı Derleme (Android)

JDK 17, Android SDK (`platforms;android-36`, `build-tools;36.0.0`) ve `pillow` ile Python 3 gerekir.

```bash
git clone -b tr --single-branch https://github.com/mkoldaev/BibleAndroid.git
cd BibleAndroid
./gradlew assembleRelease bundleRelease
```

## Dünya kapsama haritası (110 dil)

![Dünya kapsama haritası (110 dil)](./world_coverage_110.svg)

## Projenin tüm 110 dili (ülkelere göre gruplanmış)

| # | Ülke | Dil | Dil kodu | Konuşanlar | Bölümler / Ayetler | Dal | Çeviri |
|---:|---|---|---|---:|---:|---|---|
| 1 | Afganistan, Pakistan | [Peştuca (پښتو)](https://github.com/mkoldaev/BibleAndroid/tree/ps) | `ps` | ~55 milyon | 1189 / 30 280 | [`ps`](https://github.com/mkoldaev/BibleAndroid/tree/ps) | Pashto Bible (2019) |
| 2 | Almanya, Avusturya, İsviçre | [Almanca (Deutsch)](https://github.com/mkoldaev/BibleAndroid/tree/de) | `de` | ~130 milyon | 1189 / 31 077 | [`de`](https://github.com/mkoldaev/BibleAndroid/tree/de) | Lutherbibel |
| 3 | Amerika Birleşik Devletleri, Birleşik Krallık, Kanada, Avustralya | [İngilizce (English)](https://github.com/mkoldaev/BibleAndroid/tree/en) | `en` | ~1 500 milyon | 1189 / 31 094 | [`en`](https://github.com/mkoldaev/BibleAndroid/tree/en) | King James Version (KJV) |
| 4 | Arnavutluk, Kosova | [Arnavutça (Shqip)](https://github.com/mkoldaev/BibleAndroid/tree/sq) | `sq` | ~7.5 milyon | 1189 / 31 375 | [`sq`](https://github.com/mkoldaev/BibleAndroid/tree/sq) | Bibla Shqip |
| 5 | Azerbaycan | [Azerbaycan dili (Azərbaycan)](https://github.com/mkoldaev/BibleAndroid/tree/az) | `az` | ~35 milyon | 1189 / 31 057 | [`az`](https://github.com/mkoldaev/BibleAndroid/tree/az) | Müqəddəs Kitab |
| 6 | Bangladeş, Hindistan | [Bengalce (বাংলা)](https://github.com/mkoldaev/BibleAndroid/tree/bn) | `bn` | ~270 milyon | 1189 / 30 491 | [`bn`](https://github.com/mkoldaev/BibleAndroid/tree/bn) | Bengali ERV |
| 7 | Belarus | [Belarusça (Беларуская)](https://github.com/mkoldaev/BibleAndroid/tree/be) | `be` | ~6 milyon | 1190 / 31 151 | [`be`](https://github.com/mkoldaev/BibleAndroid/tree/be) | Пераклад Васіля Сёмухі |
| 8 | Birleşik Krallık | [Galce (Cymraeg)](https://github.com/mkoldaev/BibleAndroid/tree/cy) | `cy` | ~0.9 milyon | 1189 / 30 764 | [`cy`](https://github.com/mkoldaev/BibleAndroid/tree/cy) | Beibl Cymraeg (2015) |
| 9 | Birleşik Krallık | [İskoç Gaelcesi (Gàidhlig)](https://github.com/mkoldaev/BibleAndroid/tree/gd) | `gd` | ~0.1 milyon | 1189 / 31 104 | [`gd`](https://github.com/mkoldaev/BibleAndroid/tree/gd) | Am Bìoball Gàidhlig |
| 10 | Bosna-Hersek | [Boşnakça (Bosanski)](https://github.com/mkoldaev/BibleAndroid/tree/bs) | `bs` | ~2.5 milyon | 1189 / 31 103 | [`bs`](https://github.com/mkoldaev/BibleAndroid/tree/bs) | Biblija (Bosanski) |
| 11 | Brezilya, Portekiz, Angola, Mozambik | [Portekizce (Português)](https://github.com/mkoldaev/BibleAndroid/tree/pt) | `pt` | ~265 milyon | 1189 / 31 100 | [`pt`](https://github.com/mkoldaev/BibleAndroid/tree/pt) | João Ferreira de Almeida |
| 12 | Bulgaristan | [Bulgarca (Български)](https://github.com/mkoldaev/BibleAndroid/tree/bg) | `bg` | ~8 milyon | 1189 / 31 101 | [`bg`](https://github.com/mkoldaev/BibleAndroid/tree/bg) | Българска Библия (1940) |
| 13 | Danimarka, Grönland | [Danca (Dansk)](https://github.com/mkoldaev/BibleAndroid/tree/da) | `da` | ~6 milyon | 1189 / 31 375 | [`da`](https://github.com/mkoldaev/BibleAndroid/tree/da) | Dansk Bibel (1931/1933) |
| 14 | Endonezya | [Endonezce (Bahasa Indonesia)](https://github.com/mkoldaev/BibleAndroid/tree/id) | `id` | ~200 milyon | 1189 / 31 172 | [`id`](https://github.com/mkoldaev/BibleAndroid/tree/id) | Alkitab Indonesia (TL) |
| 15 | Endonezya | [Cava dili (Basa Jawa)](https://github.com/mkoldaev/BibleAndroid/tree/jv) | `jv` | ~80 milyon | 1189 / 31 172 | [`jv`](https://github.com/mkoldaev/BibleAndroid/tree/jv) | Kitab Suci (LAI) |
| 16 | Endonezya | [Sunda dili (Basa Sunda)](https://github.com/mkoldaev/BibleAndroid/tree/su) | `su` | ~42 milyon | 1189 / 30 247 | [`su`](https://github.com/mkoldaev/BibleAndroid/tree/su) | Kitab Suci (LAI) |
| 17 | Eritre, Etiyopya | [Tigrinya dili (ትግርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/ti) | `ti` | ~9 milyon | 1189 / 30 740 | [`ti`](https://github.com/mkoldaev/BibleAndroid/tree/ti) | መጽሓፍ ቅዱስ (Tigrinya) |
| 18 | Ermenistan | [Ermenice (Հայերեն)](https://github.com/mkoldaev/BibleAndroid/tree/hy) | `hy` | ~6 milyon | 1195 / 31 544 | [`hy`](https://github.com/mkoldaev/BibleAndroid/tree/hy) | Etchmiadzin (1994) |
| 19 | Estonya | [Estonca (Eesti)](https://github.com/mkoldaev/BibleAndroid/tree/et) | `et` | ~1.1 milyon | 1189 / 31 458 | [`et`](https://github.com/mkoldaev/BibleAndroid/tree/et) | Eesti Piibel (1997) |
| 20 | Etiyopya, Kenya | [Oromo dili (Afaan Oromoo)](https://github.com/mkoldaev/BibleAndroid/tree/om) | `om` | ~40 milyon | 1189 / 31 068 | [`om`](https://github.com/mkoldaev/BibleAndroid/tree/om) | Macaafa Qulqulluu |
| 21 | Etiyopya | [Amharca (አማርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/am) | `am` | ~57 milyon | 1189 / 30 356 | [`am`](https://github.com/mkoldaev/BibleAndroid/tree/am) | Haile Selassie 1962 |
| 22 | Filipinler | [Sebuano dili (Cebuano)](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | `ceb` | ~25 milyon | 1189 / 31 102 | [`ceb`](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | Ang Biblia (PBS) |
| 23 | Filipinler | [Filipince (Tagalog)](https://github.com/mkoldaev/BibleAndroid/tree/tl) | `tl` | ~83 milyon | 1189 / 31 102 | [`tl`](https://github.com/mkoldaev/BibleAndroid/tree/tl) | Ang Dating Biblia (1905) |
| 24 | Finlandiya | [Fince (Suomi)](https://github.com/mkoldaev/BibleAndroid/tree/fi) | `fi` | ~5.5 milyon | 1189 / 31 360 | [`fi`](https://github.com/mkoldaev/BibleAndroid/tree/fi) | Pyhä Raamattu (1933/1938) |
| 25 | Fransa, Belçika, İsviçre, Kanada | [Fransızca (Français)](https://github.com/mkoldaev/BibleAndroid/tree/fr) | `fr` | ~310 milyon | 1189 / 31 102 | [`fr`](https://github.com/mkoldaev/BibleAndroid/tree/fr) | Louis Segond (1910) |
| 26 | Güney Afrika, Namibya | [Afrikaanca (Afrikaans)](https://github.com/mkoldaev/BibleAndroid/tree/af) | `af` | ~17 milyon | 1189 / 31 203 | [`af`](https://github.com/mkoldaev/BibleAndroid/tree/af) | Afrikaans 1933/1953 |
| 27 | Güney Afrika | [Zosa dili (isiXhosa)](https://github.com/mkoldaev/BibleAndroid/tree/xh) | `xh` | ~20 milyon | 1189 / 30 698 | [`xh`](https://github.com/mkoldaev/BibleAndroid/tree/xh) | IBhayibhile (1996) |
| 28 | Güney Afrika | [Zuluca (isiZulu)](https://github.com/mkoldaev/BibleAndroid/tree/zu) | `zu` | ~28 milyon | 1189 / 31 103 | [`zu`](https://github.com/mkoldaev/BibleAndroid/tree/zu) | IBhayibheli Elingcwele (2020) |
| 29 | Güney Kore, Kuzey Kore | [Korece (한국어)](https://github.com/mkoldaev/BibleAndroid/tree/ko) | `ko` | ~82 milyon | 1189 / 31 287 | [`ko`](https://github.com/mkoldaev/BibleAndroid/tree/ko) | 개역한글판 (KRV 1961) |
| 30 | Gürcistan | [Gürcüce (ქართული)](https://github.com/mkoldaev/BibleAndroid/tree/ka) | `ka` | ~4 milyon | 1191 / 31 319 | [`ka`](https://github.com/mkoldaev/BibleAndroid/tree/ka) | Georgian Patriarchate |
| 31 | Haiti | [Haiti Kreyolu (Kreyòl)](https://github.com/mkoldaev/BibleAndroid/tree/ht) | `ht` | ~12 milyon | 1189 / 31 103 | [`ht`](https://github.com/mkoldaev/BibleAndroid/tree/ht) | Bib La (BSA) |
| 32 | Hollanda, Belçika, Surinam | [Felemenkçe (Nederlands)](https://github.com/mkoldaev/BibleAndroid/tree/du) | `du` | ~25 milyon | 1189 / 31 352 | [`du`](https://github.com/mkoldaev/BibleAndroid/tree/du) | Statenvertaling |
| 33 | Hırvatistan, Bosna-Hersek | [Hırvatça (Hrvatski)](https://github.com/mkoldaev/BibleAndroid/tree/hr) | `hr` | ~5.5 milyon | 1191 / 31 607 | [`hr`](https://github.com/mkoldaev/BibleAndroid/tree/hr) | Biblija (Hrvatski) |
| 34 | İran, Afganistan | [Farsça (فارسی)](https://github.com/mkoldaev/BibleAndroid/tree/fa) | `fa` | ~110 milyon | 1189 / 31 052 | [`fa`](https://github.com/mkoldaev/BibleAndroid/tree/fa) | Tarjumeh-ye Qadim |
| 35 | İrlanda | [İrlandaca (Gaeilge)](https://github.com/mkoldaev/BibleAndroid/tree/ga) | `ga` | ~1.8 milyon | 1189 / 31 102 | [`ga`](https://github.com/mkoldaev/BibleAndroid/tree/ga) | An Bíobla Naofa (1817) |
| 36 | İspanya, Andorra | [Katalanca (Català)](https://github.com/mkoldaev/BibleAndroid/tree/ca) | `ca` | ~10 milyon | 1189 / 31 012 | [`ca`](https://github.com/mkoldaev/BibleAndroid/tree/ca) | Bíblia Catalana Interconfessional |
| 37 | İspanya, Meksika, Arjantin, Kolombiya | [İspanyolca (Español)](https://github.com/mkoldaev/BibleAndroid/tree/es) | `es` | ~560 milyon | 1189 / 31 056 | [`es`](https://github.com/mkoldaev/BibleAndroid/tree/es) | Reina-Valera |
| 38 | İspanya, Fransa | [Baskça (Euskara)](https://github.com/mkoldaev/BibleAndroid/tree/eu) | `eu` | ~0.8 milyon | 1189 / 30 846 | [`eu`](https://github.com/mkoldaev/BibleAndroid/tree/eu) | Elizen Arteko Biblia (2008) |
| 39 | İspanya | [Galiçyaca (Galego)](https://github.com/mkoldaev/BibleAndroid/tree/gl) | `gl` | ~2.4 milyon | 1188 / 31 280 | [`gl`](https://github.com/mkoldaev/BibleAndroid/tree/gl) | A Biblia Galega (SEPT) |
| 40 | İsrail | [İbranice (עברית)](https://github.com/mkoldaev/BibleAndroid/tree/heb) | `heb` | ~9.5 milyon | 1189 / 31 102 | [`heb`](https://github.com/mkoldaev/BibleAndroid/tree/heb) | Masoretic OT + NT |
| 41 | İsveç, Finlandiya | [İsveççe (Svenska)](https://github.com/mkoldaev/BibleAndroid/tree/sv) | `sv` | ~10.5 milyon | 1189 / 31 424 | [`sv`](https://github.com/mkoldaev/BibleAndroid/tree/sv) | Svenska 1917 |
| 42 | İtalya, İsviçre | [İtalyanca (Italiano)](https://github.com/mkoldaev/BibleAndroid/tree/it) | `it` | ~68 milyon | 1189 / 31 102 | [`it`](https://github.com/mkoldaev/BibleAndroid/tree/it) | Riveduta / Diodati |
| 43 | İzlanda | [İzlandaca (Íslenska)](https://github.com/mkoldaev/BibleAndroid/tree/is) | `is` | ~0.38 milyon | 1189 / 31 383 | [`is`](https://github.com/mkoldaev/BibleAndroid/tree/is) | Íslenska Biblían (1981) |
| 44 | Japonya | [Japonca (日本語)](https://github.com/mkoldaev/BibleAndroid/tree/jap) | `jap` | ~125 milyon | 1189 / 31 387 | [`jap`](https://github.com/mkoldaev/BibleAndroid/tree/jap) | 口語訳聖書 (Kougo-yaku) |
| 45 | Kamboçya | [Khmer dili (ភាសាខ្មែរ)](https://github.com/mkoldaev/BibleAndroid/tree/km) | `km` | ~18 milyon | 1189 / 31 102 | [`km`](https://github.com/mkoldaev/BibleAndroid/tree/km) | Khmer Standard Version (2005) |
| 46 | Kazakistan | [Kazakça (Қазақша)](https://github.com/mkoldaev/BibleAndroid/tree/kk) | `kk` | ~16 milyon | 1189 / 31 062 | [`kk`](https://github.com/mkoldaev/BibleAndroid/tree/kk) | Киелі Кітап |
| 47 | Kongo - Kinşasa, Kongo - Brazavil | [Lingala (Lingála)](https://github.com/mkoldaev/BibleAndroid/tree/ln) | `ln` | ~40 milyon | 1188 / 31 148 | [`ln`](https://github.com/mkoldaev/BibleAndroid/tree/ln) | Biblia Lingala (2020) |
| 48 | Kuzey Makedonya | [Makedonca (Македонски)](https://github.com/mkoldaev/BibleAndroid/tree/mk) | `mk` | ~2 milyon | 1189 / 31 373 | [`mk`](https://github.com/mkoldaev/BibleAndroid/tree/mk) | Македонска Библија |
| 49 | Kırgızistan | [Kırgızca (Кыргызча)](https://github.com/mkoldaev/BibleAndroid/tree/ky) | `ky` | ~5 milyon | 1189 / 31 129 | [`ky`](https://github.com/mkoldaev/BibleAndroid/tree/ky) | Ыйык Китеп (2004) |
| 50 | Laos | [Lao dili (ພາສາລາວ)](https://github.com/mkoldaev/BibleAndroid/tree/lo) | `lo` | ~7 milyon | 1189 / 30 468 | [`lo`](https://github.com/mkoldaev/BibleAndroid/tree/lo) | Lao Revised Version (2012) |
| 51 | Letonya | [Letonca (Latviešu)](https://github.com/mkoldaev/BibleAndroid/tree/lv) | `lv` | ~1.8 milyon | 1188 / 31 146 | [`lv`](https://github.com/mkoldaev/BibleAndroid/tree/lv) | Latviešu Bībele (1965) |
| 52 | Litvanya | [Litvanca (Lietuvių)](https://github.com/mkoldaev/BibleAndroid/tree/lt) | `lt` | ~3 milyon | 1189 / 31 374 | [`lt`](https://github.com/mkoldaev/BibleAndroid/tree/lt) | Lietuviška Biblija |
| 53 | Macaristan | [Macarca (Magyar)](https://github.com/mkoldaev/BibleAndroid/tree/hu) | `hu` | ~13 milyon | 1189 / 31 340 | [`hu`](https://github.com/mkoldaev/BibleAndroid/tree/hu) | Károli Gáspár |
| 54 | Madagaskar | [Malgaşça (Malagasy)](https://github.com/mkoldaev/BibleAndroid/tree/mg) | `mg` | ~25 milyon | 1188 / 30 951 | [`mg`](https://github.com/mkoldaev/BibleAndroid/tree/mg) | Ny Baiboly (1865) |
| 55 | Malezya, Brunei, Singapur | [Malayca (Bahasa Melayu)](https://github.com/mkoldaev/BibleAndroid/tree/ms) | `ms` | ~30 milyon | 1189 / 31 074 | [`ms`](https://github.com/mkoldaev/BibleAndroid/tree/ms) | Alkitab Berita Baik (1996) |
| 56 | Malta | [Maltaca (Malti)](https://github.com/mkoldaev/BibleAndroid/tree/mt) | `mt` | ~0.5 milyon | 1191 / 31 416 | [`mt`](https://github.com/mkoldaev/BibleAndroid/tree/mt) | Il-Bibbja (GBM) |
| 57 | Moğolistan, Çin | [Moğolca (Монгол)](https://github.com/mkoldaev/BibleAndroid/tree/mn) | `mn` | ~6 milyon | 1189 / 31 104 | [`mn`](https://github.com/mkoldaev/BibleAndroid/tree/mn) | Ариун Библи (2013) |
| 58 | Myanmar (Burma) | [Birman dili (မြန်မာဘာသာ)](https://github.com/mkoldaev/BibleAndroid/tree/my) | `my` | ~43 milyon | 1189 / 29 046 | [`my`](https://github.com/mkoldaev/BibleAndroid/tree/my) | Judson Bible (1928) |
| 59 | Mısır, Suudi Arabistan, Irak, Fas | [Arapça (العربية)](https://github.com/mkoldaev/BibleAndroid/tree/ara) | `ara` | ~380 milyon | 1189 / 31 102 | [`ara`](https://github.com/mkoldaev/BibleAndroid/tree/ara) | Smith & Van Dyke |
| 60 | Nepal, Hindistan, Butan | [Nepalce (नेपाली)](https://github.com/mkoldaev/BibleAndroid/tree/ne) | `ne` | ~25 milyon | 1189 / 30 548 | [`ne`](https://github.com/mkoldaev/BibleAndroid/tree/ne) | Nepali Bible (NBS) |
| 61 | Nijerya, Nijer, Gana | [Hausa dili (Hausa)](https://github.com/mkoldaev/BibleAndroid/tree/ha) | `ha` | ~75 milyon | 1189 / 31 087 | [`ha`](https://github.com/mkoldaev/BibleAndroid/tree/ha) | Littafi Mai-tsarki (2013) |
| 62 | Nijerya | [İbo dili (Igbo)](https://github.com/mkoldaev/BibleAndroid/tree/ig) | `ig` | ~30 milyon | 1189 / 31 103 | [`ig`](https://github.com/mkoldaev/BibleAndroid/tree/ig) | Baịbụl Nsọ (2006) |
| 63 | Nijerya, Benin, Togo | [Yorubaca (Yorùbá)](https://github.com/mkoldaev/BibleAndroid/tree/yo) | `yo` | ~45 milyon | 1189 / 31 101 | [`yo`](https://github.com/mkoldaev/BibleAndroid/tree/yo) | Bíbélì Mímọ́ (2010) |
| 64 | Norveç | [Norveççe (Norsk)](https://github.com/mkoldaev/BibleAndroid/tree/no) | `no` | ~5.5 milyon | 1189 / 31 836 | [`no`](https://github.com/mkoldaev/BibleAndroid/tree/no) | Det Norsk Bibelselskap (1930) |
| 65 | Pakistan, Hindistan | [Urduca (اردو)](https://github.com/mkoldaev/BibleAndroid/tree/ur) | `ur` | ~230 milyon | 1189 / 30 679 | [`ur`](https://github.com/mkoldaev/BibleAndroid/tree/ur) | Urdu Revised Version (OV) |
| 66 | Pakistan, Hindistan | [Sindhi dili (سنڌي)](https://github.com/mkoldaev/BibleAndroid/tree/sd) | `sd` | ~35 milyon | 1189 / 31 103 | [`sd`](https://github.com/mkoldaev/BibleAndroid/tree/sd) | Sindhi Bible |
| 67 | Pakistan, Hindistan | [Pencapça (ਪੰਜਾਬੀ)](https://github.com/mkoldaev/BibleAndroid/tree/pa) | `pa` | ~120 milyon | 1189 / 31 104 | [`pa`](https://github.com/mkoldaev/BibleAndroid/tree/pa) | Punjabi IRV |
| 68 | Paraguay, Arjantin | [Guarani dili (Avañe'ẽ)](https://github.com/mkoldaev/BibleAndroid/tree/gn) | `gn` | ~6.5 milyon | 1189 / 31 101 | [`gn`](https://github.com/mkoldaev/BibleAndroid/tree/gn) | Ñandejára Ñe'ẽ |
| 69 | Peru, Bolivya, Ekvador | [Keçuva dili (Runasimi)](https://github.com/mkoldaev/BibleAndroid/tree/qu) | `qu` | ~8 milyon | 1189 / 30 871 | [`qu`](https://github.com/mkoldaev/BibleAndroid/tree/qu) | Diospa Simin Qellqa (2010) |
| 70 | Polonya | [Lehçe (Polski)](https://github.com/mkoldaev/BibleAndroid/tree/pl) | `pl` | ~40 milyon | 1189 / 62 419 | [`pl`](https://github.com/mkoldaev/BibleAndroid/tree/pl) | Biblia Gdańska (1881) |
| 71 | Romanya, Moldova | [Rumence (Română)](https://github.com/mkoldaev/BibleAndroid/tree/ro) | `ro` | ~24 milyon | 1189 / 31 375 | [`ro`](https://github.com/mkoldaev/BibleAndroid/tree/ro) | Dumitru Cornilescu |
| 72 | Ruanda, Uganda, Kongo - Kinşasa | [Kinyarwanda (Ikinyarwanda)](https://github.com/mkoldaev/BibleAndroid/tree/rw) | `rw` | ~15 milyon | 1189 / 31 145 | [`rw`](https://github.com/mkoldaev/BibleAndroid/tree/rw) | Bibiliya Yera (2001) |
| 73 | Rusya | [Başkırtça (Башҡортса)](https://github.com/mkoldaev/BibleAndroid/tree/ba) | `ba` | ~1.2 milyon | 1189 / 30 909 | [`ba`](https://github.com/mkoldaev/BibleAndroid/tree/ba) | Изге Яҙма (2023) |
| 74 | Rusya | [Çeçence (Нохчийн)](https://github.com/mkoldaev/BibleAndroid/tree/ce) | `ce` | ~1.5 milyon | 1189 / 31 160 | [`ce`](https://github.com/mkoldaev/BibleAndroid/tree/ce) | Делан Йозанаш |
| 75 | Rusya, Belarus, Kazakistan | [Rusça (Русский)](https://github.com/mkoldaev/BibleAndroid/tree/ru) | `ru` | ~255 milyon | 1191 / 31 274 | [`ru`](https://github.com/mkoldaev/BibleAndroid/tree/ru) | Синодальный перевод |
| 76 | Rusya, Belarus, Ukrayna, Sırbistan | [Kilise Slavcası (Словѣ́ньскъ)](https://github.com/mkoldaev/BibleAndroid/tree/cu) | `cu` | litürjik | 1192 / 31 307 | [`cu`](https://github.com/mkoldaev/BibleAndroid/tree/cu) | Елизаветинская Библия (1757) |
| 77 | Rusya | [Tatarca (Татарча)](https://github.com/mkoldaev/BibleAndroid/tree/tt) | `tt` | ~5 milyon | 1189 / 31 078 | [`tt`](https://github.com/mkoldaev/BibleAndroid/tree/tt) | Изге Язма (2015) |
| 78 | Rusya | [Çuvaşça (Чӑвашла)](https://github.com/mkoldaev/BibleAndroid/tree/cv) | `cv` | ~1 milyon | 1189 / 31 054 | [`cv`](https://github.com/mkoldaev/BibleAndroid/tree/cv) | Сӑваплӑ Ҫыру |
| 79 | Slovakya | [Slovakça (Slovenčina)](https://github.com/mkoldaev/BibleAndroid/tree/sk) | `sk` | ~5.4 milyon | 1197 / 31 711 | [`sk`](https://github.com/mkoldaev/BibleAndroid/tree/sk) | Katolícky preklad SSV |
| 80 | Slovenya | [Slovence (Slovenščina)](https://github.com/mkoldaev/BibleAndroid/tree/sl) | `sl` | ~2.5 milyon | 1189 / 31 102 | [`sl`](https://github.com/mkoldaev/BibleAndroid/tree/sl) | Slovenski standardni prevod |
| 81 | Somali, Etiyopya, Cibuti | [Somalice (Soomaali)](https://github.com/mkoldaev/BibleAndroid/tree/so) | `so` | ~22 milyon | 1189 / 31 103 | [`so`](https://github.com/mkoldaev/BibleAndroid/tree/so) | Kitaabka Quduuska ah (2018) |
| 82 | Sri Lanka | [Sinhali dili (සිංහල)](https://github.com/mkoldaev/BibleAndroid/tree/si) | `si` | ~17 milyon | 1189 / 31 102 | [`si`](https://github.com/mkoldaev/BibleAndroid/tree/si) | Sinhala NRSV |
| 83 | Suriye, Irak, Lübnan | [Süryanice (ܣܘܪܝܝܐ)](https://github.com/mkoldaev/BibleAndroid/tree/syr) | `syr` | litürjik | 1199 / 33 546 | [`syr`](https://github.com/mkoldaev/BibleAndroid/tree/syr) | Peshitta |
| 84 | Sırbistan, Karadağ, Bosna-Hersek | [Sırpça (Српски)](https://github.com/mkoldaev/BibleAndroid/tree/sr) | `sr` | ~9 milyon | 1189 / 31 375 | [`sr`](https://github.com/mkoldaev/BibleAndroid/tree/sr) | Даничић–Караџић |
| 85 | Tacikistan | [Tacikçe (Тоҷикӣ)](https://github.com/mkoldaev/BibleAndroid/tree/tg) | `tg` | ~10 milyon | 1189 / 31 164 | [`tg`](https://github.com/mkoldaev/BibleAndroid/tree/tg) | Китоби Муқаддас (1992) |
| 86 | Tanzanya, Kenya, Uganda, Kongo - Kinşasa | [Svahili dili (Kiswahili)](https://github.com/mkoldaev/BibleAndroid/tree/sw) | `sw` | ~100 milyon | 1189 / 31 052 | [`sw`](https://github.com/mkoldaev/BibleAndroid/tree/sw) | Swahili Union Version (SUV) |
| 87 | Tayland | [Tayca (ไทย)](https://github.com/mkoldaev/BibleAndroid/tree/th) | `th` | ~61 milyon | 1189 / 31 375 | [`th`](https://github.com/mkoldaev/BibleAndroid/tree/th) | Thai KJV |
| 88 | Türkiye, Irak, İran, Suriye | [Kürtçe (Kurdî)](https://github.com/mkoldaev/BibleAndroid/tree/ku) | `ku` | ~30 milyon | 1189 / 31 103 | [`ku`](https://github.com/mkoldaev/BibleAndroid/tree/ku) | Kitêba Pîroz |
| 89 | Türkiye, Kıbrıs | **▶ Türkçe** | `tr` | ~88 milyon | 1189 / 29 688 | [`tr`](https://github.com/mkoldaev/BibleAndroid/tree/tr) | Kutsal Kitap (Yeni Çeviri) |
| 90 | Türkmenistan | [Türkmence (Türkmençe)](https://github.com/mkoldaev/BibleAndroid/tree/tk) | `tk` | ~7 milyon | 1189 / 30 540 | [`tk`](https://github.com/mkoldaev/BibleAndroid/tree/tk) | Mukaddes Kitap (2016) |
| 91 | Ukrayna | [Ukraynaca (Українська)](https://github.com/mkoldaev/BibleAndroid/tree/uk) | `uk` | ~35 milyon | 1190 / 31 171 | [`uk`](https://github.com/mkoldaev/BibleAndroid/tree/uk) | Переклад Івана Огієнка |
| 92 | Uluslararası | [Esperanto](https://github.com/mkoldaev/BibleAndroid/tree/eo) | `eo` | ~2 milyon | 1189 / 31 102 | [`eo`](https://github.com/mkoldaev/BibleAndroid/tree/eo) | Londona Biblio (1926) |
| 93 | Vatikan | [Latince (Latina)](https://github.com/mkoldaev/BibleAndroid/tree/la) | `la` | litürjik | 1191 / 31 320 | [`la`](https://github.com/mkoldaev/BibleAndroid/tree/la) | Vulgata |
| 94 | Vietnam | [Vietnamca (Tiếng Việt)](https://github.com/mkoldaev/BibleAndroid/tree/vi) | `vi` | ~86 milyon | 1189 / 31 375 | [`vi`](https://github.com/mkoldaev/BibleAndroid/tree/vi) | Bản Truyền Thống (1934) |
| 95 | Yeni Zelanda | [Maori dili (Te Reo Māori)](https://github.com/mkoldaev/BibleAndroid/tree/mi) | `mi` | ~0.2 milyon | 1189 / 31 102 | [`mi`](https://github.com/mkoldaev/BibleAndroid/tree/mi) | Te Paipera Tapu |
| 96 | Yunanistan, Kıbrıs | [Yunanca (Ελληνικά)](https://github.com/mkoldaev/BibleAndroid/tree/gr) | `gr` | ~13.5 milyon | 1189 / 31 102 | [`gr`](https://github.com/mkoldaev/BibleAndroid/tree/gr) | Vamvas |
| 97 | Zimbabve, Mozambik | [Şona dili (chiShona)](https://github.com/mkoldaev/BibleAndroid/tree/sn) | `sn` | ~14 milyon | 1189 / 31 104 | [`sn`](https://github.com/mkoldaev/BibleAndroid/tree/sn) | Bhaibheri Dzvene (1949) |
| 98 | Çekya | [Çekçe (Čeština)](https://github.com/mkoldaev/BibleAndroid/tree/cs) | `cs` | ~10.7 milyon | 1189 / 31 353 | [`cs`](https://github.com/mkoldaev/BibleAndroid/tree/cs) | Bible kralická (BKR) |
| 99 | Çin, Kazakistan | [Uygurca (ئۇيغۇرچە)](https://github.com/mkoldaev/BibleAndroid/tree/ug) | `ug` | ~13 milyon | 1189 / 30 779 | [`ug`](https://github.com/mkoldaev/BibleAndroid/tree/ug) | Муқәддәс Китап |
| 100 | Çin, Tayvan, Singapur | [Çince (中文)](https://github.com/mkoldaev/BibleAndroid/tree/zh) | `zh` | ~1 140 milyon | 1189 / 31 032 | [`zh`](https://github.com/mkoldaev/BibleAndroid/tree/zh) | 和合本 (CUV) |
| 101 | Özbekistan, Afganistan | [Özbekçe (Oʻzbekcha)](https://github.com/mkoldaev/BibleAndroid/tree/uz) | `uz` | ~45 milyon | 1189 / 31 161 | [`uz`](https://github.com/mkoldaev/BibleAndroid/tree/uz) | Muqaddas Kitob (UZB) |
| 102 | Hindistan | [Marathi dili (मराठी)](https://github.com/mkoldaev/BibleAndroid/tree/mr) | `mr` | ~95 milyon | 1189 / 30 441 | [`mr`](https://github.com/mkoldaev/BibleAndroid/tree/mr) | Marathi OV (BSI) |
| 103 | Hindistan | [Hintçe (हिन्दी)](https://github.com/mkoldaev/BibleAndroid/tree/hin) | `hin` | ~610 milyon | 1189 / 31 066 | [`hin`](https://github.com/mkoldaev/BibleAndroid/tree/hin) | Hindi OV (BSI) |
| 104 | Hindistan | [Assamca (অসমীয়া)](https://github.com/mkoldaev/BibleAndroid/tree/as) | `as` | ~15 milyon | 1189 / 31 093 | [`as`](https://github.com/mkoldaev/BibleAndroid/tree/as) | Assamese OV (BSI) |
| 105 | Hindistan | [Güceratça (ગુજરાતી)](https://github.com/mkoldaev/BibleAndroid/tree/gu) | `gu` | ~60 milyon | 1189 / 30 928 | [`gu`](https://github.com/mkoldaev/BibleAndroid/tree/gu) | Gujarati OV (BSI) |
| 106 | Hindistan | [Oriya dili (ଓଡ଼ିଆ)](https://github.com/mkoldaev/BibleAndroid/tree/or) | `or` | ~35 milyon | 1189 / 31 102 | [`or`](https://github.com/mkoldaev/BibleAndroid/tree/or) | Odia OV (BSI) |
| 107 | Hindistan, Sri Lanka, Singapur | [Tamilce (தமிழ்)](https://github.com/mkoldaev/BibleAndroid/tree/tam) | `tam` | ~85 milyon | 1189 / 31 303 | [`tam`](https://github.com/mkoldaev/BibleAndroid/tree/tam) | Tamil OV (BSI) |
| 108 | Hindistan | [Telugu dili (తెలుగు)](https://github.com/mkoldaev/BibleAndroid/tree/te) | `te` | ~95 milyon | 1189 / 31 100 | [`te`](https://github.com/mkoldaev/BibleAndroid/tree/te) | Telugu OV (BSI) |
| 109 | Hindistan | [Kannada dili (ಕನ್ನಡ)](https://github.com/mkoldaev/BibleAndroid/tree/kn) | `kn` | ~55 milyon | 1189 / 31 103 | [`kn`](https://github.com/mkoldaev/BibleAndroid/tree/kn) | Kannada BSI |
| 110 | Hindistan | [Malayalam dili (മലയാളം)](https://github.com/mkoldaev/BibleAndroid/tree/ml) | `ml` | ~38 milyon | 1189 / 31 098 | [`ml`](https://github.com/mkoldaev/BibleAndroid/tree/ml) | Satyavedapustakam (1910) |
