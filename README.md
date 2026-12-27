# 성경 (Android) — 한국어 (`ko`)

BibleXML 기반으로 제작된 Android용 오프라인 성경 앱(Kotlin + Jetpack Compose + SQLite FTS5).

- **언어 코드**: `ko`
- **Android 패키지**: `site.theholybible.kobible`
- **Git 브랜치**: [`ko`](https://github.com/mkoldaev/BibleAndroid/tree/ko)
- **국가**: 대한민국, 북한
- **화자 수**: ~82 백만
- **번역본**: 개역한글판 (KRV 1961)
- **구성**: **66 권**, **1189 장**, **31 287 절**
- **웹사이트**: [theholybible.site](https://theholybible.site)
- **개인정보 처리방침**: [theholybible.site/privacy.html](https://theholybible.site/privacy.html)

## 주요 기능

- 미니멀한 책 스타일 UI: 4가지 테마(자동, 종이 `#FAF8F4`, 라이트 `#FFFFFF`, 다크 `#141414`), 기본 글꼴 `21 pt`(`14..40 pt`), Sans-Serif / Serif, 책갈피, 복사 및 공유, 정확한 읽기 위치 복원, RTL 지원.
- 즉시 오프라인 전체 텍스트 검색(SQLite FTS5 + BM25): 사전 구축 인덱스(`0 ms`), 정확한 구문 검색, `trigram` 지원, 성경/구약·신약 필터.
- 100% 오프라인 및 개인정보 보호: `AndroidManifest.xml` **권한 0개**, Android 16(`targetSdk = 36`, `minSdk = 24`), 16 KB 페이지 크기, Edge-to-edge, AAB.

## 읽기 제스처

| 제스처 | 동작 |
|---|---|
| 한 손가락 왼쪽 스와이프 (`←`) | 다음 장 |
| 한 손가락 오른쪽 스와이프 (`→`) | 이전 장 |
| 두 손가락 왼쪽 스와이프 (`←`) | 다음 책 |
| 두 손가락 오른쪽 스와이프 (`→`) | 이전 책 |
| 두 손가락 벌리기 / 오므리기 | 글꼴 크기 확대 / 축소 (`14..40 pt`) |

## 빠른 빌드 (Android)

JDK 17, Android SDK(`platforms;android-36`, `build-tools;36.0.0`), `pillow`가 설치된 Python 3가 필요합니다.

```bash
git clone -b ko --single-branch https://github.com/mkoldaev/BibleAndroid.git
cd BibleAndroid
./gradlew assembleRelease bundleRelease
```

## 전 세계 언어 분포 지도 (110개 언어)

![전 세계 언어 분포 지도 (110개 언어)](./world_coverage_110.svg)

## 프로젝트 전체 110개 언어 (국가별 정렬)

| # | 국가 | 언어 | 언어 코드 | 화자 수 | 장 / 절 | 브랜치 | 번역본 |
|---:|---|---|---|---:|---:|---|---|
| 1 | 국제 | [에스페란토어 (Esperanto)](https://github.com/mkoldaev/BibleAndroid/tree/eo) | `eo` | ~2 백만 | 1189 / 31 102 | [`eo`](https://github.com/mkoldaev/BibleAndroid/tree/eo) | Londona Biblio (1926) |
| 2 | 그리스, 키프로스 | [그리스어 (Ελληνικά)](https://github.com/mkoldaev/BibleAndroid/tree/gr) | `gr` | ~13.5 백만 | 1189 / 31 102 | [`gr`](https://github.com/mkoldaev/BibleAndroid/tree/gr) | Vamvas |
| 3 | 나이지리아, 니제르, 가나 | [하우사어 (Hausa)](https://github.com/mkoldaev/BibleAndroid/tree/ha) | `ha` | ~75 백만 | 1189 / 31 087 | [`ha`](https://github.com/mkoldaev/BibleAndroid/tree/ha) | Littafi Mai-tsarki (2013) |
| 4 | 나이지리아 | [이그보어 (Igbo)](https://github.com/mkoldaev/BibleAndroid/tree/ig) | `ig` | ~30 백만 | 1189 / 31 103 | [`ig`](https://github.com/mkoldaev/BibleAndroid/tree/ig) | Baịbụl Nsọ (2006) |
| 5 | 나이지리아, 베냉, 토고 | [요루바어 (Yorùbá)](https://github.com/mkoldaev/BibleAndroid/tree/yo) | `yo` | ~45 백만 | 1189 / 31 101 | [`yo`](https://github.com/mkoldaev/BibleAndroid/tree/yo) | Bíbélì Mímọ́ (2010) |
| 6 | 남아프리카, 나미비아 | [아프리칸스어 (Afrikaans)](https://github.com/mkoldaev/BibleAndroid/tree/af) | `af` | ~17 백만 | 1189 / 31 203 | [`af`](https://github.com/mkoldaev/BibleAndroid/tree/af) | Afrikaans 1933/1953 |
| 7 | 남아프리카 | [코사어 (isiXhosa)](https://github.com/mkoldaev/BibleAndroid/tree/xh) | `xh` | ~20 백만 | 1189 / 30 698 | [`xh`](https://github.com/mkoldaev/BibleAndroid/tree/xh) | IBhayibhile (1996) |
| 8 | 남아프리카 | [줄루어 (isiZulu)](https://github.com/mkoldaev/BibleAndroid/tree/zu) | `zu` | ~28 백만 | 1189 / 31 103 | [`zu`](https://github.com/mkoldaev/BibleAndroid/tree/zu) | IBhayibheli Elingcwele (2020) |
| 9 | 네덜란드, 벨기에, 수리남 | [네덜란드어 (Nederlands)](https://github.com/mkoldaev/BibleAndroid/tree/du) | `du` | ~25 백만 | 1189 / 31 352 | [`du`](https://github.com/mkoldaev/BibleAndroid/tree/du) | Statenvertaling |
| 10 | 네팔, 인도, 부탄 | [네팔어 (नेपाली)](https://github.com/mkoldaev/BibleAndroid/tree/ne) | `ne` | ~25 백만 | 1189 / 30 548 | [`ne`](https://github.com/mkoldaev/BibleAndroid/tree/ne) | Nepali Bible (NBS) |
| 11 | 노르웨이 | [노르웨이어 (Norsk)](https://github.com/mkoldaev/BibleAndroid/tree/no) | `no` | ~5.5 백만 | 1189 / 31 836 | [`no`](https://github.com/mkoldaev/BibleAndroid/tree/no) | Det Norsk Bibelselskap (1930) |
| 12 | 뉴질랜드 | [마오리어 (Te Reo Māori)](https://github.com/mkoldaev/BibleAndroid/tree/mi) | `mi` | ~0.2 백만 | 1189 / 31 102 | [`mi`](https://github.com/mkoldaev/BibleAndroid/tree/mi) | Te Paipera Tapu |
| 13 | 대한민국, 북한 | **▶ 한국어** | `ko` | ~82 백만 | 1189 / 31 287 | [`ko`](https://github.com/mkoldaev/BibleAndroid/tree/ko) | 개역한글판 (KRV 1961) |
| 14 | 덴마크, 그린란드 | [덴마크어 (Dansk)](https://github.com/mkoldaev/BibleAndroid/tree/da) | `da` | ~6 백만 | 1189 / 31 375 | [`da`](https://github.com/mkoldaev/BibleAndroid/tree/da) | Dansk Bibel (1931/1933) |
| 15 | 독일, 오스트리아, 스위스 | [독일어 (Deutsch)](https://github.com/mkoldaev/BibleAndroid/tree/de) | `de` | ~130 백만 | 1189 / 31 077 | [`de`](https://github.com/mkoldaev/BibleAndroid/tree/de) | Lutherbibel |
| 16 | 라오스 | [라오어 (ພາສາລາວ)](https://github.com/mkoldaev/BibleAndroid/tree/lo) | `lo` | ~7 백만 | 1189 / 30 468 | [`lo`](https://github.com/mkoldaev/BibleAndroid/tree/lo) | Lao Revised Version (2012) |
| 17 | 라트비아 | [라트비아어 (Latviešu)](https://github.com/mkoldaev/BibleAndroid/tree/lv) | `lv` | ~1.8 백만 | 1188 / 31 146 | [`lv`](https://github.com/mkoldaev/BibleAndroid/tree/lv) | Latviešu Bībele (1965) |
| 18 | 러시아 | [바슈키르어 (Башҡортса)](https://github.com/mkoldaev/BibleAndroid/tree/ba) | `ba` | ~1.2 백만 | 1189 / 30 909 | [`ba`](https://github.com/mkoldaev/BibleAndroid/tree/ba) | Изге Яҙма (2023) |
| 19 | 러시아 | [체첸어 (Нохчийн)](https://github.com/mkoldaev/BibleAndroid/tree/ce) | `ce` | ~1.5 백만 | 1189 / 31 160 | [`ce`](https://github.com/mkoldaev/BibleAndroid/tree/ce) | Делан Йозанаш |
| 20 | 러시아, 벨라루스, 카자흐스탄 | [러시아어 (Русский)](https://github.com/mkoldaev/BibleAndroid/tree/ru) | `ru` | ~255 백만 | 1191 / 31 274 | [`ru`](https://github.com/mkoldaev/BibleAndroid/tree/ru) | Синодальный перевод |
| 21 | 러시아, 벨라루스, 우크라이나, 세르비아 | [교회 슬라브어 (Словѣ́ньскъ)](https://github.com/mkoldaev/BibleAndroid/tree/cu) | `cu` | 전례용 | 1192 / 31 307 | [`cu`](https://github.com/mkoldaev/BibleAndroid/tree/cu) | Елизаветинская Библия (1757) |
| 22 | 러시아 | [타타르어 (Татарча)](https://github.com/mkoldaev/BibleAndroid/tree/tt) | `tt` | ~5 백만 | 1189 / 31 078 | [`tt`](https://github.com/mkoldaev/BibleAndroid/tree/tt) | Изге Язма (2015) |
| 23 | 러시아 | [추바시어 (Чӑвашла)](https://github.com/mkoldaev/BibleAndroid/tree/cv) | `cv` | ~1 백만 | 1189 / 31 054 | [`cv`](https://github.com/mkoldaev/BibleAndroid/tree/cv) | Сӑваплӑ Ҫыру |
| 24 | 루마니아, 몰도바 | [루마니아어 (Română)](https://github.com/mkoldaev/BibleAndroid/tree/ro) | `ro` | ~24 백만 | 1189 / 31 375 | [`ro`](https://github.com/mkoldaev/BibleAndroid/tree/ro) | Dumitru Cornilescu |
| 25 | 르완다, 우간다, 콩고-킨샤사 | [르완다어 (Ikinyarwanda)](https://github.com/mkoldaev/BibleAndroid/tree/rw) | `rw` | ~15 백만 | 1189 / 31 145 | [`rw`](https://github.com/mkoldaev/BibleAndroid/tree/rw) | Bibiliya Yera (2001) |
| 26 | 리투아니아 | [리투아니아어 (Lietuvių)](https://github.com/mkoldaev/BibleAndroid/tree/lt) | `lt` | ~3 백만 | 1189 / 31 374 | [`lt`](https://github.com/mkoldaev/BibleAndroid/tree/lt) | Lietuviška Biblija |
| 27 | 마다가스카르 | [말라가시어 (Malagasy)](https://github.com/mkoldaev/BibleAndroid/tree/mg) | `mg` | ~25 백만 | 1188 / 30 951 | [`mg`](https://github.com/mkoldaev/BibleAndroid/tree/mg) | Ny Baiboly (1865) |
| 28 | 말레이시아, 브루나이, 싱가포르 | [말레이어 (Bahasa Melayu)](https://github.com/mkoldaev/BibleAndroid/tree/ms) | `ms` | ~30 백만 | 1189 / 31 074 | [`ms`](https://github.com/mkoldaev/BibleAndroid/tree/ms) | Alkitab Berita Baik (1996) |
| 29 | 몰타 | [몰타어 (Malti)](https://github.com/mkoldaev/BibleAndroid/tree/mt) | `mt` | ~0.5 백만 | 1191 / 31 416 | [`mt`](https://github.com/mkoldaev/BibleAndroid/tree/mt) | Il-Bibbja (GBM) |
| 30 | 몽골, 중국 | [몽골어 (Монгол)](https://github.com/mkoldaev/BibleAndroid/tree/mn) | `mn` | ~6 백만 | 1189 / 31 104 | [`mn`](https://github.com/mkoldaev/BibleAndroid/tree/mn) | Ариун Библи (2013) |
| 31 | 미국, 영국, 캐나다, 오스트레일리아 | [영어 (English)](https://github.com/mkoldaev/BibleAndroid/tree/en) | `en` | ~1 500 백만 | 1189 / 31 094 | [`en`](https://github.com/mkoldaev/BibleAndroid/tree/en) | King James Version (KJV) |
| 32 | 미얀마 | [버마어 (မြန်မာဘာသာ)](https://github.com/mkoldaev/BibleAndroid/tree/my) | `my` | ~43 백만 | 1189 / 29 046 | [`my`](https://github.com/mkoldaev/BibleAndroid/tree/my) | Judson Bible (1928) |
| 33 | 바티칸 시국 | [라틴어 (Latina)](https://github.com/mkoldaev/BibleAndroid/tree/la) | `la` | 전례용 | 1191 / 31 320 | [`la`](https://github.com/mkoldaev/BibleAndroid/tree/la) | Vulgata |
| 34 | 방글라데시, 인도 | [벵골어 (বাংলা)](https://github.com/mkoldaev/BibleAndroid/tree/bn) | `bn` | ~270 백만 | 1189 / 30 491 | [`bn`](https://github.com/mkoldaev/BibleAndroid/tree/bn) | Bengali ERV |
| 35 | 베트남 | [베트남어 (Tiếng Việt)](https://github.com/mkoldaev/BibleAndroid/tree/vi) | `vi` | ~86 백만 | 1189 / 31 375 | [`vi`](https://github.com/mkoldaev/BibleAndroid/tree/vi) | Bản Truyền Thống (1934) |
| 36 | 벨라루스 | [벨라루스어 (Беларуская)](https://github.com/mkoldaev/BibleAndroid/tree/be) | `be` | ~6 백만 | 1190 / 31 151 | [`be`](https://github.com/mkoldaev/BibleAndroid/tree/be) | Пераклад Васіля Сёмухі |
| 37 | 보스니아 헤르체고비나 | [보스니아어 (Bosanski)](https://github.com/mkoldaev/BibleAndroid/tree/bs) | `bs` | ~2.5 백만 | 1189 / 31 103 | [`bs`](https://github.com/mkoldaev/BibleAndroid/tree/bs) | Biblija (Bosanski) |
| 38 | 북마케도니아 | [마케도니아어 (Македонски)](https://github.com/mkoldaev/BibleAndroid/tree/mk) | `mk` | ~2 백만 | 1189 / 31 373 | [`mk`](https://github.com/mkoldaev/BibleAndroid/tree/mk) | Македонска Библија |
| 39 | 불가리아 | [불가리아어 (Български)](https://github.com/mkoldaev/BibleAndroid/tree/bg) | `bg` | ~8 백만 | 1189 / 31 101 | [`bg`](https://github.com/mkoldaev/BibleAndroid/tree/bg) | Българска Библия (1940) |
| 40 | 브라질, 포르투갈, 앙골라, 모잠비크 | [포르투갈어 (Português)](https://github.com/mkoldaev/BibleAndroid/tree/pt) | `pt` | ~265 백만 | 1189 / 31 100 | [`pt`](https://github.com/mkoldaev/BibleAndroid/tree/pt) | João Ferreira de Almeida |
| 41 | 세르비아, 몬테네그로, 보스니아 헤르체고비나 | [세르비아어 (Српски)](https://github.com/mkoldaev/BibleAndroid/tree/sr) | `sr` | ~9 백만 | 1189 / 31 375 | [`sr`](https://github.com/mkoldaev/BibleAndroid/tree/sr) | Даничић–Караџић |
| 42 | 소말리아, 에티오피아, 지부티 | [소말리아어 (Soomaali)](https://github.com/mkoldaev/BibleAndroid/tree/so) | `so` | ~22 백만 | 1189 / 31 103 | [`so`](https://github.com/mkoldaev/BibleAndroid/tree/so) | Kitaabka Quduuska ah (2018) |
| 43 | 스리랑카 | [싱할라어 (සිංහල)](https://github.com/mkoldaev/BibleAndroid/tree/si) | `si` | ~17 백만 | 1189 / 31 102 | [`si`](https://github.com/mkoldaev/BibleAndroid/tree/si) | Sinhala NRSV |
| 44 | 스웨덴, 핀란드 | [스웨덴어 (Svenska)](https://github.com/mkoldaev/BibleAndroid/tree/sv) | `sv` | ~10.5 백만 | 1189 / 31 424 | [`sv`](https://github.com/mkoldaev/BibleAndroid/tree/sv) | Svenska 1917 |
| 45 | 스페인, 안도라 | [카탈로니아어 (Català)](https://github.com/mkoldaev/BibleAndroid/tree/ca) | `ca` | ~10 백만 | 1189 / 31 012 | [`ca`](https://github.com/mkoldaev/BibleAndroid/tree/ca) | Bíblia Catalana Interconfessional |
| 46 | 스페인, 멕시코, 아르헨티나, 콜롬비아 | [스페인어 (Español)](https://github.com/mkoldaev/BibleAndroid/tree/es) | `es` | ~560 백만 | 1189 / 31 056 | [`es`](https://github.com/mkoldaev/BibleAndroid/tree/es) | Reina-Valera |
| 47 | 스페인, 프랑스 | [바스크어 (Euskara)](https://github.com/mkoldaev/BibleAndroid/tree/eu) | `eu` | ~0.8 백만 | 1189 / 30 846 | [`eu`](https://github.com/mkoldaev/BibleAndroid/tree/eu) | Elizen Arteko Biblia (2008) |
| 48 | 스페인 | [갈리시아어 (Galego)](https://github.com/mkoldaev/BibleAndroid/tree/gl) | `gl` | ~2.4 백만 | 1188 / 31 280 | [`gl`](https://github.com/mkoldaev/BibleAndroid/tree/gl) | A Biblia Galega (SEPT) |
| 49 | 슬로바키아 | [슬로바키아어 (Slovenčina)](https://github.com/mkoldaev/BibleAndroid/tree/sk) | `sk` | ~5.4 백만 | 1197 / 31 711 | [`sk`](https://github.com/mkoldaev/BibleAndroid/tree/sk) | Katolícky preklad SSV |
| 50 | 슬로베니아 | [슬로베니아어 (Slovenščina)](https://github.com/mkoldaev/BibleAndroid/tree/sl) | `sl` | ~2.5 백만 | 1189 / 31 102 | [`sl`](https://github.com/mkoldaev/BibleAndroid/tree/sl) | Slovenski standardni prevod |
| 51 | 시리아, 이라크, 레바논 | [시리아어 (ܣܘܪܝܝܐ)](https://github.com/mkoldaev/BibleAndroid/tree/syr) | `syr` | 전례용 | 1199 / 33 546 | [`syr`](https://github.com/mkoldaev/BibleAndroid/tree/syr) | Peshitta |
| 52 | 아르메니아 | [아르메니아어 (Հայերեն)](https://github.com/mkoldaev/BibleAndroid/tree/hy) | `hy` | ~6 백만 | 1195 / 31 544 | [`hy`](https://github.com/mkoldaev/BibleAndroid/tree/hy) | Etchmiadzin (1994) |
| 53 | 아이슬란드 | [아이슬란드어 (Íslenska)](https://github.com/mkoldaev/BibleAndroid/tree/is) | `is` | ~0.38 백만 | 1189 / 31 383 | [`is`](https://github.com/mkoldaev/BibleAndroid/tree/is) | Íslenska Biblían (1981) |
| 54 | 아이티 | [아이티어 (Kreyòl)](https://github.com/mkoldaev/BibleAndroid/tree/ht) | `ht` | ~12 백만 | 1189 / 31 103 | [`ht`](https://github.com/mkoldaev/BibleAndroid/tree/ht) | Bib La (BSA) |
| 55 | 아일랜드 | [아일랜드어 (Gaeilge)](https://github.com/mkoldaev/BibleAndroid/tree/ga) | `ga` | ~1.8 백만 | 1189 / 31 102 | [`ga`](https://github.com/mkoldaev/BibleAndroid/tree/ga) | An Bíobla Naofa (1817) |
| 56 | 아제르바이잔 | [아제르바이잔어 (Azərbaycan)](https://github.com/mkoldaev/BibleAndroid/tree/az) | `az` | ~35 백만 | 1189 / 31 057 | [`az`](https://github.com/mkoldaev/BibleAndroid/tree/az) | Müqəddəs Kitab |
| 57 | 아프가니스탄, 파키스탄 | [파슈토어 (پښتو)](https://github.com/mkoldaev/BibleAndroid/tree/ps) | `ps` | ~55 백만 | 1189 / 30 280 | [`ps`](https://github.com/mkoldaev/BibleAndroid/tree/ps) | Pashto Bible (2019) |
| 58 | 알바니아, 코소보 | [알바니아어 (Shqip)](https://github.com/mkoldaev/BibleAndroid/tree/sq) | `sq` | ~7.5 백만 | 1189 / 31 375 | [`sq`](https://github.com/mkoldaev/BibleAndroid/tree/sq) | Bibla Shqip |
| 59 | 에리트리아, 에티오피아 | [티그리냐어 (ትግርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/ti) | `ti` | ~9 백만 | 1189 / 30 740 | [`ti`](https://github.com/mkoldaev/BibleAndroid/tree/ti) | መጽሓፍ ቅዱስ (Tigrinya) |
| 60 | 에스토니아 | [에스토니아어 (Eesti)](https://github.com/mkoldaev/BibleAndroid/tree/et) | `et` | ~1.1 백만 | 1189 / 31 458 | [`et`](https://github.com/mkoldaev/BibleAndroid/tree/et) | Eesti Piibel (1997) |
| 61 | 에티오피아, 케냐 | [오로모어 (Afaan Oromoo)](https://github.com/mkoldaev/BibleAndroid/tree/om) | `om` | ~40 백만 | 1189 / 31 068 | [`om`](https://github.com/mkoldaev/BibleAndroid/tree/om) | Macaafa Qulqulluu |
| 62 | 에티오피아 | [암하라어 (አማርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/am) | `am` | ~57 백만 | 1189 / 30 356 | [`am`](https://github.com/mkoldaev/BibleAndroid/tree/am) | Haile Selassie 1962 |
| 63 | 영국 | [웨일스어 (Cymraeg)](https://github.com/mkoldaev/BibleAndroid/tree/cy) | `cy` | ~0.9 백만 | 1189 / 30 764 | [`cy`](https://github.com/mkoldaev/BibleAndroid/tree/cy) | Beibl Cymraeg (2015) |
| 64 | 영국 | [스코틀랜드 게일어 (Gàidhlig)](https://github.com/mkoldaev/BibleAndroid/tree/gd) | `gd` | ~0.1 백만 | 1189 / 31 104 | [`gd`](https://github.com/mkoldaev/BibleAndroid/tree/gd) | Am Bìoball Gàidhlig |
| 65 | 우즈베키스탄, 아프가니스탄 | [우즈베크어 (Oʻzbekcha)](https://github.com/mkoldaev/BibleAndroid/tree/uz) | `uz` | ~45 백만 | 1189 / 31 161 | [`uz`](https://github.com/mkoldaev/BibleAndroid/tree/uz) | Muqaddas Kitob (UZB) |
| 66 | 우크라이나 | [우크라이나어 (Українська)](https://github.com/mkoldaev/BibleAndroid/tree/uk) | `uk` | ~35 백만 | 1190 / 31 171 | [`uk`](https://github.com/mkoldaev/BibleAndroid/tree/uk) | Переклад Івана Огієнка |
| 67 | 이란, 아프가니스탄 | [페르시아어 (فارسی)](https://github.com/mkoldaev/BibleAndroid/tree/fa) | `fa` | ~110 백만 | 1189 / 31 052 | [`fa`](https://github.com/mkoldaev/BibleAndroid/tree/fa) | Tarjumeh-ye Qadim |
| 68 | 이스라엘 | [히브리어 (עברית)](https://github.com/mkoldaev/BibleAndroid/tree/heb) | `heb` | ~9.5 백만 | 1189 / 31 102 | [`heb`](https://github.com/mkoldaev/BibleAndroid/tree/heb) | Masoretic OT + NT |
| 69 | 이집트, 사우디아라비아, 이라크, 모로코 | [아랍어 (العربية)](https://github.com/mkoldaev/BibleAndroid/tree/ara) | `ara` | ~380 백만 | 1189 / 31 102 | [`ara`](https://github.com/mkoldaev/BibleAndroid/tree/ara) | Smith & Van Dyke |
| 70 | 이탈리아, 스위스 | [이탈리아어 (Italiano)](https://github.com/mkoldaev/BibleAndroid/tree/it) | `it` | ~68 백만 | 1189 / 31 102 | [`it`](https://github.com/mkoldaev/BibleAndroid/tree/it) | Riveduta / Diodati |
| 71 | 인도네시아 | [인도네시아어 (Bahasa Indonesia)](https://github.com/mkoldaev/BibleAndroid/tree/id) | `id` | ~200 백만 | 1189 / 31 172 | [`id`](https://github.com/mkoldaev/BibleAndroid/tree/id) | Alkitab Indonesia (TL) |
| 72 | 인도네시아 | [자바어 (Basa Jawa)](https://github.com/mkoldaev/BibleAndroid/tree/jv) | `jv` | ~80 백만 | 1189 / 31 172 | [`jv`](https://github.com/mkoldaev/BibleAndroid/tree/jv) | Kitab Suci (LAI) |
| 73 | 인도네시아 | [순다어 (Basa Sunda)](https://github.com/mkoldaev/BibleAndroid/tree/su) | `su` | ~42 백만 | 1189 / 30 247 | [`su`](https://github.com/mkoldaev/BibleAndroid/tree/su) | Kitab Suci (LAI) |
| 74 | 일본 | [일본어 (日本語)](https://github.com/mkoldaev/BibleAndroid/tree/jap) | `jap` | ~125 백만 | 1189 / 31 387 | [`jap`](https://github.com/mkoldaev/BibleAndroid/tree/jap) | 口語訳聖書 (Kougo-yaku) |
| 75 | 조지아 | [조지아어 (ქართული)](https://github.com/mkoldaev/BibleAndroid/tree/ka) | `ka` | ~4 백만 | 1191 / 31 319 | [`ka`](https://github.com/mkoldaev/BibleAndroid/tree/ka) | Georgian Patriarchate |
| 76 | 중국, 카자흐스탄 | [위구르어 (ئۇيغۇرچە)](https://github.com/mkoldaev/BibleAndroid/tree/ug) | `ug` | ~13 백만 | 1189 / 30 779 | [`ug`](https://github.com/mkoldaev/BibleAndroid/tree/ug) | Муқәддәс Китап |
| 77 | 중국, 대만, 싱가포르 | [중국어 (中文)](https://github.com/mkoldaev/BibleAndroid/tree/zh) | `zh` | ~1 140 백만 | 1189 / 31 032 | [`zh`](https://github.com/mkoldaev/BibleAndroid/tree/zh) | 和合本 (CUV) |
| 78 | 짐바브웨, 모잠비크 | [쇼나어 (chiShona)](https://github.com/mkoldaev/BibleAndroid/tree/sn) | `sn` | ~14 백만 | 1189 / 31 104 | [`sn`](https://github.com/mkoldaev/BibleAndroid/tree/sn) | Bhaibheri Dzvene (1949) |
| 79 | 체코 | [체코어 (Čeština)](https://github.com/mkoldaev/BibleAndroid/tree/cs) | `cs` | ~10.7 백만 | 1189 / 31 353 | [`cs`](https://github.com/mkoldaev/BibleAndroid/tree/cs) | Bible kralická (BKR) |
| 80 | 카자흐스탄 | [카자흐어 (Қазақша)](https://github.com/mkoldaev/BibleAndroid/tree/kk) | `kk` | ~16 백만 | 1189 / 31 062 | [`kk`](https://github.com/mkoldaev/BibleAndroid/tree/kk) | Киелі Кітап |
| 81 | 캄보디아 | [크메르어 (ភាសាខ្មែរ)](https://github.com/mkoldaev/BibleAndroid/tree/km) | `km` | ~18 백만 | 1189 / 31 102 | [`km`](https://github.com/mkoldaev/BibleAndroid/tree/km) | Khmer Standard Version (2005) |
| 82 | 콩고-킨샤사, 콩고-브라자빌 | [링갈라어 (Lingála)](https://github.com/mkoldaev/BibleAndroid/tree/ln) | `ln` | ~40 백만 | 1188 / 31 148 | [`ln`](https://github.com/mkoldaev/BibleAndroid/tree/ln) | Biblia Lingala (2020) |
| 83 | 크로아티아, 보스니아 헤르체고비나 | [크로아티아어 (Hrvatski)](https://github.com/mkoldaev/BibleAndroid/tree/hr) | `hr` | ~5.5 백만 | 1191 / 31 607 | [`hr`](https://github.com/mkoldaev/BibleAndroid/tree/hr) | Biblija (Hrvatski) |
| 84 | 키르기스스탄 | [키르기스어 (Кыргызча)](https://github.com/mkoldaev/BibleAndroid/tree/ky) | `ky` | ~5 백만 | 1189 / 31 129 | [`ky`](https://github.com/mkoldaev/BibleAndroid/tree/ky) | Ыйык Китеп (2004) |
| 85 | 타지키스탄 | [타지크어 (Тоҷикӣ)](https://github.com/mkoldaev/BibleAndroid/tree/tg) | `tg` | ~10 백만 | 1189 / 31 164 | [`tg`](https://github.com/mkoldaev/BibleAndroid/tree/tg) | Китоби Муқаддас (1992) |
| 86 | 탄자니아, 케냐, 우간다, 콩고-킨샤사 | [스와힐리어 (Kiswahili)](https://github.com/mkoldaev/BibleAndroid/tree/sw) | `sw` | ~100 백만 | 1189 / 31 052 | [`sw`](https://github.com/mkoldaev/BibleAndroid/tree/sw) | Swahili Union Version (SUV) |
| 87 | 태국 | [태국어 (ไทย)](https://github.com/mkoldaev/BibleAndroid/tree/th) | `th` | ~61 백만 | 1189 / 31 375 | [`th`](https://github.com/mkoldaev/BibleAndroid/tree/th) | Thai KJV |
| 88 | 터키, 이라크, 이란, 시리아 | [쿠르드어 (Kurdî)](https://github.com/mkoldaev/BibleAndroid/tree/ku) | `ku` | ~30 백만 | 1189 / 31 103 | [`ku`](https://github.com/mkoldaev/BibleAndroid/tree/ku) | Kitêba Pîroz |
| 89 | 터키, 키프로스 | [터키어 (Türkçe)](https://github.com/mkoldaev/BibleAndroid/tree/tr) | `tr` | ~88 백만 | 1189 / 29 688 | [`tr`](https://github.com/mkoldaev/BibleAndroid/tree/tr) | Kutsal Kitap (Yeni Çeviri) |
| 90 | 투르크메니스탄 | [투르크멘어 (Türkmençe)](https://github.com/mkoldaev/BibleAndroid/tree/tk) | `tk` | ~7 백만 | 1189 / 30 540 | [`tk`](https://github.com/mkoldaev/BibleAndroid/tree/tk) | Mukaddes Kitap (2016) |
| 91 | 파라과이, 아르헨티나 | [과라니어 (Avañe'ẽ)](https://github.com/mkoldaev/BibleAndroid/tree/gn) | `gn` | ~6.5 백만 | 1189 / 31 101 | [`gn`](https://github.com/mkoldaev/BibleAndroid/tree/gn) | Ñandejára Ñe'ẽ |
| 92 | 파키스탄, 인도 | [우르두어 (اردو)](https://github.com/mkoldaev/BibleAndroid/tree/ur) | `ur` | ~230 백만 | 1189 / 30 679 | [`ur`](https://github.com/mkoldaev/BibleAndroid/tree/ur) | Urdu Revised Version (OV) |
| 93 | 파키스탄, 인도 | [신디어 (سنڌي)](https://github.com/mkoldaev/BibleAndroid/tree/sd) | `sd` | ~35 백만 | 1189 / 31 103 | [`sd`](https://github.com/mkoldaev/BibleAndroid/tree/sd) | Sindhi Bible |
| 94 | 파키스탄, 인도 | [펀잡어 (ਪੰਜਾਬੀ)](https://github.com/mkoldaev/BibleAndroid/tree/pa) | `pa` | ~120 백만 | 1189 / 31 104 | [`pa`](https://github.com/mkoldaev/BibleAndroid/tree/pa) | Punjabi IRV |
| 95 | 페루, 볼리비아, 에콰도르 | [케추아어 (Runasimi)](https://github.com/mkoldaev/BibleAndroid/tree/qu) | `qu` | ~8 백만 | 1189 / 30 871 | [`qu`](https://github.com/mkoldaev/BibleAndroid/tree/qu) | Diospa Simin Qellqa (2010) |
| 96 | 폴란드 | [폴란드어 (Polski)](https://github.com/mkoldaev/BibleAndroid/tree/pl) | `pl` | ~40 백만 | 1189 / 62 419 | [`pl`](https://github.com/mkoldaev/BibleAndroid/tree/pl) | Biblia Gdańska (1881) |
| 97 | 프랑스, 벨기에, 스위스, 캐나다 | [프랑스어 (Français)](https://github.com/mkoldaev/BibleAndroid/tree/fr) | `fr` | ~310 백만 | 1189 / 31 102 | [`fr`](https://github.com/mkoldaev/BibleAndroid/tree/fr) | Louis Segond (1910) |
| 98 | 핀란드 | [핀란드어 (Suomi)](https://github.com/mkoldaev/BibleAndroid/tree/fi) | `fi` | ~5.5 백만 | 1189 / 31 360 | [`fi`](https://github.com/mkoldaev/BibleAndroid/tree/fi) | Pyhä Raamattu (1933/1938) |
| 99 | 필리핀 | [세부아노어 (Cebuano)](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | `ceb` | ~25 백만 | 1189 / 31 102 | [`ceb`](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | Ang Biblia (PBS) |
| 100 | 필리핀 | [필리핀어 (Tagalog)](https://github.com/mkoldaev/BibleAndroid/tree/tl) | `tl` | ~83 백만 | 1189 / 31 102 | [`tl`](https://github.com/mkoldaev/BibleAndroid/tree/tl) | Ang Dating Biblia (1905) |
| 101 | 헝가리 | [헝가리어 (Magyar)](https://github.com/mkoldaev/BibleAndroid/tree/hu) | `hu` | ~13 백만 | 1189 / 31 340 | [`hu`](https://github.com/mkoldaev/BibleAndroid/tree/hu) | Károli Gáspár |
| 102 | 인도 | [마라티어 (मराठी)](https://github.com/mkoldaev/BibleAndroid/tree/mr) | `mr` | ~95 백만 | 1189 / 30 441 | [`mr`](https://github.com/mkoldaev/BibleAndroid/tree/mr) | Marathi OV (BSI) |
| 103 | 인도 | [힌디어 (हिन्दी)](https://github.com/mkoldaev/BibleAndroid/tree/hin) | `hin` | ~610 백만 | 1189 / 31 066 | [`hin`](https://github.com/mkoldaev/BibleAndroid/tree/hin) | Hindi OV (BSI) |
| 104 | 인도 | [아삼어 (অসমীয়া)](https://github.com/mkoldaev/BibleAndroid/tree/as) | `as` | ~15 백만 | 1189 / 31 093 | [`as`](https://github.com/mkoldaev/BibleAndroid/tree/as) | Assamese OV (BSI) |
| 105 | 인도 | [구자라트어 (ગુજરાતી)](https://github.com/mkoldaev/BibleAndroid/tree/gu) | `gu` | ~60 백만 | 1189 / 30 928 | [`gu`](https://github.com/mkoldaev/BibleAndroid/tree/gu) | Gujarati OV (BSI) |
| 106 | 인도 | [오리야어 (ଓଡ଼ିଆ)](https://github.com/mkoldaev/BibleAndroid/tree/or) | `or` | ~35 백만 | 1189 / 31 102 | [`or`](https://github.com/mkoldaev/BibleAndroid/tree/or) | Odia OV (BSI) |
| 107 | 인도, 스리랑카, 싱가포르 | [타밀어 (தமிழ்)](https://github.com/mkoldaev/BibleAndroid/tree/tam) | `tam` | ~85 백만 | 1189 / 31 303 | [`tam`](https://github.com/mkoldaev/BibleAndroid/tree/tam) | Tamil OV (BSI) |
| 108 | 인도 | [텔루구어 (తెలుగు)](https://github.com/mkoldaev/BibleAndroid/tree/te) | `te` | ~95 백만 | 1189 / 31 100 | [`te`](https://github.com/mkoldaev/BibleAndroid/tree/te) | Telugu OV (BSI) |
| 109 | 인도 | [칸나다어 (ಕನ್ನಡ)](https://github.com/mkoldaev/BibleAndroid/tree/kn) | `kn` | ~55 백만 | 1189 / 31 103 | [`kn`](https://github.com/mkoldaev/BibleAndroid/tree/kn) | Kannada BSI |
| 110 | 인도 | [말라얄람어 (മലയാളം)](https://github.com/mkoldaev/BibleAndroid/tree/ml) | `ml` | ~38 백만 | 1189 / 31 098 | [`ml`](https://github.com/mkoldaev/BibleAndroid/tree/ml) | Satyavedapustakam (1910) |
