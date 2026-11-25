package com.mapbox.common;

import io.ktor.http.ContentType;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\r\u0010\u0005\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\u0007J\u001d\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\fJ\u001d\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\u000eJ\u001d\u0010\u000f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\u0010J\u001d\u0010\u0011\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\u0012R\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/mapbox/common/MapboxMapsAndroidLogger;", "", "()V", "SDK_IDENTIFIER", "", "internalIsLoggableD", "", "internalIsLoggableD$sdk_base_release", "internalLogD", "", "tag", ContentType.Message.TYPE, "internalLogD$sdk_base_release", "internalLogE", "internalLogE$sdk_base_release", "internalLogI", "internalLogI$sdk_base_release", "internalLogW", "internalLogW$sdk_base_release", "sdk-base_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class MapboxMapsAndroidLogger {
    public static final MapboxMapsAndroidLogger INSTANCE = new MapboxMapsAndroidLogger();
    public static final String SDK_IDENTIFIER = "maps-android";

    private MapboxMapsAndroidLogger() {
    }

    public final boolean internalIsLoggableD$sdk_base_release() {
        try {
            return LogConfiguration.getLoggingLevel() == LoggingLevel.DEBUG;
        } catch (UnsatisfiedLinkError unused) {
            return false;
        }
    }

    public final void internalLogD$sdk_base_release(String tag, String message) {
        tag.getClass();
        message.getClass();
        try {
            Log.debug(message, "maps-android\\" + tag);
        } catch (UnsatisfiedLinkError unused) {
            android.util.Log.d("maps-android\\" + tag, message);
        }
    }

    public final void internalLogE$sdk_base_release(String tag, String message) {
        tag.getClass();
        message.getClass();
        try {
            Log.error(message, "maps-android\\" + tag);
        } catch (UnsatisfiedLinkError unused) {
            android.util.Log.e("maps-android\\" + tag, message);
        }
    }

    public final void internalLogI$sdk_base_release(String tag, String message) {
        tag.getClass();
        message.getClass();
        try {
            Log.info(message, "maps-android\\" + tag);
        } catch (UnsatisfiedLinkError unused) {
            android.util.Log.i("maps-android\\" + tag, message);
        }
    }

    public final void internalLogW$sdk_base_release(String tag, String message) {
        tag.getClass();
        message.getClass();
        try {
            Log.warning(message, "maps-android\\" + tag);
        } catch (UnsatisfiedLinkError unused) {
            android.util.Log.w("maps-android\\" + tag, message);
        }
    }
}
