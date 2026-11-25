package com.google.protobuf;

import defpackage.aug;
import defpackage.b2i;
import defpackage.jwu;
import defpackage.lr6;
import defpackage.os4;
import defpackage.q1l;
import defpackage.rij;
import defpackage.s0f;
import defpackage.vvg;
import defpackage.xr3;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class h {
    public static final Class a;
    public static final i b;
    public static final k c;

    static {
        Class<?> cls;
        Class<?> cls2;
        i iVar = null;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessageV3");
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
                iVar = (i) cls2.getConstructor(null).newInstance(null);
            } catch (Throwable unused3) {
            }
        }
        b = iVar;
        c = new k();
    }

    public static void A(int i, List list, s0f s0fVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        os4 os4Var = (os4) s0fVar.c;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int iIntValue = ((Integer) list.get(i2)).intValue();
                os4Var.x(i, (iIntValue >> 31) ^ (iIntValue << 1));
                i2++;
            }
            return;
        }
        os4Var.w(i, 2);
        int iD = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            int iIntValue2 = ((Integer) list.get(i3)).intValue();
            iD += os4.d((iIntValue2 >> 31) ^ (iIntValue2 << 1));
        }
        os4Var.y(iD);
        while (i2 < list.size()) {
            int iIntValue3 = ((Integer) list.get(i2)).intValue();
            os4Var.y((iIntValue3 >> 31) ^ (iIntValue3 << 1));
            i2++;
        }
    }

    public static void B(int i, List list, s0f s0fVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        os4 os4Var = (os4) s0fVar.c;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long jLongValue = ((Long) list.get(i2)).longValue();
                os4Var.z(i, (jLongValue >> 63) ^ (jLongValue << 1));
                i2++;
            }
            return;
        }
        os4Var.w(i, 2);
        int iE = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            long jLongValue2 = ((Long) list.get(i3)).longValue();
            iE += os4.e((jLongValue2 >> 63) ^ (jLongValue2 << 1));
        }
        os4Var.y(iE);
        while (i2 < list.size()) {
            long jLongValue3 = ((Long) list.get(i2)).longValue();
            os4Var.A((jLongValue3 >> 63) ^ (jLongValue3 << 1));
            i2++;
        }
    }

    public static void C(int i, List list, s0f s0fVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        os4 os4Var = (os4) s0fVar.c;
        int i2 = 0;
        if (!(list instanceof b2i)) {
            while (i2 < list.size()) {
                os4Var.u(i, (String) list.get(i2));
                i2++;
            }
            return;
        }
        b2i b2iVar = (b2i) list;
        while (i2 < list.size()) {
            Object objW = b2iVar.w(i2);
            if (objW instanceof String) {
                os4Var.u(i, (String) objW);
            } else {
                os4Var.j(i, (xr3) objW);
            }
            i2++;
        }
    }

    public static void D(int i, List list, s0f s0fVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        os4 os4Var = (os4) s0fVar.c;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                os4Var.x(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        os4Var.w(i, 2);
        int iD = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iD += os4.d(((Integer) list.get(i3)).intValue());
        }
        os4Var.y(iD);
        while (i2 < list.size()) {
            os4Var.y(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void E(int i, List list, s0f s0fVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        os4 os4Var = (os4) s0fVar.c;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                os4Var.z(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        os4Var.w(i, 2);
        int iE = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iE += os4.e(((Long) list.get(i3)).longValue());
        }
        os4Var.y(iE);
        while (i2 < list.size()) {
            os4Var.A(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static int a(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof aug)) {
            int iA = 0;
            while (i < size) {
                iA += os4.a(((Integer) list.get(i)).intValue());
                i++;
            }
            return iA;
        }
        aug augVar = (aug) list;
        int iA2 = 0;
        while (i < size) {
            iA2 += os4.a(augVar.l(i));
            i++;
        }
        return iA2;
    }

    public static int b(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (os4.c(i) + 4) * size;
    }

    public static int c(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (os4.c(i) + 8) * size;
    }

    public static int d(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof aug)) {
            int iA = 0;
            while (i < size) {
                iA += os4.a(((Integer) list.get(i)).intValue());
                i++;
            }
            return iA;
        }
        aug augVar = (aug) list;
        int iA2 = 0;
        while (i < size) {
            iA2 += os4.a(augVar.l(i));
            i++;
        }
        return iA2;
    }

    public static int e(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof rij)) {
            int iE = 0;
            while (i < size) {
                iE += os4.e(((Long) list.get(i)).longValue());
                i++;
            }
            return iE;
        }
        rij rijVar = (rij) list;
        int iE2 = 0;
        while (i < size) {
            iE2 += os4.e(rijVar.k(i));
            i++;
        }
        return iE2;
    }

    public static int f(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof aug)) {
            int iD = 0;
            while (i < size) {
                int iIntValue = ((Integer) list.get(i)).intValue();
                iD += os4.d((iIntValue >> 31) ^ (iIntValue << 1));
                i++;
            }
            return iD;
        }
        aug augVar = (aug) list;
        int iD2 = 0;
        while (i < size) {
            int iL = augVar.l(i);
            iD2 += os4.d((iL >> 31) ^ (iL << 1));
            i++;
        }
        return iD2;
    }

    public static int g(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof rij)) {
            int iE = 0;
            while (i < size) {
                long jLongValue = ((Long) list.get(i)).longValue();
                iE += os4.e((jLongValue >> 63) ^ (jLongValue << 1));
                i++;
            }
            return iE;
        }
        rij rijVar = (rij) list;
        int iE2 = 0;
        while (i < size) {
            long jK = rijVar.k(i);
            iE2 += os4.e((jK >> 63) ^ (jK << 1));
            i++;
        }
        return iE2;
    }

    public static int h(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof aug)) {
            int iD = 0;
            while (i < size) {
                iD += os4.d(((Integer) list.get(i)).intValue());
                i++;
            }
            return iD;
        }
        aug augVar = (aug) list;
        int iD2 = 0;
        while (i < size) {
            iD2 += os4.d(augVar.l(i));
            i++;
        }
        return iD2;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof rij)) {
            int iE = 0;
            while (i < size) {
                iE += os4.e(((Long) list.get(i)).longValue());
                i++;
            }
            return iE;
        }
        rij rijVar = (rij) list;
        int iE2 = 0;
        while (i < size) {
            iE2 += os4.e(rijVar.k(i));
            i++;
        }
        return iE2;
    }

    public static Object j(Object obj, int i, List list, vvg vvgVar, Object obj2, i iVar) {
        if (vvgVar == null) {
            return obj2;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                if (!vvgVar.a(iIntValue)) {
                    obj2 = m(obj, i, iIntValue, obj2, iVar);
                    it.remove();
                }
            }
            return obj2;
        }
        int size = list.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            Integer num = (Integer) list.get(i3);
            int iIntValue2 = num.intValue();
            if (vvgVar.a(iIntValue2)) {
                if (i3 != i2) {
                    list.set(i2, num);
                }
                i2++;
            } else {
                obj2 = m(obj, i, iIntValue2, obj2, iVar);
            }
        }
        if (i2 != size) {
            list.subList(i2, size).clear();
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
    public static void k(i iVar, Object obj, Object obj2) {
        ((k) iVar).getClass();
        d dVar = (d) obj;
        j jVar = dVar.unknownFields;
        j jVar2 = ((d) obj2).unknownFields;
        j jVar3 = j.f;
        if (!jVar3.equals(jVar2)) {
            if (jVar3.equals(jVar)) {
                int i = jVar.a + jVar2.a;
                int[] iArrCopyOf = Arrays.copyOf(jVar.b, i);
                System.arraycopy(jVar2.b, 0, iArrCopyOf, jVar.a, jVar2.a);
                Object[] objArrCopyOf = Arrays.copyOf(jVar.c, i);
                System.arraycopy(jVar2.c, 0, objArrCopyOf, jVar.a, jVar2.a);
                jVar = new j(i, iArrCopyOf, objArrCopyOf, true);
            } else {
                jVar.getClass();
                if (!jVar2.equals(jVar3)) {
                    if (!jVar.e) {
                        lr6.p();
                        return;
                    }
                    int i2 = jVar.a + jVar2.a;
                    jVar.a(i2);
                    System.arraycopy(jVar2.b, 0, jVar.b, jVar.a, jVar2.a);
                    System.arraycopy(jVar2.c, 0, jVar.c, jVar.a, jVar2.a);
                    jVar.a = i2;
                }
            }
        }
        dVar.unknownFields = jVar;
    }

    public static boolean l(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static Object m(Object obj, int i, int i2, Object obj2, i iVar) {
        if (obj2 == null) {
            obj2 = iVar.a(obj);
        }
        ((k) iVar).getClass();
        ((j) obj2).d(i << 3, Long.valueOf(i2));
        return obj2;
    }

    public static void n(int i, List list, s0f s0fVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        os4 os4Var = (os4) s0fVar.c;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                os4Var.h(i, ((Boolean) list.get(i2)).booleanValue());
                i2++;
            }
            return;
        }
        os4Var.w(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            i3++;
        }
        os4Var.y(i3);
        while (i2 < list.size()) {
            os4Var.g(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    public static void o(int i, List list, s0f s0fVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        s0fVar.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            ((os4) s0fVar.c).j(i, (xr3) list.get(i2));
        }
    }

    public static void p(int i, List list, s0f s0fVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        os4 os4Var = (os4) s0fVar.c;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                double dDoubleValue = ((Double) list.get(i2)).doubleValue();
                os4Var.getClass();
                os4Var.n(i, Double.doubleToRawLongBits(dDoubleValue));
                i2++;
            }
            return;
        }
        os4Var.w(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        os4Var.y(i3);
        while (i2 < list.size()) {
            os4Var.o(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void q(int i, List list, s0f s0fVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        os4 os4Var = (os4) s0fVar.c;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                os4Var.p(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        os4Var.w(i, 2);
        int iA = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iA += os4.a(((Integer) list.get(i3)).intValue());
        }
        os4Var.y(iA);
        while (i2 < list.size()) {
            os4Var.q(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void r(int i, List list, s0f s0fVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        os4 os4Var = (os4) s0fVar.c;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                os4Var.l(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        os4Var.w(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        os4Var.y(i3);
        while (i2 < list.size()) {
            os4Var.m(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void s(int i, List list, s0f s0fVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        os4 os4Var = (os4) s0fVar.c;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                os4Var.n(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        os4Var.w(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        os4Var.y(i3);
        while (i2 < list.size()) {
            os4Var.o(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void t(int i, List list, s0f s0fVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        os4 os4Var = (os4) s0fVar.c;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                float fFloatValue = ((Float) list.get(i2)).floatValue();
                os4Var.getClass();
                os4Var.l(i, Float.floatToRawIntBits(fFloatValue));
                i2++;
            }
            return;
        }
        os4Var.w(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        os4Var.y(i3);
        while (i2 < list.size()) {
            os4Var.m(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void u(int i, List list, s0f s0fVar, jwu jwuVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        s0fVar.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            s0fVar.F(i, list.get(i2), jwuVar);
        }
    }

    public static void v(int i, List list, s0f s0fVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        os4 os4Var = (os4) s0fVar.c;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                os4Var.p(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        os4Var.w(i, 2);
        int iA = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iA += os4.a(((Integer) list.get(i3)).intValue());
        }
        os4Var.y(iA);
        while (i2 < list.size()) {
            os4Var.q(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void w(int i, List list, s0f s0fVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        os4 os4Var = (os4) s0fVar.c;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                os4Var.z(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        os4Var.w(i, 2);
        int iE = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iE += os4.e(((Long) list.get(i3)).longValue());
        }
        os4Var.y(iE);
        while (i2 < list.size()) {
            os4Var.A(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void x(int i, List list, s0f s0fVar, jwu jwuVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        s0fVar.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            ((os4) s0fVar.c).s(i, (q1l) list.get(i2), jwuVar);
        }
    }

    public static void y(int i, List list, s0f s0fVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        os4 os4Var = (os4) s0fVar.c;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                os4Var.l(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        os4Var.w(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        os4Var.y(i3);
        while (i2 < list.size()) {
            os4Var.m(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void z(int i, List list, s0f s0fVar, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        os4 os4Var = (os4) s0fVar.c;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                os4Var.n(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        os4Var.w(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        os4Var.y(i3);
        while (i2 < list.size()) {
            os4Var.o(((Long) list.get(i2)).longValue());
            i2++;
        }
    }
}
