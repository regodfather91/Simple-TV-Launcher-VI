import groovy.json.JsonSlurper
import java.io.ByteArrayOutputStream
import java.util.Properties

plugins {
    id("com.android.application")
}

// Release signing: keystore.properties (storeFile, storePassword, keyAlias, keyPassword) lives in the project root
// and is never published. Without it the build falls back to the debug key.
val ksProps = Properties().apply {
    val f = rootProject.file("keystore.properties")
    if (f.exists()) f.reader(Charsets.UTF_8).use { load(it) }
}

// Таблица переводов пишется в translations.json как [русский, английский, украинский, вьетнамский], а в APK уезжает без русских фраз:
// вместо них трёхбайтные ключи (младшие байты String.hashCode), читает это L.java.
abstract class PackWords : DefaultTask() {
    @get:InputFile abstract val table: RegularFileProperty
    @get:OutputDirectory abstract val output: DirectoryProperty

    @TaskAction fun pack() {
        val rows = (JsonSlurper().parse(table.get().asFile, "UTF-8") as List<*>).map { row -> (row as List<*>).map { it as String } }
        check(rows.all { it.size == 4 }) { "translations.json: ожидается [ru, en, uk, vi] в каждой строке" }
        check(rows.size <= 0xFFFF) { "translations.json: слишком много фраз для двухбайтного счётчика" }
        check(rows.all { row -> row.none { '\u0000' in it } }) { "translations.json: нулевой символ внутри фразы" }
        val keys = rows.map { it[0].hashCode() and 0xFFFFFF }
        check(keys.toSet().size == rows.size) { "translations.json: фраза записана дважды или у двух фраз совпал ключ" }
        val bytes = ByteArrayOutputStream()
        bytes.write(rows.size shr 8)
        bytes.write(rows.size)
        keys.forEach { bytes.write(it shr 16); bytes.write(it shr 8); bytes.write(it) }
        // Три последовательных блока: en, uk, vi. Пусто — исходный русский текст.
        val words = (1..3).flatMap { column -> rows.map { if (it[column] == it[0]) "" else it[column] } }
        bytes.write(words.joinToString("\u0000").toByteArray(Charsets.UTF_8))
        val outFile = output.get().file("words").asFile
        outFile.parentFile.mkdirs()
        outFile.writeBytes(bytes.toByteArray())
    }
}

androidComponents {
    onVariants { variant ->
        val words = tasks.register<PackWords>("pack${variant.name.replaceFirstChar { it.uppercase() }}Words") {
            table.set(layout.projectDirectory.file("translations.json"))
        }
        variant.sources.assets?.addGeneratedSourceDirectory(words, PackWords::output)
    }
}

android {
    namespace = "com.simpletvlauncher"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.simpletvlauncher"
        minSdk = 24
        targetSdk = 34
        versionCode = 33
        versionName = "2.0"
    }

    signingConfigs {
        if (ksProps.getProperty("storeFile") != null) {
            create("release") {
                storeFile = file(ksProps.getProperty("storeFile"))
                storePassword = ksProps.getProperty("storePassword")
                keyAlias = ksProps.getProperty("keyAlias")
                keyPassword = ksProps.getProperty("keyPassword")
            }
        }
    }

    buildTypes {
        debug { signingConfig = signingConfigs.findByName("release") ?: signingConfigs.getByName("debug") }
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
            signingConfig = signingConfigs.findByName("release") ?: signingConfigs.getByName("debug")
        }
    }

    packaging {
        resources {
            excludes += setOf("kotlin/**", "META-INF/*.version", "META-INF/com/android/build/gradle/**", "META-INF/version-control-info.textproto", "DebugProbesKt.bin")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
