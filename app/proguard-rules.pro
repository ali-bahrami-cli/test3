# Add project specific ProGuard rules here.
-keep class com.example.wordguess.** { *; }
-keep class * extends androidx.room.RoomDatabase
-dontwarn androidx.room.paging.**