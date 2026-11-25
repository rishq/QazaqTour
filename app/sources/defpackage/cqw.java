package defpackage;

import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class cqw {
    public static final ftu a = new ftu(17);
    public static final mxt b = new mxt((byte) 6);
    public static final Object c = new Object();
    public static bqw d;
    public static long e;
    public static final a86 f;
    public static final pl1 g;
    public static List h;
    public static List i;
    public static final a1f j;
    public static final a92 k;

    /* JADX WARN: Type inference failed for: r2v1, types: [int[], java.lang.Cloneable] */
    /* JADX WARN: Type inference failed for: r2v2, types: [int[], java.lang.Cloneable] */
    static {
        bqw bqwVar = bqw.f;
        d = bqwVar;
        e = 2L;
        a86 a86Var = new a86();
        a86Var.c = b3j.I(16);
        a86Var.d = new int[16];
        ?? r2 = new int[16];
        int i2 = 0;
        while (i2 < 16) {
            int i3 = i2 + 1;
            r2[i2] = i3;
            i2 = i3;
        }
        a86Var.e = r2;
        f = a86Var;
        pl1 pl1Var = new pl1((byte) 5);
        pl1Var.c = new int[16];
        pl1Var.d = new xv20[16];
        g = pl1Var;
        y9a y9aVar = y9a.b;
        h = y9aVar;
        i = y9aVar;
        long j2 = e;
        e = 1 + j2;
        a1f a1fVar = new a1f(j2, bqwVar, null, new bxe((byte) 1));
        d = d.n(a1fVar.b);
        j = a1fVar;
        k = new a92();
    }

    public static final bqw a(bqw bqwVar, long j2, long j3) {
        while (Intrinsics.h(j2, j3) < 0) {
            bqwVar = bqwVar.n(j2);
            j2++;
        }
        return bqwVar;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0090 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0092 A[Catch: all -> 0x0088, LOOP:1: B:30:0x0058->B:42:0x0092, LOOP_END, TryCatch #1 {all -> 0x0088, blocks: (B:25:0x0049, B:27:0x004e, B:30:0x0058, B:32:0x0068, B:34:0x0074, B:36:0x007d, B:39:0x008a, B:42:0x0092, B:43:0x0095), top: B:52:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0095 A[EDGE_INSN: B:58:0x0095->B:43:0x0095 BREAK  A[LOOP:1: B:30:0x0058->B:42:0x0092], SYNTHETIC] */
    public static final Object b(Function1 function1) {
        ohl ohlVar;
        Object objU;
        a1f a1fVar = j;
        synchronized (c) {
            try {
                ohlVar = a1fVar.h;
                if (ohlVar != null) {
                    k.a(1);
                }
                objU = u(a1fVar, function1);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (ohlVar != null) {
            try {
                List list = h;
                luu luuVarY = zfj.Y(ohlVar);
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((Function2) list.get(i2)).invoke(luuVarY, a1fVar);
                }
                k.a(-1);
            } catch (Throwable th2) {
                k.a(-1);
                throw th2;
            }
        }
        synchronized (c) {
            try {
                d();
                if (ohlVar != null) {
                    Object[] objArr = ohlVar.b;
                    long[] jArr = ohlVar.a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i3 = 0;
                        while (true) {
                            long j2 = jArr[i3];
                            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                                if (i3 != length) {
                                    break;
                                    break;
                                }
                                i3++;
                            } else {
                                int i4 = 8 - ((~(i3 - length)) >>> 31);
                                for (int i5 = 0; i5 < i4; i5++) {
                                    if ((255 & j2) < 128) {
                                        p((k6x) objArr[(i3 << 3) + i5]);
                                    }
                                    j2 >>= 8;
                                }
                                if (i4 != 8) {
                                    break;
                                }
                                if (i3 != length) {
                                    break;
                                }
                                i3++;
                            }
                        }
                    }
                    Unit unit = Unit.a;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return objU;
    }

    public static final void c() {
        b(a);
    }

    public static final void d() {
        pl1 pl1Var = g;
        int i2 = pl1Var.b;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i3 >= i2) {
                break;
            }
            xv20 xv20Var = ((xv20[]) pl1Var.d)[i3];
            Object obj = xv20Var != null ? xv20Var.get() : null;
            if (obj != null && o((k6x) obj)) {
                if (i4 != i3) {
                    ((xv20[]) pl1Var.d)[i4] = xv20Var;
                    int[] iArr = (int[]) pl1Var.c;
                    iArr[i4] = iArr[i3];
                }
                i4++;
            }
            i3++;
        }
        for (int i5 = i4; i5 < i2; i5++) {
            ((xv20[]) pl1Var.d)[i5] = null;
            ((int[]) pl1Var.c)[i5] = 0;
        }
        if (i4 != i2) {
            pl1Var.b = i4;
        }
    }

    public static final wpw e(wpw wpwVar, Function1 function1, boolean z) {
        boolean z2 = wpwVar instanceof shl;
        if (z2 || wpwVar == null) {
            return new oq00(z2 ? (shl) wpwVar : null, function1, null, false, z);
        }
        return new pq00(wpwVar, function1, false, z);
    }

    public static final n6x f(n6x n6xVar) {
        n6x n6xVarR;
        wpw wpwVarH = h();
        n6x n6xVarR2 = r(n6xVar, wpwVarH.g(), wpwVarH.d());
        if (n6xVarR2 != null) {
            return n6xVarR2;
        }
        synchronized (c) {
            wpw wpwVarH2 = h();
            n6xVarR = r(n6xVar, wpwVarH2.g(), wpwVarH2.d());
        }
        if (n6xVarR != null) {
            return n6xVarR;
        }
        q();
        throw null;
    }

    public static final n6x g(n6x n6xVar, wpw wpwVar) {
        n6x n6xVarR;
        n6x n6xVarR2 = r(n6xVar, wpwVar.g(), wpwVar.d());
        if (n6xVarR2 != null) {
            return n6xVarR2;
        }
        synchronized (c) {
            n6xVarR = r(n6xVar, wpwVar.g(), wpwVar.d());
        }
        if (n6xVarR != null) {
            return n6xVarR;
        }
        q();
        throw null;
    }

    public static final wpw h() {
        wpw wpwVar = (wpw) b.f();
        return wpwVar == null ? j : wpwVar;
    }

    public static final Function1 i(Function1 function1, Function1 function2, boolean z) {
        if (!z) {
            function2 = null;
        }
        if (function1 == null || function2 == null || function1 == function2) {
            return function1 == null ? function2 : function1;
        }
        return new h4g(function1, function2, (byte) 1);
    }

    public static final Function1 j(Function1 function1, Function1 function2) {
        if (function1 == null || function2 == null || function1 == function2) {
            return function1 == null ? function2 : function1;
        }
        return new h4g(function1, function2, (byte) 2);
    }

    public static final n6x k(n6x n6xVar, k6x k6xVar) {
        long j2 = e;
        a86 a86Var = f;
        if (a86Var.a > 0) {
            j2 = ((long[]) a86Var.c)[0];
        }
        long j3 = j2 - 1;
        n6x n6xVar2 = null;
        n6x n6xVar3 = null;
        for (n6x n6xVarL = k6xVar.l(); n6xVarL != null; n6xVarL = n6xVarL.b) {
            long j4 = n6xVarL.a;
            if (j4 != 0) {
                if (j4 != 0 && Intrinsics.h(j4, j3) <= 0 && !bqw.f.k(j4)) {
                    if (n6xVar3 != null) {
                        if (Intrinsics.h(n6xVarL.a, n6xVar3.a) >= 0) {
                            n6xVar2 = n6xVar3;
                            break;
                        }
                        break;
                    }
                    n6xVar3 = n6xVarL;
                }
            }
            n6xVar2 = n6xVarL;
            break;
        }
        if (n6xVar2 != null) {
            n6xVar2.a = Long.MAX_VALUE;
            return n6xVar2;
        }
        n6x n6xVarB = n6xVar.b(Long.MAX_VALUE);
        n6xVarB.b = k6xVar.l();
        k6xVar.k(n6xVarB);
        return n6xVarB;
    }

    public static final void l(wpw wpwVar, k6x k6xVar) {
        wpwVar.t(wpwVar.h() + 1);
        Function1 function1I = wpwVar.i();
        if (function1I != null) {
            function1I.invoke(k6xVar);
        }
    }

    public static final HashMap m(long j2, shl shlVar, bqw bqwVar) {
        long[] jArr;
        bqw bqwVar2;
        long[] jArr2;
        int i2;
        int i3;
        n6x n6xVarR;
        ohl ohlVarX = shlVar.x();
        if (ohlVarX != null) {
            long jG = shlVar.g();
            bqw bqwVarL = shlVar.d().n(jG).l(shlVar.j);
            Object[] objArr = ohlVarX.b;
            long[] jArr3 = ohlVarX.a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i4 = 0;
                HashMap map = null;
                while (true) {
                    long j3 = jArr3[i4];
                    if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i5 = 8;
                        int i6 = 8 - ((~(i4 - length)) >>> 31);
                        int i7 = 0;
                        while (i7 < i6) {
                            if ((j3 & 255) < 128) {
                                k6x k6xVar = (k6x) objArr[(i4 << 3) + i7];
                                n6x n6xVarL = k6xVar.l();
                                jArr2 = jArr3;
                                i2 = i5;
                                i3 = i7;
                                n6x n6xVarR2 = r(n6xVarL, j2, bqwVar);
                                if (n6xVarR2 != null && (n6xVarR = r(n6xVarL, jG, bqwVarL)) != null && !n6xVarR2.equals(n6xVarR)) {
                                    n6x n6xVarR3 = r(n6xVarL, jG, shlVar.d());
                                    if (n6xVarR3 == null) {
                                        q();
                                        throw null;
                                    }
                                    n6x n6xVarN = k6xVar.n(n6xVarR, n6xVarR2, n6xVarR3);
                                    if (n6xVarN == null) {
                                        return null;
                                    }
                                    if (map == null) {
                                        map = new HashMap();
                                    }
                                    map.put(n6xVarR2, n6xVarN);
                                    map = map;
                                }
                            } else {
                                jArr2 = jArr3;
                                i2 = i5;
                                i3 = i7;
                            }
                            j3 >>= i2;
                            i7 = i3 + 1;
                            i5 = i2;
                            jArr3 = jArr2;
                            bqwVarL = bqwVarL;
                        }
                        jArr = jArr3;
                        bqwVar2 = bqwVarL;
                        if (i6 != i5) {
                            return map;
                        }
                    } else {
                        jArr = jArr3;
                        bqwVar2 = bqwVarL;
                    }
                    if (i4 == length) {
                        return map;
                    }
                    i4++;
                    jArr3 = jArr;
                    bqwVarL = bqwVar2;
                }
            }
        }
        return null;
    }

    public static final n6x n(n6x n6xVar, l6x l6xVar, wpw wpwVar, n6x n6xVar2) {
        n6x n6xVarK;
        if (wpwVar.f()) {
            wpwVar.n(l6xVar);
        }
        long jG = wpwVar.g();
        if (n6xVar2.a == jG) {
            return n6xVar2;
        }
        synchronized (c) {
            n6xVarK = k(n6xVar, l6xVar);
        }
        n6xVarK.a = jG;
        if (n6xVar2.a != 1) {
            wpwVar.n(l6xVar);
        }
        return n6xVarK;
    }

    public static final boolean o(k6x k6xVar) {
        n6x n6xVar;
        long j2 = e;
        a86 a86Var = f;
        if (a86Var.a > 0) {
            j2 = ((long[]) a86Var.c)[0];
        }
        n6x n6xVar2 = null;
        n6x n6xVarL = null;
        int i2 = 0;
        for (n6x n6xVarL2 = k6xVar.l(); n6xVarL2 != null; n6xVarL2 = n6xVarL2.b) {
            long j3 = n6xVarL2.a;
            if (j3 != 0) {
                if (Intrinsics.h(j3, j2) >= 0) {
                    i2++;
                } else if (n6xVar2 == null) {
                    i2++;
                    n6xVar2 = n6xVarL2;
                } else {
                    if (Intrinsics.h(n6xVarL2.a, n6xVar2.a) < 0) {
                        n6xVar = n6xVar2;
                        n6xVar2 = n6xVarL2;
                    } else {
                        n6xVar = n6xVarL2;
                    }
                    if (n6xVarL == null) {
                        n6xVarL = k6xVar.l();
                        n6x n6xVar3 = n6xVarL;
                        while (true) {
                            if (n6xVarL == null) {
                                n6xVarL = n6xVar3;
                                break;
                            }
                            if (Intrinsics.h(n6xVarL.a, j2) >= 0) {
                                break;
                            }
                            if (Intrinsics.h(n6xVar3.a, n6xVarL.a) < 0) {
                                n6xVar3 = n6xVarL;
                            }
                            n6xVarL = n6xVarL.b;
                        }
                    }
                    n6xVar2.a = 0L;
                    n6xVar2.a(n6xVarL);
                    n6xVar2 = n6xVar;
                }
            }
        }
        return i2 > 1;
    }

    public static final void p(k6x k6xVar) {
        if (o(k6xVar)) {
            pl1 pl1Var = g;
            int i2 = pl1Var.b;
            int iF0 = mbj.f0(k6xVar);
            int i3 = -1;
            if (i2 > 0) {
                int i4 = pl1Var.b - 1;
                int i5 = 0;
                while (true) {
                    if (i5 > i4) {
                        i3 = -(i5 + 1);
                        break;
                    }
                    int i6 = (i5 + i4) >>> 1;
                    int i7 = ((int[]) pl1Var.c)[i6];
                    if (i7 < iF0) {
                        i5 = i6 + 1;
                    } else if (i7 > iF0) {
                        i4 = i6 - 1;
                    } else {
                        xv20 xv20Var = ((xv20[]) pl1Var.d)[i6];
                        if (k6xVar == (xv20Var != null ? xv20Var.get() : null)) {
                            i3 = i6;
                            break;
                        }
                        int i8 = i6 - 1;
                        while (true) {
                            if (-1 >= i8 || ((int[]) pl1Var.c)[i8] != iF0) {
                                i6++;
                                int i9 = pl1Var.b;
                                while (true) {
                                    if (i6 >= i9) {
                                        i3 = -(pl1Var.b + 1);
                                        break;
                                    }
                                    if (((int[]) pl1Var.c)[i6] != iF0) {
                                        i3 = -(i6 + 1);
                                        break;
                                    }
                                    xv20 xv20Var2 = ((xv20[]) pl1Var.d)[i6];
                                    if ((xv20Var2 != null ? xv20Var2.get() : null) == k6xVar) {
                                        i3 = i6;
                                        break;
                                    }
                                    i6++;
                                }
                            } else {
                                xv20 xv20Var3 = ((xv20[]) pl1Var.d)[i8];
                                if ((xv20Var3 != null ? xv20Var3.get() : null) == k6xVar) {
                                    i3 = i8;
                                    break;
                                }
                                i8--;
                            }
                        }
                    }
                }
                if (i3 >= 0) {
                    return;
                }
            }
            int i10 = -(i3 + 1);
            xv20[] xv20VarArr = (xv20[]) pl1Var.d;
            int length = xv20VarArr.length;
            if (i2 == length) {
                int i11 = length * 2;
                xv20[] xv20VarArr2 = new xv20[i11];
                int[] iArr = new int[i11];
                int i12 = i10 + 1;
                System.arraycopy(xv20VarArr, i10, xv20VarArr2, i12, i2 - i10);
                System.arraycopy((xv20[]) pl1Var.d, 0, xv20VarArr2, 0, i10);
                t52.f((int[]) pl1Var.c, i12, i10, iArr, i2);
                t52.i((int[]) pl1Var.c, 0, i10, iArr, 6);
                pl1Var.d = xv20VarArr2;
                pl1Var.c = iArr;
            } else {
                int i13 = i10 + 1;
                System.arraycopy(xv20VarArr, i10, xv20VarArr, i13, i2 - i10);
                int[] iArr2 = (int[]) pl1Var.c;
                t52.f(iArr2, i13, i10, iArr2, i2);
            }
            ((xv20[]) pl1Var.d)[i10] = new xv20(k6xVar);
            ((int[]) pl1Var.c)[i10] = iF0;
            pl1Var.b++;
        }
    }

    public static final void q() {
        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied");
    }

    public static final n6x r(n6x n6xVar, long j2, bqw bqwVar) {
        n6x n6xVar2 = null;
        while (n6xVar != null) {
            long j3 = n6xVar.a;
            if (j3 != 0 && Intrinsics.h(j3, j2) <= 0 && !bqwVar.k(j3) && (n6xVar2 == null || Intrinsics.h(n6xVar2.a, n6xVar.a) < 0)) {
                n6xVar2 = n6xVar;
            }
            n6xVar = n6xVar.b;
        }
        if (n6xVar2 != null) {
            return n6xVar2;
        }
        return null;
    }

    public static final n6x s(n6x n6xVar, k6x k6xVar) {
        n6x n6xVarR;
        wpw wpwVarH = h();
        Function1 function1E = wpwVarH.e();
        if (function1E != null) {
            function1E.invoke(k6xVar);
        }
        n6x n6xVarR2 = r(n6xVar, wpwVarH.g(), wpwVarH.d());
        if (n6xVarR2 != null) {
            return n6xVarR2;
        }
        synchronized (c) {
            wpw wpwVarH2 = h();
            n6x n6xVarL = k6xVar.l();
            n6xVarL.getClass();
            n6xVarR = r(n6xVarL, wpwVarH2.g(), wpwVarH2.d());
            if (n6xVarR == null) {
                q();
                throw null;
            }
        }
        return n6xVarR;
    }

    public static final void t(int i2) {
        a86 a86Var = f;
        int i3 = ((int[]) a86Var.e)[i2];
        a86Var.c(i3, a86Var.a - 1);
        a86Var.a--;
        long[] jArr = (long[]) a86Var.c;
        long j2 = jArr[i3];
        int i4 = i3;
        while (i4 > 0) {
            int i5 = ((i4 + 1) >> 1) - 1;
            if (Intrinsics.h(jArr[i5], j2) <= 0) {
                break;
            }
            a86Var.c(i5, i4);
            i4 = i5;
        }
        long[] jArr2 = (long[]) a86Var.c;
        int i6 = a86Var.a >> 1;
        while (i3 < i6) {
            int i7 = (i3 + 1) << 1;
            int i8 = i7 - 1;
            if (i7 < a86Var.a && Intrinsics.h(jArr2[i7], jArr2[i8]) < 0) {
                if (Intrinsics.h(jArr2[i7], jArr2[i3]) >= 0) {
                    break;
                }
                a86Var.c(i7, i3);
                i3 = i7;
            } else {
                if (Intrinsics.h(jArr2[i8], jArr2[i3]) >= 0) {
                    break;
                }
                a86Var.c(i8, i3);
                i3 = i8;
            }
        }
        ((int[]) a86Var.e)[i2] = a86Var.b;
        a86Var.b = i2;
    }

    public static final Object u(a1f a1fVar, Function1 function1) {
        long j2 = a1fVar.b;
        Object objInvoke = function1.invoke(d.f(j2));
        long j3 = e;
        e = 1 + j3;
        bqw bqwVarF = d.f(j2);
        d = bqwVarF;
        a1fVar.b = j3;
        a1fVar.a = bqwVarF;
        a1fVar.g = 0;
        a1fVar.h = null;
        a1fVar.o();
        d = d.n(j3);
        return objInvoke;
    }

    public static final void v(wpw wpwVar) {
        long j2;
        if (d.k(wpwVar.g())) {
            return;
        }
        StringBuilder sb = new StringBuilder("Snapshot is not open: snapshotId=");
        sb.append(wpwVar.g());
        sb.append(", disposed=");
        sb.append(wpwVar.c);
        sb.append(", applied=");
        shl shlVar = wpwVar instanceof shl ? (shl) wpwVar : null;
        sb.append(shlVar != null ? Boolean.valueOf(shlVar.m) : "read-only");
        sb.append(", lowestPin=");
        synchronized (c) {
            a86 a86Var = f;
            j2 = a86Var.a > 0 ? ((long[]) a86Var.c)[0] : -1L;
        }
        sb.append(j2);
        throw new IllegalStateException(sb.toString().toString());
    }

    public static final n6x w(n6x n6xVar, k6x k6xVar, wpw wpwVar) {
        n6x n6xVarR;
        if (wpwVar.f()) {
            wpwVar.n(k6xVar);
        }
        long jG = wpwVar.g();
        n6x n6xVarR2 = r(n6xVar, jG, wpwVar.d());
        if (n6xVarR2 == null) {
            q();
            throw null;
        }
        if (n6xVarR2.a == wpwVar.g()) {
            return n6xVarR2;
        }
        synchronized (c) {
            n6xVarR = r(k6xVar.l(), jG, wpwVar.d());
            if (n6xVarR == null) {
                q();
                throw null;
            }
            if (n6xVarR.a != jG) {
                n6x n6xVarK = k(n6xVarR, k6xVar);
                n6xVarK.a(n6xVarR);
                n6xVarK.a = wpwVar.g();
                n6xVarR = n6xVarK;
            }
        }
        if (n6xVarR2.a != 1) {
            wpwVar.n(k6xVar);
        }
        return n6xVarR;
    }
}
