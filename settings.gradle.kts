pluginManagement {
    repositories {
        maven { url = uri("https://maven.aliyun.com/repository/google") } // 👈 ВАЖНО
        maven { url = uri("https://maven.aliyun.com/repository/public") }
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositories {
        maven { url = uri("https://maven.aliyun.com/repository/google") } // 👈 ВАЖНО
        maven { url = uri("https://maven.aliyun.com/repository/public") }
        google()
        mavenCentral()
    }
}

rootProject.name = "Lab3Activity"
include(":app")