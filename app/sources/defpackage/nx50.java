package defpackage;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class nx50 extends lx50 {
    public static nx50 i;

    public static final nx50 g(Context context) {
        nx50 nx50Var;
        synchronized (nx50.class) {
            try {
                nx50Var = i;
                if (nx50Var == null) {
                    nx50Var = new nx50(context, "paidv2_id", "paidv2_creation_time", "PaidV2LifecycleImpl");
                    i = nx50Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return nx50Var;
    }

    public final edj f(long j, boolean z) {
        boolean z2;
        synchronized (nx50.class) {
            try {
                kx50 kx50Var = this.g;
                kx50Var.getClass();
                synchronized (kx50.class) {
                    z2 = ((SharedPreferences) ((f000) kx50Var.c).d).getBoolean("paidv2_publisher_option", true);
                }
                if (z2) {
                    return a(null, j, null, z);
                }
                return new edj((byte) 11);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h() {
        synchronized (nx50.class) {
            try {
                f000 f000Var = this.f;
                if (((SharedPreferences) f000Var.d).contains(this.a)) {
                    d(false);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
