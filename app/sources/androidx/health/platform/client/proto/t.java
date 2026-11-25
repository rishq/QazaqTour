package androidx.health.platform.client.proto;

import defpackage.a2i;
import defpackage.ic10;
import defpackage.iwu;
import defpackage.kx50;
import defpackage.lr6;
import defpackage.ls4;
import defpackage.qij;
import defpackage.wr3;
import defpackage.ztg;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class t {
    public static final Class a;
    public static final u b;
    public static final u c;
    public static final ic10 d;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("androidx.health.platform.client.proto.GeneratedMessageV3");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        b = v(false);
        c = v(true);
        d = new ic10();
    }

    public static void A(int i, List list, kx50 kx50Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ls4 ls4Var = (ls4) kx50Var.c;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long jDoubleToRawLongBits = Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue());
                ls4Var.r(i, 1);
                ls4Var.o(jDoubleToRawLongBits);
                i2++;
            }
            return;
        }
        ls4Var.r(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        ls4Var.s(i3);
        while (i2 < list.size()) {
            ls4Var.o(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void B(int i, List list, kx50 kx50Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ls4 ls4Var = (ls4) kx50Var.c;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                int iIntValue = ((Integer) list.get(i2)).intValue();
                ls4Var.r(i, 0);
                ls4Var.p(iIntValue);
            }
            return;
        }
        ls4Var.r(i, 2);
        int iF = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iF += ls4.f(((Integer) list.get(i3)).intValue());
        }
        ls4Var.s(iF);
        for (int i4 = 0; i4 < list.size(); i4++) {
            ls4Var.p(((Integer) list.get(i4)).intValue());
        }
    }

    public static void C(int i, List list, kx50 kx50Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ls4 ls4Var = (ls4) kx50Var.c;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int iIntValue = ((Integer) list.get(i2)).intValue();
                ls4Var.r(i, 5);
                ls4Var.n(iIntValue);
                i2++;
            }
            return;
        }
        ls4Var.r(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        ls4Var.s(i3);
        while (i2 < list.size()) {
            ls4Var.n(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void D(int i, List list, kx50 kx50Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ls4 ls4Var = (ls4) kx50Var.c;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long jLongValue = ((Long) list.get(i2)).longValue();
                ls4Var.r(i, 1);
                ls4Var.o(jLongValue);
                i2++;
            }
            return;
        }
        ls4Var.r(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        ls4Var.s(i3);
        while (i2 < list.size()) {
            ls4Var.o(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void E(int i, List list, kx50 kx50Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ls4 ls4Var = (ls4) kx50Var.c;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int iFloatToRawIntBits = Float.floatToRawIntBits(((Float) list.get(i2)).floatValue());
                ls4Var.r(i, 5);
                ls4Var.n(iFloatToRawIntBits);
                i2++;
            }
            return;
        }
        ls4Var.r(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        ls4Var.s(i3);
        while (i2 < list.size()) {
            ls4Var.n(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void F(int i, List list, kx50 kx50Var, iwu iwuVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        kx50Var.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            kx50Var.D(i, list.get(i2), iwuVar);
        }
    }

    public static void G(int i, List list, kx50 kx50Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ls4 ls4Var = (ls4) kx50Var.c;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                int iIntValue = ((Integer) list.get(i2)).intValue();
                ls4Var.r(i, 0);
                ls4Var.p(iIntValue);
            }
            return;
        }
        ls4Var.r(i, 2);
        int iF = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iF += ls4.f(((Integer) list.get(i3)).intValue());
        }
        ls4Var.s(iF);
        for (int i4 = 0; i4 < list.size(); i4++) {
            ls4Var.p(((Integer) list.get(i4)).intValue());
        }
    }

    public static void H(int i, List list, kx50 kx50Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ls4 ls4Var = (ls4) kx50Var.c;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                long jLongValue = ((Long) list.get(i2)).longValue();
                ls4Var.r(i, 0);
                ls4Var.t(jLongValue);
            }
            return;
        }
        ls4Var.r(i, 2);
        int iJ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iJ += ls4.j(((Long) list.get(i3)).longValue());
        }
        ls4Var.s(iJ);
        for (int i4 = 0; i4 < list.size(); i4++) {
            ls4Var.t(((Long) list.get(i4)).longValue());
        }
    }

    public static void I(int i, List list, kx50 kx50Var, iwu iwuVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        kx50Var.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            kx50Var.G(i, list.get(i2), iwuVar);
        }
    }

    public static void J(int i, List list, kx50 kx50Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ls4 ls4Var = (ls4) kx50Var.c;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int iIntValue = ((Integer) list.get(i2)).intValue();
                ls4Var.r(i, 5);
                ls4Var.n(iIntValue);
                i2++;
            }
            return;
        }
        ls4Var.r(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        ls4Var.s(i3);
        while (i2 < list.size()) {
            ls4Var.n(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void K(int i, List list, kx50 kx50Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ls4 ls4Var = (ls4) kx50Var.c;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long jLongValue = ((Long) list.get(i2)).longValue();
                ls4Var.r(i, 1);
                ls4Var.o(jLongValue);
                i2++;
            }
            return;
        }
        ls4Var.r(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        ls4Var.s(i3);
        while (i2 < list.size()) {
            ls4Var.o(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void L(int i, List list, kx50 kx50Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ls4 ls4Var = (ls4) kx50Var.c;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                int iIntValue = ((Integer) list.get(i2)).intValue();
                ls4Var.r(i, 0);
                ls4Var.s((iIntValue >> 31) ^ (iIntValue << 1));
            }
            return;
        }
        ls4Var.r(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            int iIntValue2 = ((Integer) list.get(i4)).intValue();
            i3 += ls4.i((iIntValue2 >> 31) ^ (iIntValue2 << 1));
        }
        ls4Var.s(i3);
        for (int i5 = 0; i5 < list.size(); i5++) {
            int iIntValue3 = ((Integer) list.get(i5)).intValue();
            ls4Var.s((iIntValue3 >> 31) ^ (iIntValue3 << 1));
        }
    }

    public static void M(int i, List list, kx50 kx50Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ls4 ls4Var = (ls4) kx50Var.c;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                long jLongValue = ((Long) list.get(i2)).longValue();
                ls4Var.r(i, 0);
                ls4Var.t((jLongValue >> 63) ^ (jLongValue << 1));
            }
            return;
        }
        ls4Var.r(i, 2);
        int iJ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            long jLongValue2 = ((Long) list.get(i3)).longValue();
            iJ += ls4.j((jLongValue2 >> 63) ^ (jLongValue2 << 1));
        }
        ls4Var.s(iJ);
        for (int i4 = 0; i4 < list.size(); i4++) {
            long jLongValue3 = ((Long) list.get(i4)).longValue();
            ls4Var.t((jLongValue3 >> 63) ^ (jLongValue3 << 1));
        }
    }

    public static void N(int i, List list, kx50 kx50Var) throws CodedOutputStream$OutOfSpaceException {
        if (list == null || list.isEmpty()) {
            return;
        }
        ls4 ls4Var = (ls4) kx50Var.c;
        int i2 = 0;
        if (!(list instanceof a2i)) {
            while (i2 < list.size()) {
                String str = (String) list.get(i2);
                ls4Var.r(i, 2);
                ls4Var.q(str);
                i2++;
            }
            return;
        }
        a2i a2iVar = (a2i) list;
        while (i2 < list.size()) {
            Object objW = a2iVar.w(i2);
            if (objW instanceof String) {
                ls4Var.r(i, 2);
                ls4Var.q((String) objW);
            } else {
                ls4Var.r(i, 2);
                ls4Var.m((wr3) objW);
            }
            i2++;
        }
    }

    public static void O(int i, List list, kx50 kx50Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ls4 ls4Var = (ls4) kx50Var.c;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                int iIntValue = ((Integer) list.get(i2)).intValue();
                ls4Var.r(i, 0);
                ls4Var.s(iIntValue);
            }
            return;
        }
        ls4Var.r(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += ls4.i(((Integer) list.get(i4)).intValue());
        }
        ls4Var.s(i3);
        for (int i5 = 0; i5 < list.size(); i5++) {
            ls4Var.s(((Integer) list.get(i5)).intValue());
        }
    }

    public static void P(int i, List list, kx50 kx50Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ls4 ls4Var = (ls4) kx50Var.c;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                long jLongValue = ((Long) list.get(i2)).longValue();
                ls4Var.r(i, 0);
                ls4Var.t(jLongValue);
            }
            return;
        }
        ls4Var.r(i, 2);
        int iJ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iJ += ls4.j(((Long) list.get(i3)).longValue());
        }
        ls4Var.s(iJ);
        for (int i4 = 0; i4 < list.size(); i4++) {
            ls4Var.t(((Long) list.get(i4)).longValue());
        }
    }

    public static int a(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iH = ls4.h(i) * size;
        for (int i2 = 0; i2 < list.size(); i2++) {
            iH += ls4.b((wr3) list.get(i2));
        }
        return iH;
    }

    public static int b(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (ls4.h(i) * size) + c(list);
    }

    public static int c(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof ztg) {
            ztg ztgVar = (ztg) list;
            if (size <= 0) {
                return 0;
            }
            ztgVar.k(0);
            throw null;
        }
        int iF = 0;
        for (int i = 0; i < size; i++) {
            iF += ls4.f(((Integer) list.get(i)).intValue());
        }
        return iF;
    }

    public static int d(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return ls4.c(i) * size;
    }

    public static int e(List list) {
        return list.size() * 4;
    }

    public static int f(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return ls4.d(i) * size;
    }

    public static int g(List list) {
        return list.size() * 8;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (ls4.h(i) * size) + i(list);
    }

    public static int i(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof ztg) {
            ztg ztgVar = (ztg) list;
            if (size <= 0) {
                return 0;
            }
            ztgVar.k(0);
            throw null;
        }
        int iF = 0;
        for (int i = 0; i < size; i++) {
            iF += ls4.f(((Integer) list.get(i)).intValue());
        }
        return iF;
    }

    public static int j(int i, List list) {
        if (list.size() == 0) {
            return 0;
        }
        return (ls4.h(i) * list.size()) + k(list);
    }

    public static int k(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof qij) {
            qij qijVar = (qij) list;
            if (size <= 0) {
                return 0;
            }
            qijVar.k(0);
            throw null;
        }
        int iJ = 0;
        for (int i = 0; i < size; i++) {
            iJ += ls4.j(((Long) list.get(i)).longValue());
        }
        return iJ;
    }

    public static int l(int i, List list, iwu iwuVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iH = ls4.h(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            int iA = ((a) list.get(i2)).a(iwuVar);
            iH += ls4.i(iA) + iA;
        }
        return iH;
    }

    public static int m(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (ls4.h(i) * size) + n(list);
    }

    public static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof ztg) {
            ztg ztgVar = (ztg) list;
            if (size <= 0) {
                return 0;
            }
            ztgVar.k(0);
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            int iIntValue = ((Integer) list.get(i2)).intValue();
            i += ls4.i((iIntValue >> 31) ^ (iIntValue << 1));
        }
        return i;
    }

    public static int o(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (ls4.h(i) * size) + p(list);
    }

    public static int p(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof qij) {
            qij qijVar = (qij) list;
            if (size <= 0) {
                return 0;
            }
            qijVar.k(0);
            throw null;
        }
        int iJ = 0;
        for (int i = 0; i < size; i++) {
            long jLongValue = ((Long) list.get(i)).longValue();
            iJ += ls4.j((jLongValue >> 63) ^ (jLongValue << 1));
        }
        return iJ;
    }

    public static int q(int i, List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        int iH = ls4.h(i) * size;
        if (!(list instanceof a2i)) {
            while (i2 < size) {
                Object obj = list.get(i2);
                if (obj instanceof wr3) {
                    int size2 = ((wr3) obj).size();
                    iH = ls4.i(size2) + size2 + iH;
                } else {
                    iH = ls4.g((String) obj) + iH;
                }
                i2++;
            }
            return iH;
        }
        a2i a2iVar = (a2i) list;
        while (i2 < size) {
            Object objW = a2iVar.w(i2);
            if (objW instanceof wr3) {
                int size3 = ((wr3) objW).size();
                iH = ls4.i(size3) + size3 + iH;
            } else {
                iH = ls4.g((String) objW) + iH;
            }
            i2++;
        }
        return iH;
    }

    public static int r(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (ls4.h(i) * size) + s(list);
    }

    public static int s(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof ztg) {
            ztg ztgVar = (ztg) list;
            if (size <= 0) {
                return 0;
            }
            ztgVar.k(0);
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += ls4.i(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int t(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (ls4.h(i) * size) + u(list);
    }

    public static int u(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof qij) {
            qij qijVar = (qij) list;
            if (size <= 0) {
                return 0;
            }
            qijVar.k(0);
            throw null;
        }
        int iJ = 0;
        for (int i = 0; i < size; i++) {
            iJ += ls4.j(((Long) list.get(i)).longValue());
        }
        return iJ;
    }

    public static u v(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("androidx.health.platform.client.proto.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (u) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
            } catch (Throwable unused2) {
            }
        }
        return null;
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
    public static void w(u uVar, Object obj, Object obj2) {
        ((ic10) uVar).getClass();
        l lVar = (l) obj;
        v vVar = lVar.unknownFields;
        v vVar2 = ((l) obj2).unknownFields;
        v vVar3 = v.f;
        if (!vVar3.equals(vVar2)) {
            if (vVar3.equals(vVar)) {
                int i = vVar.a + vVar2.a;
                int[] iArrCopyOf = Arrays.copyOf(vVar.b, i);
                System.arraycopy(vVar2.b, 0, iArrCopyOf, vVar.a, vVar2.a);
                Object[] objArrCopyOf = Arrays.copyOf(vVar.c, i);
                System.arraycopy(vVar2.c, 0, objArrCopyOf, vVar.a, vVar2.a);
                vVar = new v(i, iArrCopyOf, objArrCopyOf, true);
            } else {
                vVar.getClass();
                if (!vVar2.equals(vVar3)) {
                    if (!vVar.e) {
                        lr6.p();
                        return;
                    }
                    int i2 = vVar.a + vVar2.a;
                    vVar.a(i2);
                    System.arraycopy(vVar2.b, 0, vVar.b, vVar.a, vVar2.a);
                    System.arraycopy(vVar2.c, 0, vVar.c, vVar.a, vVar2.a);
                    vVar.a = i2;
                }
            }
        }
        lVar.unknownFields = vVar;
    }

    public static boolean x(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static void y(int i, List list, kx50 kx50Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ls4 ls4Var = (ls4) kx50Var.c;
        if (!z) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                boolean zBooleanValue = ((Boolean) list.get(i2)).booleanValue();
                ls4Var.r(i, 0);
                ls4Var.k(zBooleanValue ? (byte) 1 : (byte) 0);
            }
            return;
        }
        ls4Var.r(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            i3++;
        }
        ls4Var.s(i3);
        for (int i5 = 0; i5 < list.size(); i5++) {
            ls4Var.k(((Boolean) list.get(i5)).booleanValue() ? (byte) 1 : (byte) 0);
        }
    }

    public static void z(int i, List list, kx50 kx50Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        kx50Var.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            ls4 ls4Var = (ls4) kx50Var.c;
            wr3 wr3Var = (wr3) list.get(i2);
            ls4Var.r(i, 2);
            ls4Var.m(wr3Var);
        }
    }
}
