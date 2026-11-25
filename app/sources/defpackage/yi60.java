package defpackage;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class yi60 {
    public static final evg a;

    static {
        si60 si60Var = si60.c;
        a = new evg();
    }

    public static void a(int i, List list, w030 w030Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hh60 hh60Var = (hh60) w030Var.c;
        int i2 = 0;
        if (!(list instanceof gi60)) {
            if (!z) {
                while (i2 < list.size()) {
                    hh60Var.t(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            hh60Var.q(i, 2);
            int iC = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iC += hh60.c(((Long) list.get(i3)).longValue());
            }
            hh60Var.s(iC);
            while (i2 < list.size()) {
                hh60Var.u(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        gi60 gi60Var = (gi60) list;
        if (!z) {
            while (i2 < gi60Var.d) {
                hh60Var.t(i, gi60Var.k(i2));
                i2++;
            }
            return;
        }
        hh60Var.q(i, 2);
        int iC2 = 0;
        for (int i4 = 0; i4 < gi60Var.d; i4++) {
            iC2 += hh60.c(gi60Var.k(i4));
        }
        hh60Var.s(iC2);
        while (i2 < gi60Var.d) {
            hh60Var.u(gi60Var.k(i2));
            i2++;
        }
    }

    public static void b(int i, List list, w030 w030Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hh60 hh60Var = (hh60) w030Var.c;
        int i2 = 0;
        if (!(list instanceof sh60)) {
            if (!z) {
                while (i2 < list.size()) {
                    hh60Var.i(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            hh60Var.q(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            hh60Var.s(i3);
            while (i2 < list.size()) {
                hh60Var.j(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        sh60 sh60Var = (sh60) list;
        if (!z) {
            while (i2 < sh60Var.d) {
                hh60Var.i(i, sh60Var.k(i2));
                i2++;
            }
            return;
        }
        hh60Var.q(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < sh60Var.d; i6++) {
            sh60Var.k(i6);
            i5 += 4;
        }
        hh60Var.s(i5);
        while (i2 < sh60Var.d) {
            hh60Var.j(sh60Var.k(i2));
            i2++;
        }
    }

    public static void c(int i, List list, w030 w030Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hh60 hh60Var = (hh60) w030Var.c;
        int i2 = 0;
        if (!(list instanceof gi60)) {
            if (!z) {
                while (i2 < list.size()) {
                    hh60Var.k(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            hh60Var.q(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).getClass();
                i3 += 8;
            }
            hh60Var.s(i3);
            while (i2 < list.size()) {
                hh60Var.l(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        gi60 gi60Var = (gi60) list;
        if (!z) {
            while (i2 < gi60Var.d) {
                hh60Var.k(i, gi60Var.k(i2));
                i2++;
            }
            return;
        }
        hh60Var.q(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < gi60Var.d; i6++) {
            gi60Var.k(i6);
            i5 += 8;
        }
        hh60Var.s(i5);
        while (i2 < gi60Var.d) {
            hh60Var.l(gi60Var.k(i2));
            i2++;
        }
    }

    public static void d(int i, List list, w030 w030Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hh60 hh60Var = (hh60) w030Var.c;
        int i2 = 0;
        if (!(list instanceof sh60)) {
            if (!z) {
                while (i2 < list.size()) {
                    int iIntValue = ((Integer) list.get(i2)).intValue();
                    hh60Var.r(i, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i2++;
                }
                return;
            }
            hh60Var.q(i, 2);
            int iB = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                int iIntValue2 = ((Integer) list.get(i3)).intValue();
                iB += hh60.b((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
            }
            hh60Var.s(iB);
            while (i2 < list.size()) {
                int iIntValue3 = ((Integer) list.get(i2)).intValue();
                hh60Var.s((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i2++;
            }
            return;
        }
        sh60 sh60Var = (sh60) list;
        if (!z) {
            while (i2 < sh60Var.d) {
                int iK = sh60Var.k(i2);
                hh60Var.r(i, (iK >> 31) ^ (iK + iK));
                i2++;
            }
            return;
        }
        hh60Var.q(i, 2);
        int iB2 = 0;
        for (int i4 = 0; i4 < sh60Var.d; i4++) {
            int iK2 = sh60Var.k(i4);
            iB2 += hh60.b((iK2 >> 31) ^ (iK2 + iK2));
        }
        hh60Var.s(iB2);
        while (i2 < sh60Var.d) {
            int iK3 = sh60Var.k(i2);
            hh60Var.s((iK3 >> 31) ^ (iK3 + iK3));
            i2++;
        }
    }

    public static void e(int i, List list, w030 w030Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hh60 hh60Var = (hh60) w030Var.c;
        int i2 = 0;
        if (!(list instanceof gi60)) {
            if (!z) {
                while (i2 < list.size()) {
                    long jLongValue = ((Long) list.get(i2)).longValue();
                    hh60Var.t(i, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                    i2++;
                }
                return;
            }
            hh60Var.q(i, 2);
            int iC = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                long jLongValue2 = ((Long) list.get(i3)).longValue();
                iC += hh60.c((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
            }
            hh60Var.s(iC);
            while (i2 < list.size()) {
                long jLongValue3 = ((Long) list.get(i2)).longValue();
                hh60Var.u((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
                i2++;
            }
            return;
        }
        gi60 gi60Var = (gi60) list;
        if (!z) {
            while (i2 < gi60Var.d) {
                long jK = gi60Var.k(i2);
                hh60Var.t(i, (jK >> 63) ^ (jK + jK));
                i2++;
            }
            return;
        }
        hh60Var.q(i, 2);
        int iC2 = 0;
        for (int i4 = 0; i4 < gi60Var.d; i4++) {
            long jK2 = gi60Var.k(i4);
            iC2 += hh60.c((jK2 >> 63) ^ (jK2 + jK2));
        }
        hh60Var.s(iC2);
        while (i2 < gi60Var.d) {
            long jK3 = gi60Var.k(i2);
            hh60Var.u((jK3 >> 63) ^ (jK3 + jK3));
            i2++;
        }
    }

    public static void f(int i, List list, w030 w030Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hh60 hh60Var = (hh60) w030Var.c;
        int i2 = 0;
        if (!(list instanceof sh60)) {
            if (!z) {
                while (i2 < list.size()) {
                    hh60Var.r(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            hh60Var.q(i, 2);
            int iB = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iB += hh60.b(((Integer) list.get(i3)).intValue());
            }
            hh60Var.s(iB);
            while (i2 < list.size()) {
                hh60Var.s(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        sh60 sh60Var = (sh60) list;
        if (!z) {
            while (i2 < sh60Var.d) {
                hh60Var.r(i, sh60Var.k(i2));
                i2++;
            }
            return;
        }
        hh60Var.q(i, 2);
        int iB2 = 0;
        for (int i4 = 0; i4 < sh60Var.d; i4++) {
            iB2 += hh60.b(sh60Var.k(i4));
        }
        hh60Var.s(iB2);
        while (i2 < sh60Var.d) {
            hh60Var.s(sh60Var.k(i2));
            i2++;
        }
    }

    public static void g(int i, List list, w030 w030Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hh60 hh60Var = (hh60) w030Var.c;
        int i2 = 0;
        if (!(list instanceof gi60)) {
            if (!z) {
                while (i2 < list.size()) {
                    hh60Var.t(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            hh60Var.q(i, 2);
            int iC = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iC += hh60.c(((Long) list.get(i3)).longValue());
            }
            hh60Var.s(iC);
            while (i2 < list.size()) {
                hh60Var.u(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        gi60 gi60Var = (gi60) list;
        if (!z) {
            while (i2 < gi60Var.d) {
                hh60Var.t(i, gi60Var.k(i2));
                i2++;
            }
            return;
        }
        hh60Var.q(i, 2);
        int iC2 = 0;
        for (int i4 = 0; i4 < gi60Var.d; i4++) {
            iC2 += hh60.c(gi60Var.k(i4));
        }
        hh60Var.s(iC2);
        while (i2 < gi60Var.d) {
            hh60Var.u(gi60Var.k(i2));
            i2++;
        }
    }

    public static boolean h(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof sh60)) {
            int iC = 0;
            while (i < size) {
                iC += hh60.c(((Integer) list.get(i)).intValue());
                i++;
            }
            return iC;
        }
        sh60 sh60Var = (sh60) list;
        int iC2 = 0;
        while (i < size) {
            iC2 += hh60.c(sh60Var.k(i));
            i++;
        }
        return iC2;
    }

    public static int j(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (hh60.b(i << 3) + 4) * size;
    }

    public static int k(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (hh60.b(i << 3) + 8) * size;
    }

    public static int l(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof sh60)) {
            int iC = 0;
            while (i < size) {
                iC += hh60.c(((Integer) list.get(i)).intValue());
                i++;
            }
            return iC;
        }
        sh60 sh60Var = (sh60) list;
        int iC2 = 0;
        while (i < size) {
            iC2 += hh60.c(sh60Var.k(i));
            i++;
        }
        return iC2;
    }

    public static int m(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof gi60)) {
            int iC = 0;
            while (i < size) {
                iC += hh60.c(((Long) list.get(i)).longValue());
                i++;
            }
            return iC;
        }
        gi60 gi60Var = (gi60) list;
        int iC2 = 0;
        while (i < size) {
            iC2 += hh60.c(gi60Var.k(i));
            i++;
        }
        return iC2;
    }

    public static int n(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof sh60)) {
            int iB = 0;
            while (i < size) {
                int iIntValue = ((Integer) list.get(i)).intValue();
                iB += hh60.b((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i++;
            }
            return iB;
        }
        sh60 sh60Var = (sh60) list;
        int iB2 = 0;
        while (i < size) {
            int iK = sh60Var.k(i);
            iB2 += hh60.b((iK >> 31) ^ (iK + iK));
            i++;
        }
        return iB2;
    }

    public static int o(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof gi60)) {
            int iC = 0;
            while (i < size) {
                long jLongValue = ((Long) list.get(i)).longValue();
                iC += hh60.c((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i++;
            }
            return iC;
        }
        gi60 gi60Var = (gi60) list;
        int iC2 = 0;
        while (i < size) {
            long jK = gi60Var.k(i);
            iC2 += hh60.c((jK >> 63) ^ (jK + jK));
            i++;
        }
        return iC2;
    }

    public static int p(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof sh60)) {
            int iB = 0;
            while (i < size) {
                iB += hh60.b(((Integer) list.get(i)).intValue());
                i++;
            }
            return iB;
        }
        sh60 sh60Var = (sh60) list;
        int iB2 = 0;
        while (i < size) {
            iB2 += hh60.b(sh60Var.k(i));
            i++;
        }
        return iB2;
    }

    public static int q(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof gi60)) {
            int iC = 0;
            while (i < size) {
                iC += hh60.c(((Long) list.get(i)).longValue());
                i++;
            }
            return iC;
        }
        gi60 gi60Var = (gi60) list;
        int iC2 = 0;
        while (i < size) {
            iC2 += hh60.c(gi60Var.k(i));
            i++;
        }
        return iC2;
    }

    public static Object r(Object obj, int i, zh60 zh60Var, vh60 vh60Var, Object obj2, evg evgVar) {
        if (vh60Var == null) {
            return obj2;
        }
        if (zh60Var == null) {
            Iterator it = zh60Var.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                if (!vh60Var.a(iIntValue)) {
                    if (obj2 == null) {
                        evgVar.getClass();
                        obj2 = evg.V(obj);
                    }
                    evgVar.getClass();
                    ((zi60) obj2).c(i << 3, Long.valueOf(iIntValue));
                    it.remove();
                }
            }
            return obj2;
        }
        int size = zh60Var.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            Integer num = (Integer) zh60Var.get(i3);
            int iIntValue2 = num.intValue();
            if (vh60Var.a(iIntValue2)) {
                if (i3 != i2) {
                    zh60Var.set(i2, num);
                }
                i2++;
            } else {
                if (obj2 == null) {
                    evgVar.getClass();
                    obj2 = evg.V(obj);
                }
                evgVar.getClass();
                ((zi60) obj2).c(i << 3, Long.valueOf(iIntValue2));
            }
        }
        if (i2 != size) {
            zh60Var.subList(i2, size).clear();
        }
        return obj2;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void s(Object obj, Object obj2) {
        rh60 rh60Var = (rh60) obj;
        zi60 zi60Var = rh60Var.zzt;
        zi60 zi60Var2 = ((rh60) obj2).zzt;
        zi60 zi60Var3 = zi60.f;
        if (!zi60Var3.equals(zi60Var2)) {
            if (zi60Var3.equals(zi60Var)) {
                int i = zi60Var.a + zi60Var2.a;
                int[] iArrCopyOf = Arrays.copyOf(zi60Var.b, i);
                System.arraycopy(zi60Var2.b, 0, iArrCopyOf, zi60Var.a, zi60Var2.a);
                Object[] objArrCopyOf = Arrays.copyOf(zi60Var.c, i);
                System.arraycopy(zi60Var2.c, 0, objArrCopyOf, zi60Var.a, zi60Var2.a);
                zi60Var = new zi60(i, iArrCopyOf, objArrCopyOf, true);
            } else {
                zi60Var.getClass();
                if (!zi60Var2.equals(zi60Var3)) {
                    if (!zi60Var.e) {
                        lr6.p();
                        return;
                    }
                    int i2 = zi60Var.a + zi60Var2.a;
                    zi60Var.e(i2);
                    System.arraycopy(zi60Var2.b, 0, zi60Var.b, zi60Var.a, zi60Var2.a);
                    System.arraycopy(zi60Var2.c, 0, zi60Var.c, zi60Var.a, zi60Var2.a);
                    zi60Var.a = i2;
                }
            }
        }
        rh60Var.zzt = zi60Var;
    }

    public static void t(int i, List list, w030 w030Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hh60 hh60Var = (hh60) w030Var.c;
        if (list instanceof ug60) {
            rbc.f();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                hh60Var.f(i, ((Boolean) list.get(i2)).booleanValue());
                i2++;
            }
            return;
        }
        hh60Var.q(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            i3++;
        }
        hh60Var.s(i3);
        while (i2 < list.size()) {
            hh60Var.e(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    public static void u(int i, List list, w030 w030Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hh60 hh60Var = (hh60) w030Var.c;
        if (list instanceof ih60) {
            rbc.f();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                hh60Var.k(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        hh60Var.q(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        hh60Var.s(i3);
        while (i2 < list.size()) {
            hh60Var.l(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void v(int i, List list, w030 w030Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hh60 hh60Var = (hh60) w030Var.c;
        int i2 = 0;
        if (!(list instanceof sh60)) {
            if (!z) {
                while (i2 < list.size()) {
                    hh60Var.m(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            hh60Var.q(i, 2);
            int iC = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iC += hh60.c(((Integer) list.get(i3)).intValue());
            }
            hh60Var.s(iC);
            while (i2 < list.size()) {
                hh60Var.n(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        sh60 sh60Var = (sh60) list;
        if (!z) {
            while (i2 < sh60Var.d) {
                hh60Var.m(i, sh60Var.k(i2));
                i2++;
            }
            return;
        }
        hh60Var.q(i, 2);
        int iC2 = 0;
        for (int i4 = 0; i4 < sh60Var.d; i4++) {
            iC2 += hh60.c(sh60Var.k(i4));
        }
        hh60Var.s(iC2);
        while (i2 < sh60Var.d) {
            hh60Var.n(sh60Var.k(i2));
            i2++;
        }
    }

    public static void w(int i, List list, w030 w030Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hh60 hh60Var = (hh60) w030Var.c;
        int i2 = 0;
        if (!(list instanceof sh60)) {
            if (!z) {
                while (i2 < list.size()) {
                    hh60Var.i(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            hh60Var.q(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            hh60Var.s(i3);
            while (i2 < list.size()) {
                hh60Var.j(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        sh60 sh60Var = (sh60) list;
        if (!z) {
            while (i2 < sh60Var.d) {
                hh60Var.i(i, sh60Var.k(i2));
                i2++;
            }
            return;
        }
        hh60Var.q(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < sh60Var.d; i6++) {
            sh60Var.k(i6);
            i5 += 4;
        }
        hh60Var.s(i5);
        while (i2 < sh60Var.d) {
            hh60Var.j(sh60Var.k(i2));
            i2++;
        }
    }

    public static void x(int i, List list, w030 w030Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hh60 hh60Var = (hh60) w030Var.c;
        int i2 = 0;
        if (!(list instanceof gi60)) {
            if (!z) {
                while (i2 < list.size()) {
                    hh60Var.k(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            hh60Var.q(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).getClass();
                i3 += 8;
            }
            hh60Var.s(i3);
            while (i2 < list.size()) {
                hh60Var.l(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        gi60 gi60Var = (gi60) list;
        if (!z) {
            while (i2 < gi60Var.d) {
                hh60Var.k(i, gi60Var.k(i2));
                i2++;
            }
            return;
        }
        hh60Var.q(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < gi60Var.d; i6++) {
            gi60Var.k(i6);
            i5 += 8;
        }
        hh60Var.s(i5);
        while (i2 < gi60Var.d) {
            hh60Var.l(gi60Var.k(i2));
            i2++;
        }
    }

    public static void y(int i, List list, w030 w030Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hh60 hh60Var = (hh60) w030Var.c;
        if (list instanceof mh60) {
            rbc.f();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                hh60Var.i(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        hh60Var.q(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        hh60Var.s(i3);
        while (i2 < list.size()) {
            hh60Var.j(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void z(int i, List list, w030 w030Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hh60 hh60Var = (hh60) w030Var.c;
        int i2 = 0;
        if (!(list instanceof sh60)) {
            if (!z) {
                while (i2 < list.size()) {
                    hh60Var.m(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            hh60Var.q(i, 2);
            int iC = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iC += hh60.c(((Integer) list.get(i3)).intValue());
            }
            hh60Var.s(iC);
            while (i2 < list.size()) {
                hh60Var.n(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        sh60 sh60Var = (sh60) list;
        if (!z) {
            while (i2 < sh60Var.d) {
                hh60Var.m(i, sh60Var.k(i2));
                i2++;
            }
            return;
        }
        hh60Var.q(i, 2);
        int iC2 = 0;
        for (int i4 = 0; i4 < sh60Var.d; i4++) {
            iC2 += hh60.c(sh60Var.k(i4));
        }
        hh60Var.s(iC2);
        while (i2 < sh60Var.d) {
            hh60Var.n(sh60Var.k(i2));
            i2++;
        }
    }
}
