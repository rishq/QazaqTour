package defpackage;

import android.os.Build;
import android.os.SystemClock;
import android.os.Trace;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class d7a {
    public static final y6a a;

    static {
        a4a a4aVar = a4a.a;
        boolean z = Build.VERSION.SDK_INT >= 29 && Trace.isEnabled();
        if (z) {
            Trace.beginSection("emb-embrace-impl-init");
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            y6a y6aVar = new y6a();
            h18.p(jElapsedRealtime, a4a.b, "embrace-impl-init");
            if (z) {
                Trace.endSection();
            }
            a = y6aVar;
        } catch (Throwable th) {
            h18.p(jElapsedRealtime, a4a.b, "embrace-impl-init");
            if (z) {
                Trace.endSection();
            }
            throw th;
        }
    }
}
