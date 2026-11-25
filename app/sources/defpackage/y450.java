package defpackage;

import com.google.android.gms.internal.ads.zzdd;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class y450 {
    public static double a(double d) {
        if (Double.isNaN(d)) {
            return 0.0d;
        }
        if (Double.isInfinite(d) || d == 0.0d || d == -0.0d) {
            return d;
        }
        return Math.floor(Math.abs(d)) * ((double) (d > 0.0d ? 1 : -1));
    }

    public static Object b(b140 b140Var) {
        if (b140.q1.equals(b140Var)) {
            return null;
        }
        if (b140.p1.equals(b140Var)) {
            return "";
        }
        if (b140Var instanceof p040) {
            return c((p040) b140Var);
        }
        if (!(b140Var instanceof cu30)) {
            return !b140Var.c().isNaN() ? b140Var.c() : b140Var.d();
        }
        ArrayList arrayList = new ArrayList();
        cu30 cu30Var = (cu30) b140Var;
        int i = 0;
        while (i < cu30Var.q()) {
            if (i >= cu30Var.q()) {
                wg3.r(fbu.f(i, "Out of bounds index: "));
                return null;
            }
            int i2 = i + 1;
            Object objB = b(cu30Var.n(i));
            if (objB != null) {
                arrayList.add(objB);
            }
            i = i2;
        }
        return arrayList;
    }

    public static HashMap c(p040 p040Var) {
        HashMap map = new HashMap();
        for (String str : new ArrayList(p040Var.b.keySet())) {
            Object objB = b(p040Var.l(str));
            if (objB != null) {
                map.put(str, objB);
            }
        }
        return map;
    }

    public static an40 d(String str) {
        an40 an40VarZza = (str == null || str.isEmpty()) ? null : an40.zza(Integer.parseInt(str));
        if (an40VarZza != null) {
            return an40VarZza;
        }
        k530.l(rr4.l("Unsupported commandId ", str));
        return null;
    }

    public static void e(int i, String str, List list) {
        if (list.size() == i) {
            return;
        }
        throw new IllegalArgumentException(str + " operation requires " + i + " parameters found " + list.size());
    }

    public static void f(String str, boolean z) throws zzdd {
        if (!z) {
            throw new zzdd(str);
        }
    }

    public static void g(gi40 gi40Var) {
        int iJ = j(gi40Var.e("runtime.counter").c().doubleValue() + 1.0d);
        if (iJ <= 1000000) {
            gi40Var.z("runtime.counter", new ow30(Double.valueOf(iJ)));
        } else {
            k530.f("Instructions allowed exceeded");
        }
    }

    public static void h(an40 an40Var, int i, ArrayList arrayList) {
        e(i, an40Var.name(), arrayList);
    }

    public static boolean i(b140 b140Var, b140 b140Var2) {
        if (!b140Var.getClass().equals(b140Var2.getClass())) {
            return false;
        }
        if ((b140Var instanceof g540) || (b140Var instanceof c040)) {
            return true;
        }
        if (b140Var instanceof ow30) {
            if (Double.isNaN(b140Var.c().doubleValue()) || Double.isNaN(b140Var2.c().doubleValue())) {
                return false;
            }
            return b140Var.c().equals(b140Var2.c());
        }
        if (b140Var instanceof j240) {
            return b140Var.d().equals(b140Var2.d());
        }
        if (b140Var instanceof dv30) {
            return b140Var.k().equals(b140Var2.k());
        }
        return b140Var == b140Var2;
    }

    public static int j(double d) {
        if (Double.isNaN(d) || Double.isInfinite(d) || d == 0.0d) {
            return 0;
        }
        return (int) ((Math.floor(Math.abs(d)) * ((double) (d > 0.0d ? 1 : -1))) % 4.294967296E9d);
    }

    public static void k(int i, String str, List list) {
        if (list.size() >= i) {
            return;
        }
        throw new IllegalArgumentException(str + " operation requires at least " + i + " parameters found " + list.size());
    }

    public static void l(an40 an40Var, int i, ArrayList arrayList) {
        k(i, an40Var.name(), arrayList);
    }

    public static boolean m(b140 b140Var) {
        if (b140Var == null) {
            return false;
        }
        Double dC = b140Var.c();
        return !dC.isNaN() && dC.doubleValue() >= 0.0d && dC.equals(Double.valueOf(Math.floor(dC.doubleValue())));
    }

    public static void n(int i, String str, ArrayList arrayList) {
        if (arrayList.size() <= i) {
            return;
        }
        throw new IllegalArgumentException(str + " operation requires at most " + i + " parameters found " + arrayList.size());
    }
}
