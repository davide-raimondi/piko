plugins {
  alias(libs.plugins.android.application)
}

android {
  namespace = "com.davideraimondi.piko"
  compileSdk = 36

  defaultConfig {
    applicationId = "com.davideraimondi.piko"
    minSdk = 24
    targetSdk = 36
    versionCode = 1
    versionName = "1.0"
  }

  buildTypes {
    release {
      isMinifyEnabled = false
      proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
    }
  }

  compileOptions {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
  }

  buildFeatures {
    compose = false
    aidl = false
    buildConfig = false
    shaders = false
  }

  packaging {
    resources {
      excludes += "/META-INF/{AL2.0,LGPL2.1}"
    }
  }
}

kotlin {
  jvmToolchain(17)
}

val syncWebGame by tasks.registering(Copy::class) {
  from(rootProject.projectDir.parentFile.resolve("index.html"))
  into(layout.projectDirectory.dir("src/main/assets"))
}

tasks.named("preBuild") {
  dependsOn(syncWebGame)
}

dependencies {
  implementation(libs.androidx.core.ktx)
}
