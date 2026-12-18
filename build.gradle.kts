import java.util.Properties

plugins {
    alias(libs.plugins.androidApplication) apply false
    alias(libs.plugins.androidLibrary) apply false
    alias(libs.plugins.androidKotlinMultiplatformLibrary) apply false
    alias(libs.plugins.composeMultiplatform) apply false
    alias(libs.plugins.composeCompiler) apply false
    alias(libs.plugins.kotlinMultiplatform) apply false
    alias(libs.plugins.kotlinCocoapods) apply false
    alias(libs.plugins.mavenPublish) apply false
}

// 1. local.properties 로드
val localProperties = Properties()
val localPropertiesFile = rootProject.file("local.properties")
if (localPropertiesFile.exists()) {
    localPropertiesFile.inputStream().use { localProperties.load(it) }
}

// 2. 통합 시크릿 로더 정의
fun getPublishSecret(key: String): String? {
    return System.getenv(key) 
        ?: project.findProperty(key)?.toString() 
        ?: localProperties.getProperty(key)
}

// 3. 서브 프로젝트에서 사용할 수 있도록 extra 속성에 함수 저장
allprojects {
    extra.set("getPublishSecret", ::getPublishSecret)
}
