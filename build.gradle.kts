// فایل build سطح ریشه؛ پلاگین‌ها بدون apply تعریف می‌شوند تا در :app قابل استفاده باشند.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.ksp) apply false
}
