import groovy.json.JsonSlurper
import java.util.Properties

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
}

// Выбранный язык сборки: -PLANG=ru (по умолчанию ru)
val targetLang: String = (project.findProperty("LANG") as String?)?.trim()?.ifEmpty { null } ?: "tam"

// Читаем метаданные выбранного языка из config/languages.json
@Suppress("UNCHECKED_CAST")
val langConfig: Map<String, Any> = run {
    val file = rootProject.file("config/languages.json")
    if (!file.exists()) {
        mapOf(
            "code" to "ru",
            "applicationId" to "site.theholybible.rubible",
            "appName" to "Библия",
            "iconLabel" to "Библия",
            "versionCode" to 100,
            "versionName" to "2.0.0",
        )
    } else {
        val list = JsonSlurper().parse(file) as List<Map<String, Any>>
        list.firstOrNull { it["code"] == targetLang }
            ?: error("Язык '$targetLang' не найден в config/languages.json")
    }
}

val resolvedAppId = (project.findProperty("APP_ID") as String?)
    ?: (langConfig["applicationId"] as String)
// Короткое название для иконки в лаунчере Android (например, "Библия", "Holy Bible", "Biblija")
val resolvedAppName = (project.findProperty("APP_NAME") as String?)
    ?: (langConfig["iconLabel"] as String?)
    ?: (langConfig["appName"] as String)
val resolvedVersionCode = (project.findProperty("VERSION_CODE") as String?)?.toIntOrNull()
    ?: (langConfig["versionCode"] as Number).toInt()
val resolvedVersionName = (project.findProperty("VERSION_NAME") as String?)
    ?: (langConfig["versionName"] as String)

fun escapeAndroidString(value: String): String = value
    .replace("\\", "\\\\")
    .replace("\"", "\\\"")
    .replace("'", "\\'")
    .replace("&", "&amp;")
    .replace("<", "&lt;")
    .replace(">", "&gt;")

// Читаем .env (если существует локально) + signing.properties + переменные окружения
fun loadDotEnv(file: File): Map<String, String> {
    if (!file.exists()) return emptyMap()
    val map = mutableMapOf<String, String>()
    file.readLines(Charsets.UTF_8).forEach { raw ->
        val line = raw.trim()
        if (line.isEmpty() || line.startsWith("#")) return@forEach
        val eq = line.indexOf('=')
        if (eq > 0) {
            val k = line.substring(0, eq).trim()
            val v = line.substring(eq + 1).trim().removeSurrounding("\"").removeSurrounding("'")
            if (k.isNotEmpty()) map[k] = v
        }
    }
    return map
}

val dotEnv = loadDotEnv(rootProject.file(".env"))
val signingProps = Properties().apply {
    val f = rootProject.file("signing.properties")
    if (f.exists()) f.inputStream().use { load(it) }
}
val ksPath: String? = System.getenv("KEYSTORE_PATH") ?: dotEnv["KEYSTORE_PATH"] ?: signingProps.getProperty("storeFile")
val ksPass: String? = System.getenv("KEYSTORE_PASSWORD") ?: dotEnv["KEYSTORE_PASSWORD"] ?: signingProps.getProperty("storePassword")
val ksAlias: String? = System.getenv("KEY_ALIAS") ?: dotEnv["KEY_ALIAS"] ?: signingProps.getProperty("keyAlias")
val ksKeyPass: String? = System.getenv("KEY_PASSWORD") ?: dotEnv["KEY_PASSWORD"] ?: signingProps.getProperty("keyPassword")
val hasReleaseSigning = !ksPath.isNullOrBlank() && !ksPass.isNullOrBlank() && !ksAlias.isNullOrBlank() && rootProject.file(ksPath).exists()

// Маппинг нестандартных кодов из BibleXML в Android BCP-47 locale для фильтрации ресурсов
val androidLocaleMap = mapOf(
    "ara" to "ar",
    "heb" to "iw",
    "hin" to "hi",
    "jap" to "ja",
    "du" to "nl",
    "gr" to "el",
    "tam" to "ta",
)
val resolvedAndroidLocale = androidLocaleMap[targetLang]
    ?: targetLang.takeIf { it.matches(Regex("^[a-z]{2,3}$")) }

android {
    namespace = "in.dobro.bible"
    compileSdk = 36

    defaultConfig {
        applicationId = resolvedAppId
        minSdk = 24
        targetSdk = 36
        versionCode = resolvedVersionCode
        versionName = resolvedVersionName

        // Оставляем системные ресурсы только для выбранного языка (+ en как fallback)
        resourceConfigurations += listOfNotNull("en", resolvedAndroidLocale).distinct()

        resValue("string", "app_name", escapeAndroidString(resolvedAppName))
        buildConfigField("String", "BIBLE_LANG", "\"$targetLang\"")
        buildConfigField("int", "DB_VERSION", "$resolvedVersionCode")

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    signingConfigs {
        if (hasReleaseSigning) {
            create("release") {
                storeFile = rootProject.file(ksPath!!)
                storePassword = ksPass
                keyAlias = ksAlias
                keyPassword = ksKeyPass ?: ksPass
            }
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            if (hasReleaseSigning) {
                signingConfig = signingConfigs.getByName("release")
            }
        }
        debug {
            isMinifyEnabled = false
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }

    buildFeatures {
        compose = true
        buildConfig = true
    }

    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

dependencies {
    val composeBom = platform("androidx.compose:compose-bom:2024.12.01")
    implementation(composeBom)

    implementation("androidx.core:core-ktx:1.15.0")
    implementation("androidx.activity:activity-compose:1.9.3")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.7")
    implementation("androidx.lifecycle:lifecycle-runtime-compose:2.8.7")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.7")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.9.0")

    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.foundation:foundation")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.material:material-icons-core")

    // Встроенный SQLite с гарантированным FTS5 (unicode61 + trigram) и поддержкой 16 KB page size
    implementation("androidx.sqlite:sqlite-bundled:2.5.0")

    testImplementation("junit:junit:4.13.2")
    debugImplementation("androidx.compose.ui:ui-tooling")
}
