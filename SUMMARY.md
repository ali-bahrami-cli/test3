# خلاصه پروژه بازی حدس کلمه - Word Guess Game

## 🎮 معرفی پروژه

یک بازی حدس کلمه کامل و حرفه‌ای برای اندروید با استفاده از **Java** و **Room Database** که با معماری **MVVM** توسعه یافته است. این بازی از زبان و رابط کاربری **فارسی** پشتیبانی می‌کند و دارای سیستم امتیازدهی و جدول رده‌بندی است.

## 🚀 ویژگی‌های کلیدی

- ✅ **Room Database**: ذخیره‌سازی کلمات و بازیکنان
- ✅ **معماری MVVM**: کد تمیز و قابل نگهداری
- ✅ **پشتیبانی کامل فارسی**: حروف فارسی و RTL
- ✅ **سیستم امتیازدهی**: انگیزه برای بازی بیشتر
- ✅ **جدول رده‌بندی**: رقابت بین بازیکنان
- ✅ **Material Design**: UI زیبا و مدرن
- ✅ **سه سطح دقتگیری**: آسان، متوسط، سخت

## 📁 فایل‌های اصلی

### Java Files (10 files)
1. **WordEntity.java** - مدل کلمات
2. **PlayerEntity.java** - مدل بازیکنان
3. **WordDao.java** - عملیات پایگاه داده کلمات
4. **PlayerDao.java** - عملیات پایگاه داده بازیکنان
5. **AppDatabase.java** - کلاس اصلی Room Database
6. **WordRepository.java** - مدیریت داده‌ها
7. **GameViewModel.java** - منطق بازی
8. **MainActivity.java** - صفحه اصلی
9. **GameActivity.java** - صفحه بازی
10. **LeaderboardActivity.java** - جدول امتیازات

### XML Layouts (3 files)
1. **activity_main.xml** - طراحی صفحه اصلی
2. **activity_game.xml** - طراحی صفحه بازی (32 دکمه حروف فارسی)
3. **activity_leaderboard.xml** - طراحی جدول امتیازات

### Resources
- **strings.xml** - رشته‌های متنی فارسی
- **colors.xml** - پالت رنگی
- **themes.xml** - تم Material Design
- **AndroidManifest.xml** - تنظیمات اپلیکیشن

### Build Files
- **build.gradle** (app) - وابستگی‌های ماژول app
- **build.gradle** (root) - تنظیمات Gradle
- **settings.gradle** - تنظیمات پروژه
- **gradle.properties** - ویژگی‌های Gradle

### Documentation
- **README.md** - راهنمای کلی
- **PROJECT_STRUCTURE.md** - ساختار پروژه
- **INSTALLATION_GUIDE.md** - راهنمای نصب
- **FEATURES.md** - ویژگی‌های کامل
- **SUMMARY.md** - این فایل

## 🎯 نحوه بازی

1. **ورود**: نام خود را وارد کنید
2. **شروع**: روی "شروع بازی" کلیک کنید
3. **حدس**: حروف فارسی را انتخاب کنید
4. **راهنما**: از راهنما و دسته‌بندی استفاده کنید
5. **امتیاز**: هر حرف درست +10، تکمیل کلمه +50
6. **پایان**: 6 اشتباه مجاز است

## 📊 آمار پروژه

| معیار | مقدار |
|-------|-------|
| خطوط کد | ~1500+ |
| کلاس‌های Java | 10 |
| Layout های XML | 3 |
| جداول پایگاه داده | 2 |
| کلمات نمونه | 16 |
| Min SDK | 24 (Android 7.0) |
| Target SDK | 34 (Android 14) |
| وابستگی‌های اصلی | 7 |

## 🔧 وابستگی‌های اصلی

```gradle
androidx.appcompat:appcompat:1.6.1
com.google.android.material:material:1.11.0
androidx.constraintlayout:constraintlayout:2.1.4
androidx.lifecycle:lifecycle-viewmodel:2.7.0
androidx.lifecycle:lifecycle-livedata:2.7.0
androidx.room:room-runtime:2.6.1
androidx.room:room-compiler:2.6.1
```

## 🏗️ معماری پروژه

