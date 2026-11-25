package defpackage;

import android.os.Build;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class z0r {
    public static final y0r a;

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    static {
        y0r y0rVar;
        String str = Build.FINGERPRINT;
        if (str != null) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            if (Intrinsics.f(lowerCase, "robolectric")) {
                y0rVar = new y0r();
            } else {
                y0rVar = null;
            }
        } else {
            y0rVar = null;
        }
        a = y0rVar;
    }
}
