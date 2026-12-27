# 圣经 (Android) — 中文 (`zh`)

基于 BibleXML 构建的 Android 离线圣经应用（Kotlin + Jetpack Compose + SQLite FTS5）。

- **语言代码**: `zh`
- **Android 包名**: `site.theholybible.zhbible`
- **Git 分支**: [`zh`](https://github.com/mkoldaev/BibleAndroid/tree/zh)
- **国家/地区**: 中国, 台湾, 新加坡
- **使用人数**: ~1 140 百万
- **译本**: 和合本 (CUV)
- **内容**: **66 卷**, **1189 章**, **31 032 节**
- **官方网站**: [theholybible.site](https://theholybible.site)
- **隐私政策**: [theholybible.site/privacy.html](https://theholybible.site/privacy.html)

## 核心特性

- 极简书卷阅读界面：4 种主题（自动、纸张 `#FAF8F4`、浅色 `#FFFFFF`、深色 `#141414`），默认字号 `21 pt`（`14..40 pt`），无衬线 / 衬线字体，书签、复制与分享，精确记忆阅读位置，支持 RTL。
- 离线即时全文搜索（SQLite FTS5 + BM25）：预构建索引（`0 ms` 启动），精确短语匹配，针对中文的 `trigram` 分词支持，按书卷或新旧约筛选。
- 100% 离线与隐私保护：`AndroidManifest.xml` 中 **0 项权限**，Android 16（`targetSdk = 36`, `minSdk = 24`），16 KB 页大小，Edge-to-edge，AAB。

## 阅读手势

| 手势 | 操作 |
|---|---|
| 单指向左滑动（`←`） | 下一章 |
| 单指向右滑动（`→`） | 上一章 |
| 双指向左滑动（`←`） | 下一卷 |
| 双指向右滑动（`→`） | 上一卷 |
| 双指张开 / 捏合 | 放大 / 缩小字体（`14..40 pt`） |

## 快速构建（Android）

需要 JDK 17、Android SDK（`platforms;android-36`, `build-tools;36.0.0`）以及安装 `pillow` 的 Python 3。

```bash
git clone -b zh --single-branch https://github.com/mkoldaev/BibleAndroid.git
cd BibleAndroid
./gradlew assembleRelease bundleRelease
```

## 世界语言覆盖地图（110种语言）

![世界语言覆盖地图（110种语言）](./world_coverage_110.svg)

## 项目全部110种语言（按国家/地区分组）

| # | 国家/地区 | 语言 | 语言代码 | 使用人数 | 章 / 节 | 分支 | 译本 |
|---:|---|---|---|---:|---:|---|---|
| 1 | 中国, 哈萨克斯坦 | [维吾尔语 (ئۇيغۇرچە)](https://github.com/mkoldaev/BibleAndroid/tree/ug) | `ug` | ~13 百万 | 1189 / 30 779 | [`ug`](https://github.com/mkoldaev/BibleAndroid/tree/ug) | Муқәддәс Китап |
| 2 | 中国, 台湾, 新加坡 | **▶ 中文** | `zh` | ~1 140 百万 | 1189 / 31 032 | [`zh`](https://github.com/mkoldaev/BibleAndroid/tree/zh) | 和合本 (CUV) |
| 3 | 丹麦, 格陵兰 | [丹麦语 (Dansk)](https://github.com/mkoldaev/BibleAndroid/tree/da) | `da` | ~6 百万 | 1189 / 31 375 | [`da`](https://github.com/mkoldaev/BibleAndroid/tree/da) | Dansk Bibel (1931/1933) |
| 4 | 乌克兰 | [乌克兰语 (Українська)](https://github.com/mkoldaev/BibleAndroid/tree/uk) | `uk` | ~35 百万 | 1190 / 31 171 | [`uk`](https://github.com/mkoldaev/BibleAndroid/tree/uk) | Переклад Івана Огієнка |
| 5 | 乌兹别克斯坦, 阿富汗 | [乌兹别克语 (Oʻzbekcha)](https://github.com/mkoldaev/BibleAndroid/tree/uz) | `uz` | ~45 百万 | 1189 / 31 161 | [`uz`](https://github.com/mkoldaev/BibleAndroid/tree/uz) | Muqaddas Kitob (UZB) |
| 6 | 亚美尼亚 | [亚美尼亚语 (Հայերեն)](https://github.com/mkoldaev/BibleAndroid/tree/hy) | `hy` | ~6 百万 | 1195 / 31 544 | [`hy`](https://github.com/mkoldaev/BibleAndroid/tree/hy) | Etchmiadzin (1994) |
| 7 | 以色列 | [希伯来语 (עברית)](https://github.com/mkoldaev/BibleAndroid/tree/heb) | `heb` | ~9.5 百万 | 1189 / 31 102 | [`heb`](https://github.com/mkoldaev/BibleAndroid/tree/heb) | Masoretic OT + NT |
| 8 | 伊朗, 阿富汗 | [波斯语 (فارسی)](https://github.com/mkoldaev/BibleAndroid/tree/fa) | `fa` | ~110 百万 | 1189 / 31 052 | [`fa`](https://github.com/mkoldaev/BibleAndroid/tree/fa) | Tarjumeh-ye Qadim |
| 9 | 俄罗斯 | [巴什基尔语 (Башҡортса)](https://github.com/mkoldaev/BibleAndroid/tree/ba) | `ba` | ~1.2 百万 | 1189 / 30 909 | [`ba`](https://github.com/mkoldaev/BibleAndroid/tree/ba) | Изге Яҙма (2023) |
| 10 | 俄罗斯 | [车臣语 (Нохчийн)](https://github.com/mkoldaev/BibleAndroid/tree/ce) | `ce` | ~1.5 百万 | 1189 / 31 160 | [`ce`](https://github.com/mkoldaev/BibleAndroid/tree/ce) | Делан Йозанаш |
| 11 | 俄罗斯, 白俄罗斯, 哈萨克斯坦 | [俄语 (Русский)](https://github.com/mkoldaev/BibleAndroid/tree/ru) | `ru` | ~255 百万 | 1191 / 31 274 | [`ru`](https://github.com/mkoldaev/BibleAndroid/tree/ru) | Синодальный перевод |
| 12 | 俄罗斯, 白俄罗斯, 乌克兰, 塞尔维亚 | [教会斯拉夫语 (Словѣ́ньскъ)](https://github.com/mkoldaev/BibleAndroid/tree/cu) | `cu` | 礼仪用语 | 1192 / 31 307 | [`cu`](https://github.com/mkoldaev/BibleAndroid/tree/cu) | Елизаветинская Библия (1757) |
| 13 | 俄罗斯 | [鞑靼语 (Татарча)](https://github.com/mkoldaev/BibleAndroid/tree/tt) | `tt` | ~5 百万 | 1189 / 31 078 | [`tt`](https://github.com/mkoldaev/BibleAndroid/tree/tt) | Изге Язма (2015) |
| 14 | 俄罗斯 | [楚瓦什语 (Чӑвашла)](https://github.com/mkoldaev/BibleAndroid/tree/cv) | `cv` | ~1 百万 | 1189 / 31 054 | [`cv`](https://github.com/mkoldaev/BibleAndroid/tree/cv) | Сӑваплӑ Ҫыру |
| 15 | 保加利亚 | [保加利亚语 (Български)](https://github.com/mkoldaev/BibleAndroid/tree/bg) | `bg` | ~8 百万 | 1189 / 31 101 | [`bg`](https://github.com/mkoldaev/BibleAndroid/tree/bg) | Българска Библия (1940) |
| 16 | 克罗地亚, 波斯尼亚和黑塞哥维那 | [克罗地亚语 (Hrvatski)](https://github.com/mkoldaev/BibleAndroid/tree/hr) | `hr` | ~5.5 百万 | 1191 / 31 607 | [`hr`](https://github.com/mkoldaev/BibleAndroid/tree/hr) | Biblija (Hrvatski) |
| 17 | 冰岛 | [冰岛语 (Íslenska)](https://github.com/mkoldaev/BibleAndroid/tree/is) | `is` | ~0.38 百万 | 1189 / 31 383 | [`is`](https://github.com/mkoldaev/BibleAndroid/tree/is) | Íslenska Biblían (1981) |
| 18 | 刚果（金）, 刚果（布） | [林加拉语 (Lingála)](https://github.com/mkoldaev/BibleAndroid/tree/ln) | `ln` | ~40 百万 | 1188 / 31 148 | [`ln`](https://github.com/mkoldaev/BibleAndroid/tree/ln) | Biblia Lingala (2020) |
| 19 | 匈牙利 | [匈牙利语 (Magyar)](https://github.com/mkoldaev/BibleAndroid/tree/hu) | `hu` | ~13 百万 | 1189 / 31 340 | [`hu`](https://github.com/mkoldaev/BibleAndroid/tree/hu) | Károli Gáspár |
| 20 | 北马其顿 | [马其顿语 (Македонски)](https://github.com/mkoldaev/BibleAndroid/tree/mk) | `mk` | ~2 百万 | 1189 / 31 373 | [`mk`](https://github.com/mkoldaev/BibleAndroid/tree/mk) | Македонска Библија |
| 21 | 南非, 纳米比亚 | [南非荷兰语 (Afrikaans)](https://github.com/mkoldaev/BibleAndroid/tree/af) | `af` | ~17 百万 | 1189 / 31 203 | [`af`](https://github.com/mkoldaev/BibleAndroid/tree/af) | Afrikaans 1933/1953 |
| 22 | 南非 | [科萨语 (isiXhosa)](https://github.com/mkoldaev/BibleAndroid/tree/xh) | `xh` | ~20 百万 | 1189 / 30 698 | [`xh`](https://github.com/mkoldaev/BibleAndroid/tree/xh) | IBhayibhile (1996) |
| 23 | 南非 | [祖鲁语 (isiZulu)](https://github.com/mkoldaev/BibleAndroid/tree/zu) | `zu` | ~28 百万 | 1189 / 31 103 | [`zu`](https://github.com/mkoldaev/BibleAndroid/tree/zu) | IBhayibheli Elingcwele (2020) |
| 24 | 卢旺达, 乌干达, 刚果（金） | [卢旺达语 (Ikinyarwanda)](https://github.com/mkoldaev/BibleAndroid/tree/rw) | `rw` | ~15 百万 | 1189 / 31 145 | [`rw`](https://github.com/mkoldaev/BibleAndroid/tree/rw) | Bibiliya Yera (2001) |
| 25 | 印度尼西亚 | [印度尼西亚语 (Bahasa Indonesia)](https://github.com/mkoldaev/BibleAndroid/tree/id) | `id` | ~200 百万 | 1189 / 31 172 | [`id`](https://github.com/mkoldaev/BibleAndroid/tree/id) | Alkitab Indonesia (TL) |
| 26 | 印度尼西亚 | [爪哇语 (Basa Jawa)](https://github.com/mkoldaev/BibleAndroid/tree/jv) | `jv` | ~80 百万 | 1189 / 31 172 | [`jv`](https://github.com/mkoldaev/BibleAndroid/tree/jv) | Kitab Suci (LAI) |
| 27 | 印度尼西亚 | [巽他语 (Basa Sunda)](https://github.com/mkoldaev/BibleAndroid/tree/su) | `su` | ~42 百万 | 1189 / 30 247 | [`su`](https://github.com/mkoldaev/BibleAndroid/tree/su) | Kitab Suci (LAI) |
| 28 | 厄立特里亚, 埃塞俄比亚 | [提格利尼亚语 (ትግርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/ti) | `ti` | ~9 百万 | 1189 / 30 740 | [`ti`](https://github.com/mkoldaev/BibleAndroid/tree/ti) | መጽሓፍ ቅዱስ (Tigrinya) |
| 29 | 叙利亚, 伊拉克, 黎巴嫩 | [叙利亚语 (ܣܘܪܝܝܐ)](https://github.com/mkoldaev/BibleAndroid/tree/syr) | `syr` | 礼仪用语 | 1199 / 33 546 | [`syr`](https://github.com/mkoldaev/BibleAndroid/tree/syr) | Peshitta |
| 30 | 吉尔吉斯斯坦 | [柯尔克孜语 (Кыргызча)](https://github.com/mkoldaev/BibleAndroid/tree/ky) | `ky` | ~5 百万 | 1189 / 31 129 | [`ky`](https://github.com/mkoldaev/BibleAndroid/tree/ky) | Ыйык Китеп (2004) |
| 31 | 哈萨克斯坦 | [哈萨克语 (Қазақша)](https://github.com/mkoldaev/BibleAndroid/tree/kk) | `kk` | ~16 百万 | 1189 / 31 062 | [`kk`](https://github.com/mkoldaev/BibleAndroid/tree/kk) | Киелі Кітап |
| 32 | 国际 | [世界语 (Esperanto)](https://github.com/mkoldaev/BibleAndroid/tree/eo) | `eo` | ~2 百万 | 1189 / 31 102 | [`eo`](https://github.com/mkoldaev/BibleAndroid/tree/eo) | Londona Biblio (1926) |
| 33 | 土库曼斯坦 | [土库曼语 (Türkmençe)](https://github.com/mkoldaev/BibleAndroid/tree/tk) | `tk` | ~7 百万 | 1189 / 30 540 | [`tk`](https://github.com/mkoldaev/BibleAndroid/tree/tk) | Mukaddes Kitap (2016) |
| 34 | 土耳其, 伊拉克, 伊朗, 叙利亚 | [库尔德语 (Kurdî)](https://github.com/mkoldaev/BibleAndroid/tree/ku) | `ku` | ~30 百万 | 1189 / 31 103 | [`ku`](https://github.com/mkoldaev/BibleAndroid/tree/ku) | Kitêba Pîroz |
| 35 | 土耳其, 塞浦路斯 | [土耳其语 (Türkçe)](https://github.com/mkoldaev/BibleAndroid/tree/tr) | `tr` | ~88 百万 | 1189 / 29 688 | [`tr`](https://github.com/mkoldaev/BibleAndroid/tree/tr) | Kutsal Kitap (Yeni Çeviri) |
| 36 | 坦桑尼亚, 肯尼亚, 乌干达, 刚果（金） | [斯瓦希里语 (Kiswahili)](https://github.com/mkoldaev/BibleAndroid/tree/sw) | `sw` | ~100 百万 | 1189 / 31 052 | [`sw`](https://github.com/mkoldaev/BibleAndroid/tree/sw) | Swahili Union Version (SUV) |
| 37 | 埃及, 沙特阿拉伯, 伊拉克, 摩洛哥 | [阿拉伯语 (العربية)](https://github.com/mkoldaev/BibleAndroid/tree/ara) | `ara` | ~380 百万 | 1189 / 31 102 | [`ara`](https://github.com/mkoldaev/BibleAndroid/tree/ara) | Smith & Van Dyke |
| 38 | 埃塞俄比亚, 肯尼亚 | [奥罗莫语 (Afaan Oromoo)](https://github.com/mkoldaev/BibleAndroid/tree/om) | `om` | ~40 百万 | 1189 / 31 068 | [`om`](https://github.com/mkoldaev/BibleAndroid/tree/om) | Macaafa Qulqulluu |
| 39 | 埃塞俄比亚 | [阿姆哈拉语 (አማርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/am) | `am` | ~57 百万 | 1189 / 30 356 | [`am`](https://github.com/mkoldaev/BibleAndroid/tree/am) | Haile Selassie 1962 |
| 40 | 塔吉克斯坦 | [塔吉克语 (Тоҷикӣ)](https://github.com/mkoldaev/BibleAndroid/tree/tg) | `tg` | ~10 百万 | 1189 / 31 164 | [`tg`](https://github.com/mkoldaev/BibleAndroid/tree/tg) | Китоби Муқаддас (1992) |
| 41 | 塞尔维亚, 黑山, 波斯尼亚和黑塞哥维那 | [塞尔维亚语 (Српски)](https://github.com/mkoldaev/BibleAndroid/tree/sr) | `sr` | ~9 百万 | 1189 / 31 375 | [`sr`](https://github.com/mkoldaev/BibleAndroid/tree/sr) | Даничић–Караџић |
| 42 | 孟加拉国, 印度 | [孟加拉语 (বাংলা)](https://github.com/mkoldaev/BibleAndroid/tree/bn) | `bn` | ~270 百万 | 1189 / 30 491 | [`bn`](https://github.com/mkoldaev/BibleAndroid/tree/bn) | Bengali ERV |
| 43 | 尼日利亚, 尼日尔, 加纳 | [豪萨语 (Hausa)](https://github.com/mkoldaev/BibleAndroid/tree/ha) | `ha` | ~75 百万 | 1189 / 31 087 | [`ha`](https://github.com/mkoldaev/BibleAndroid/tree/ha) | Littafi Mai-tsarki (2013) |
| 44 | 尼日利亚 | [伊博语 (Igbo)](https://github.com/mkoldaev/BibleAndroid/tree/ig) | `ig` | ~30 百万 | 1189 / 31 103 | [`ig`](https://github.com/mkoldaev/BibleAndroid/tree/ig) | Baịbụl Nsọ (2006) |
| 45 | 尼日利亚, 贝宁, 多哥 | [约鲁巴语 (Yorùbá)](https://github.com/mkoldaev/BibleAndroid/tree/yo) | `yo` | ~45 百万 | 1189 / 31 101 | [`yo`](https://github.com/mkoldaev/BibleAndroid/tree/yo) | Bíbélì Mímọ́ (2010) |
| 46 | 尼泊尔, 印度, 不丹 | [尼泊尔语 (नेपाली)](https://github.com/mkoldaev/BibleAndroid/tree/ne) | `ne` | ~25 百万 | 1189 / 30 548 | [`ne`](https://github.com/mkoldaev/BibleAndroid/tree/ne) | Nepali Bible (NBS) |
| 47 | 巴基斯坦, 印度 | [乌尔都语 (اردو)](https://github.com/mkoldaev/BibleAndroid/tree/ur) | `ur` | ~230 百万 | 1189 / 30 679 | [`ur`](https://github.com/mkoldaev/BibleAndroid/tree/ur) | Urdu Revised Version (OV) |
| 48 | 巴基斯坦, 印度 | [信德语 (سنڌي)](https://github.com/mkoldaev/BibleAndroid/tree/sd) | `sd` | ~35 百万 | 1189 / 31 103 | [`sd`](https://github.com/mkoldaev/BibleAndroid/tree/sd) | Sindhi Bible |
| 49 | 巴基斯坦, 印度 | [旁遮普语 (ਪੰਜਾਬੀ)](https://github.com/mkoldaev/BibleAndroid/tree/pa) | `pa` | ~120 百万 | 1189 / 31 104 | [`pa`](https://github.com/mkoldaev/BibleAndroid/tree/pa) | Punjabi IRV |
| 50 | 巴拉圭, 阿根廷 | [瓜拉尼语 (Avañe'ẽ)](https://github.com/mkoldaev/BibleAndroid/tree/gn) | `gn` | ~6.5 百万 | 1189 / 31 101 | [`gn`](https://github.com/mkoldaev/BibleAndroid/tree/gn) | Ñandejára Ñe'ẽ |
| 51 | 巴西, 葡萄牙, 安哥拉, 莫桑比克 | [葡萄牙语 (Português)](https://github.com/mkoldaev/BibleAndroid/tree/pt) | `pt` | ~265 百万 | 1189 / 31 100 | [`pt`](https://github.com/mkoldaev/BibleAndroid/tree/pt) | João Ferreira de Almeida |
| 52 | 希腊, 塞浦路斯 | [希腊语 (Ελληνικά)](https://github.com/mkoldaev/BibleAndroid/tree/gr) | `gr` | ~13.5 百万 | 1189 / 31 102 | [`gr`](https://github.com/mkoldaev/BibleAndroid/tree/gr) | Vamvas |
| 53 | 德国, 奥地利, 瑞士 | [德语 (Deutsch)](https://github.com/mkoldaev/BibleAndroid/tree/de) | `de` | ~130 百万 | 1189 / 31 077 | [`de`](https://github.com/mkoldaev/BibleAndroid/tree/de) | Lutherbibel |
| 54 | 意大利, 瑞士 | [意大利语 (Italiano)](https://github.com/mkoldaev/BibleAndroid/tree/it) | `it` | ~68 百万 | 1189 / 31 102 | [`it`](https://github.com/mkoldaev/BibleAndroid/tree/it) | Riveduta / Diodati |
| 55 | 拉脱维亚 | [拉脱维亚语 (Latviešu)](https://github.com/mkoldaev/BibleAndroid/tree/lv) | `lv` | ~1.8 百万 | 1188 / 31 146 | [`lv`](https://github.com/mkoldaev/BibleAndroid/tree/lv) | Latviešu Bībele (1965) |
| 56 | 挪威 | [挪威语 (Norsk)](https://github.com/mkoldaev/BibleAndroid/tree/no) | `no` | ~5.5 百万 | 1189 / 31 836 | [`no`](https://github.com/mkoldaev/BibleAndroid/tree/no) | Det Norsk Bibelselskap (1930) |
| 57 | 捷克 | [捷克语 (Čeština)](https://github.com/mkoldaev/BibleAndroid/tree/cs) | `cs` | ~10.7 百万 | 1189 / 31 353 | [`cs`](https://github.com/mkoldaev/BibleAndroid/tree/cs) | Bible kralická (BKR) |
| 58 | 斯洛伐克 | [斯洛伐克语 (Slovenčina)](https://github.com/mkoldaev/BibleAndroid/tree/sk) | `sk` | ~5.4 百万 | 1197 / 31 711 | [`sk`](https://github.com/mkoldaev/BibleAndroid/tree/sk) | Katolícky preklad SSV |
| 59 | 斯洛文尼亚 | [斯洛文尼亚语 (Slovenščina)](https://github.com/mkoldaev/BibleAndroid/tree/sl) | `sl` | ~2.5 百万 | 1189 / 31 102 | [`sl`](https://github.com/mkoldaev/BibleAndroid/tree/sl) | Slovenski standardni prevod |
| 60 | 斯里兰卡 | [僧伽罗语 (සිංහල)](https://github.com/mkoldaev/BibleAndroid/tree/si) | `si` | ~17 百万 | 1189 / 31 102 | [`si`](https://github.com/mkoldaev/BibleAndroid/tree/si) | Sinhala NRSV |
| 61 | 新西兰 | [毛利语 (Te Reo Māori)](https://github.com/mkoldaev/BibleAndroid/tree/mi) | `mi` | ~0.2 百万 | 1189 / 31 102 | [`mi`](https://github.com/mkoldaev/BibleAndroid/tree/mi) | Te Paipera Tapu |
| 62 | 日本 | [日语 (日本語)](https://github.com/mkoldaev/BibleAndroid/tree/jap) | `jap` | ~125 百万 | 1189 / 31 387 | [`jap`](https://github.com/mkoldaev/BibleAndroid/tree/jap) | 口語訳聖書 (Kougo-yaku) |
| 63 | 柬埔寨 | [高棉语 (ភាសាខ្មែរ)](https://github.com/mkoldaev/BibleAndroid/tree/km) | `km` | ~18 百万 | 1189 / 31 102 | [`km`](https://github.com/mkoldaev/BibleAndroid/tree/km) | Khmer Standard Version (2005) |
| 64 | 格鲁吉亚 | [格鲁吉亚语 (ქართული)](https://github.com/mkoldaev/BibleAndroid/tree/ka) | `ka` | ~4 百万 | 1191 / 31 319 | [`ka`](https://github.com/mkoldaev/BibleAndroid/tree/ka) | Georgian Patriarchate |
| 65 | 梵蒂冈 | [拉丁语 (Latina)](https://github.com/mkoldaev/BibleAndroid/tree/la) | `la` | 礼仪用语 | 1191 / 31 320 | [`la`](https://github.com/mkoldaev/BibleAndroid/tree/la) | Vulgata |
| 66 | 法国, 比利时, 瑞士, 加拿大 | [法语 (Français)](https://github.com/mkoldaev/BibleAndroid/tree/fr) | `fr` | ~310 百万 | 1189 / 31 102 | [`fr`](https://github.com/mkoldaev/BibleAndroid/tree/fr) | Louis Segond (1910) |
| 67 | 波兰 | [波兰语 (Polski)](https://github.com/mkoldaev/BibleAndroid/tree/pl) | `pl` | ~40 百万 | 1189 / 62 419 | [`pl`](https://github.com/mkoldaev/BibleAndroid/tree/pl) | Biblia Gdańska (1881) |
| 68 | 波斯尼亚和黑塞哥维那 | [波斯尼亚语 (Bosanski)](https://github.com/mkoldaev/BibleAndroid/tree/bs) | `bs` | ~2.5 百万 | 1189 / 31 103 | [`bs`](https://github.com/mkoldaev/BibleAndroid/tree/bs) | Biblija (Bosanski) |
| 69 | 泰国 | [泰语 (ไทย)](https://github.com/mkoldaev/BibleAndroid/tree/th) | `th` | ~61 百万 | 1189 / 31 375 | [`th`](https://github.com/mkoldaev/BibleAndroid/tree/th) | Thai KJV |
| 70 | 津巴布韦, 莫桑比克 | [绍纳语 (chiShona)](https://github.com/mkoldaev/BibleAndroid/tree/sn) | `sn` | ~14 百万 | 1189 / 31 104 | [`sn`](https://github.com/mkoldaev/BibleAndroid/tree/sn) | Bhaibheri Dzvene (1949) |
| 71 | 海地 | [海地克里奥尔语 (Kreyòl)](https://github.com/mkoldaev/BibleAndroid/tree/ht) | `ht` | ~12 百万 | 1189 / 31 103 | [`ht`](https://github.com/mkoldaev/BibleAndroid/tree/ht) | Bib La (BSA) |
| 72 | 爱尔兰 | [爱尔兰语 (Gaeilge)](https://github.com/mkoldaev/BibleAndroid/tree/ga) | `ga` | ~1.8 百万 | 1189 / 31 102 | [`ga`](https://github.com/mkoldaev/BibleAndroid/tree/ga) | An Bíobla Naofa (1817) |
| 73 | 爱沙尼亚 | [爱沙尼亚语 (Eesti)](https://github.com/mkoldaev/BibleAndroid/tree/et) | `et` | ~1.1 百万 | 1189 / 31 458 | [`et`](https://github.com/mkoldaev/BibleAndroid/tree/et) | Eesti Piibel (1997) |
| 74 | 瑞典, 芬兰 | [瑞典语 (Svenska)](https://github.com/mkoldaev/BibleAndroid/tree/sv) | `sv` | ~10.5 百万 | 1189 / 31 424 | [`sv`](https://github.com/mkoldaev/BibleAndroid/tree/sv) | Svenska 1917 |
| 75 | 白俄罗斯 | [白俄罗斯语 (Беларуская)](https://github.com/mkoldaev/BibleAndroid/tree/be) | `be` | ~6 百万 | 1190 / 31 151 | [`be`](https://github.com/mkoldaev/BibleAndroid/tree/be) | Пераклад Васіля Сёмухі |
| 76 | 秘鲁, 玻利维亚, 厄瓜多尔 | [克丘亚语 (Runasimi)](https://github.com/mkoldaev/BibleAndroid/tree/qu) | `qu` | ~8 百万 | 1189 / 30 871 | [`qu`](https://github.com/mkoldaev/BibleAndroid/tree/qu) | Diospa Simin Qellqa (2010) |
| 77 | 立陶宛 | [立陶宛语 (Lietuvių)](https://github.com/mkoldaev/BibleAndroid/tree/lt) | `lt` | ~3 百万 | 1189 / 31 374 | [`lt`](https://github.com/mkoldaev/BibleAndroid/tree/lt) | Lietuviška Biblija |
| 78 | 索马里, 埃塞俄比亚, 吉布提 | [索马里语 (Soomaali)](https://github.com/mkoldaev/BibleAndroid/tree/so) | `so` | ~22 百万 | 1189 / 31 103 | [`so`](https://github.com/mkoldaev/BibleAndroid/tree/so) | Kitaabka Quduuska ah (2018) |
| 79 | 缅甸 | [缅甸语 (မြန်မာဘာသာ)](https://github.com/mkoldaev/BibleAndroid/tree/my) | `my` | ~43 百万 | 1189 / 29 046 | [`my`](https://github.com/mkoldaev/BibleAndroid/tree/my) | Judson Bible (1928) |
| 80 | 罗马尼亚, 摩尔多瓦 | [罗马尼亚语 (Română)](https://github.com/mkoldaev/BibleAndroid/tree/ro) | `ro` | ~24 百万 | 1189 / 31 375 | [`ro`](https://github.com/mkoldaev/BibleAndroid/tree/ro) | Dumitru Cornilescu |
| 81 | 美国, 英国, 加拿大, 澳大利亚 | [英语 (English)](https://github.com/mkoldaev/BibleAndroid/tree/en) | `en` | ~1 500 百万 | 1189 / 31 094 | [`en`](https://github.com/mkoldaev/BibleAndroid/tree/en) | King James Version (KJV) |
| 82 | 老挝 | [老挝语 (ພາສາລາວ)](https://github.com/mkoldaev/BibleAndroid/tree/lo) | `lo` | ~7 百万 | 1189 / 30 468 | [`lo`](https://github.com/mkoldaev/BibleAndroid/tree/lo) | Lao Revised Version (2012) |
| 83 | 芬兰 | [芬兰语 (Suomi)](https://github.com/mkoldaev/BibleAndroid/tree/fi) | `fi` | ~5.5 百万 | 1189 / 31 360 | [`fi`](https://github.com/mkoldaev/BibleAndroid/tree/fi) | Pyhä Raamattu (1933/1938) |
| 84 | 英国 | [威尔士语 (Cymraeg)](https://github.com/mkoldaev/BibleAndroid/tree/cy) | `cy` | ~0.9 百万 | 1189 / 30 764 | [`cy`](https://github.com/mkoldaev/BibleAndroid/tree/cy) | Beibl Cymraeg (2015) |
| 85 | 英国 | [苏格兰盖尔语 (Gàidhlig)](https://github.com/mkoldaev/BibleAndroid/tree/gd) | `gd` | ~0.1 百万 | 1189 / 31 104 | [`gd`](https://github.com/mkoldaev/BibleAndroid/tree/gd) | Am Bìoball Gàidhlig |
| 86 | 荷兰, 比利时, 苏里南 | [荷兰语 (Nederlands)](https://github.com/mkoldaev/BibleAndroid/tree/du) | `du` | ~25 百万 | 1189 / 31 352 | [`du`](https://github.com/mkoldaev/BibleAndroid/tree/du) | Statenvertaling |
| 87 | 菲律宾 | [宿务语 (Cebuano)](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | `ceb` | ~25 百万 | 1189 / 31 102 | [`ceb`](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | Ang Biblia (PBS) |
| 88 | 菲律宾 | [菲律宾语 (Tagalog)](https://github.com/mkoldaev/BibleAndroid/tree/tl) | `tl` | ~83 百万 | 1189 / 31 102 | [`tl`](https://github.com/mkoldaev/BibleAndroid/tree/tl) | Ang Dating Biblia (1905) |
| 89 | 蒙古, 中国 | [蒙古语 (Монгол)](https://github.com/mkoldaev/BibleAndroid/tree/mn) | `mn` | ~6 百万 | 1189 / 31 104 | [`mn`](https://github.com/mkoldaev/BibleAndroid/tree/mn) | Ариун Библи (2013) |
| 90 | 西班牙, 安道尔 | [加泰罗尼亚语 (Català)](https://github.com/mkoldaev/BibleAndroid/tree/ca) | `ca` | ~10 百万 | 1189 / 31 012 | [`ca`](https://github.com/mkoldaev/BibleAndroid/tree/ca) | Bíblia Catalana Interconfessional |
| 91 | 西班牙, 墨西哥, 阿根廷, 哥伦比亚 | [西班牙语 (Español)](https://github.com/mkoldaev/BibleAndroid/tree/es) | `es` | ~560 百万 | 1189 / 31 056 | [`es`](https://github.com/mkoldaev/BibleAndroid/tree/es) | Reina-Valera |
| 92 | 西班牙, 法国 | [巴斯克语 (Euskara)](https://github.com/mkoldaev/BibleAndroid/tree/eu) | `eu` | ~0.8 百万 | 1189 / 30 846 | [`eu`](https://github.com/mkoldaev/BibleAndroid/tree/eu) | Elizen Arteko Biblia (2008) |
| 93 | 西班牙 | [加利西亚语 (Galego)](https://github.com/mkoldaev/BibleAndroid/tree/gl) | `gl` | ~2.4 百万 | 1188 / 31 280 | [`gl`](https://github.com/mkoldaev/BibleAndroid/tree/gl) | A Biblia Galega (SEPT) |
| 94 | 越南 | [越南语 (Tiếng Việt)](https://github.com/mkoldaev/BibleAndroid/tree/vi) | `vi` | ~86 百万 | 1189 / 31 375 | [`vi`](https://github.com/mkoldaev/BibleAndroid/tree/vi) | Bản Truyền Thống (1934) |
| 95 | 阿塞拜疆 | [阿塞拜疆语 (Azərbaycan)](https://github.com/mkoldaev/BibleAndroid/tree/az) | `az` | ~35 百万 | 1189 / 31 057 | [`az`](https://github.com/mkoldaev/BibleAndroid/tree/az) | Müqəddəs Kitab |
| 96 | 阿富汗, 巴基斯坦 | [普什图语 (پښتو)](https://github.com/mkoldaev/BibleAndroid/tree/ps) | `ps` | ~55 百万 | 1189 / 30 280 | [`ps`](https://github.com/mkoldaev/BibleAndroid/tree/ps) | Pashto Bible (2019) |
| 97 | 阿尔巴尼亚, 科索沃 | [阿尔巴尼亚语 (Shqip)](https://github.com/mkoldaev/BibleAndroid/tree/sq) | `sq` | ~7.5 百万 | 1189 / 31 375 | [`sq`](https://github.com/mkoldaev/BibleAndroid/tree/sq) | Bibla Shqip |
| 98 | 韩国, 朝鲜 | [韩语 (한국어)](https://github.com/mkoldaev/BibleAndroid/tree/ko) | `ko` | ~82 百万 | 1189 / 31 287 | [`ko`](https://github.com/mkoldaev/BibleAndroid/tree/ko) | 개역한글판 (KRV 1961) |
| 99 | 马来西亚, 文莱, 新加坡 | [马来语 (Bahasa Melayu)](https://github.com/mkoldaev/BibleAndroid/tree/ms) | `ms` | ~30 百万 | 1189 / 31 074 | [`ms`](https://github.com/mkoldaev/BibleAndroid/tree/ms) | Alkitab Berita Baik (1996) |
| 100 | 马耳他 | [马耳他语 (Malti)](https://github.com/mkoldaev/BibleAndroid/tree/mt) | `mt` | ~0.5 百万 | 1191 / 31 416 | [`mt`](https://github.com/mkoldaev/BibleAndroid/tree/mt) | Il-Bibbja (GBM) |
| 101 | 马达加斯加 | [马拉加斯语 (Malagasy)](https://github.com/mkoldaev/BibleAndroid/tree/mg) | `mg` | ~25 百万 | 1188 / 30 951 | [`mg`](https://github.com/mkoldaev/BibleAndroid/tree/mg) | Ny Baiboly (1865) |
| 102 | 印度 | [马拉地语 (मराठी)](https://github.com/mkoldaev/BibleAndroid/tree/mr) | `mr` | ~95 百万 | 1189 / 30 441 | [`mr`](https://github.com/mkoldaev/BibleAndroid/tree/mr) | Marathi OV (BSI) |
| 103 | 印度 | [印地语 (हिन्दी)](https://github.com/mkoldaev/BibleAndroid/tree/hin) | `hin` | ~610 百万 | 1189 / 31 066 | [`hin`](https://github.com/mkoldaev/BibleAndroid/tree/hin) | Hindi OV (BSI) |
| 104 | 印度 | [阿萨姆语 (অসমীয়া)](https://github.com/mkoldaev/BibleAndroid/tree/as) | `as` | ~15 百万 | 1189 / 31 093 | [`as`](https://github.com/mkoldaev/BibleAndroid/tree/as) | Assamese OV (BSI) |
| 105 | 印度 | [古吉拉特语 (ગુજરાતી)](https://github.com/mkoldaev/BibleAndroid/tree/gu) | `gu` | ~60 百万 | 1189 / 30 928 | [`gu`](https://github.com/mkoldaev/BibleAndroid/tree/gu) | Gujarati OV (BSI) |
| 106 | 印度 | [奥里亚语 (ଓଡ଼ିଆ)](https://github.com/mkoldaev/BibleAndroid/tree/or) | `or` | ~35 百万 | 1189 / 31 102 | [`or`](https://github.com/mkoldaev/BibleAndroid/tree/or) | Odia OV (BSI) |
| 107 | 印度, 斯里兰卡, 新加坡 | [泰米尔语 (தமிழ்)](https://github.com/mkoldaev/BibleAndroid/tree/tam) | `tam` | ~85 百万 | 1189 / 31 303 | [`tam`](https://github.com/mkoldaev/BibleAndroid/tree/tam) | Tamil OV (BSI) |
| 108 | 印度 | [泰卢固语 (తెలుగు)](https://github.com/mkoldaev/BibleAndroid/tree/te) | `te` | ~95 百万 | 1189 / 31 100 | [`te`](https://github.com/mkoldaev/BibleAndroid/tree/te) | Telugu OV (BSI) |
| 109 | 印度 | [卡纳达语 (ಕನ್ನಡ)](https://github.com/mkoldaev/BibleAndroid/tree/kn) | `kn` | ~55 百万 | 1189 / 31 103 | [`kn`](https://github.com/mkoldaev/BibleAndroid/tree/kn) | Kannada BSI |
| 110 | 印度 | [马拉雅拉姆语 (മലയാളം)](https://github.com/mkoldaev/BibleAndroid/tree/ml) | `ml` | ~38 百万 | 1189 / 31 098 | [`ml`](https://github.com/mkoldaev/BibleAndroid/tree/ml) | Satyavedapustakam (1910) |
