package defpackage;

import android.util.Pair;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xqk {
    public long a;
    public int b;
    public boolean c;
    public int d;
    public Object e;
    public long f;
    public ArrayList g;
    public final Object h;
    public final Object i;
    public final Object j;
    public final Object k;
    public Object l;
    public Object m;
    public Object n;
    public Object o;
    public Object p;
    public final Object q;

    public xqk(cl8 cl8Var, n3y n3yVar, au6 au6Var, int i) {
        this.j = cl8Var;
        this.k = n3yVar;
        this.l = au6Var;
        this.h = new suy();
        this.i = new tuy();
        this.g = new ArrayList();
        this.p = new vqk[i];
        this.q = new vqk[i];
    }

    public static z270 E(ci40 ci40Var, Object obj, long j, nh40 nh40Var, tg40 tg40Var) {
        ci40Var.n(obj, tg40Var);
        ci40Var.e(tg40Var.c, nh40Var, 0L);
        ci40Var.a(obj);
        k740 k740Var = k740.b;
        ci40Var.n(obj, tg40Var);
        k740.b.a(-1);
        return new z270(obj, j, -1);
    }

    public static boolean m(vqk[] vqkVarArr, long[] jArr, vqk vqkVar, long j) {
        for (int i = 0; i < vqkVarArr.length; i++) {
            vqk vqkVar2 = vqkVarArr[i];
            if (vqkVar2 != null) {
                for (vqk vqkVar3 = vqkVar.m; vqkVar3 != null; vqkVar3 = vqkVar3.m) {
                    if (vqkVar3 == vqkVar2) {
                        return true;
                    }
                }
                if (vqkVar2 != vqkVar) {
                    continue;
                } else {
                    long j2 = jArr[i];
                    if (j2 == Long.MIN_VALUE || j2 >= j) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static ark t(avy avyVar, Object obj, long j, long j2, tuy tuyVar, suy suyVar) {
        avyVar.g(obj, suyVar);
        avyVar.n(suyVar.c, tuyVar);
        avyVar.b(obj);
        int i = so.c.a;
        if (i != 0) {
            if (i == 1) {
                suyVar.f(0);
            }
            suyVar.g(0);
        }
        avyVar.g(obj, suyVar);
        int iC = suyVar.c(j);
        return iC == -1 ? new ark(obj, j2, suyVar.b(j)) : new ark(obj, iC, suyVar.e(iC), j2, -1);
    }

    public ns60 A(ci40 ci40Var, ls60 ls60Var, long j) {
        int i;
        ci40 ci40Var2;
        long j2;
        int i2;
        nh40 nh40Var;
        Object obj;
        long jLongValue;
        long j3;
        long j4;
        long jZ;
        nh40 nh40Var2 = (nh40) this.i;
        tg40 tg40Var = (tg40) this.h;
        ns60 ns60Var = ls60Var.g;
        long j5 = ls60Var.p;
        long j6 = ns60Var.e;
        long jLongValue2 = ns60Var.c;
        long j7 = j5 + j6;
        boolean z = ns60Var.f;
        long j8 = j7 - j;
        z270 z270Var = ns60Var.a;
        Object obj2 = z270Var.a;
        if (z) {
            int i3 = ci40Var.i(ci40Var.a(obj2), tg40Var, nh40Var2, this.b, this.c);
            if (i3 == -1) {
                return null;
            }
            int i4 = ci40Var.d(i3, tg40Var, true).c;
            Object obj3 = tg40Var.b;
            obj3.getClass();
            long j9 = z270Var.d;
            if (ci40Var.e(i4, nh40Var2, 0L).k == i3) {
                Pair pairM = ci40Var.m(nh40Var2, tg40Var, i4, -9223372036854775807L, Math.max(0L, j8));
                nh40Var = nh40Var2;
                if (pairM == null) {
                    return null;
                }
                Object obj4 = pairM.first;
                jLongValue = ((Long) pairM.second).longValue();
                ls60 ls60Var2 = ls60Var.m;
                if (ls60Var2 == null || !ls60Var2.b.equals(obj4)) {
                    jZ = z(obj4);
                    if (jZ == -1) {
                        jZ = this.a;
                        this.a = 1 + jZ;
                    }
                } else {
                    jZ = ls60Var2.g.a.d;
                }
                j4 = jZ;
                obj = obj4;
                j3 = -9223372036854775807L;
            } else {
                nh40Var = nh40Var2;
                obj = obj3;
                jLongValue = 0;
                j3 = 0;
                j4 = j9;
            }
            z270 z270VarE = E(ci40Var, obj, j4, nh40Var, tg40Var);
            if (j3 != -9223372036854775807L && jLongValue2 != -9223372036854775807L) {
                ci40Var.n(obj2, tg40Var).getClass();
                k740 k740Var = k740.b;
            }
            return B(ci40Var, z270VarE, j3, jLongValue);
        }
        int i5 = z270Var.e;
        ci40Var.n(obj2, tg40Var);
        if (!z270Var.b()) {
            if (i5 != -1) {
                k740 k740Var2 = k740.b;
                if (i5 == -1) {
                    k740.b.a(-1);
                }
            }
            eq30 eq30VarA = k740.b.a(i5);
            int i6 = 0;
            while (true) {
                int[] iArr = eq30VarA.d;
                if (i6 >= iArr.length || (i = iArr[i6]) == 0 || i == 1) {
                    break;
                }
                i6++;
            }
            tg40Var.c(i5);
            k740 k740Var3 = k740.b;
            int i7 = k740Var3.a(i5).a;
            Object obj5 = z270Var.a;
            if (i6 != i7) {
                return C(ci40Var, obj5, z270Var.e, i6, ns60Var.e, z270Var.d);
            }
            ci40Var.n(obj5, tg40Var);
            k740Var3.a(i5).getClass();
            k740Var3.a(i5).getClass();
            return D(ci40Var, z270Var.a, 0L, ns60Var.e, z270Var.d);
        }
        int i8 = z270Var.b;
        k740 k740Var4 = k740.b;
        if (k740Var4.a(i8).a == -1) {
            return null;
        }
        int i9 = z270Var.c;
        eq30 eq30VarA2 = k740Var4.a(i8);
        int i10 = 1;
        int i11 = i9 + 1;
        while (true) {
            int[] iArr2 = eq30VarA2.d;
            if (i11 >= iArr2.length || (i2 = iArr2[i11]) == 0 || i2 == i10) {
                break;
            }
            i11++;
            i10 = 1;
        }
        if (i11 < 0) {
            return C(ci40Var, z270Var.a, i8, i11, ns60Var.c, z270Var.d);
        }
        if (jLongValue2 == -9223372036854775807L) {
            int i12 = tg40Var.c;
            long jMax = Math.max(0L, j8);
            ci40Var2 = ci40Var;
            j2 = 0;
            Pair pairM2 = ci40Var2.m(nh40Var2, tg40Var, i12, -9223372036854775807L, jMax);
            if (pairM2 == null) {
                return null;
            }
            jLongValue2 = ((Long) pairM2.second).longValue();
        } else {
            ci40Var2 = ci40Var;
            j2 = 0;
        }
        int i13 = z270Var.b;
        ci40Var2.n(obj2, tg40Var);
        k740 k740Var5 = k740.b;
        k740Var5.a(i13).getClass();
        k740Var5.a(i13).getClass();
        return D(ci40Var2, z270Var.a, Math.max(j2, jLongValue2), ns60Var.c, z270Var.d);
    }

    public ns60 B(ci40 ci40Var, z270 z270Var, long j, long j2) {
        ci40Var.n(z270Var.a, (tg40) this.h);
        boolean zB = z270Var.b();
        Object obj = z270Var.a;
        return zB ? C(ci40Var, obj, z270Var.b, z270Var.c, j, z270Var.d) : D(ci40Var, obj, j2, j, z270Var.d);
    }

    public ns60 C(ci40 ci40Var, Object obj, int i, int i2, long j, long j2) {
        int i3;
        z270 z270Var = new z270(obj, i, i2, j2, -1);
        tg40 tg40Var = (tg40) this.h;
        long jA = ci40Var.n(obj, tg40Var).a(i, i2);
        eq30 eq30VarA = k740.b.a(i);
        int i4 = 0;
        while (true) {
            int[] iArr = eq30VarA.d;
            if (i4 >= iArr.length || (i3 = iArr[i4]) == 0 || i3 == 1) {
                break;
            }
            i4++;
        }
        if (i2 == i4) {
            k740 k740Var = k740.b;
        }
        tg40Var.c(i);
        long jMax = 0;
        if (jA != -9223372036854775807L && jA <= 0) {
            jMax = Math.max(0L, (-1) + jA);
        }
        return new ns60(z270Var, jMax, j, -9223372036854775807L, jA, false, false, false);
    }

    public ns60 D(ci40 ci40Var, Object obj, long j, long j2, long j3) {
        tg40 tg40Var = (tg40) this.h;
        ci40Var.n(obj, tg40Var);
        k740 k740Var = k740.b;
        z270 z270Var = new z270(obj, j3, -1);
        boolean z = !z270Var.b();
        boolean zH = H(ci40Var, z270Var);
        boolean zG = G(ci40Var, z270Var, z);
        long j4 = tg40Var.d;
        return new ns60(z270Var, (j4 == -9223372036854775807L || j < j4) ? j : Math.max(0L, (-1) + j4), j2, -9223372036854775807L, j4, z, zH, zG);
    }

    public void F() {
        m160 m160Var = o160.c;
        l160 l160Var = new l160(4);
        for (ls60 ls60Var = (ls60) this.l; ls60Var != null; ls60Var = ls60Var.m) {
            l160Var.a(ls60Var.g.a);
        }
        ls60 ls60Var2 = (ls60) this.m;
        ((ch50) this.k).b(new c86((Object) this, (Object) l160Var, (Object) (ls60Var2 == null ? null : ls60Var2.g.a), (byte) 25));
    }

    public boolean G(ci40 ci40Var, z270 z270Var, boolean z) {
        int iA = ci40Var.a(z270Var.a);
        tg40 tg40Var = (tg40) this.h;
        int i = ci40Var.d(iA, tg40Var, false).c;
        nh40 nh40Var = (nh40) this.i;
        return !ci40Var.e(i, nh40Var, 0L).g && ci40Var.i(iA, tg40Var, nh40Var, this.b, this.c) == -1 && z;
    }

    public boolean H(ci40 ci40Var, z270 z270Var) {
        boolean z = !z270Var.b() && z270Var.e == -1;
        Object obj = z270Var.a;
        if (z) {
            if (ci40Var.e(ci40Var.n(obj, (tg40) this.h).c, (nh40) this.i, 0L).l == ci40Var.a(obj)) {
                return true;
            }
        }
        return false;
    }

    public int I(ls60 ls60Var) {
        i150.c(ls60Var);
        int i = 0;
        if (ls60Var == ((ls60) this.o)) {
            return 0;
        }
        this.o = ls60Var;
        int i2 = 0;
        while (true) {
            ls60Var = ls60Var.m;
            if (ls60Var == null) {
                break;
            }
            ls60 ls60Var2 = (ls60) this.m;
            if (ls60Var == ls60Var2) {
                ls60Var2 = (ls60) this.l;
                this.m = ls60Var2;
                this.n = ls60Var2;
                i2 = 3;
            }
            if (ls60Var == ((ls60) this.n)) {
                this.n = ls60Var2;
                i2 |= 2;
            }
            ls60Var.f();
            this.d--;
        }
        ls60 ls60Var3 = (ls60) this.o;
        ls60Var3.getClass();
        if (ls60Var3.m != null) {
            ls60Var3.i();
            ls60Var3.m = null;
            while (true) {
                zez zezVar = ls60Var3.o;
                if (i >= zezVar.c) {
                    break;
                }
                zezVar.J(i);
                b670 b670Var = ((b670[]) ls60Var3.o.f)[i];
                i++;
            }
        }
        F();
        return i2;
    }

    public int J(ci40 ci40Var, long j, long j2, long j3) {
        ns60 ns60VarO;
        ls60 ls60Var = (ls60) this.l;
        ls60 ls60Var2 = null;
        while (true) {
            boolean z = false;
            if (ls60Var == null) {
                return 0;
            }
            ns60 ns60Var = ls60Var.g;
            if (ls60Var2 == null) {
                ns60VarO = O(ci40Var, ns60Var);
            } else {
                ns60 ns60VarA = A(ci40Var, ls60Var2, j);
                if (ns60VarA == null || ns60Var.b != ns60VarA.b || !ns60Var.a.equals(ns60VarA.a)) {
                    return I(ls60Var2);
                }
                ns60VarO = ns60VarA;
            }
            long j4 = ns60VarO.e;
            ns60 ns60VarA2 = ns60VarO.a(ns60Var.c);
            ls60Var.g = ns60VarA2;
            long j5 = ns60Var.e;
            if (j5 != -9223372036854775807L && j5 != j4) {
                y270 y270Var = ls60Var.a;
                if (y270Var instanceof i270) {
                    long j6 = ns60VarA2.d;
                    if (j6 == -9223372036854775807L) {
                        j6 = Long.MIN_VALUE;
                    }
                    ((i270) y270Var).f = j6;
                }
                long j7 = j4 == -9223372036854775807L ? Long.MAX_VALUE : j4 + ls60Var.p;
                int i = (ls60Var != ((ls60) this.m) || (j2 != Long.MIN_VALUE && j2 < j7)) ? 0 : 1;
                if (ls60Var == ((ls60) this.n) && (j3 == Long.MIN_VALUE || j3 >= j7)) {
                    z = true;
                }
                int I = I(ls60Var);
                if (I != 0) {
                    return I;
                }
                return z ? i | 2 : i;
            }
            ls60Var2 = ls60Var;
            ls60Var = ls60Var.m;
        }
    }

    public int K(ci40 ci40Var, int i) {
        this.b = i;
        return y(ci40Var);
    }

    public int L(ci40 ci40Var, boolean z) {
        this.c = z;
        return y(ci40Var);
    }

    public ls60 M() {
        ls60 ls60Var = (ls60) this.l;
        if (ls60Var == null) {
            return null;
        }
        if (ls60Var == ((ls60) this.m)) {
            this.m = ls60Var.m;
        }
        if (ls60Var == ((ls60) this.n)) {
            this.n = ls60Var.m;
        }
        ls60Var.f();
        int i = this.d - 1;
        this.d = i;
        if (i == 0) {
            this.o = null;
            ls60 ls60Var2 = (ls60) this.l;
            this.e = ls60Var2.b;
            this.f = ls60Var2.g.a.d;
        }
        this.l = ((ls60) this.l).m;
        F();
        return (ls60) this.l;
    }

    public ls60 N(y270 y270Var) {
        for (int i = 0; i < this.g.size(); i++) {
            ls60 ls60Var = (ls60) this.g.get(i);
            if (ls60Var.a == y270Var) {
                return ls60Var;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0063 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x0065  */
    public ns60 O(ci40 ci40Var, ns60 ns60Var) {
        long j;
        long jA;
        long j2;
        long j3;
        z270 z270Var = ns60Var.a;
        int i = z270Var.e;
        boolean z = !z270Var.b() && i == -1;
        int i2 = z270Var.b;
        boolean zH = H(ci40Var, z270Var);
        boolean zG = G(ci40Var, z270Var, z);
        Object obj = z270Var.a;
        tg40 tg40Var = (tg40) this.h;
        ci40Var.n(obj, tg40Var);
        if (z270Var.b() || i == -1) {
            j = -9223372036854775807L;
        } else {
            k740.b.a(i).getClass();
            j = 0;
        }
        if (!z270Var.b()) {
            if (j != -9223372036854775807L) {
                j2 = 0;
                j3 = 0;
            } else {
                jA = tg40Var.d;
            }
            if (z270Var.b()) {
                tg40Var.c(i2);
            } else if (i != -1) {
                tg40Var.c(i);
            }
            return new ns60(z270Var, ns60Var.b, ns60Var.c, j2, j3, z, zH, zG);
        }
        jA = tg40Var.a(i2, z270Var.c);
        j2 = j;
        j3 = jA;
        if (z270Var.b()) {
            tg40Var.c(i2);
        } else if (i != -1) {
            tg40Var.c(i);
        }
        return new ns60(z270Var, ns60Var.b, ns60Var.c, j2, j3, z, zH, zG);
    }

    public z270 P(ci40 ci40Var, Object obj) {
        long jZ;
        int iA;
        nh40 nh40Var = (nh40) this.i;
        tg40 tg40Var = (tg40) this.h;
        int i = ci40Var.n(obj, tg40Var).c;
        Object obj2 = this.e;
        if (obj2 == null || (iA = ci40Var.a(obj2)) == -1 || ci40Var.d(iA, tg40Var, false).c != i) {
            ls60 ls60Var = (ls60) this.l;
            while (true) {
                if (ls60Var == null) {
                    ls60 ls60Var2 = (ls60) this.l;
                    while (true) {
                        if (ls60Var2 == null) {
                            jZ = z(obj);
                            if (jZ != -1) {
                                break;
                            }
                            jZ = this.a;
                            this.a = 1 + jZ;
                            if (((ls60) this.l) != null) {
                                break;
                            }
                            this.e = obj;
                            this.f = jZ;
                            break;
                        }
                        int iA2 = ci40Var.a(ls60Var2.b);
                        if (iA2 != -1 && ci40Var.d(iA2, tg40Var, false).c == i) {
                            jZ = ls60Var2.g.a.d;
                            break;
                        }
                        ls60Var2 = ls60Var2.m;
                    }
                } else {
                    if (ls60Var.b.equals(obj)) {
                        jZ = ls60Var.g.a.d;
                        break;
                    }
                    ls60Var = ls60Var.m;
                }
            }
        } else {
            jZ = this.f;
        }
        long j = jZ;
        ci40Var.n(obj, tg40Var);
        ci40Var.e(tg40Var.c, nh40Var, 0L);
        for (int iA3 = ci40Var.a(obj); iA3 >= nh40Var.k; iA3--) {
            ci40Var.d(iA3, tg40Var, true);
            k740 k740Var = k740.b;
            k740.b.a(-1);
        }
        return E(ci40Var, obj, j, nh40Var, tg40Var);
    }

    public void Q() {
        if (this.d == 0) {
            return;
        }
        ls60 ls60Var = (ls60) this.l;
        i150.c(ls60Var);
        this.e = ls60Var.b;
        this.f = ls60Var.g.a.d;
        while (ls60Var != null) {
            ls60Var.f();
            ls60Var = ls60Var.m;
        }
        this.l = null;
        this.o = null;
        this.m = null;
        this.n = null;
        this.d = 0;
        F();
    }

    public void R() {
        ls60 ls60Var = (ls60) this.p;
        if (ls60Var == null || ls60Var.h()) {
            this.p = null;
            for (int i = 0; i < this.g.size(); i++) {
                ls60 ls60Var2 = (ls60) this.g.get(i);
                if (!ls60Var2.h()) {
                    this.p = ls60Var2;
                    return;
                }
            }
        }
    }

    public void S() {
        if (this.g.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.g.size(); i++) {
            ((ls60) this.g.get(i)).f();
        }
        this.g = arrayList;
        this.p = null;
        R();
    }

    public void T(ao60 ao60Var) {
        ao60Var.getClass();
        S();
    }

    public vqk a() {
        vqk vqkVar;
        if (((vqk) this.m) == null) {
            return null;
        }
        vqk[] vqkVarArr = (vqk[]) this.p;
        int i = 0;
        for (int i2 = 0; i2 < vqkVarArr.length; i2++) {
            if (((vqk) this.m).equals(vqkVarArr[i2])) {
                vqkVarArr[i2] = ((vqk) this.m).m;
            }
        }
        vqk[] vqkVarArr2 = (vqk[]) this.q;
        ((vqk) this.m).getClass();
        while (true) {
            int length = vqkVarArr2.length;
            vqkVar = (vqk) this.m;
            if (i >= length) {
                break;
            }
            if (vqkVar.equals(vqkVarArr2[i])) {
                vqkVarArr2[i] = ((vqk) this.m).m;
            }
            i++;
        }
        vqkVar.getClass();
        ((vqk) this.m).i();
        int i3 = this.d - 1;
        this.d = i3;
        if (i3 == 0) {
            this.n = null;
            vqk vqkVar2 = (vqk) this.m;
            this.e = vqkVar2.b;
            this.f = vqkVar2.g.a.d;
        }
        this.m = ((vqk) this.m).m;
        q();
        return (vqk) this.m;
    }

    public void b() {
        if (this.d == 0) {
            return;
        }
        vqk vqkVar = (vqk) this.m;
        vqkVar.getClass();
        this.e = vqkVar.b;
        this.f = vqkVar.g.a.d;
        while (vqkVar != null) {
            vqkVar.i();
            vqkVar = vqkVar.m;
        }
        this.m = null;
        this.n = null;
        Arrays.fill((vqk[]) this.p, (Object) null);
        Arrays.fill((vqk[]) this.q, (Object) null);
        this.d = 0;
        q();
    }

    public vqk c() {
        vqk vqkVar = (vqk) this.m;
        while (vqkVar != null) {
            for (vqk vqkVar2 : (vqk[]) this.q) {
                if (vqkVar == vqkVar2) {
                    return vqkVar;
                }
            }
            vqkVar = vqkVar.m;
        }
        return vqkVar;
    }

    public vqk d() {
        vqk vqkVar = (vqk) this.m;
        while (vqkVar != null) {
            for (vqk vqkVar2 : (vqk[]) this.p) {
                if (vqkVar == vqkVar2) {
                    return vqkVar;
                }
            }
            vqkVar = vqkVar.m;
        }
        return vqkVar;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x007c  */
    public wqk e(avy avyVar, vqk vqkVar, long j) {
        so soVar;
        wqk wqkVar;
        Object obj;
        long j2;
        long j3;
        tuy tuyVar;
        long j4;
        long jMax;
        long jV;
        Object obj2 = this.i;
        tuy tuyVar2 = (tuy) obj2;
        Object obj3 = this.h;
        suy suyVar = (suy) obj3;
        wqk wqkVar2 = vqkVar.g;
        long j5 = (vqkVar.p + wqkVar2.e) - j;
        long j6 = 0;
        long jMax2 = -9223372036854775807L;
        if (!wqkVar2.g) {
            ark arkVar = wqkVar2.a;
            Object obj4 = arkVar.a;
            int i = arkVar.e;
            avyVar.g(obj4, suyVar);
            if (!arkVar.c()) {
                if (i != -1) {
                    suyVar.f(i);
                }
                int iE = suyVar.e(i);
                suyVar.g(i);
                so soVar2 = so.c;
                if (iE != soVar2.a(i).a) {
                    return i(avyVar, arkVar.a, arkVar.e, iE, wqkVar2.e, arkVar.d);
                }
                avyVar.g(obj4, suyVar);
                suyVar.d(i);
                soVar2.a(i).getClass();
                return j(avyVar, arkVar.a, 0L, -9223372036854775807L, wqkVar2.e, arkVar.d);
            }
            int i2 = arkVar.b;
            so soVar3 = so.c;
            int i3 = soVar3.a(i2).a;
            if (i3 != -1) {
                int iA = soVar3.a(i2).a(arkVar.c);
                if (iA < i3) {
                    return i(avyVar, arkVar.a, i2, iA, wqkVar2.d, arkVar.d);
                }
                long jLongValue = wqkVar2.d;
                if (jLongValue == -9223372036854775807L) {
                    int i4 = suyVar.c;
                    if (suyVar.d == -9223372036854775807L) {
                        avyVar.n(i4, tuyVar2);
                        if (tuyVar2.h && !tuyVar2.j) {
                            jMax2 = Math.max(0L, j5);
                        }
                    }
                    long j7 = jMax2;
                    soVar = soVar3;
                    Pair pairJ = avyVar.j(tuyVar2, suyVar, suyVar.c, -9223372036854775807L, j7);
                    if (pairJ != null) {
                        jLongValue = ((Long) pairJ.second).longValue();
                        jMax2 = j7;
                    }
                } else {
                    soVar = soVar3;
                }
                int i5 = arkVar.b;
                avyVar.g(obj4, suyVar);
                suyVar.d(i5);
                soVar.a(i5).getClass();
                return j(avyVar, arkVar.a, Math.max(0L, jLongValue), jMax2, wqkVar2.d, arkVar.d);
            }
            return null;
        }
        tuy tuyVar3 = (tuy) obj2;
        suy suyVar2 = (suy) obj3;
        wqk wqkVar3 = vqkVar.g;
        ark arkVar2 = wqkVar3.a;
        long j8 = wqkVar3.d;
        int iD = avyVar.d(avyVar.b(arkVar2.a), suyVar2, tuyVar3, this.b, this.c);
        if (iD != -1) {
            int i6 = avyVar.f(iD, suyVar2, true).c;
            Object obj5 = suyVar2.b;
            obj5.getClass();
            long j9 = arkVar2.d;
            wqkVar = null;
            if (avyVar.m(i6, tuyVar3, 0L).m == iD) {
                int i7 = suyVar2.c;
                if (suyVar2.d != -9223372036854775807L) {
                    jMax = -9223372036854775807L;
                } else {
                    avyVar.n(i7, tuyVar3);
                    if (!tuyVar3.h || tuyVar3.j) {
                        jMax = -9223372036854775807L;
                    } else {
                        jMax = Math.max(0L, j5);
                    }
                }
                long j10 = jMax;
                Pair pairJ2 = avyVar.j(tuyVar3, suyVar2, i6, -9223372036854775807L, j10);
                if (pairJ2 != null) {
                    Object obj6 = pairJ2.first;
                    long jLongValue2 = ((Long) pairJ2.second).longValue();
                    vqk vqkVar2 = vqkVar.m;
                    if (vqkVar2 == null || !vqkVar2.b.equals(obj6)) {
                        jV = v(obj6);
                        if (jV == -1) {
                            jV = this.a;
                            this.a = 1 + jV;
                        }
                    } else {
                        jV = vqkVar2.g.a.d;
                    }
                    j3 = j10;
                    tuyVar = tuyVar3;
                    obj = obj6;
                    j2 = jV;
                    j4 = jLongValue2;
                    j6 = -9223372036854775807L;
                }
            } else {
                obj = obj5;
                j2 = j9;
                j3 = -9223372036854775807L;
                tuyVar = tuyVar3;
                j4 = 0;
            }
            ark arkVarT = t(avyVar, obj, j4, j2, tuyVar, suyVar2);
            long j11 = j4;
            if (j6 != -9223372036854775807L && j8 != -9223372036854775807L) {
                avyVar.g(arkVar2.a, suyVar2).getClass();
                if (so.c.a > 0) {
                    suyVar2.g(0);
                }
            }
            return h(avyVar, arkVarT, j6, j11, j3);
        }
        wqkVar = null;
        return wqkVar;
    }

    public vqk f() {
        vqk[] vqkVarArr = (vqk[]) this.p;
        if (vqkVarArr.length == 0) {
            return null;
        }
        vqk vqkVar = vqkVarArr[0];
        for (vqk vqkVar2 = (vqk) this.m; vqkVar2 != null; vqkVar2 = vqkVar2.m) {
            for (vqk vqkVar3 : vqkVarArr) {
                if (vqkVar2 == vqkVar3) {
                    vqkVar = vqkVar2;
                    break;
                }
            }
        }
        return vqkVar;
    }

    public long g(avy avyVar, ark arkVar) {
        Object obj = arkVar.a;
        suy suyVar = (suy) this.h;
        avyVar.g(obj, suyVar);
        if (arkVar.c()) {
            return suyVar.a(arkVar.b, arkVar.c);
        }
        int i = arkVar.e;
        if (i == -1) {
            return suyVar.d;
        }
        suyVar.d(i);
        return 0L;
    }

    public wqk h(avy avyVar, ark arkVar, long j, long j2, long j3) {
        avyVar.g(arkVar.a, (suy) this.h);
        boolean zC = arkVar.c();
        Object obj = arkVar.a;
        return zC ? i(avyVar, obj, arkVar.b, arkVar.c, j, arkVar.d) : j(avyVar, obj, j2, j3, j, arkVar.d);
    }

    public wqk i(avy avyVar, Object obj, int i, int i2, long j, long j2) {
        ark arkVar = new ark(obj, i, i2, j2, -1);
        suy suyVar = (suy) this.h;
        long jA = avyVar.g(obj, suyVar).a(i, i2);
        if (i2 == suyVar.e(i)) {
            so soVar = so.c;
        }
        suyVar.g(i);
        long jMax = 0;
        if (jA != -9223372036854775807L && 0 >= jA) {
            jMax = Math.max(0L, jA - 1);
        }
        return new wqk(arkVar, jMax, -9223372036854775807L, j, jA, false, false, false, false);
    }

    public wqk j(avy avyVar, Object obj, long j, long j2, long j3, long j4) {
        suy suyVar = (suy) this.h;
        avyVar.g(obj, suyVar);
        int iB = suyVar.b(j);
        if (iB != -1) {
            suyVar.g(iB);
        }
        if (iB != -1) {
            suyVar.g(iB);
        }
        ark arkVar = new ark(obj, j4, iB);
        boolean z = !arkVar.c() && iB == -1;
        boolean zO = o(avyVar, arkVar);
        boolean zN = n(avyVar, arkVar, z);
        long jG = g(avyVar, arkVar);
        return new wqk(arkVar, (jG == -9223372036854775807L || j < jG) ? j : Math.max(0L, jG - 1), j2, j3, jG, false, z, zO, zN);
    }

    public vqk k(int i) {
        return ((vqk[]) this.q)[i];
    }

    public wqk l(avy avyVar, wqk wqkVar) {
        ark arkVar = wqkVar.a;
        int i = arkVar.e;
        boolean z = !arkVar.c() && i == -1;
        boolean zO = o(avyVar, arkVar);
        boolean zN = n(avyVar, arkVar, z);
        long jG = g(avyVar, arkVar);
        Object obj = arkVar.a;
        suy suyVar = (suy) this.h;
        avyVar.g(obj, suyVar);
        if (arkVar.c()) {
            suyVar.g(arkVar.b);
        } else if (i != -1) {
            suyVar.g(i);
        }
        return new wqk(arkVar, wqkVar.b, wqkVar.c, wqkVar.d, jG, false, z, zO, zN);
    }

    public boolean n(avy avyVar, ark arkVar, boolean z) {
        int iB = avyVar.b(arkVar.a);
        suy suyVar = (suy) this.h;
        int i = avyVar.f(iB, suyVar, false).c;
        tuy tuyVar = (tuy) this.i;
        return !avyVar.m(i, tuyVar, 0L).h && avyVar.d(iB, suyVar, tuyVar, this.b, this.c) == -1 && z;
    }

    public boolean o(avy avyVar, ark arkVar) {
        boolean z = !arkVar.c() && arkVar.e == -1;
        Object obj = arkVar.a;
        if (z) {
            if (avyVar.m(avyVar.g(obj, (suy) this.h).c, (tuy) this.i, 0L).n == avyVar.b(obj)) {
                return true;
            }
        }
        return false;
    }

    public void p() {
        vqk vqkVar = (vqk) this.o;
        if (vqkVar == null || vqkVar.h()) {
            this.o = null;
            for (int i = 0; i < this.g.size(); i++) {
                vqk vqkVar2 = (vqk) this.g.get(i);
                if (!vqkVar2.h()) {
                    this.o = vqkVar2;
                    return;
                }
            }
        }
    }

    public void q() {
        vqk vqkVar;
        nfg nfgVarS = sfg.s();
        for (vqk vqkVar2 = (vqk) this.m; vqkVar2 != null; vqkVar2 = vqkVar2.m) {
            nfgVarS.b(vqkVar2.g.a);
        }
        vqk[] vqkVarArr = (vqk[]) this.p;
        ((n3y) this.k).e(new h1(this, nfgVarS, (vqkVarArr.length == 0 || (vqkVar = vqkVarArr[0]) == null) ? null : vqkVar.g.a, (byte) 24));
    }

    public void r(long j) {
        vqk vqkVar = (vqk) this.n;
        if (vqkVar != null) {
            ln1.F(vqkVar.m == null);
            if (vqkVar.e) {
                vqkVar.a.t(j - vqkVar.p);
            }
        }
    }

    public int s(vqk vqkVar) {
        vqk[] vqkVarArr = (vqk[]) this.q;
        vqk[] vqkVarArr2 = (vqk[]) this.p;
        vqkVar.getClass();
        if (vqkVar == ((vqk) this.n)) {
            return 0;
        }
        this.n = vqkVar;
        int i = 0;
        while (true) {
            vqkVar = vqkVar.m;
            if (vqkVar == null) {
                break;
            }
            for (int i2 = 0; i2 < vqkVarArr2.length; i2++) {
                if (vqkVar == vqkVarArr2[i2]) {
                    vqk vqkVar2 = (vqk) this.m;
                    vqkVarArr2[i2] = vqkVar2;
                    vqkVarArr[i2] = vqkVar2;
                    i = 3;
                }
            }
            for (int i3 = 0; i3 < vqkVarArr.length; i3++) {
                if (vqkVar == vqkVarArr[i3]) {
                    vqkVarArr[i3] = vqkVarArr2[i3];
                    i |= 2;
                }
            }
            vqkVar.i();
            this.d--;
        }
        vqk vqkVar3 = (vqk) this.n;
        vqkVar3.getClass();
        if (vqkVar3.m != null) {
            vqkVar3.b();
            vqkVar3.m = null;
            vqkVar3.c();
        }
        q();
        return i;
    }

    public ark u(ihq ihqVar, avy avyVar, Object obj, long j, boolean z, boolean z2) {
        long jV;
        int iB;
        tuy tuyVar = (tuy) this.i;
        suy suyVar = (suy) this.h;
        int i = avyVar.g(obj, suyVar).c;
        Object obj2 = this.e;
        boolean z3 = false;
        if (obj2 == null || (iB = avyVar.b(obj2)) == -1 || avyVar.f(iB, suyVar, false).c != i) {
            vqk vqkVar = (vqk) this.m;
            while (true) {
                if (vqkVar == null) {
                    vqk vqkVar2 = (vqk) this.m;
                    while (true) {
                        if (vqkVar2 != null) {
                            int iB2 = avyVar.b(vqkVar2.b);
                            if (iB2 != -1 && avyVar.f(iB2, suyVar, false).c == i) {
                                jV = vqkVar2.g.a.d;
                                break;
                            }
                            vqkVar2 = vqkVar2.m;
                        } else {
                            jV = v(obj);
                            if (jV != -1) {
                                break;
                            }
                            jV = this.a;
                            this.a = 1 + jV;
                            if (((vqk) this.m) != null) {
                                break;
                            }
                            this.e = obj;
                            this.f = jV;
                            break;
                        }
                    }
                } else {
                    if (vqkVar.b.equals(obj)) {
                        jV = vqkVar.g.a.d;
                        break;
                    }
                    vqkVar = vqkVar.m;
                }
            }
        } else {
            jV = this.f;
        }
        if (!z && !z2) {
            ark arkVar = ihqVar.b;
            long j2 = jV;
            ark arkVarT = t(avyVar, obj, j, j2, tuyVar, suyVar);
            if (arkVar.c() && arkVar.equals(arkVarT)) {
                return arkVar;
            }
            avyVar.g(obj, suyVar);
            return new ark(obj, j2, suyVar.b(j));
        }
        Object obj3 = obj;
        long j3 = jV;
        avyVar.g(obj3, suyVar);
        avyVar.n(suyVar.c, tuyVar);
        int iB3 = avyVar.b(obj);
        boolean z4 = false;
        while (iB3 >= tuyVar.m) {
            avyVar.f(iB3, suyVar, true);
            boolean z5 = so.c.a <= 0 ? z3 : true;
            z4 |= z5;
            tuy tuyVar2 = tuyVar;
            if (suyVar.c(suyVar.d) != -1) {
                obj3 = suyVar.b;
                obj3.getClass();
            }
            if (z4 && (!z5 || suyVar.d != 0)) {
                tuyVar = tuyVar2;
                break;
            }
            iB3--;
            z3 = false;
            tuyVar = tuyVar2;
        }
        ark arkVarT2 = t(avyVar, obj3, j, j3, tuyVar, suyVar);
        Object obj4 = arkVarT2.a;
        int i2 = arkVarT2.b;
        if (i2 != -1 && !z) {
            avyVar.g(obj4, suyVar);
            so.c.a(i2).getClass();
            if (0 != j) {
                return new ark(obj4, arkVarT2.d, suyVar.b(j));
            }
        }
        return arkVarT2;
    }

    public long v(Object obj) {
        for (int i = 0; i < this.g.size(); i++) {
            vqk vqkVar = (vqk) this.g.get(i);
            if (vqkVar.b.equals(obj)) {
                return vqkVar.g.a.d;
            }
        }
        return -1L;
    }

    public int w(avy avyVar) {
        avy avyVar2;
        vqk vqkVar;
        vqk vqkVar2 = (vqk) this.m;
        if (vqkVar2 == null) {
            return 0;
        }
        int iB = avyVar.b(vqkVar2.b);
        while (true) {
            avyVar2 = avyVar;
            iB = avyVar2.d(iB, (suy) this.h, (tuy) this.i, this.b, this.c);
            while (true) {
                vqkVar = vqkVar2.m;
                if (vqkVar == null || vqkVar2.g.g) {
                    break;
                }
                vqkVar2 = vqkVar;
            }
            if (iB == -1 || vqkVar == null || avyVar2.b(vqkVar.b) != iB) {
                break;
            }
            vqkVar2 = vqkVar;
            avyVar = avyVar2;
        }
        int iS = s(vqkVar2);
        vqkVar2.g = l(avyVar2, vqkVar2.g);
        return iS;
    }

    public int x(avy avyVar, long j, long[] jArr, long[] jArr2) {
        long j2;
        int i;
        wqk wqkVarB;
        vqk vqkVar = null;
        for (vqk vqkVar2 = (vqk) this.m; vqkVar2 != null; vqkVar2 = vqkVar2.m) {
            wqk wqkVar = vqkVar2.g;
            ark arkVar = wqkVar.a;
            if (vqkVar != null) {
                wqk wqkVarE = e(avyVar, vqkVar, j);
                if (wqkVarE != null) {
                    long j3 = wqkVarE.b;
                    long j4 = wqkVar.c;
                    j2 = -9223372036854775807L;
                    long j5 = wqkVar.b;
                    i = 0;
                    if (arkVar.equals(wqkVarE.a)) {
                        if (j5 != j3) {
                            if (j4 != -9223372036854775807L) {
                                long j6 = wqkVarE.c;
                                if (j6 != -9223372036854775807L) {
                                    if (Math.abs((j3 - j6) - (j5 - j4)) >= 5000000) {
                                    }
                                }
                            }
                        }
                        wqkVarB = j5 != j3 ? wqkVarE.b(j5, j4) : wqkVarE;
                    }
                }
                return s(vqkVar);
            }
            wqkVarB = l(avyVar, wqkVar);
            j2 = -9223372036854775807L;
            i = 0;
            long j7 = wqkVar.d;
            long j8 = wqkVar.e;
            wqk wqkVarA = wqkVarB.a(j7);
            vqkVar2.g = wqkVarA;
            long j9 = wqkVarB.e;
            if (j8 != j9) {
                long j10 = j9 == j2 ? Long.MAX_VALUE : j9 + vqkVar2.p;
                int i2 = (wqkVarA.f || !m((vqk[]) this.p, jArr, vqkVar2, j10)) ? i : 1;
                boolean zM = m((vqk[]) this.q, jArr2, vqkVar2, j10);
                int iS = s(vqkVar2);
                if (iS != 0) {
                    return iS;
                }
                int i3 = (i2 == 0 || (j8 == j2 && arkVar.e == -1)) ? i : 1;
                return zM ? i3 | 2 : i3;
            }
            vqkVar = vqkVar2;
        }
        return 0;
    }

    public int y(ci40 ci40Var) {
        ci40 ci40Var2;
        ls60 ls60Var;
        ls60 ls60Var2 = (ls60) this.l;
        if (ls60Var2 == null) {
            return 0;
        }
        int iA = ci40Var.a(ls60Var2.b);
        while (true) {
            ci40Var2 = ci40Var;
            iA = ci40Var2.i(iA, (tg40) this.h, (nh40) this.i, this.b, this.c);
            while (true) {
                ls60Var = ls60Var2.m;
                if (ls60Var == null || ls60Var2.g.f) {
                    break;
                }
                ls60Var2 = ls60Var;
            }
            if (iA == -1 || ls60Var == null || ci40Var2.a(ls60Var.b) != iA) {
                break;
            }
            ls60Var2 = ls60Var;
            ci40Var = ci40Var2;
        }
        int I = I(ls60Var2);
        ls60Var2.g = O(ci40Var2, ls60Var2.g);
        return I;
    }

    public long z(Object obj) {
        for (int i = 0; i < this.g.size(); i++) {
            ls60 ls60Var = (ls60) this.g.get(i);
            if (ls60Var.b.equals(obj)) {
                return ls60Var.g.a.d;
            }
        }
        return -1L;
    }

    public xqk(ow60 ow60Var, ch50 ch50Var, ym60 ym60Var, ao60 ao60Var) {
        this.j = ow60Var;
        this.k = ch50Var;
        this.q = ym60Var;
        this.h = new tg40();
        this.i = new nh40();
        this.g = new ArrayList();
    }
}
