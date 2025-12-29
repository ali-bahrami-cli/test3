# ساختار پروژه بازی حدس کلمه

## 📁 ساختار درختی پروژه

```
WordGuessGame/
├── app/
│   ├── build.gradle                          # تنظیمات Gradle برای ماژول app
│   ├── proguard-rules.pro                    # قوانین ProGuard
│   └── src/
│       ├── main/
│       │   ├── AndroidManifest.xml           # مانیفست اپلیکیشن
│       │   ├── java/com/example/wordguess/
│       │   │   ├── WordEntity.java           # Entity کلمات
│       │   │   ├── PlayerEntity.java         # Entity بازیکنان
│       │   │   ├── WordDao.java              # DAO کلمات
│       │   │   ├── PlayerDao.java            # DAO بازیکنان
│       │   │   ├── AppDatabase.java          # Room Database
│       │   │   ├── WordRepository.java       # Repository
│       │   │   ├── GameViewModel.java        # ViewModel
│       │   │   ├── MainActivity.java         # Activity اصلی
│       │   │   ├── GameActivity.java         # Activity بازی
│       │   │   └── LeaderboardActivity.java  # Activity جدول امتیازات
│       │   └── res/
│       │       ├── layout/
│       │       │   ├── activity_main.xml     # Layout صفحه اصلی
│       │       │   ├── activity_game.xml     # Layout صفحه بازی
│       │       │   └── activity_leaderboard.xml  # Layout جدول امتیازات
│       │       └── values/
│       │           ├── strings.xml           # رشته‌های متنی
│       │           ├── colors.xml            # رنگ‌ها
│       │           └── themes.xml            # تم‌ها
├── build.gradle                              # Gradle سطح ریشه
├── settings.gradle                           # تنظیمات Gradle
├── gradle.properties                         # ویژگی‌های Gradle
├── README.md                                 # راهنمای پروژه
└── PROJECT_STRUCTURE.md                      # این فایل

```

## 🔧 فایل‌های اصلی

### Entity ها
- **WordEntity.java**: مدل داده‌ای برای کلمات
- **PlayerEntity.java**: مدل داده‌ای برای بازیکنان

### DAO ها
- **WordDao.java**: رابط دسترسی به داده‌های کلمات
- **PlayerDao.java**: رابط دسترسی به داده‌های بازیکنان

### Database
- **AppDatabase.java**: کلاس اصلی Room Database

### Repository
- **WordRepository.java**: مدیریت عملیات پایگاه داده

### ViewModel
- **GameViewModel.java**: منطق بازی و مدیریت state

### Activity ها
- **MainActivity.java**: صفحه ورود و انتخاب گزینه‌ها
- **GameActivity.java**: صفحه اصلی بازی
- **LeaderboardActivity.java**: نمایش جدول رده‌بندی

### Layout ها
- **activity_main.xml**: طراحی صفحه اصلی
- **activity_game.xml**: طراحی صفحه بازی با دکمه‌های حروف فارسی
- **activity_leaderboard.xml**: طراحی جدول امتیازات

### Resources
- **strings.xml**: رشته‌های متنی فارسی
- **colors.xml**: پالت رنگی برنامه
- **themes.xml**: تم برنامه

## 🎮 منطق بازی

### جریان بازی
1. کاربر نام خود را وارد می‌کند
2. بازی یک کلمه تصادفی از پایگاه داده انتخاب می‌کند
3. کاربر با کلیک روی دکمه‌های حروف فارسی، کلمه را حدس می‌زند
4. هر حرف درست +10 امتیاز دارد
5. تکمیل کلمه +50 امتیاز پاداش دارد
6. 6 اشتباه مجاز است
7. نتایج در پایگاه داده ذخیره می‌شوند

### پایگاه داده
- دو جدول: words و players
- 16 کلمه نمونه در دسته‌بندی‌های مختلف
- پشتیبانی از بازیکنان متعدد

## 🎨 طراحی UI

### ویژگی‌های طراحی
- رابط کاربری فارسی (RTL)
- دکمه‌های حروف فارسی در گرید 6 ستونه
- رنگ‌بندی جذاب با Material Design
- نمایش امتیاز و تعداد خطاها
- راهنما و دسته‌بندی برای هر کلمه

## 📦 وابستگی‌ها

- androidx.appcompat:appcompat:1.6.1
- com.google.android.material:material:1.11.0
- androidx.constraintlayout:constraintlayout:2.1.4
- androidx.lifecycle:lifecycle-viewmodel:2.7.0
- androidx.lifecycle:lifecycle-livedata:2.7.0
- androidx.room:room-runtime:2.6.1
- androidx.room:room-compiler:2.6.1

## 🚀 نحوه اجرا

1. باز کردن پروژه در Android Studio
2. Sync کردن Gradle
3. اجرا روی دستگاه یا شبیه‌ساز