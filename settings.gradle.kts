pluginManagement {
    repositories {
        // Mirror Myket: دسترسی سریع و بدون تحریم به کتابخانه‌های اندروید
        maven { url = uri("https://maven.myket.ir/") }
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        // Mirror Myket به‌عنوان مخزن اصلی پروژه
        maven { url = uri("https://maven.myket.ir/") }
        google()
        mavenCentral()
    }
}

rootProject.name = "ToDoApp"
include(":app")
