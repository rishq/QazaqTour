package defpackage;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class mz1 extends jq6 {
    public static volatile mz1 g;
    public static final lz1 h = new lz1((byte) 0);
    public final jr8 f = new jr8();

    public static mz1 G0() {
        if (g != null) {
            return g;
        }
        synchronized (mz1.class) {
            try {
                if (g == null) {
                    g = new mz1();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return g;
    }

    public final boolean H0() {
        return this.f.G0();
    }

    public final void I0(Runnable runnable) {
        jr8 jr8Var = this.f;
        if (jr8Var.h == null) {
            synchronized (jr8Var.f) {
                try {
                    if (jr8Var.h == null) {
                        jr8Var.h = Handler.createAsync(Looper.getMainLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        jr8Var.h.post(runnable);
    }
}
