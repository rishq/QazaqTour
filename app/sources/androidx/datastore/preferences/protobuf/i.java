package androidx.datastore.preferences.protobuf;

import defpackage.acd;
import defpackage.bug;
import defpackage.bwg;
import defpackage.d2i;
import defpackage.fbu;
import defpackage.fg3;
import defpackage.gl9;
import defpackage.jg3;
import defpackage.kwu;
import defpackage.lr6;
import defpackage.ns4;
import defpackage.s0f;
import defpackage.sij;
import defpackage.snr;
import defpackage.yr3;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class i {
    public static final Class a;
    public static final j b;
    public static final l c;

    static {
        Class<?> cls;
        Class<?> cls2;
        snr snrVar = snr.c;
        j jVar = null;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        try {
            snr snrVar2 = snr.c;
            try {
                cls2 = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                jVar = (j) cls2.getConstructor(null).newInstance(null);
            }
        } catch (Throwable unused3) {
        }
        b = jVar;
        c = new l();
    }

    public static void A(int i, List list, s0f s0fVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ns4 ns4Var = (ns4) s0fVar.c;
        if (list instanceof sij) {
            jg3.q(list);
            throw null;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long jLongValue = ((Long) list.get(i2)).longValue();
                ns4Var.E(i, (jLongValue >> 63) ^ (jLongValue << 1));
                i2++;
            }
            return;
        }
        ns4Var.B(i, 2);
        int iJ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            long jLongValue2 = ((Long) list.get(i3)).longValue();
            iJ += ns4.j((jLongValue2 >> 63) ^ (jLongValue2 << 1));
        }
        ns4Var.D(iJ);
        while (i2 < list.size()) {
            long jLongValue3 = ((Long) list.get(i2)).longValue();
            ns4Var.F((jLongValue3 >> 63) ^ (jLongValue3 << 1));
            i2++;
        }
    }

    public static void B(int i, List list, s0f s0fVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ns4 ns4Var = (ns4) s0fVar.c;
        int i2 = 0;
        if (!(list instanceof d2i)) {
            while (i2 < list.size()) {
                ns4Var.z(i, (String) list.get(i2));
                i2++;
            }
            return;
        }
        d2i d2iVar = (d2i) list;
        while (i2 < list.size()) {
            Object objM0 = d2iVar.m0();
            if (objM0 instanceof String) {
                ns4Var.z(i, (String) objM0);
            } else {
                ns4Var.p(i, (yr3) objM0);
            }
            i2++;
        }
    }

    public static void C(int i, List list, s0f s0fVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ns4 ns4Var = (ns4) s0fVar.c;
        if (list instanceof bug) {
            jg3.q(list);
            throw null;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ns4Var.C(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        ns4Var.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += ns4.i(((Integer) list.get(i4)).intValue());
        }
        ns4Var.D(i3);
        while (i2 < list.size()) {
            ns4Var.D(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void D(int i, List list, s0f s0fVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ns4 ns4Var = (ns4) s0fVar.c;
        if (list instanceof sij) {
            jg3.q(list);
            throw null;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ns4Var.E(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        ns4Var.B(i, 2);
        int iJ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iJ += ns4.j(((Long) list.get(i3)).longValue());
        }
        ns4Var.D(iJ);
        while (i2 < list.size()) {
            ns4Var.F(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static int a(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof bug) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int iJ = 0;
        for (int i = 0; i < size; i++) {
            iJ += ns4.j(((Integer) list.get(i)).intValue());
        }
        return iJ;
    }

    public static int b(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (ns4.h(i) + 4) * size;
    }

    public static int c(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (ns4.h(i) + 8) * size;
    }

    public static int d(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof bug) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int iJ = 0;
        for (int i = 0; i < size; i++) {
            iJ += ns4.j(((Integer) list.get(i)).intValue());
        }
        return iJ;
    }

    public static int e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof sij) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int iJ = 0;
        for (int i = 0; i < size; i++) {
            iJ += ns4.j(((Long) list.get(i)).longValue());
        }
        return iJ;
    }

    public static int f(List list) {
        int size = list.size();
        if (size != 0) {
            if (!(list instanceof bug)) {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    int iIntValue = ((Integer) list.get(i2)).intValue();
                    i += ns4.i((iIntValue >> 31) ^ (iIntValue << 1));
                }
                return i;
            }
            fbu.u(list);
            if (size > 0) {
                throw null;
            }
        }
        return 0;
    }

    public static int g(List list) {
        int size = list.size();
        if (size != 0) {
            if (!(list instanceof sij)) {
                int iJ = 0;
                for (int i = 0; i < size; i++) {
                    long jLongValue = ((Long) list.get(i)).longValue();
                    iJ += ns4.j((jLongValue >> 63) ^ (jLongValue << 1));
                }
                return iJ;
            }
            fbu.u(list);
            if (size > 0) {
                throw null;
            }
        }
        return 0;
    }

    public static int h(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof bug) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += ns4.i(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int i(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof sij) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int iJ = 0;
        for (int i = 0; i < size; i++) {
            iJ += ns4.j(((Long) list.get(i)).longValue());
        }
        return iJ;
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
    public static void k(j jVar, Object obj, Object obj2) {
        ((l) jVar).getClass();
        e eVar = (e) obj;
        k kVar = eVar.unknownFields;
        k kVar2 = ((e) obj2).unknownFields;
        k kVar3 = k.f;
        if (!kVar3.equals(kVar2)) {
            if (kVar3.equals(kVar)) {
                int i = kVar.a + kVar2.a;
                int[] iArrCopyOf = Arrays.copyOf(kVar.b, i);
                System.arraycopy(kVar2.b, 0, iArrCopyOf, kVar.a, kVar2.a);
                Object[] objArrCopyOf = Arrays.copyOf(kVar.c, i);
                System.arraycopy(kVar2.c, 0, objArrCopyOf, kVar.a, kVar2.a);
                kVar = new k(i, iArrCopyOf, objArrCopyOf, true);
            } else {
                kVar.getClass();
                if (!kVar2.equals(kVar3)) {
                    if (!kVar.e) {
                        lr6.p();
                        return;
                    }
                    int i2 = kVar.a + kVar2.a;
                    kVar.a(i2);
                    System.arraycopy(kVar2.b, 0, kVar.b, kVar.a, kVar2.a);
                    System.arraycopy(kVar2.c, 0, kVar.c, kVar.a, kVar2.a);
                    kVar.a = i2;
                }
            }
        }
        eVar.unknownFields = kVar;
    }

    public static boolean l(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static void m(int i, List list, s0f s0fVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ns4 ns4Var = (ns4) s0fVar.c;
        if (list instanceof fg3) {
            jg3.q(list);
            throw null;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ns4Var.o(i, ((Boolean) list.get(i2)).booleanValue());
                i2++;
            }
            return;
        }
        ns4Var.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            i3++;
        }
        ns4Var.D(i3);
        while (i2 < list.size()) {
            ns4Var.m(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    public static void n(int i, List list, s0f s0fVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        s0fVar.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            ((ns4) s0fVar.c).p(i, (yr3) list.get(i2));
        }
    }

    public static void o(int i, List list, s0f s0fVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ns4 ns4Var = (ns4) s0fVar.c;
        if (list instanceof gl9) {
            jg3.q(list);
            throw null;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                double dDoubleValue = ((Double) list.get(i2)).doubleValue();
                ns4Var.getClass();
                ns4Var.t(i, Double.doubleToRawLongBits(dDoubleValue));
                i2++;
            }
            return;
        }
        ns4Var.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        ns4Var.D(i3);
        while (i2 < list.size()) {
            ns4Var.u(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void p(int i, List list, s0f s0fVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ns4 ns4Var = (ns4) s0fVar.c;
        if (list instanceof bug) {
            jg3.q(list);
            throw null;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ns4Var.v(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        ns4Var.B(i, 2);
        int iJ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iJ += ns4.j(((Integer) list.get(i3)).intValue());
        }
        ns4Var.D(iJ);
        while (i2 < list.size()) {
            ns4Var.w(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void q(int i, List list, s0f s0fVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ns4 ns4Var = (ns4) s0fVar.c;
        if (list instanceof bug) {
            jg3.q(list);
            throw null;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ns4Var.r(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        ns4Var.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        ns4Var.D(i3);
        while (i2 < list.size()) {
            ns4Var.s(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void r(int i, List list, s0f s0fVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ns4 ns4Var = (ns4) s0fVar.c;
        if (list instanceof sij) {
            jg3.q(list);
            throw null;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ns4Var.t(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        ns4Var.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        ns4Var.D(i3);
        while (i2 < list.size()) {
            ns4Var.u(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void s(int i, List list, s0f s0fVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ns4 ns4Var = (ns4) s0fVar.c;
        if (list instanceof acd) {
            jg3.q(list);
            throw null;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                float fFloatValue = ((Float) list.get(i2)).floatValue();
                ns4Var.getClass();
                ns4Var.r(i, Float.floatToRawIntBits(fFloatValue));
                i2++;
            }
            return;
        }
        ns4Var.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        ns4Var.D(i3);
        while (i2 < list.size()) {
            ns4Var.s(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void t(int i, List list, s0f s0fVar, kwu kwuVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        s0fVar.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            s0fVar.G(i, list.get(i2), kwuVar);
        }
    }

    public static void u(int i, List list, s0f s0fVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ns4 ns4Var = (ns4) s0fVar.c;
        if (list instanceof bug) {
            jg3.q(list);
            throw null;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ns4Var.v(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        ns4Var.B(i, 2);
        int iJ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iJ += ns4.j(((Integer) list.get(i3)).intValue());
        }
        ns4Var.D(iJ);
        while (i2 < list.size()) {
            ns4Var.w(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void v(int i, List list, s0f s0fVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ns4 ns4Var = (ns4) s0fVar.c;
        if (list instanceof sij) {
            jg3.q(list);
            throw null;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ns4Var.E(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        ns4Var.B(i, 2);
        int iJ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iJ += ns4.j(((Long) list.get(i3)).longValue());
        }
        ns4Var.D(iJ);
        while (i2 < list.size()) {
            ns4Var.F(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void w(int i, List list, s0f s0fVar, kwu kwuVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        s0fVar.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            ((ns4) s0fVar.c).y(i, (a) list.get(i2), kwuVar);
        }
    }

    public static void x(int i, List list, s0f s0fVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ns4 ns4Var = (ns4) s0fVar.c;
        if (list instanceof bug) {
            jg3.q(list);
            throw null;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ns4Var.r(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        ns4Var.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        ns4Var.D(i3);
        while (i2 < list.size()) {
            ns4Var.s(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void y(int i, List list, s0f s0fVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ns4 ns4Var = (ns4) s0fVar.c;
        if (list instanceof sij) {
            jg3.q(list);
            throw null;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ns4Var.t(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        ns4Var.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        ns4Var.D(i3);
        while (i2 < list.size()) {
            ns4Var.u(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void z(int i, List list, s0f s0fVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ns4 ns4Var = (ns4) s0fVar.c;
        if (list instanceof bug) {
            jg3.q(list);
            throw null;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int iIntValue = ((Integer) list.get(i2)).intValue();
                ns4Var.C(i, (iIntValue >> 31) ^ (iIntValue << 1));
                i2++;
            }
            return;
        }
        ns4Var.B(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            int iIntValue2 = ((Integer) list.get(i4)).intValue();
            i3 += ns4.i((iIntValue2 >> 31) ^ (iIntValue2 << 1));
        }
        ns4Var.D(i3);
        while (i2 < list.size()) {
            int iIntValue3 = ((Integer) list.get(i2)).intValue();
            ns4Var.D((iIntValue3 >> 31) ^ (iIntValue3 << 1));
            i2++;
        }
    }

    public static Object j(Object obj, int i, bwg bwgVar, Object obj2, j jVar) {
        return obj2;
    }
}
