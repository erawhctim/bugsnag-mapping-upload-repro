import com.android.build.api.dsl.ApplicationExtension
import com.android.build.api.dsl.LibraryExtension
import org.gradle.api.JavaVersion.VERSION_21
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_21
import org.jetbrains.kotlin.gradle.dsl.KotlinAndroidProjectExtension
import org.jetbrains.kotlin.gradle.dsl.KotlinJvmProjectExtension

plugins {
  alias(libs.plugins.agpApp) apply false
  alias(libs.plugins.agpLibrary) apply false
  alias(libs.plugins.bugsnag) apply false
  alias(libs.plugins.kotlin) apply false
  alias(libs.plugins.compose) apply false
  alias(libs.plugins.kotlinAndroid) apply false
}


subprojects {
  pluginManager.withPlugin("org.jetbrains.kotlin.jvm") {
    configure<KotlinJvmProjectExtension> { compilerOptions.jvmTarget.set(JVM_21) }
  }

  pluginManager.withPlugin("org.jetbrains.kotlin.android") {
    configure<KotlinAndroidProjectExtension> { compilerOptions.jvmTarget.set(JVM_21) }
  }

  pluginManager.withPlugin("java") {
    configure<JavaPluginExtension> {
      sourceCompatibility = VERSION_21
      targetCompatibility = VERSION_21
    }
  }

  pluginManager.withPlugin("com.android.application") {
    configure<ApplicationExtension> {
      compileOptions {
        sourceCompatibility = VERSION_21
        targetCompatibility = VERSION_21
      }
    }
  }

  pluginManager.withPlugin("com.android.library") {
    configure<LibraryExtension> {
      compileOptions {
        sourceCompatibility = VERSION_21
        targetCompatibility = VERSION_21
      }
    }
  }
}