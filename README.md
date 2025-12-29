# بازی حدس کلمه - Word Guess Game

یک بازی حدس کلمه جذاب برای اندروید با استفاده از Java و Room Database

## ویژگی‌ها

- 🎮 گیم‌پلی سرگرم‌کننده و چالش‌برانگیز
- 📊 سیستم امتیازدهی و جدول رده‌بندی
- 💾 ذخیره‌سازی داده‌ها با Room Database
- 🎨 رابط کاربری زیبا و فارسی
- 🔤 پشتیبانی از حروف فارسی
- 📱 سازگار با اندروید 7.0 و بالاتر

## ساختار پروژه

### فایل‌های Java
- `WordEntity.java` - Entity برای کلمات
- `PlayerEntity.java` - Entity برای بازیکنان
- `WordDao.java` - Data Access Object برای کلمات
- `PlayerDao.java` - Data Access Object برای بازیکنان
- `AppDatabase.java` - Room Database
- `WordRepository.java` - Repository برای مدیریت داده‌ها
- `GameViewModel.java` - ViewModel برای منطق بازی
- `MainActivity.java` - صفحه اصلی
- `GameActivity.java` - صفحه بازی
- `LeaderboardActivity.java` - صفحه جدول امتیازات

### فایل‌های XML
- `activity_main.xml` - Layout صفحه اصلی
- `activity_game.xml` - Layout صفحه بازی
- `activity_leaderboard.xml` - Layout جدول امتیازات
- `AndroidManifest.xml` - مانیفست اپلیکیشن
- `strings.xml` - رشته‌های متنی
- `colors.xml` - رنگ‌های برنامه
- `themes.xml` - تم برنامه

## پیش‌نیازها

- Android Studio Arctic Fox یا جدیدتر
- Android SDK 24 یا بالاتر
- Java 8 یا بالاتر

## نحوه اجرا

1. پروژه را در Android Studio باز کنید
2. منتظر بمانید تا Gradle sync کامل شود
3. پروژه را روی دستگاه اندروید یا شبیه‌ساز اجرا کنید
4. نام خود را وارد کنید و بازی را شروع کنید!

## نحوه بازی

1. نام خود را وارد کنید و دکمه "شروع بازی" را بزنید
2. یک کلمه تصادفی انتخاب می‌شود
3. حروف را انتخاب کنید تا کلمه را حدس بزنید
4. راهنما و دسته‌بندی به شما کمک می‌کند
5. اگر 6 بار اشتباه کنید، بازی تمام می‌شود
6. امتیازهای شما در جدول رده‌بندی ذخیره می‌شود

## سیستم امتیازدهی

- هر حرف درست: +10 امتیاز
- تکمیل کلمه: +50 امتیاز پاداش
- حروف اشتباه: کاهش تعداد فرصت‌ها

## فناوری‌های استفاده شده

- **Java** - زبان برنامه‌نویسی
- **Room Database** - مدیریت پایگاه داده
- **ViewModel & LiveData** - معماری MVVM
- **Material Design** - طراحی رابط کاربری

## ساختار پایگاه داده

### جدول کلمات (words)
- id (PrimaryKey, AutoIncrement)
- word (String) - کلمه
- hint (String) - راهنما
- category (String) - دسته‌بندی
- difficulty (Int) - سطح سختی (1: آسان، 2: متوسط، 3: سخت)

### جدول بازیکنان (players)
- id (PrimaryKey, AutoIncrement)
- name (String) - نام بازیکن
- score (Int) - امتیاز کل
- gamesPlayed (Int) - تعداد بازی‌ها
- wordsGuessed (Int) - تعداد کلمات حدس زده شده
- date (String) - تاریخ ایجاد پروفایل

## مجوز

این پروژه برای اهداف آموزشی ایجاد شده است.

## نویسنده

ایجاد شده با ❤️ با استفاده از Android Studio و Room Database