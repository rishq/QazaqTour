package defpackage;

import android.app.Activity;
import android.os.Bundle;
import android.os.SystemClock;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class cu60 extends mj60 {
    public volatile du60 e;
    public volatile du60 f;
    public du60 g;
    public final ConcurrentHashMap h;
    public Activity i;
    public volatile boolean j;
    public volatile du60 k;
    public du60 l;
    public boolean m;
    public final Object n;

    public cu60(ln60 ln60Var) {
        super(ln60Var);
        this.n = new Object();
        this.h = new ConcurrentHashMap();
    }

    @Override // defpackage.mj60
    public final boolean a2() {
        return false;
    }

    public final String b2(Class cls) {
        ln60 ln60Var = (ln60) this.c;
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            return "Activity";
        }
        String[] strArrSplit = canonicalName.split("\\.");
        String str = strArrSplit.length > 0 ? strArrSplit[strArrSplit.length - 1] : "";
        int length = str.length();
        ln60Var.h.getClass();
        if (length <= 500) {
            return str;
        }
        ln60Var.h.getClass();
        return str.substring(0, 500);
    }

    public final du60 c2(boolean z) {
        Y1();
        S1();
        du60 du60Var = this.g;
        return (z && du60Var == null) ? this.l : du60Var;
    }

    public final void d2(Activity activity, Bundle bundle) {
        Bundle bundle2;
        if (!((ln60) this.c).h.g2() || bundle == null || (bundle2 = bundle.getBundle("com.google.app_measurement.screen_service")) == null) {
            return;
        }
        this.h.put(Integer.valueOf(activity.hashCode()), new du60(bundle2.getString("name"), bundle2.getString("referrer_name"), bundle2.getLong("id")));
    }

    public final void e2(Activity activity, du60 du60Var, boolean z) {
        du60 du60Var2;
        du60 du60Var3 = this.e == null ? this.f : this.e;
        if (du60Var.b == null) {
            String strB2 = b2(activity.getClass());
            du60Var2 = new du60(du60Var.c, du60Var.f, du60Var.a, strB2, du60Var.e);
        } else {
            du60Var2 = du60Var;
        }
        this.f = this.e;
        this.e = du60Var2;
        ((ln60) this.c).o.getClass();
        m().d2(new tt60(this, du60Var2, du60Var3, SystemClock.elapsedRealtime(), z));
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00b6  */
    public final void f2(du60 du60Var, du60 du60Var2, long j, boolean z, Bundle bundle) {
        long j2;
        long j3;
        boolean z2 = du60Var.e;
        ln60 ln60Var = (ln60) this.c;
        S1();
        boolean z3 = (du60Var2 != null && du60Var2.c == du60Var.c && Objects.equals(du60Var2.b, du60Var.b) && Objects.equals(du60Var2.a, du60Var.a)) ? false : true;
        boolean z4 = z && this.g != null;
        if (z3) {
            Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
            qy60.x2(du60Var, bundle2, true);
            if (du60Var2 != null) {
                String str = du60Var2.a;
                if (str != null) {
                    bundle2.putString("_pn", str);
                }
                String str2 = du60Var2.b;
                if (str2 != null) {
                    bundle2.putString("_pc", str2);
                }
                bundle2.putLong("_pi", du60Var2.c);
            }
            if (z4) {
                kl8 kl8Var = X1().h;
                j2 = 0;
                long j4 = j - kl8Var.c;
                kl8Var.c = j;
                if (j4 > 0) {
                    Q1().m2(bundle2, j4);
                }
            } else {
                j2 = 0;
            }
            if (!ln60Var.h.g2()) {
                bundle2.putLong("_mst", 1L);
            }
            String str3 = z2 ? "app" : "auto";
            ln60Var.o.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (z2) {
                long j5 = du60Var.f;
                if (j5 != j2) {
                    j3 = j5;
                } else {
                    j3 = jCurrentTimeMillis;
                }
            } else {
                j3 = jCurrentTimeMillis;
            }
            V1().b2(j3, bundle2, str3, "_vs");
        }
        if (z4) {
            g2(this.g, true, j);
        }
        this.g = du60Var;
        if (z2) {
            this.l = du60Var;
        }
        ou60 ou60VarQ = ln60Var.q();
        ou60VarQ.S1();
        ou60VarQ.Y1();
        ou60VarQ.c2(new l650(ou60VarQ, du60Var, false, (byte) 17));
    }

    public final void g2(du60 du60Var, boolean z, long j) {
        ln60 ln60Var = (ln60) this.c;
        r740 r740VarL = ln60Var.l();
        ln60Var.o.getClass();
        r740VarL.Y1(SystemClock.elapsedRealtime());
        if (!X1().h.m(j, du60Var != null && du60Var.d, z) || du60Var == null) {
            return;
        }
        du60Var.d = false;
    }

    public final du60 h2(Activity activity) {
        cn1.x(activity);
        du60 du60Var = (du60) this.h.get(Integer.valueOf(activity.hashCode()));
        if (du60Var == null) {
            du60 du60Var2 = new du60(null, b2(activity.getClass()), Q1().M1());
            this.h.put(Integer.valueOf(activity.hashCode()), du60Var2);
            du60Var = du60Var2;
        }
        return this.k != null ? this.k : du60Var;
    }
}
