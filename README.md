# اپ مدیریت کارهای روزانه (To-Do App)

پروژه‌ای برای درس برنامه‌نویسی دستگاه‌های سیار با **Kotlin** و **Jetpack Compose**.
مخزن‌ها از **میرور مایکت** (`https://maven.myket.ir/`) دریافت می‌شوند.

## ویژگی‌ها

- افزودن، ویرایش و حذف کارها
- علامت‌زدن کارها به‌عنوان انجام‌شده (خط‌خوردگی عنوان)
- نمایش لیست کارها در `LazyColumn`
- فیلتر لیست: همه / در انتظار / انجام‌شده
- حذف گروهی کارهای انجام‌شده
- حالت تاریک/روشن (ذخیره در DataStore)
- نمایش حالت خالی لیست

## معماری و تکنولوژی‌ها

| بخش | تکنولوژی |
|-----|----------|
| زبان | Kotlin 2.0 |
| UI | Jetpack Compose + Material 3 |
| ذخیره‌سازی کارها | Room (SQLite) |
| ذخیره‌سازی ترجیحات | DataStore (Preferences) |
| معماری | MVVM (ViewModel + StateFlow + Repository) |
| بیلد | Gradle Kotlin DSL + Version Catalog |

## ساختار پروژه

```
app/src/main/java/com/example/todoapp/
├── MainActivity.kt            # نقطه ورود و راه‌اندازی Compose
├── TodoApplication.kt         # Manual Dependency Injection
├── TodoViewModel.kt           # منطق و وضعیت UI
├── data/
│   ├── Task.kt                # Entity کار (Room)
│   ├── TaskDao.kt             # DAO با Flow
│   ├── AppDatabase.kt         # دیتابیس Room
│   ├── TaskRepository.kt      # لایه Repository
│   └── SettingsDataStore.kt   # ترجیحات کاربر (DataStore)
└── ui/
    ├── TodoScreen.kt          # صفحه اصلی + LazyColumn
    ├── TaskDialog.kt          # دیالوگ افزودن/ویرایش
    └── theme/                 # تم روشن/تاریک
```

## راه‌اندازی

۱. پروژه را در Android Studio (Hedgehog یا بالاتر) باز کنید.
۲. مخزن مایکت از قبل در `settings.gradle.kts` تنظیم شده است:
   ```kotlin
   maven { url = uri("https://maven.myket.ir/") }
   ```
   اگر لازم است Gradle Wrapper را هم به مایکت وصل کنید:
   ```
   distributionUrl=https://maven.myket.ir/gradle/distributions/gradle-8.13-bin.zip
   ```
۳. `Sync Project with Gradle Files` را بزنید و سپس اپ را روی شبیه‌ساز یا دستگاه واقعی اجرا کنید.

## Build با خط فرمان

```bash
./gradlew assembleDebug
```

خروجی APK در مسیر زیر ساخته می‌شود:

```
app/build/outputs/apk/debug/app-debug.apk
```

## اجرای تست‌ها

```bash
./gradlew test
```
