package defpackage;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class tgj {
    public static final Object b = new Object();
    public static volatile tgj c;
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public tgj(int i) {
        this.a = i;
    }

    public static tgj d() {
        tgj tgjVar;
        synchronized (b) {
            try {
                if (c == null) {
                    c = new tgj(3);
                }
                tgjVar = c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return tgjVar;
    }

    public static String f(String str) {
        int length = str.length();
        StringBuilder sbR = u.r(23, "WM-");
        if (length >= 20) {
            sbR.append(str.substring(0, 20));
        } else {
            sbR.append(str);
        }
        return sbR.toString();
    }

    public final void a(String str, String str2) {
        if (this.a <= 3) {
            Log.d(str, str2);
        }
    }

    public final void b(String str, String str2) {
        if (this.a <= 6) {
            Log.e(str, str2);
        }
    }

    public final void c(String str, String str2, Throwable th) {
        if (this.a <= 6) {
            Log.e(str, str2, th);
        }
    }

    public final void e(String str, String str2) {
        if (this.a <= 4) {
            Log.i(str, str2);
        }
    }

    public final void g(String str, String str2) {
        if (this.a <= 5) {
            Log.w(str, str2);
        }
    }
}
