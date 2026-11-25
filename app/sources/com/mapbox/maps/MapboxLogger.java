package com.mapbox.maps;

import com.mapbox.common.MapboxMapsAndroidLogger;
import io.ktor.http.ContentType;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0006\u0010\u0000\u001a\u00020\u0001\u001a\"\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0086\bø\u0001\u0000\u001a\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005\u001a\u0016\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005\u001a\u0016\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005\u001a\u0016\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000b"}, d2 = {"isLoggableD", "", "logD", "", "tag", "", ContentType.Message.TYPE, "Lkotlin/Function0;", "logE", "logI", "logW", "sdk-base_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class MapboxLogger {
    public static final boolean isLoggableD() {
        return MapboxMapsAndroidLogger.INSTANCE.internalIsLoggableD$sdk_base_release();
    }

    public static final void logD(String str, Function0<String> function0) {
        str.getClass();
        function0.getClass();
        if (isLoggableD()) {
            logD(str, (String) function0.invoke());
        }
    }

    public static final void logE(String str, String str2) {
        str.getClass();
        str2.getClass();
        MapboxMapsAndroidLogger.INSTANCE.internalLogE$sdk_base_release(str, str2);
    }

    public static final void logI(String str, String str2) {
        str.getClass();
        str2.getClass();
        MapboxMapsAndroidLogger.INSTANCE.internalLogI$sdk_base_release(str, str2);
    }

    public static final void logW(String str, String str2) {
        str.getClass();
        str2.getClass();
        MapboxMapsAndroidLogger.INSTANCE.internalLogW$sdk_base_release(str, str2);
    }

    public static final void logD(String str, String str2) {
        str.getClass();
        str2.getClass();
        MapboxMapsAndroidLogger.INSTANCE.internalLogD$sdk_base_release(str, str2);
    }
}