```
┌─────────────────────────────────────────┐
│           Presentation Layer            │
│  (Activities - Main, Game, Leaderboard) │
└─────────────────────────────────────────┘
                    ↓
┌─────────────────────────────────────────┐
│           ViewModel Layer               │
│        (GameViewModel)                  │
└─────────────────────────────────────────┘
                    ↓
┌─────────────────────────────────────────┐
│           Repository Layer              │
│        (WordRepository)                 │
└─────────────────────────────────────────┘
                    ↓
┌─────────────────────────────────────────┐
│           Database Layer                │
│  (Room - Database, DAO, Entity)         │
└─────────────────────────────────────────┘
```

## 💾 پایگاه داده

### جدول Words
```sql
CREATE TABLE words (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    word TEXT NOT NULL,
    hint TEXT NOT NULL,
    category TEXT NOT NULL,
    difficulty INTEGER NOT NULL
);
```

### جدول Players
```sql
CREATE TABLE players (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    name TEXT NOT NULL,
    score INTEGER NOT NULL,
    gamesPlayed INTEGER NOT NULL,
    wordsGuessed INTEGER NOT NULL,
    date TEXT NOT NULL
);
```

## 🎨 ویژگی‌های UI

- ✅ **رابط کاربری فارسی و راست به چپ**
- ✅ **32 دکمه برای تمام حروف فارسی**
- ✅ **فیدبک رنگی (سبز=درست، قرمز=اشتباه)**
- ✅ **نمایش راهنما و دسته‌بندی**
- ✅ **جدول رده‌بندی با 10 بازیکن برتر**
- ✅ **Material Design با رنگ‌بندی جذاب**

## 🎮 دسته‌بندی کلمات

- 🐾 **حیوانات**: گربه، سگ، پروانه، فیل
- 📦 **اشیاء**: کتاب، ماشین، هواپیما
- 🌳 **طبیعت**: کوه، دریا، خورشید، گل، درخت
- 📚 **درسی**: ریاضیات، فیزیک، تاریخ
- 🗺️ **جغرافیا**: کشور

## 📋 پیش‌نیازها برای اجرا

- ✅ Android Studio Arctic Fox یا جدیدتر
- ✅ JDK 8 یا بالاتر
- ✅ Android SDK 24+ (Android 7.0+)
- ✅ دستگاه اندروید یا شبیه‌ساز

## 🚀 مراحل سریع اجرا

1. پروژه را در Android Studio باز کنید
2. منتظر Gradle sync شوید
3. روی دکمه Run کلیک کنید
4. بازی را نصب و اجرا کنید
5. نام خود را وارد کنید و بازی کنید!

## 💡 نکات مهم

- ✅ تمام کدها به زبان Java نوشته شده‌اند
- ✅ از Room Database برای ذخیره‌سازی استفاده شده است
- ✅ معماری MVVM برای کد تمیز پیاده‌سازی شده است
- ✅ کد کاملاً فارسی و راست به چپ است
- ✅ مستندات کامل و جامع ارائه شده است
- ✅ پروژه آماده توسعه و گسترش است

## 🔮 قابلیت‌های توسعه آینده

- ⏰ تایمر برای هر کلمه
- 🎵 موزیک و صداهای بازی
- 🏆 سیستم Achievement
- 🎨 تم‌های مختلف
- 👥 بازی چند نفره آنلاین
- 📊 آمار پیشرفته
- 🖼️ تصاویر برای کلمات
- ⚡ Power-ups و hints اضافی

## 📞 پشتیبانی و سوالات

اگر سوال یا مشکلی دارید:
1. مستندات را مطالعه کنید
2. README.md را بررسی کنید
3. INSTALLATION_GUIDE.md را مطالعه کنید
4. FEATURES.md را برای جزئیات بررسی کنید

## 📜 مجوز

این پروژه برای اهداف آموزشی ایجاد شده است.

## ✅ نتیجه‌گیری

این پروژه یک بازی حدس کلمه کامل و حرفه‌ای است که:
- تمام اصول توسعه اندروید را رعایت می‌کند
- از بهترین Practices استفاده می‌کند
- کاملاً مستند شده است
- آماده توسعه و گسترش است
- برای یادگیری Room Database و MVVM عالی است

**موفق باشید و از بازی لذت ببرید!** 🎮✨

---

**پروژه کامل شده و آماده استفاده است!** 🚀