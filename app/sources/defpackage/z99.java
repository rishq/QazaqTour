package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class z99 {
    public static final b71 c = b71.d();
    public static z99 d;
    public volatile SharedPreferences a;
    public final ExecutorService b;

    public z99(ExecutorService executorService) {
        this.b = executorService;
    }

    public static Context a() {
        try {
            a3d.c();
            a3d a3dVarC = a3d.c();
            a3dVarC.a();
            return a3dVarC.a;
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    public static synchronized z99 b() {
        z99 z99Var;
        z99Var = d;
        if (z99Var == null) {
            z99Var = new z99(Executors.newSingleThreadExecutor());
            d = z99Var;
        }
        return z99Var;
    }

    public final synchronized void c(Context context) {
        if (this.a == null && context != null) {
            this.b.execute(new z21(this, context, (byte) 11));
        }
    }

    public final void d(double d2, String str) {
        if (this.a == null) {
            c(a());
            if (this.a == null) {
                return;
            }
        }
        this.a.edit().putLong(str, Double.doubleToRawLongBits(d2)).apply();
    }

    public final void e(long j, String str) {
        if (this.a == null) {
            c(a());
            if (this.a == null) {
                return;
            }
        }
        this.a.edit().putLong(str, j).apply();
    }

    public final void f(String str, String str2) {
        if (this.a == null) {
            c(a());
            if (this.a == null) {
                return;
            }
        }
        SharedPreferences sharedPreferences = this.a;
        if (str2 == null) {
            sharedPreferences.edit().remove(str).apply();
        } else {
            sharedPreferences.edit().putString(str, str2).apply();
        }
    }

    public final void g(String str, boolean z) {
        if (this.a == null) {
            c(a());
            if (this.a == null) {
                return;
            }
        }
        this.a.edit().putBoolean(str, z).apply();
    }
}
