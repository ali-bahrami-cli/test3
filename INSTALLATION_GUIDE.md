# راهنمای نصب و اجرا - بازی حدس کلمه

## 📋 پیش‌نیازها

قبل از شروع، مطمئن شوید که موارد زیر را نصب دارید:

- **Android Studio**: Arctic Fox یا جدیدتر (ترجیحاً Hedgehog یا جدیدتر)
- **Java Development Kit (JDK)**: نسخه 8 یا بالاتر
- **Android SDK**: API level 34 یا بالاتر
- **دستگاه اندروید یا شبیه‌ساز**: با Android 7.0 (API 24) یا بالاتر

## 🚀 مراحل نصب

### مرحله 1: کلون کردن یا دانلود پروژه

```bash
# اگر از Git استفاده می‌کنید
git clone <repository-url>
cd WordGuessGame

# یا پروژه را به صورت فایل ZIP دانلود کنید و استخراج کنید
```

### مرحله 2: باز کردن پروژه در Android Studio

1. Android Studio را باز کنید
2. روی **File** > **Open** کلیک کنید
3. به پوشه `WordGuessGame` بروید و انتخاب کنید
4. روی **OK** کلیک کنید
5. منتظر بمانید تا Gradle sync کامل شود (ممکن است چند دقیقه طول بکشد)

### مرحله 3: بررسی وابستگی‌ها

Android Studio به صورت خودکار وابستگی‌های زیر را دانلود می‌کند:

- AndroidX libraries
- Material Components
- Room Database
- Lifecycle components

اگر خطایی دریافت کردید:
1. روی **File** > **Invalidate Caches / Restart** کلیک کنید
2. سپس **File** > **Sync Project with Gradle Files** را انتخاب کنید

### مرحله 4: ساخت پروژه

1. از منوی **Build**، **Make Project** را انتخاب کنید
2. یا از میانبر `Ctrl + F9` استفاده کنید
3. منتظر بمانید تا ساخت بدون خطا تمام شود

## 📱 اجرای برنامه

### روی شبیه‌ساز (Emulator)

1. از نوار ابزار، روی دکمه Device Selector کلیک کنید
2. یک شبیه‌ساز موجود را انتخاب کنید یا یک شبیه‌ساز جدید بسازید:
   - روی **Device Manager** کلیک کنید
   - **Create Device** را بزنید
   - یک دستگاه (مثلاً Pixel 5) انتخاب کنید
   - سیستم عامل (مثلاً Android 13) را انتخاب کنید
   - **Finish** را بزنید
3. روی دکمه Run (▶️) کلیک کنید یا `Shift + F10` را فشار دهید

### روی دستگاه واقعی

1. دستگاه اندروید خود را با USB به کامپیوتر وصل کنید
2. Developer Mode را در دستگاه فعال کنید:
   - به **Settings** > **About Phone** بروید
   - روی **Build Number** 7 بار ضربه بزنید
3. به **Settings** > **Developer Options** بروید
   - **USB Debugging** را فعال کنید
4. در Android Studio، دستگاه خود را از لیست انتخاب کنید
5. روی دکمه Run (▶️) کلیک کنید

## 🎮 نحوه استفاده

### صفحه اصلی

1. در فیلد "نام بازیکن"، نام خود را وارد کنید
2. **شروع بازی** را برای شروع بازی بزنید
3. **جدول امتیازات** را برای مشاهده رده‌بندی بزنید

### صفحه بازی

1. کلمه با زیرخط نمایش داده می‌شود (مثلاً: _ _ _ _ _)
2. **راهنما** و **دسته‌بندی** در بالای صفحه نمایش داده می‌شود
3. روی دکمه‌های حروف فارسی کلیک کنید
4. حروف درست با رنگ سبز و حروف اشتباه با رنگ قرمز نمایش داده می‌شوند
5. هر حرف درست +10 امتیاز دارد
6. تکمیل کلمه +50 امتیاز پاداش دارد
7. 6 فرصت دارید - اگر 6 بار اشتباه کنید، بازی تمام می‌شود

### جدول امتیازات

- رتبه‌بندی 10 بازیکن برتر نمایش داده می‌شود
- شامل: رتبه، نام، امتیاز کل، تعداد بازی، تعداد کلمات حدس زده شده

## ⚙️ تنظیمات پیشرفته

### تغییر سطح دقتگیری

در `MainActivity.java`، متد `startNewGame()` را ویرایش کنید:

```java
// 1 = آسان، 2 = متوسط، 3 = سخت
viewModel.startNewGame(1); // برای بازی آسان
```

### افزودن کلمات جدید

در `MainActivity.java`، متد `getSampleWords()` را ویرایش کنید:

```java
words.add(new WordEntity("کلمه", "راهنما", "دسته‌بندی", سطح_دقتگیری));
// مثال:
words.add(new WordEntity("لپتاپ", "کامپیوتر قابل حمل", "تکنولوژی", 1));
```

### تغییر رنگ‌ها

در `colors.xml` مقادیر رنگ‌ها را تغییر دهید:

```xml
<color name="primary">#FF6200EE</color>
<color name="accent">#FF03DAC5</color>
```

## 🐛 عیب‌یابی

### خطای "Gradle sync failed"

```bash
# حذف کش Gradle
rm -rf ~/.gradle/caches/

# یا در Android Studio:
# File > Invalidate Caches / Restart
```

### خطای "SDK location not found"

1. به **File** > **Project Structure** بروید
2. **SDK Location** را انتخاب کنید
3. مسیر Android SDK را مشخص کنید
4. **Apply** و **OK** را بزنید

### برنامه روی دستگاه نصب نمی‌شود

1. Developer Mode و USB Debugging را چک کنید
2. از `adb devices` در خط فرمان استفاده کنید
3. کابل USB را بررسی کنید

### Room Database خطا می‌دهد

1. **Build** > **Rebuild Project** را بزنید
2. مطمئن شوید annotation processor فعال است:
   - **File** > **Settings** > **Build, Execution, Deployment** > **Compiler**
   - **Annotation Processors** را بررسی کنید

## 📚 منابع تکمیلی

- [Android Developer Documentation](https://developer.android.com/docs)
- [Room Database Guide](https://developer.android.com/training/data-storage/room)
- [ViewModel Documentation](https://developer.android.com/topic/libraries/architecture/viewmodel)

## 💡 نکات کاربردی

1. همیشه قبل از commit کردن، پروژه را Rebuild کنید
2. از Code Style استاندارد اندروید استفاده کنید
3. برای تغییرات در پایگاه داده، نسخه Database را افزایش دهید
4. از LiveData برای مشاهده تغییرات داده‌ها استفاده کنید

## 🆘 پشتیبانی

اگر با مشکلی مواجه شدید:
1. مستندات Android Developer را بررسی کنید
2. لاگ‌ها را در Logcat بررسی کنید
3. سوالات خود را در StackOverflow بپرسید

---

**موفق باشید و از بازی لذت ببرید!** 🎮✨