package defpackage;

import android.os.Build;
import android.os.Trace;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class s21 implements d92 {
    public final boolean a;

    public s21() {
        this.a = Build.VERSION.SDK_INT >= 29;
    }

    public final void a(int i, String str) {
        if (this.a) {
            Trace.beginAsyncSection(str, i);
        }
    }

    public final void b(int i, String str) {
        if (this.a) {
            Trace.endAsyncSection(str, i);
        }
    }

    public final void c(String str) {
        if (this.a) {
            int iHashCode = str.hashCode();
            Trace.beginAsyncSection(str, iHashCode);
            Trace.endAsyncSection(str, iHashCode);
        }
    }

    public final boolean d() {
        return this.a && Trace.isEnabled();
    }
}
