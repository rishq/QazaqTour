package defpackage;

import com.google.android.gms.internal.play_billing.zzen;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class bi60 {
    public static final l060 a;

    static {
        jf60 jf60Var = jf60.c;
        a = new l060((byte) 7);
    }

    public static void a(int i, List list, fe20 fe20Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        yk50 yk50Var = (yk50) fe20Var.c;
        int i2 = 0;
        if (!(list instanceof yt50)) {
            if (!z) {
                while (i2 < list.size()) {
                    int iIntValue = ((Integer) list.get(i2)).intValue();
                    yk50Var.n(i, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i2++;
                }
                return;
            }
            yk50Var.m(i, 2);
            int iB = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                int iIntValue2 = ((Integer) list.get(i3)).intValue();
                iB += yk50.b((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
            }
            yk50Var.o(iB);
            while (i2 < list.size()) {
                int iIntValue3 = ((Integer) list.get(i2)).intValue();
                yk50Var.o((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i2++;
            }
            return;
        }
        yt50 yt50Var = (yt50) list;
        if (!z) {
            while (i2 < yt50Var.d) {
                int iF = yt50Var.f(i2);
                yk50Var.n(i, (iF >> 31) ^ (iF + iF));
                i2++;
            }
            return;
        }
        yk50Var.m(i, 2);
        int iB2 = 0;
        for (int i4 = 0; i4 < yt50Var.d; i4++) {
            int iF2 = yt50Var.f(i4);
            iB2 += yk50.b((iF2 >> 31) ^ (iF2 + iF2));
        }
        yk50Var.o(iB2);
        while (i2 < yt50Var.d) {
            int iF3 = yt50Var.f(i2);
            yk50Var.o((iF3 >> 31) ^ (iF3 + iF3));
            i2++;
        }
    }

    public static void b(int i, List list, fe20 fe20Var, boolean z) throws zzen {
        if (list == null || list.isEmpty()) {
            return;
        }
        yk50 yk50Var = (yk50) fe20Var.c;
        if (list instanceof u560) {
            rbc.f();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long jLongValue = ((Long) list.get(i2)).longValue();
                yk50Var.p(i, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                i2++;
            }
            return;
        }
        yk50Var.m(i, 2);
        int iC = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            long jLongValue2 = ((Long) list.get(i3)).longValue();
            iC += yk50.c((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
        }
        yk50Var.o(iC);
        while (i2 < list.size()) {
            long jLongValue3 = ((Long) list.get(i2)).longValue();
            yk50Var.q((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
            i2++;
        }
    }

    public static void c(int i, List list, fe20 fe20Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        yk50 yk50Var = (yk50) fe20Var.c;
        int i2 = 0;
        if (!(list instanceof yt50)) {
            if (!z) {
                while (i2 < list.size()) {
                    yk50Var.n(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            yk50Var.m(i, 2);
            int iB = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iB += yk50.b(((Integer) list.get(i3)).intValue());
            }
            yk50Var.o(iB);
            while (i2 < list.size()) {
                yk50Var.o(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        yt50 yt50Var = (yt50) list;
        if (!z) {
            while (i2 < yt50Var.d) {
                yk50Var.n(i, yt50Var.f(i2));
                i2++;
            }
            return;
        }
        yk50Var.m(i, 2);
        int iB2 = 0;
        for (int i4 = 0; i4 < yt50Var.d; i4++) {
            iB2 += yk50.b(yt50Var.f(i4));
        }
        yk50Var.o(iB2);
        while (i2 < yt50Var.d) {
            yk50Var.o(yt50Var.f(i2));
            i2++;
        }
    }

    public static void d(int i, List list, fe20 fe20Var, boolean z) throws zzen {
        if (list == null || list.isEmpty()) {
            return;
        }
        yk50 yk50Var = (yk50) fe20Var.c;
        if (list instanceof u560) {
            rbc.f();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                yk50Var.p(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        yk50Var.m(i, 2);
        int iC = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iC += yk50.c(((Long) list.get(i3)).longValue());
        }
        yk50Var.o(iC);
        while (i2 < list.size()) {
            yk50Var.q(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static boolean e(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int f(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof yt50)) {
            int iC = 0;
            while (i < size) {
                iC += yk50.c(((Integer) list.get(i)).intValue());
                i++;
            }
            return iC;
        }
        yt50 yt50Var = (yt50) list;
        int iC2 = 0;
        while (i < size) {
            iC2 += yk50.c(yt50Var.f(i));
            i++;
        }
        return iC2;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (yk50.b(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (yk50.b(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof yt50)) {
            int iC = 0;
            while (i < size) {
                iC += yk50.c(((Integer) list.get(i)).intValue());
                i++;
            }
            return iC;
        }
        yt50 yt50Var = (yt50) list;
        int iC2 = 0;
        while (i < size) {
            iC2 += yk50.c(yt50Var.f(i));
            i++;
        }
        return iC2;
    }

    public static int j(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof u560) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int iC = 0;
        for (int i = 0; i < size; i++) {
            iC += yk50.c(((Long) list.get(i)).longValue());
        }
        return iC;
    }

    public static int k(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof yt50)) {
            int iB = 0;
            while (i < size) {
                int iIntValue = ((Integer) list.get(i)).intValue();
                iB += yk50.b((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i++;
            }
            return iB;
        }
        yt50 yt50Var = (yt50) list;
        int iB2 = 0;
        while (i < size) {
            int iF = yt50Var.f(i);
            iB2 += yk50.b((iF >> 31) ^ (iF + iF));
            i++;
        }
        return iB2;
    }

    public static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof u560) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int iC = 0;
        for (int i = 0; i < size; i++) {
            long jLongValue = ((Long) list.get(i)).longValue();
            iC += yk50.c((jLongValue >> 63) ^ (jLongValue + jLongValue));
        }
        return iC;
    }

    public static int m(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof yt50)) {
            int iB = 0;
            while (i < size) {
                iB += yk50.b(((Integer) list.get(i)).intValue());
                i++;
            }
            return iB;
        }
        yt50 yt50Var = (yt50) list;
        int iB2 = 0;
        while (i < size) {
            iB2 += yk50.b(yt50Var.f(i));
            i++;
        }
        return iB2;
    }

    public static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof u560) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int iC = 0;
        for (int i = 0; i < size; i++) {
            iC += yk50.c(((Long) list.get(i)).longValue());
        }
        return iC;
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
    public static void o(Object obj, Object obj2) {
        ot50 ot50Var = (ot50) obj;
        fm60 fm60Var = ot50Var.zzc;
        fm60 fm60Var2 = ((ot50) obj2).zzc;
        fm60 fm60Var3 = fm60.f;
        if (!fm60Var3.equals(fm60Var2)) {
            if (fm60Var3.equals(fm60Var)) {
                int i = fm60Var.a + fm60Var2.a;
                int[] iArrCopyOf = Arrays.copyOf(fm60Var.b, i);
                System.arraycopy(fm60Var2.b, 0, iArrCopyOf, fm60Var.a, fm60Var2.a);
                Object[] objArrCopyOf = Arrays.copyOf(fm60Var.c, i);
                System.arraycopy(fm60Var2.c, 0, objArrCopyOf, fm60Var.a, fm60Var2.a);
                fm60Var = new fm60(i, iArrCopyOf, objArrCopyOf, true);
            } else {
                fm60Var.getClass();
                if (!fm60Var2.equals(fm60Var3)) {
                    if (!fm60Var.e) {
                        lr6.p();
                        return;
                    }
                    int i2 = fm60Var.a + fm60Var2.a;
                    fm60Var.e(i2);
                    System.arraycopy(fm60Var2.b, 0, fm60Var.b, fm60Var.a, fm60Var2.a);
                    System.arraycopy(fm60Var2.c, 0, fm60Var.c, fm60Var.a, fm60Var2.a);
                    fm60Var.a = i2;
                }
            }
        }
        ot50Var.zzc = fm60Var;
    }

    public static void p(int i, List list, fe20 fe20Var, boolean z) throws zzen {
        if (list == null || list.isEmpty()) {
            return;
        }
        yk50 yk50Var = (yk50) fe20Var.c;
        int i2 = yk50Var.c;
        byte[] bArr = yk50Var.b;
        if (list instanceof ke50) {
            rbc.f();
            return;
        }
        int i3 = 0;
        if (!z) {
            while (i3 < list.size()) {
                byte bBooleanValue = ((Boolean) list.get(i3)).booleanValue();
                yk50Var.o(i << 3);
                int i4 = yk50Var.d;
                int i5 = i4 + 1;
                try {
                    bArr[i4] = bBooleanValue;
                    yk50Var.d = i5;
                    i3++;
                } catch (IndexOutOfBoundsException e) {
                    throw new zzen(i5, i2, 1, e);
                }
            }
            return;
        }
        yk50Var.m(i, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            ((Boolean) list.get(i7)).getClass();
            i6++;
        }
        yk50Var.o(i6);
        while (i3 < list.size()) {
            byte bBooleanValue2 = ((Boolean) list.get(i3)).booleanValue();
            int i8 = yk50Var.d;
            int i9 = i8 + 1;
            try {
                bArr[i8] = bBooleanValue2;
                yk50Var.d = i9;
                i3++;
            } catch (IndexOutOfBoundsException e2) {
                throw new zzen(i9, i2, 1, e2);
            }
        }
    }

    public static void q(int i, List list, fe20 fe20Var, boolean z) throws zzen {
        if (list == null || list.isEmpty()) {
            return;
        }
        yk50 yk50Var = (yk50) fe20Var.c;
        if (list instanceof fm50) {
            rbc.f();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                yk50Var.h(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        yk50Var.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        yk50Var.o(i3);
        while (i2 < list.size()) {
            yk50Var.i(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void r(int i, List list, fe20 fe20Var, boolean z) throws zzen {
        if (list == null || list.isEmpty()) {
            return;
        }
        yk50 yk50Var = (yk50) fe20Var.c;
        int i2 = 0;
        if (!(list instanceof yt50)) {
            if (!z) {
                while (i2 < list.size()) {
                    yk50Var.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            yk50Var.m(i, 2);
            int iC = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iC += yk50.c(((Integer) list.get(i3)).intValue());
            }
            yk50Var.o(iC);
            while (i2 < list.size()) {
                yk50Var.k(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        yt50 yt50Var = (yt50) list;
        if (!z) {
            while (i2 < yt50Var.d) {
                yk50Var.j(i, yt50Var.f(i2));
                i2++;
            }
            return;
        }
        yk50Var.m(i, 2);
        int iC2 = 0;
        for (int i4 = 0; i4 < yt50Var.d; i4++) {
            iC2 += yk50.c(yt50Var.f(i4));
        }
        yk50Var.o(iC2);
        while (i2 < yt50Var.d) {
            yk50Var.k(yt50Var.f(i2));
            i2++;
        }
    }

    public static void s(int i, List list, fe20 fe20Var, boolean z) throws zzen {
        if (list == null || list.isEmpty()) {
            return;
        }
        yk50 yk50Var = (yk50) fe20Var.c;
        int i2 = 0;
        if (!(list instanceof yt50)) {
            if (!z) {
                while (i2 < list.size()) {
                    yk50Var.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            yk50Var.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            yk50Var.o(i3);
            while (i2 < list.size()) {
                yk50Var.g(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        yt50 yt50Var = (yt50) list;
        if (!z) {
            while (i2 < yt50Var.d) {
                yk50Var.f(i, yt50Var.f(i2));
                i2++;
            }
            return;
        }
        yk50Var.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < yt50Var.d; i6++) {
            yt50Var.f(i6);
            i5 += 4;
        }
        yk50Var.o(i5);
        while (i2 < yt50Var.d) {
            yk50Var.g(yt50Var.f(i2));
            i2++;
        }
    }

    public static void t(int i, List list, fe20 fe20Var, boolean z) throws zzen {
        if (list == null || list.isEmpty()) {
            return;
        }
        yk50 yk50Var = (yk50) fe20Var.c;
        if (list instanceof u560) {
            rbc.f();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                yk50Var.h(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        yk50Var.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        yk50Var.o(i3);
        while (i2 < list.size()) {
            yk50Var.i(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void u(int i, List list, fe20 fe20Var, boolean z) throws zzen {
        if (list == null || list.isEmpty()) {
            return;
        }
        yk50 yk50Var = (yk50) fe20Var.c;
        if (list instanceof gq50) {
            rbc.f();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                yk50Var.f(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        yk50Var.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        yk50Var.o(i3);
        while (i2 < list.size()) {
            yk50Var.g(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void v(int i, List list, fe20 fe20Var, boolean z) throws zzen {
        if (list == null || list.isEmpty()) {
            return;
        }
        yk50 yk50Var = (yk50) fe20Var.c;
        int i2 = 0;
        if (!(list instanceof yt50)) {
            if (!z) {
                while (i2 < list.size()) {
                    yk50Var.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            yk50Var.m(i, 2);
            int iC = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iC += yk50.c(((Integer) list.get(i3)).intValue());
            }
            yk50Var.o(iC);
            while (i2 < list.size()) {
                yk50Var.k(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        yt50 yt50Var = (yt50) list;
        if (!z) {
            while (i2 < yt50Var.d) {
                yk50Var.j(i, yt50Var.f(i2));
                i2++;
            }
            return;
        }
        yk50Var.m(i, 2);
        int iC2 = 0;
        for (int i4 = 0; i4 < yt50Var.d; i4++) {
            iC2 += yk50.c(yt50Var.f(i4));
        }
        yk50Var.o(iC2);
        while (i2 < yt50Var.d) {
            yk50Var.k(yt50Var.f(i2));
            i2++;
        }
    }

    public static void w(int i, List list, fe20 fe20Var, boolean z) throws zzen {
        if (list == null || list.isEmpty()) {
            return;
        }
        yk50 yk50Var = (yk50) fe20Var.c;
        if (list instanceof u560) {
            rbc.f();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                yk50Var.p(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        yk50Var.m(i, 2);
        int iC = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iC += yk50.c(((Long) list.get(i3)).longValue());
        }
        yk50Var.o(iC);
        while (i2 < list.size()) {
            yk50Var.q(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void x(int i, List list, fe20 fe20Var, boolean z) throws zzen {
        if (list == null || list.isEmpty()) {
            return;
        }
        yk50 yk50Var = (yk50) fe20Var.c;
        int i2 = 0;
        if (!(list instanceof yt50)) {
            if (!z) {
                while (i2 < list.size()) {
                    yk50Var.f(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            yk50Var.m(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            yk50Var.o(i3);
            while (i2 < list.size()) {
                yk50Var.g(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        yt50 yt50Var = (yt50) list;
        if (!z) {
            while (i2 < yt50Var.d) {
                yk50Var.f(i, yt50Var.f(i2));
                i2++;
            }
            return;
        }
        yk50Var.m(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < yt50Var.d; i6++) {
            yt50Var.f(i6);
            i5 += 4;
        }
        yk50Var.o(i5);
        while (i2 < yt50Var.d) {
            yk50Var.g(yt50Var.f(i2));
            i2++;
        }
    }

    public static void y(int i, List list, fe20 fe20Var, boolean z) throws zzen {
        if (list == null || list.isEmpty()) {
            return;
        }
        yk50 yk50Var = (yk50) fe20Var.c;
        if (list instanceof u560) {
            rbc.f();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                yk50Var.h(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        yk50Var.m(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        yk50Var.o(i3);
        while (i2 < list.size()) {
            yk50Var.i(((Long) list.get(i2)).longValue());
            i2++;
        }
    }
}
