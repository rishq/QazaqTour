package defpackage;

import android.os.Build;
import android.os.ext.SdkExtensions;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class sxm {
    public static boolean a() {
        return Build.VERSION.SDK_INT >= 31 && SdkExtensions.getExtensionVersion(34) >= 16;
    }
}
