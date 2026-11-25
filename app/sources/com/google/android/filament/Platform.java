package com.google.android.filament;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
abstract class Platform {
    private static Platform mCurrentPlatform;

    public static Platform get() {
        Platform platform = mCurrentPlatform;
        if (platform != null) {
            return platform;
        }
        try {
            if (isAndroid()) {
                int i = AndroidPlatform.a;
                mCurrentPlatform = (Platform) AndroidPlatform.class.newInstance();
            } else {
                mCurrentPlatform = (Platform) Class.forName("com.google.android.filament.DesktopPlatform").newInstance();
            }
        } catch (Exception unused) {
        }
        Platform platform2 = mCurrentPlatform;
        if (platform2 != null) {
            return platform2;
        }
        UnknownPlatform unknownPlatform = new UnknownPlatform(0);
        mCurrentPlatform = unknownPlatform;
        return unknownPlatform;
    }

    public static boolean isAndroid() {
        return "The Android Project".equalsIgnoreCase(System.getProperty("java.vendor"));
    }

    public static boolean isLinux() {
        return System.getProperty("os.name").contains("Linux") && !isAndroid();
    }

    public static boolean isMacOS() {
        return System.getProperty("os.name").contains("Mac OS X");
    }

    public static boolean isWindows() {
        return System.getProperty("os.name").contains("Windows");
    }

    public abstract long getSharedContextNativeHandle(Object obj);

    public abstract void log(String str);

    public abstract boolean validateSharedContext(Object obj);

    public abstract boolean validateStreamSource(Object obj);

    public abstract boolean validateSurface(Object obj);

    public abstract void warn(String str);

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class UnknownPlatform extends Platform {
        public /* synthetic */ UnknownPlatform(int i) {
            this();
        }

        @Override // com.google.android.filament.Platform
        public long getSharedContextNativeHandle(Object obj) {
            return 0L;
        }

        @Override // com.google.android.filament.Platform
        public void log(String str) {
            System.out.println(str);
        }

        @Override // com.google.android.filament.Platform
        public boolean validateSharedContext(Object obj) {
            return false;
        }

        @Override // com.google.android.filament.Platform
        public boolean validateStreamSource(Object obj) {
            return false;
        }

        @Override // com.google.android.filament.Platform
        public boolean validateSurface(Object obj) {
            return false;
        }

        @Override // com.google.android.filament.Platform
        public void warn(String str) {
            System.out.println(str);
        }

        private UnknownPlatform() {
        }
    }
}
