# 聖書 (Android) — 日本語 (`jap`)

BibleXMLから構築されたAndroid向けオフライン聖書アプリ（Kotlin + Jetpack Compose + SQLite FTS5）。

- **言語コード**: `jap`
- **Androidパッケージ**: `site.theholybible.japbible`
- **Gitブランチ**: [`jap`](https://github.com/mkoldaev/BibleAndroid/tree/jap)
- **国・地域**: 日本
- **話者数**: ~125 百万人
- **翻訳**: 口語訳聖書 (Kougo-yaku)
- **内容**: **66 書**, **1189 章**, **31 387 節**
- **ウェブサイト**: [theholybible.site](https://theholybible.site)
- **プライバシーポリシー**: [theholybible.site/privacy.html](https://theholybible.site/privacy.html)

## 主な機能

- ミニマルな読書UI：4テーマ（自動、紙 `#FAF8F4`、ライト `#FFFFFF`、ダーク `#141414`）、標準フォント `21 pt`（`14..40 pt`）、Sans-Serif / Serif、しおり、コピー＆共有、正確な読書位置の復元、RTL対応。
- 高速オフライン全文検索（SQLite FTS5 + BM25）：事前構築インデックス（`0 ms`）、完全一致フレーズ、日本語向け `trigram` 検索対応、書巻・聖書区分フィルタ。
- 100%オフライン＆プライバシー保護：`AndroidManifest.xml` の**権限 0**、Android 16（`targetSdk = 36`, `minSdk = 24`）、16 KBページサイズ、Edge-to-edge、AAB対応。

## 読書ジェスチャー

| ジェスチャー | 操作 |
|---|---|
| 1本指で左スワイプ（`←`） | 次の章 |
| 1本指で右スワイプ（`→`） | 前の章 |
| 2本指で左スワイプ（`←`） | 次の書巻 |
| 2本指で右スワイプ（`→`） | 前の書巻 |
| 2本指でピンチアウト / ピンチイン | 文字サイズを拡大 / 縮小（`14..40 pt`） |

## クイックビルド（Android）

JDK 17、Android SDK（`platforms;android-36`, `build-tools;36.0.0`）、`pillow` 入り Python 3 が必要です。

```bash
git clone -b jap --single-branch https://github.com/mkoldaev/BibleAndroid.git
cd BibleAndroid
./gradlew assembleRelease bundleRelease
```

## 世界カバーマップ（110言語）

![世界カバーマップ（110言語）](./world_coverage_110.svg)

## プロジェクト全110言語一覧（国・地域別）

| # | 国・地域 | 言語 | 言語コード | 話者数 | 章 / 節 | ブランチ | 翻訳 |
|---:|---|---|---|---:|---:|---|---|
| 1 | アイスランド | [アイスランド語 (Íslenska)](https://github.com/mkoldaev/BibleAndroid/tree/is) | `is` | ~0.38 百万人 | 1189 / 31 383 | [`is`](https://github.com/mkoldaev/BibleAndroid/tree/is) | Íslenska Biblían (1981) |
| 2 | アイルランド | [アイルランド語 (Gaeilge)](https://github.com/mkoldaev/BibleAndroid/tree/ga) | `ga` | ~1.8 百万人 | 1189 / 31 102 | [`ga`](https://github.com/mkoldaev/BibleAndroid/tree/ga) | An Bíobla Naofa (1817) |
| 3 | アゼルバイジャン | [アゼルバイジャン語 (Azərbaycan)](https://github.com/mkoldaev/BibleAndroid/tree/az) | `az` | ~35 百万人 | 1189 / 31 057 | [`az`](https://github.com/mkoldaev/BibleAndroid/tree/az) | Müqəddəs Kitab |
| 4 | アフガニスタン, パキスタン | [パシュトゥー語 (پښتو)](https://github.com/mkoldaev/BibleAndroid/tree/ps) | `ps` | ~55 百万人 | 1189 / 30 280 | [`ps`](https://github.com/mkoldaev/BibleAndroid/tree/ps) | Pashto Bible (2019) |
| 5 | アメリカ合衆国, イギリス, カナダ, オーストラリア | [英語 (English)](https://github.com/mkoldaev/BibleAndroid/tree/en) | `en` | ~1 500 百万人 | 1189 / 31 094 | [`en`](https://github.com/mkoldaev/BibleAndroid/tree/en) | King James Version (KJV) |
| 6 | アルバニア, コソボ | [アルバニア語 (Shqip)](https://github.com/mkoldaev/BibleAndroid/tree/sq) | `sq` | ~7.5 百万人 | 1189 / 31 375 | [`sq`](https://github.com/mkoldaev/BibleAndroid/tree/sq) | Bibla Shqip |
| 7 | アルメニア | [アルメニア語 (Հայերեն)](https://github.com/mkoldaev/BibleAndroid/tree/hy) | `hy` | ~6 百万人 | 1195 / 31 544 | [`hy`](https://github.com/mkoldaev/BibleAndroid/tree/hy) | Etchmiadzin (1994) |
| 8 | イギリス | [ウェールズ語 (Cymraeg)](https://github.com/mkoldaev/BibleAndroid/tree/cy) | `cy` | ~0.9 百万人 | 1189 / 30 764 | [`cy`](https://github.com/mkoldaev/BibleAndroid/tree/cy) | Beibl Cymraeg (2015) |
| 9 | イギリス | [スコットランド・ゲール語 (Gàidhlig)](https://github.com/mkoldaev/BibleAndroid/tree/gd) | `gd` | ~0.1 百万人 | 1189 / 31 104 | [`gd`](https://github.com/mkoldaev/BibleAndroid/tree/gd) | Am Bìoball Gàidhlig |
| 10 | イスラエル | [ヘブライ語 (עברית)](https://github.com/mkoldaev/BibleAndroid/tree/heb) | `heb` | ~9.5 百万人 | 1189 / 31 102 | [`heb`](https://github.com/mkoldaev/BibleAndroid/tree/heb) | Masoretic OT + NT |
| 11 | イタリア, スイス | [イタリア語 (Italiano)](https://github.com/mkoldaev/BibleAndroid/tree/it) | `it` | ~68 百万人 | 1189 / 31 102 | [`it`](https://github.com/mkoldaev/BibleAndroid/tree/it) | Riveduta / Diodati |
| 12 | イラン, アフガニスタン | [ペルシア語 (فارسی)](https://github.com/mkoldaev/BibleAndroid/tree/fa) | `fa` | ~110 百万人 | 1189 / 31 052 | [`fa`](https://github.com/mkoldaev/BibleAndroid/tree/fa) | Tarjumeh-ye Qadim |
| 13 | インドネシア | [インドネシア語 (Bahasa Indonesia)](https://github.com/mkoldaev/BibleAndroid/tree/id) | `id` | ~200 百万人 | 1189 / 31 172 | [`id`](https://github.com/mkoldaev/BibleAndroid/tree/id) | Alkitab Indonesia (TL) |
| 14 | インドネシア | [ジャワ語 (Basa Jawa)](https://github.com/mkoldaev/BibleAndroid/tree/jv) | `jv` | ~80 百万人 | 1189 / 31 172 | [`jv`](https://github.com/mkoldaev/BibleAndroid/tree/jv) | Kitab Suci (LAI) |
| 15 | インドネシア | [スンダ語 (Basa Sunda)](https://github.com/mkoldaev/BibleAndroid/tree/su) | `su` | ~42 百万人 | 1189 / 30 247 | [`su`](https://github.com/mkoldaev/BibleAndroid/tree/su) | Kitab Suci (LAI) |
| 16 | ウクライナ | [ウクライナ語 (Українська)](https://github.com/mkoldaev/BibleAndroid/tree/uk) | `uk` | ~35 百万人 | 1190 / 31 171 | [`uk`](https://github.com/mkoldaev/BibleAndroid/tree/uk) | Переклад Івана Огієнка |
| 17 | ウズベキスタン, アフガニスタン | [ウズベク語 (Oʻzbekcha)](https://github.com/mkoldaev/BibleAndroid/tree/uz) | `uz` | ~45 百万人 | 1189 / 31 161 | [`uz`](https://github.com/mkoldaev/BibleAndroid/tree/uz) | Muqaddas Kitob (UZB) |
| 18 | エジプト, サウジアラビア, イラク, モロッコ | [アラビア語 (العربية)](https://github.com/mkoldaev/BibleAndroid/tree/ara) | `ara` | ~380 百万人 | 1189 / 31 102 | [`ara`](https://github.com/mkoldaev/BibleAndroid/tree/ara) | Smith & Van Dyke |
| 19 | エストニア | [エストニア語 (Eesti)](https://github.com/mkoldaev/BibleAndroid/tree/et) | `et` | ~1.1 百万人 | 1189 / 31 458 | [`et`](https://github.com/mkoldaev/BibleAndroid/tree/et) | Eesti Piibel (1997) |
| 20 | エチオピア, ケニア | [オロモ語 (Afaan Oromoo)](https://github.com/mkoldaev/BibleAndroid/tree/om) | `om` | ~40 百万人 | 1189 / 31 068 | [`om`](https://github.com/mkoldaev/BibleAndroid/tree/om) | Macaafa Qulqulluu |
| 21 | エチオピア | [アムハラ語 (አማርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/am) | `am` | ~57 百万人 | 1189 / 30 356 | [`am`](https://github.com/mkoldaev/BibleAndroid/tree/am) | Haile Selassie 1962 |
| 22 | エリトリア, エチオピア | [ティグリニア語 (ትግርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/ti) | `ti` | ~9 百万人 | 1189 / 30 740 | [`ti`](https://github.com/mkoldaev/BibleAndroid/tree/ti) | መጽሓፍ ቅዱስ (Tigrinya) |
| 23 | オランダ, ベルギー, スリナム | [オランダ語 (Nederlands)](https://github.com/mkoldaev/BibleAndroid/tree/du) | `du` | ~25 百万人 | 1189 / 31 352 | [`du`](https://github.com/mkoldaev/BibleAndroid/tree/du) | Statenvertaling |
| 24 | カザフスタン | [カザフ語 (Қазақша)](https://github.com/mkoldaev/BibleAndroid/tree/kk) | `kk` | ~16 百万人 | 1189 / 31 062 | [`kk`](https://github.com/mkoldaev/BibleAndroid/tree/kk) | Киелі Кітап |
| 25 | カンボジア | [クメール語 (ភាសាខ្មែរ)](https://github.com/mkoldaev/BibleAndroid/tree/km) | `km` | ~18 百万人 | 1189 / 31 102 | [`km`](https://github.com/mkoldaev/BibleAndroid/tree/km) | Khmer Standard Version (2005) |
| 26 | キルギス | [キルギス語 (Кыргызча)](https://github.com/mkoldaev/BibleAndroid/tree/ky) | `ky` | ~5 百万人 | 1189 / 31 129 | [`ky`](https://github.com/mkoldaev/BibleAndroid/tree/ky) | Ыйык Китеп (2004) |
| 27 | ギリシャ, キプロス | [ギリシャ語 (Ελληνικά)](https://github.com/mkoldaev/BibleAndroid/tree/gr) | `gr` | ~13.5 百万人 | 1189 / 31 102 | [`gr`](https://github.com/mkoldaev/BibleAndroid/tree/gr) | Vamvas |
| 28 | クロアチア, ボスニア・ヘルツェゴビナ | [クロアチア語 (Hrvatski)](https://github.com/mkoldaev/BibleAndroid/tree/hr) | `hr` | ~5.5 百万人 | 1191 / 31 607 | [`hr`](https://github.com/mkoldaev/BibleAndroid/tree/hr) | Biblija (Hrvatski) |
| 29 | コンゴ民主共和国(キンシャサ), コンゴ共和国(ブラザビル) | [リンガラ語 (Lingála)](https://github.com/mkoldaev/BibleAndroid/tree/ln) | `ln` | ~40 百万人 | 1188 / 31 148 | [`ln`](https://github.com/mkoldaev/BibleAndroid/tree/ln) | Biblia Lingala (2020) |
| 30 | シリア, イラク, レバノン | [シリア語 (ܣܘܪܝܝܐ)](https://github.com/mkoldaev/BibleAndroid/tree/syr) | `syr` | 典礼言語 | 1199 / 33 546 | [`syr`](https://github.com/mkoldaev/BibleAndroid/tree/syr) | Peshitta |
| 31 | ジョージア | [ジョージア語 (ქართული)](https://github.com/mkoldaev/BibleAndroid/tree/ka) | `ka` | ~4 百万人 | 1191 / 31 319 | [`ka`](https://github.com/mkoldaev/BibleAndroid/tree/ka) | Georgian Patriarchate |
| 32 | ジンバブエ, モザンビーク | [ショナ語 (chiShona)](https://github.com/mkoldaev/BibleAndroid/tree/sn) | `sn` | ~14 百万人 | 1189 / 31 104 | [`sn`](https://github.com/mkoldaev/BibleAndroid/tree/sn) | Bhaibheri Dzvene (1949) |
| 33 | スウェーデン, フィンランド | [スウェーデン語 (Svenska)](https://github.com/mkoldaev/BibleAndroid/tree/sv) | `sv` | ~10.5 百万人 | 1189 / 31 424 | [`sv`](https://github.com/mkoldaev/BibleAndroid/tree/sv) | Svenska 1917 |
| 34 | スペイン, アンドラ | [カタロニア語 (Català)](https://github.com/mkoldaev/BibleAndroid/tree/ca) | `ca` | ~10 百万人 | 1189 / 31 012 | [`ca`](https://github.com/mkoldaev/BibleAndroid/tree/ca) | Bíblia Catalana Interconfessional |
| 35 | スペイン, メキシコ, アルゼンチン, コロンビア | [スペイン語 (Español)](https://github.com/mkoldaev/BibleAndroid/tree/es) | `es` | ~560 百万人 | 1189 / 31 056 | [`es`](https://github.com/mkoldaev/BibleAndroid/tree/es) | Reina-Valera |
| 36 | スペイン, フランス | [バスク語 (Euskara)](https://github.com/mkoldaev/BibleAndroid/tree/eu) | `eu` | ~0.8 百万人 | 1189 / 30 846 | [`eu`](https://github.com/mkoldaev/BibleAndroid/tree/eu) | Elizen Arteko Biblia (2008) |
| 37 | スペイン | [ガリシア語 (Galego)](https://github.com/mkoldaev/BibleAndroid/tree/gl) | `gl` | ~2.4 百万人 | 1188 / 31 280 | [`gl`](https://github.com/mkoldaev/BibleAndroid/tree/gl) | A Biblia Galega (SEPT) |
| 38 | スリランカ | [シンハラ語 (සිංහල)](https://github.com/mkoldaev/BibleAndroid/tree/si) | `si` | ~17 百万人 | 1189 / 31 102 | [`si`](https://github.com/mkoldaev/BibleAndroid/tree/si) | Sinhala NRSV |
| 39 | スロバキア | [スロバキア語 (Slovenčina)](https://github.com/mkoldaev/BibleAndroid/tree/sk) | `sk` | ~5.4 百万人 | 1197 / 31 711 | [`sk`](https://github.com/mkoldaev/BibleAndroid/tree/sk) | Katolícky preklad SSV |
| 40 | スロベニア | [スロベニア語 (Slovenščina)](https://github.com/mkoldaev/BibleAndroid/tree/sl) | `sl` | ~2.5 百万人 | 1189 / 31 102 | [`sl`](https://github.com/mkoldaev/BibleAndroid/tree/sl) | Slovenski standardni prevod |
| 41 | セルビア, モンテネグロ, ボスニア・ヘルツェゴビナ | [セルビア語 (Српски)](https://github.com/mkoldaev/BibleAndroid/tree/sr) | `sr` | ~9 百万人 | 1189 / 31 375 | [`sr`](https://github.com/mkoldaev/BibleAndroid/tree/sr) | Даничић–Караџић |
| 42 | ソマリア, エチオピア, ジブチ | [ソマリ語 (Soomaali)](https://github.com/mkoldaev/BibleAndroid/tree/so) | `so` | ~22 百万人 | 1189 / 31 103 | [`so`](https://github.com/mkoldaev/BibleAndroid/tree/so) | Kitaabka Quduuska ah (2018) |
| 43 | タイ | [タイ語 (ไทย)](https://github.com/mkoldaev/BibleAndroid/tree/th) | `th` | ~61 百万人 | 1189 / 31 375 | [`th`](https://github.com/mkoldaev/BibleAndroid/tree/th) | Thai KJV |
| 44 | タジキスタン | [タジク語 (Тоҷикӣ)](https://github.com/mkoldaev/BibleAndroid/tree/tg) | `tg` | ~10 百万人 | 1189 / 31 164 | [`tg`](https://github.com/mkoldaev/BibleAndroid/tree/tg) | Китоби Муқаддас (1992) |
| 45 | タンザニア, ケニア, ウガンダ, コンゴ民主共和国(キンシャサ) | [スワヒリ語 (Kiswahili)](https://github.com/mkoldaev/BibleAndroid/tree/sw) | `sw` | ~100 百万人 | 1189 / 31 052 | [`sw`](https://github.com/mkoldaev/BibleAndroid/tree/sw) | Swahili Union Version (SUV) |
| 46 | チェコ | [チェコ語 (Čeština)](https://github.com/mkoldaev/BibleAndroid/tree/cs) | `cs` | ~10.7 百万人 | 1189 / 31 353 | [`cs`](https://github.com/mkoldaev/BibleAndroid/tree/cs) | Bible kralická (BKR) |
| 47 | デンマーク, グリーンランド | [デンマーク語 (Dansk)](https://github.com/mkoldaev/BibleAndroid/tree/da) | `da` | ~6 百万人 | 1189 / 31 375 | [`da`](https://github.com/mkoldaev/BibleAndroid/tree/da) | Dansk Bibel (1931/1933) |
| 48 | トルクメニスタン | [トルクメン語 (Türkmençe)](https://github.com/mkoldaev/BibleAndroid/tree/tk) | `tk` | ~7 百万人 | 1189 / 30 540 | [`tk`](https://github.com/mkoldaev/BibleAndroid/tree/tk) | Mukaddes Kitap (2016) |
| 49 | トルコ, イラク, イラン, シリア | [クルド語 (Kurdî)](https://github.com/mkoldaev/BibleAndroid/tree/ku) | `ku` | ~30 百万人 | 1189 / 31 103 | [`ku`](https://github.com/mkoldaev/BibleAndroid/tree/ku) | Kitêba Pîroz |
| 50 | トルコ, キプロス | [トルコ語 (Türkçe)](https://github.com/mkoldaev/BibleAndroid/tree/tr) | `tr` | ~88 百万人 | 1189 / 29 688 | [`tr`](https://github.com/mkoldaev/BibleAndroid/tree/tr) | Kutsal Kitap (Yeni Çeviri) |
| 51 | ドイツ, オーストリア, スイス | [ドイツ語 (Deutsch)](https://github.com/mkoldaev/BibleAndroid/tree/de) | `de` | ~130 百万人 | 1189 / 31 077 | [`de`](https://github.com/mkoldaev/BibleAndroid/tree/de) | Lutherbibel |
| 52 | ナイジェリア, ニジェール, ガーナ | [ハウサ語 (Hausa)](https://github.com/mkoldaev/BibleAndroid/tree/ha) | `ha` | ~75 百万人 | 1189 / 31 087 | [`ha`](https://github.com/mkoldaev/BibleAndroid/tree/ha) | Littafi Mai-tsarki (2013) |
| 53 | ナイジェリア | [イボ語 (Igbo)](https://github.com/mkoldaev/BibleAndroid/tree/ig) | `ig` | ~30 百万人 | 1189 / 31 103 | [`ig`](https://github.com/mkoldaev/BibleAndroid/tree/ig) | Baịbụl Nsọ (2006) |
| 54 | ナイジェリア, ベナン, トーゴ | [ヨルバ語 (Yorùbá)](https://github.com/mkoldaev/BibleAndroid/tree/yo) | `yo` | ~45 百万人 | 1189 / 31 101 | [`yo`](https://github.com/mkoldaev/BibleAndroid/tree/yo) | Bíbélì Mímọ́ (2010) |
| 55 | ニュージーランド | [マオリ語 (Te Reo Māori)](https://github.com/mkoldaev/BibleAndroid/tree/mi) | `mi` | ~0.2 百万人 | 1189 / 31 102 | [`mi`](https://github.com/mkoldaev/BibleAndroid/tree/mi) | Te Paipera Tapu |
| 56 | ネパール, インド, ブータン | [ネパール語 (नेपाली)](https://github.com/mkoldaev/BibleAndroid/tree/ne) | `ne` | ~25 百万人 | 1189 / 30 548 | [`ne`](https://github.com/mkoldaev/BibleAndroid/tree/ne) | Nepali Bible (NBS) |
| 57 | ノルウェー | [ノルウェー語 (Norsk)](https://github.com/mkoldaev/BibleAndroid/tree/no) | `no` | ~5.5 百万人 | 1189 / 31 836 | [`no`](https://github.com/mkoldaev/BibleAndroid/tree/no) | Det Norsk Bibelselskap (1930) |
| 58 | ハイチ | [ハイチ・クレオール語 (Kreyòl)](https://github.com/mkoldaev/BibleAndroid/tree/ht) | `ht` | ~12 百万人 | 1189 / 31 103 | [`ht`](https://github.com/mkoldaev/BibleAndroid/tree/ht) | Bib La (BSA) |
| 59 | ハンガリー | [ハンガリー語 (Magyar)](https://github.com/mkoldaev/BibleAndroid/tree/hu) | `hu` | ~13 百万人 | 1189 / 31 340 | [`hu`](https://github.com/mkoldaev/BibleAndroid/tree/hu) | Károli Gáspár |
| 60 | バチカン市国 | [ラテン語 (Latina)](https://github.com/mkoldaev/BibleAndroid/tree/la) | `la` | 典礼言語 | 1191 / 31 320 | [`la`](https://github.com/mkoldaev/BibleAndroid/tree/la) | Vulgata |
| 61 | バングラデシュ, インド | [ベンガル語 (বাংলা)](https://github.com/mkoldaev/BibleAndroid/tree/bn) | `bn` | ~270 百万人 | 1189 / 30 491 | [`bn`](https://github.com/mkoldaev/BibleAndroid/tree/bn) | Bengali ERV |
| 62 | パキスタン, インド | [ウルドゥー語 (اردو)](https://github.com/mkoldaev/BibleAndroid/tree/ur) | `ur` | ~230 百万人 | 1189 / 30 679 | [`ur`](https://github.com/mkoldaev/BibleAndroid/tree/ur) | Urdu Revised Version (OV) |
| 63 | パキスタン, インド | [シンド語 (سنڌي)](https://github.com/mkoldaev/BibleAndroid/tree/sd) | `sd` | ~35 百万人 | 1189 / 31 103 | [`sd`](https://github.com/mkoldaev/BibleAndroid/tree/sd) | Sindhi Bible |
| 64 | パキスタン, インド | [パンジャブ語 (ਪੰਜਾਬੀ)](https://github.com/mkoldaev/BibleAndroid/tree/pa) | `pa` | ~120 百万人 | 1189 / 31 104 | [`pa`](https://github.com/mkoldaev/BibleAndroid/tree/pa) | Punjabi IRV |
| 65 | パラグアイ, アルゼンチン | [グアラニー語 (Avañe'ẽ)](https://github.com/mkoldaev/BibleAndroid/tree/gn) | `gn` | ~6.5 百万人 | 1189 / 31 101 | [`gn`](https://github.com/mkoldaev/BibleAndroid/tree/gn) | Ñandejára Ñe'ẽ |
| 66 | フィリピン | [セブアノ語 (Cebuano)](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | `ceb` | ~25 百万人 | 1189 / 31 102 | [`ceb`](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | Ang Biblia (PBS) |
| 67 | フィリピン | [フィリピノ語 (Tagalog)](https://github.com/mkoldaev/BibleAndroid/tree/tl) | `tl` | ~83 百万人 | 1189 / 31 102 | [`tl`](https://github.com/mkoldaev/BibleAndroid/tree/tl) | Ang Dating Biblia (1905) |
| 68 | フィンランド | [フィンランド語 (Suomi)](https://github.com/mkoldaev/BibleAndroid/tree/fi) | `fi` | ~5.5 百万人 | 1189 / 31 360 | [`fi`](https://github.com/mkoldaev/BibleAndroid/tree/fi) | Pyhä Raamattu (1933/1938) |
| 69 | フランス, ベルギー, スイス, カナダ | [フランス語 (Français)](https://github.com/mkoldaev/BibleAndroid/tree/fr) | `fr` | ~310 百万人 | 1189 / 31 102 | [`fr`](https://github.com/mkoldaev/BibleAndroid/tree/fr) | Louis Segond (1910) |
| 70 | ブラジル, ポルトガル, アンゴラ, モザンビーク | [ポルトガル語 (Português)](https://github.com/mkoldaev/BibleAndroid/tree/pt) | `pt` | ~265 百万人 | 1189 / 31 100 | [`pt`](https://github.com/mkoldaev/BibleAndroid/tree/pt) | João Ferreira de Almeida |
| 71 | ブルガリア | [ブルガリア語 (Български)](https://github.com/mkoldaev/BibleAndroid/tree/bg) | `bg` | ~8 百万人 | 1189 / 31 101 | [`bg`](https://github.com/mkoldaev/BibleAndroid/tree/bg) | Българска Библия (1940) |
| 72 | ベトナム | [ベトナム語 (Tiếng Việt)](https://github.com/mkoldaev/BibleAndroid/tree/vi) | `vi` | ~86 百万人 | 1189 / 31 375 | [`vi`](https://github.com/mkoldaev/BibleAndroid/tree/vi) | Bản Truyền Thống (1934) |
| 73 | ベラルーシ | [ベラルーシ語 (Беларуская)](https://github.com/mkoldaev/BibleAndroid/tree/be) | `be` | ~6 百万人 | 1190 / 31 151 | [`be`](https://github.com/mkoldaev/BibleAndroid/tree/be) | Пераклад Васіля Сёмухі |
| 74 | ペルー, ボリビア, エクアドル | [ケチュア語 (Runasimi)](https://github.com/mkoldaev/BibleAndroid/tree/qu) | `qu` | ~8 百万人 | 1189 / 30 871 | [`qu`](https://github.com/mkoldaev/BibleAndroid/tree/qu) | Diospa Simin Qellqa (2010) |
| 75 | ボスニア・ヘルツェゴビナ | [ボスニア語 (Bosanski)](https://github.com/mkoldaev/BibleAndroid/tree/bs) | `bs` | ~2.5 百万人 | 1189 / 31 103 | [`bs`](https://github.com/mkoldaev/BibleAndroid/tree/bs) | Biblija (Bosanski) |
| 76 | ポーランド | [ポーランド語 (Polski)](https://github.com/mkoldaev/BibleAndroid/tree/pl) | `pl` | ~40 百万人 | 1189 / 62 419 | [`pl`](https://github.com/mkoldaev/BibleAndroid/tree/pl) | Biblia Gdańska (1881) |
| 77 | マダガスカル | [マダガスカル語 (Malagasy)](https://github.com/mkoldaev/BibleAndroid/tree/mg) | `mg` | ~25 百万人 | 1188 / 30 951 | [`mg`](https://github.com/mkoldaev/BibleAndroid/tree/mg) | Ny Baiboly (1865) |
| 78 | マルタ | [マルタ語 (Malti)](https://github.com/mkoldaev/BibleAndroid/tree/mt) | `mt` | ~0.5 百万人 | 1191 / 31 416 | [`mt`](https://github.com/mkoldaev/BibleAndroid/tree/mt) | Il-Bibbja (GBM) |
| 79 | マレーシア, ブルネイ, シンガポール | [マレー語 (Bahasa Melayu)](https://github.com/mkoldaev/BibleAndroid/tree/ms) | `ms` | ~30 百万人 | 1189 / 31 074 | [`ms`](https://github.com/mkoldaev/BibleAndroid/tree/ms) | Alkitab Berita Baik (1996) |
| 80 | ミャンマー (ビルマ) | [ミャンマー語 (မြန်မာဘာသာ)](https://github.com/mkoldaev/BibleAndroid/tree/my) | `my` | ~43 百万人 | 1189 / 29 046 | [`my`](https://github.com/mkoldaev/BibleAndroid/tree/my) | Judson Bible (1928) |
| 81 | モンゴル, 中国 | [モンゴル語 (Монгол)](https://github.com/mkoldaev/BibleAndroid/tree/mn) | `mn` | ~6 百万人 | 1189 / 31 104 | [`mn`](https://github.com/mkoldaev/BibleAndroid/tree/mn) | Ариун Библи (2013) |
| 82 | ラオス | [ラオ語 (ພາສາລາວ)](https://github.com/mkoldaev/BibleAndroid/tree/lo) | `lo` | ~7 百万人 | 1189 / 30 468 | [`lo`](https://github.com/mkoldaev/BibleAndroid/tree/lo) | Lao Revised Version (2012) |
| 83 | ラトビア | [ラトビア語 (Latviešu)](https://github.com/mkoldaev/BibleAndroid/tree/lv) | `lv` | ~1.8 百万人 | 1188 / 31 146 | [`lv`](https://github.com/mkoldaev/BibleAndroid/tree/lv) | Latviešu Bībele (1965) |
| 84 | リトアニア | [リトアニア語 (Lietuvių)](https://github.com/mkoldaev/BibleAndroid/tree/lt) | `lt` | ~3 百万人 | 1189 / 31 374 | [`lt`](https://github.com/mkoldaev/BibleAndroid/tree/lt) | Lietuviška Biblija |
| 85 | ルワンダ, ウガンダ, コンゴ民主共和国(キンシャサ) | [キニアルワンダ語 (Ikinyarwanda)](https://github.com/mkoldaev/BibleAndroid/tree/rw) | `rw` | ~15 百万人 | 1189 / 31 145 | [`rw`](https://github.com/mkoldaev/BibleAndroid/tree/rw) | Bibiliya Yera (2001) |
| 86 | ルーマニア, モルドバ | [ルーマニア語 (Română)](https://github.com/mkoldaev/BibleAndroid/tree/ro) | `ro` | ~24 百万人 | 1189 / 31 375 | [`ro`](https://github.com/mkoldaev/BibleAndroid/tree/ro) | Dumitru Cornilescu |
| 87 | ロシア | [バシキール語 (Башҡортса)](https://github.com/mkoldaev/BibleAndroid/tree/ba) | `ba` | ~1.2 百万人 | 1189 / 30 909 | [`ba`](https://github.com/mkoldaev/BibleAndroid/tree/ba) | Изге Яҙма (2023) |
| 88 | ロシア | [チェチェン語 (Нохчийн)](https://github.com/mkoldaev/BibleAndroid/tree/ce) | `ce` | ~1.5 百万人 | 1189 / 31 160 | [`ce`](https://github.com/mkoldaev/BibleAndroid/tree/ce) | Делан Йозанаш |
| 89 | ロシア, ベラルーシ, カザフスタン | [ロシア語 (Русский)](https://github.com/mkoldaev/BibleAndroid/tree/ru) | `ru` | ~255 百万人 | 1191 / 31 274 | [`ru`](https://github.com/mkoldaev/BibleAndroid/tree/ru) | Синодальный перевод |
| 90 | ロシア, ベラルーシ, ウクライナ, セルビア | [教会スラブ語 (Словѣ́ньскъ)](https://github.com/mkoldaev/BibleAndroid/tree/cu) | `cu` | 典礼言語 | 1192 / 31 307 | [`cu`](https://github.com/mkoldaev/BibleAndroid/tree/cu) | Елизаветинская Библия (1757) |
| 91 | ロシア | [タタール語 (Татарча)](https://github.com/mkoldaev/BibleAndroid/tree/tt) | `tt` | ~5 百万人 | 1189 / 31 078 | [`tt`](https://github.com/mkoldaev/BibleAndroid/tree/tt) | Изге Язма (2015) |
| 92 | ロシア | [チュヴァシ語 (Чӑвашла)](https://github.com/mkoldaev/BibleAndroid/tree/cv) | `cv` | ~1 百万人 | 1189 / 31 054 | [`cv`](https://github.com/mkoldaev/BibleAndroid/tree/cv) | Сӑваплӑ Ҫыру |
| 93 | 中国, カザフスタン | [ウイグル語 (ئۇيغۇرچە)](https://github.com/mkoldaev/BibleAndroid/tree/ug) | `ug` | ~13 百万人 | 1189 / 30 779 | [`ug`](https://github.com/mkoldaev/BibleAndroid/tree/ug) | Муқәддәс Китап |
| 94 | 中国, 台湾, シンガポール | [中国語 (中文)](https://github.com/mkoldaev/BibleAndroid/tree/zh) | `zh` | ~1 140 百万人 | 1189 / 31 032 | [`zh`](https://github.com/mkoldaev/BibleAndroid/tree/zh) | 和合本 (CUV) |
| 95 | 北マケドニア | [マケドニア語 (Македонски)](https://github.com/mkoldaev/BibleAndroid/tree/mk) | `mk` | ~2 百万人 | 1189 / 31 373 | [`mk`](https://github.com/mkoldaev/BibleAndroid/tree/mk) | Македонска Библија |
| 96 | 南アフリカ, ナミビア | [アフリカーンス語 (Afrikaans)](https://github.com/mkoldaev/BibleAndroid/tree/af) | `af` | ~17 百万人 | 1189 / 31 203 | [`af`](https://github.com/mkoldaev/BibleAndroid/tree/af) | Afrikaans 1933/1953 |
| 97 | 南アフリカ | [コサ語 (isiXhosa)](https://github.com/mkoldaev/BibleAndroid/tree/xh) | `xh` | ~20 百万人 | 1189 / 30 698 | [`xh`](https://github.com/mkoldaev/BibleAndroid/tree/xh) | IBhayibhile (1996) |
| 98 | 南アフリカ | [ズールー語 (isiZulu)](https://github.com/mkoldaev/BibleAndroid/tree/zu) | `zu` | ~28 百万人 | 1189 / 31 103 | [`zu`](https://github.com/mkoldaev/BibleAndroid/tree/zu) | IBhayibheli Elingcwele (2020) |
| 99 | 国際 | [エスペラント語 (Esperanto)](https://github.com/mkoldaev/BibleAndroid/tree/eo) | `eo` | ~2 百万人 | 1189 / 31 102 | [`eo`](https://github.com/mkoldaev/BibleAndroid/tree/eo) | Londona Biblio (1926) |
| 100 | 日本 | **▶ 日本語** | `jap` | ~125 百万人 | 1189 / 31 387 | [`jap`](https://github.com/mkoldaev/BibleAndroid/tree/jap) | 口語訳聖書 (Kougo-yaku) |
| 101 | 韓国, 北朝鮮 | [韓国語 (한국어)](https://github.com/mkoldaev/BibleAndroid/tree/ko) | `ko` | ~82 百万人 | 1189 / 31 287 | [`ko`](https://github.com/mkoldaev/BibleAndroid/tree/ko) | 개역한글판 (KRV 1961) |
| 102 | インド | [マラーティー語 (मराठी)](https://github.com/mkoldaev/BibleAndroid/tree/mr) | `mr` | ~95 百万人 | 1189 / 30 441 | [`mr`](https://github.com/mkoldaev/BibleAndroid/tree/mr) | Marathi OV (BSI) |
| 103 | インド | [ヒンディー語 (हिन्दी)](https://github.com/mkoldaev/BibleAndroid/tree/hin) | `hin` | ~610 百万人 | 1189 / 31 066 | [`hin`](https://github.com/mkoldaev/BibleAndroid/tree/hin) | Hindi OV (BSI) |
| 104 | インド | [アッサム語 (অসমীয়া)](https://github.com/mkoldaev/BibleAndroid/tree/as) | `as` | ~15 百万人 | 1189 / 31 093 | [`as`](https://github.com/mkoldaev/BibleAndroid/tree/as) | Assamese OV (BSI) |
| 105 | インド | [グジャラート語 (ગુજરાતી)](https://github.com/mkoldaev/BibleAndroid/tree/gu) | `gu` | ~60 百万人 | 1189 / 30 928 | [`gu`](https://github.com/mkoldaev/BibleAndroid/tree/gu) | Gujarati OV (BSI) |
| 106 | インド | [オディア語 (ଓଡ଼ିଆ)](https://github.com/mkoldaev/BibleAndroid/tree/or) | `or` | ~35 百万人 | 1189 / 31 102 | [`or`](https://github.com/mkoldaev/BibleAndroid/tree/or) | Odia OV (BSI) |
| 107 | インド, スリランカ, シンガポール | [タミル語 (தமிழ்)](https://github.com/mkoldaev/BibleAndroid/tree/tam) | `tam` | ~85 百万人 | 1189 / 31 303 | [`tam`](https://github.com/mkoldaev/BibleAndroid/tree/tam) | Tamil OV (BSI) |
| 108 | インド | [テルグ語 (తెలుగు)](https://github.com/mkoldaev/BibleAndroid/tree/te) | `te` | ~95 百万人 | 1189 / 31 100 | [`te`](https://github.com/mkoldaev/BibleAndroid/tree/te) | Telugu OV (BSI) |
| 109 | インド | [カンナダ語 (ಕನ್ನಡ)](https://github.com/mkoldaev/BibleAndroid/tree/kn) | `kn` | ~55 百万人 | 1189 / 31 103 | [`kn`](https://github.com/mkoldaev/BibleAndroid/tree/kn) | Kannada BSI |
| 110 | インド | [マラヤーラム語 (മലയാളം)](https://github.com/mkoldaev/BibleAndroid/tree/ml) | `ml` | ~38 百万人 | 1189 / 31 098 | [`ml`](https://github.com/mkoldaev/BibleAndroid/tree/ml) | Satyavedapustakam (1910) |
