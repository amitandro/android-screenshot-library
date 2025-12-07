# Add project specific ProGuard rules here.

# Keep all public API classes
-keep public class pl.polidea.asl.** {
    public *;
}

# Keep AIDL interfaces
-keep interface pl.polidea.asl.IScreenshotProvider { *; }
-keep class pl.polidea.asl.IScreenshotProvider$** { *; }

# Keep service
-keep class pl.polidea.asl.ScreenshotService { *; }
