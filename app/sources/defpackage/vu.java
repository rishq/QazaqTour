package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vu {
    public final s9 a;

    public vu(wde wdeVar, ao6 ao6Var, s9 s9Var) {
        wdeVar.getClass();
        ao6Var.getClass();
        s9Var.getClass();
        this.a = s9Var;
    }

    public static String c(String str, String str2, String str3) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        arrayList.add(str2);
        arrayList.add(str3);
        tfg tfgVarC0 = isg.c0(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (String str4 : tfgVarC0.b) {
            if (str4 != null) {
                arrayList2.add(str4);
            }
        }
        String strB0 = CollectionsKt.b0(arrayList2, ", ", null, null, null, 62);
        if (StringsKt.T(strB0)) {
            return null;
        }
        return strB0;
    }

    public static Object d(vu vuVar, long j, yk6 yk6Var) {
        List list = (List) new m1e((byte) 16).invoke(vuVar.a.a.k);
        return new bb9(e(list, iy5.Garmin), e(list, iy5.Coros));
    }

    public static boolean e(List list, iy5 iy5Var) {
        List<us10> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        for (us10 us10Var : list2) {
            if (us10Var.b && c.n(us10Var.a, iy5Var.getKey(), true)) {
                return true;
            }
        }
        return false;
    }

    public String a(j40 j40Var) {
        String str;
        String str2;
        ws10 ws10Var = this.a.a.k;
        ws10Var.getClass();
        String strK = ws10Var.k();
        String str3 = null;
        String str4 = j40Var != null ? j40Var.b : null;
        if (j40Var == null || (str = j40Var.f) == null) {
            str = j40Var != null ? j40Var.e : null;
        }
        if (!Intrinsics.f(strK, j40Var != null ? j40Var.d : null)) {
            if (j40Var != null && (str2 = j40Var.c) != null) {
                str3 = str2;
            } else if (j40Var != null) {
                str3 = j40Var.d;
            }
        }
        return c(str4, str, str3);
    }

    public String b(h70 h70Var) {
        ws10 ws10Var = this.a.a.k;
        ws10Var.getClass();
        String strK = ws10Var.k();
        String str = h70Var.b;
        String str2 = h70Var.f;
        String str3 = h70Var.c;
        if (Intrinsics.f(strK, str3)) {
            str3 = null;
        } else {
            String str4 = h70Var.d;
            if (str4 != null) {
                str3 = str4;
            }
        }
        return c(str, str2, str3);
    }

    public vu(s9 s9Var) {
        s9Var.getClass();
        this.a = s9Var;
    }
}
