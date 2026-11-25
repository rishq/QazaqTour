package defpackage;

import com.google.android.gms.internal.wearable.zzbn;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class xf50 {
    public static final Class a;
    public static final gm50 b;
    public static final gm50 c;

    static {
        Class<?> cls;
        Class<?> cls2;
        gm50 gm50Var = null;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        try {
            cls2 = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused2) {
            cls2 = null;
        }
        if (cls2 != null) {
            try {
                gm50Var = (gm50) cls2.getConstructor(null).newInstance(null);
            } catch (Throwable unused3) {
            }
        }
        b = gm50Var;
        c = new gm50();
    }

    public static void a(int i, List list, w030 w030Var, boolean z) throws zzbn {
        if (list == null || list.isEmpty()) {
            return;
        }
        qh40 qh40Var = (qh40) w030Var.c;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                qh40Var.f(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        qh40Var.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        qh40Var.j(i3);
        while (i2 < list.size()) {
            qh40Var.g(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void b(int i, List list, w030 w030Var, boolean z) throws zzbn {
        if (list == null || list.isEmpty()) {
            return;
        }
        qh40 qh40Var = (qh40) w030Var.c;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int iIntValue = ((Integer) list.get(i2)).intValue();
                qh40Var.j(i << 3);
                qh40Var.j((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i2++;
            }
            return;
        }
        qh40Var.i(i, 2);
        int iO = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            int iIntValue2 = ((Integer) list.get(i3)).intValue();
            iO += qh40.o((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
        }
        qh40Var.j(iO);
        while (i2 < list.size()) {
            int iIntValue3 = ((Integer) list.get(i2)).intValue();
            qh40Var.j((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
            i2++;
        }
    }

    public static void c(int i, List list, w030 w030Var, boolean z) throws zzbn {
        if (list == null || list.isEmpty()) {
            return;
        }
        qh40 qh40Var = (qh40) w030Var.c;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long jLongValue = ((Long) list.get(i2)).longValue();
                qh40Var.k(i, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                i2++;
            }
            return;
        }
        qh40Var.i(i, 2);
        int iP = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            long jLongValue2 = ((Long) list.get(i3)).longValue();
            iP += qh40.p((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
        }
        qh40Var.j(iP);
        while (i2 < list.size()) {
            long jLongValue3 = ((Long) list.get(i2)).longValue();
            qh40Var.l((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
            i2++;
        }
    }

    public static void d(int i, List list, w030 w030Var, boolean z) throws zzbn {
        if (list == null || list.isEmpty()) {
            return;
        }
        qh40 qh40Var = (qh40) w030Var.c;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int iIntValue = ((Integer) list.get(i2)).intValue();
                qh40Var.j(i << 3);
                qh40Var.j(iIntValue);
                i2++;
            }
            return;
        }
        qh40Var.i(i, 2);
        int iO = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iO += qh40.o(((Integer) list.get(i3)).intValue());
        }
        qh40Var.j(iO);
        while (i2 < list.size()) {
            qh40Var.j(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void e(int i, List list, w030 w030Var, boolean z) throws zzbn {
        if (list == null || list.isEmpty()) {
            return;
        }
        qh40 qh40Var = (qh40) w030Var.c;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                qh40Var.k(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        qh40Var.i(i, 2);
        int iP = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iP += qh40.p(((Long) list.get(i3)).longValue());
        }
        qh40Var.j(iP);
        while (i2 < list.size()) {
            qh40Var.l(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static boolean f(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int g(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof xu40) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int iM = 0;
        for (int i = 0; i < size; i++) {
            iM += qh40.m(((Integer) list.get(i)).intValue());
        }
        return iM;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (qh40.o(i << 3) + 4) * size;
    }

    public static int i(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (qh40.o(i << 3) + 8) * size;
    }

    public static int j(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof xu40) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int iM = 0;
        for (int i = 0; i < size; i++) {
            iM += qh40.m(((Integer) list.get(i)).intValue());
        }
        return iM;
    }

    public static int k(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof m450)) {
            int iP = 0;
            while (i < size) {
                iP += qh40.p(((Long) list.get(i)).longValue());
                i++;
            }
            return iP;
        }
        m450 m450Var = (m450) list;
        int iP2 = 0;
        while (i < size) {
            m450Var.f(i);
            iP2 += qh40.p(m450Var.c[i]);
            i++;
        }
        return iP2;
    }

    public static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof xu40) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int iO = 0;
        for (int i = 0; i < size; i++) {
            int iIntValue = ((Integer) list.get(i)).intValue();
            iO += qh40.o((iIntValue >> 31) ^ (iIntValue + iIntValue));
        }
        return iO;
    }

    public static int m(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof m450)) {
            int iP = 0;
            while (i < size) {
                long jLongValue = ((Long) list.get(i)).longValue();
                iP += qh40.p((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i++;
            }
            return iP;
        }
        m450 m450Var = (m450) list;
        int iP2 = 0;
        while (i < size) {
            m450Var.f(i);
            long j = m450Var.c[i];
            iP2 += qh40.p((j >> 63) ^ (j + j));
            i++;
        }
        return iP2;
    }

    public static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof xu40) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int iO = 0;
        for (int i = 0; i < size; i++) {
            iO += qh40.o(((Integer) list.get(i)).intValue());
        }
        return iO;
    }

    public static int o(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof m450)) {
            int iP = 0;
            while (i < size) {
                iP += qh40.p(((Long) list.get(i)).longValue());
                i++;
            }
            return iP;
        }
        m450 m450Var = (m450) list;
        int iP2 = 0;
        while (i < size) {
            m450Var.f(i);
            iP2 += qh40.p(m450Var.c[i]);
            i++;
        }
        return iP2;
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
    public static void p(gm50 gm50Var, Object obj, Object obj2) {
        gm50Var.getClass();
        mu40 mu40Var = (mu40) obj;
        ul50 ul50Var = mu40Var.zzc;
        ul50 ul50Var2 = ((mu40) obj2).zzc;
        ul50 ul50Var3 = ul50.f;
        if (!ul50Var3.equals(ul50Var2)) {
            if (ul50Var3.equals(ul50Var)) {
                int i = ul50Var.a + ul50Var2.a;
                int[] iArrCopyOf = Arrays.copyOf(ul50Var.b, i);
                System.arraycopy(ul50Var2.b, 0, iArrCopyOf, ul50Var.a, ul50Var2.a);
                Object[] objArrCopyOf = Arrays.copyOf(ul50Var.c, i);
                System.arraycopy(ul50Var2.c, 0, objArrCopyOf, ul50Var.a, ul50Var2.a);
                ul50Var = new ul50(i, iArrCopyOf, objArrCopyOf, true);
            } else {
                ul50Var.getClass();
                if (!ul50Var2.equals(ul50Var3)) {
                    if (!ul50Var.e) {
                        lr6.p();
                        return;
                    }
                    int i2 = ul50Var.a;
                    int i3 = ul50Var2.a + i2;
                    int[] iArr = ul50Var.b;
                    if (i3 > iArr.length) {
                        int i4 = (i2 / 2) + i2;
                        if (i4 < i3) {
                            i4 = i3;
                        }
                        if (i4 < 8) {
                            i4 = 8;
                        }
                        ul50Var.b = Arrays.copyOf(iArr, i4);
                        ul50Var.c = Arrays.copyOf(ul50Var.c, i4);
                    }
                    System.arraycopy(ul50Var2.b, 0, ul50Var.b, ul50Var.a, ul50Var2.a);
                    System.arraycopy(ul50Var2.c, 0, ul50Var.c, ul50Var.a, ul50Var2.a);
                    ul50Var.a = i3;
                }
            }
        }
        mu40Var.zzc = ul50Var;
    }

    public static void q(int i, List list, w030 w030Var, boolean z) throws zzbn {
        if (list == null || list.isEmpty()) {
            return;
        }
        qh40 qh40Var = (qh40) w030Var.c;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                boolean zBooleanValue = ((Boolean) list.get(i2)).booleanValue();
                qh40Var.j(i << 3);
                qh40Var.a(zBooleanValue ? (byte) 1 : (byte) 0);
                i2++;
            }
            return;
        }
        qh40Var.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            i3++;
        }
        qh40Var.j(i3);
        while (i2 < list.size()) {
            qh40Var.a(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    public static void r(int i, List list, w030 w030Var, boolean z) throws zzbn {
        if (list == null || list.isEmpty()) {
            return;
        }
        qh40 qh40Var = (qh40) w030Var.c;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                qh40Var.f(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        qh40Var.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        qh40Var.j(i3);
        while (i2 < list.size()) {
            qh40Var.g(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void s(int i, List list, w030 w030Var, boolean z) throws zzbn {
        if (list == null || list.isEmpty()) {
            return;
        }
        qh40 qh40Var = (qh40) w030Var.c;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int iIntValue = ((Integer) list.get(i2)).intValue();
                qh40Var.j(i << 3);
                if (iIntValue >= 0) {
                    qh40Var.j(iIntValue);
                } else {
                    qh40Var.l(iIntValue);
                }
                i2++;
            }
            return;
        }
        qh40Var.i(i, 2);
        int iM = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iM += qh40.m(((Integer) list.get(i3)).intValue());
        }
        qh40Var.j(iM);
        while (i2 < list.size()) {
            int iIntValue2 = ((Integer) list.get(i2)).intValue();
            if (iIntValue2 >= 0) {
                qh40Var.j(iIntValue2);
            } else {
                qh40Var.l(iIntValue2);
            }
            i2++;
        }
    }

    public static void t(int i, List list, w030 w030Var, boolean z) throws zzbn {
        if (list == null || list.isEmpty()) {
            return;
        }
        qh40 qh40Var = (qh40) w030Var.c;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                qh40Var.d(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        qh40Var.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        qh40Var.j(i3);
        while (i2 < list.size()) {
            qh40Var.e(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void u(int i, List list, w030 w030Var, boolean z) throws zzbn {
        if (list == null || list.isEmpty()) {
            return;
        }
        qh40 qh40Var = (qh40) w030Var.c;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                qh40Var.f(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        qh40Var.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        qh40Var.j(i3);
        while (i2 < list.size()) {
            qh40Var.g(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void v(int i, List list, w030 w030Var, boolean z) throws zzbn {
        if (list == null || list.isEmpty()) {
            return;
        }
        qh40 qh40Var = (qh40) w030Var.c;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                qh40Var.d(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        qh40Var.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        qh40Var.j(i3);
        while (i2 < list.size()) {
            qh40Var.e(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void w(int i, List list, w030 w030Var, boolean z) throws zzbn {
        if (list == null || list.isEmpty()) {
            return;
        }
        qh40 qh40Var = (qh40) w030Var.c;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int iIntValue = ((Integer) list.get(i2)).intValue();
                qh40Var.j(i << 3);
                if (iIntValue >= 0) {
                    qh40Var.j(iIntValue);
                } else {
                    qh40Var.l(iIntValue);
                }
                i2++;
            }
            return;
        }
        qh40Var.i(i, 2);
        int iM = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iM += qh40.m(((Integer) list.get(i3)).intValue());
        }
        qh40Var.j(iM);
        while (i2 < list.size()) {
            int iIntValue2 = ((Integer) list.get(i2)).intValue();
            if (iIntValue2 >= 0) {
                qh40Var.j(iIntValue2);
            } else {
                qh40Var.l(iIntValue2);
            }
            i2++;
        }
    }

    public static void x(int i, List list, w030 w030Var, boolean z) throws zzbn {
        if (list == null || list.isEmpty()) {
            return;
        }
        qh40 qh40Var = (qh40) w030Var.c;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                qh40Var.k(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        qh40Var.i(i, 2);
        int iP = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iP += qh40.p(((Long) list.get(i3)).longValue());
        }
        qh40Var.j(iP);
        while (i2 < list.size()) {
            qh40Var.l(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void y(int i, List list, w030 w030Var, boolean z) throws zzbn {
        if (list == null || list.isEmpty()) {
            return;
        }
        qh40 qh40Var = (qh40) w030Var.c;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                qh40Var.d(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        qh40Var.i(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        qh40Var.j(i3);
        while (i2 < list.size()) {
            qh40Var.e(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }
}
