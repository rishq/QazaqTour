package defpackage;

import android.util.Log;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class b71 {
    public static volatile b71 b;
    public boolean a;

    public static b71 d() {
        if (b == null) {
            synchronized (b71.class) {
                if (b == null) {
                    b71 b71Var = new b71();
                    b71Var.a = false;
                    synchronized (ofj.class) {
                        if (ofj.c == null) {
                            ofj.c = new ofj((byte) 0);
                        }
                    }
                    b = b71Var;
                }
            }
        }
        return b;
    }

    public final void a(String str) {
        if (this.a) {
            Log.d("FirebasePerformance", str);
        }
    }

    public final void b(String str, Object... objArr) {
        if (this.a) {
            Log.d("FirebasePerformance", String.format(Locale.ENGLISH, str, objArr));
        }
    }

    public final void c(String str, Object... objArr) {
        if (this.a) {
            Log.e("FirebasePerformance", String.format(Locale.ENGLISH, str, objArr));
        }
    }

    public final void e(String str, Object... objArr) {
        if (this.a) {
            Log.i("FirebasePerformance", String.format(Locale.ENGLISH, str, objArr));
        }
    }

    public final void f(String str) {
        if (this.a) {
            Log.w("FirebasePerformance", str);
        }
    }

    public final void g(String str, Object... objArr) {
        if (this.a) {
            Log.w("FirebasePerformance", String.format(Locale.ENGLISH, str, objArr));
        }
    }
}
