package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class shl extends wpw {
    public static final int[] n = new int[0];
    public final Function1 e;
    public final Function1 f;
    public int g;
    public ohl h;
    public ArrayList i;
    public bqw j;
    public int[] k;
    public int l;
    public boolean m;

    public shl(long j, bqw bqwVar, Function1 function1, Function1 function2) {
        super(j, bqwVar);
        this.e = function1;
        this.f = function2;
        this.j = bqw.f;
        this.k = n;
        this.l = 1;
    }

    public final void A(long j) {
        synchronized (cqw.c) {
            this.j = this.j.n(j);
            Unit unit = Unit.a;
        }
    }

    public void B(ohl ohlVar) {
        this.h = ohlVar;
    }

    public shl C(Function1 function1, Function1 function2) {
        fvm fvmVar;
        if (this.c) {
            fyq.a("Cannot use a disposed snapshot");
        }
        if (this.m && this.d < 0) {
            fyq.b("Unsupported operation on a disposed or applied snapshot");
        }
        A(g());
        Object obj = cqw.c;
        synchronized (obj) {
            long j = cqw.e;
            cqw.e = j + 1;
            cqw.d = cqw.d.n(j);
            bqw bqwVarD = d();
            r(bqwVarD.n(j));
            fvmVar = new fvm(j, cqw.a(bqwVarD, g() + 1, j), cqw.i(function1, e(), true), cqw.j(function2, i()), this);
        }
        if (this.m || this.c) {
            return fvmVar;
        }
        long jG = g();
        synchronized (obj) {
            long j2 = cqw.e;
            cqw.e = j2 + 1;
            s(j2);
            cqw.d = cqw.d.n(g());
            Unit unit = Unit.a;
        }
        r(cqw.a(d(), jG + 1, g()));
        return fvmVar;
    }

    @Override // defpackage.wpw
    public final void b() {
        cqw.d = cqw.d.f(g()).d(this.j);
    }

    @Override // defpackage.wpw
    public void c() {
        if (this.c) {
            return;
        }
        super.c();
        l();
    }

    @Override // defpackage.wpw
    public int h() {
        return this.g;
    }

    @Override // defpackage.wpw
    public Function1 i() {
        return this.f;
    }

    @Override // defpackage.wpw
    public void k() {
        this.l++;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x007d  */
    /* JADX WARN: Code duplicated, block: B:34:0x008c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x008e A[LOOP:0: B:18:0x0039->B:35:0x008e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:39:0x0091 A[EDGE_INSN: B:39:0x0091->B:36:0x0091 BREAK  A[LOOP:0: B:18:0x0039->B:35:0x008e], SYNTHETIC] */
    @Override // defpackage.wpw
    public void l() {
        if (this.l <= 0) {
            fyq.a("no pending nested snapshots");
        }
        int i = this.l - 1;
        this.l = i;
        if (i != 0 || this.m) {
            return;
        }
        ohl ohlVarX = x();
        if (ohlVarX != null) {
            if (this.m) {
                fyq.b("Unsupported operation on a snapshot that has been applied");
            }
            B(null);
            long jG = g();
            Object[] objArr = ohlVarX.b;
            long[] jArr = ohlVarX.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i2 = 0;
                while (true) {
                    long j = jArr[i2];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i2 != length) {
                            break;
                            break;
                        }
                        i2++;
                    } else {
                        int i3 = 8 - ((~(i2 - length)) >>> 31);
                        for (int i4 = 0; i4 < i3; i4++) {
                            if ((255 & j) < 128) {
                                for (n6x n6xVarL = ((k6x) objArr[(i2 << 3) + i4]).l(); n6xVarL != null; n6xVarL = n6xVarL.b) {
                                    long j2 = n6xVarL.a;
                                    if (j2 != jG) {
                                        if (CollectionsKt.O(Long.valueOf(j2), this.j)) {
                                            ftu ftuVar = cqw.a;
                                            n6xVarL.a = 0L;
                                        }
                                    } else {
                                        ftu ftuVar2 = cqw.a;
                                        n6xVarL.a = 0L;
                                    }
                                }
                            }
                            j >>= 8;
                        }
                        if (i3 != 8) {
                            break;
                        } else if (i2 != length) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
            }
        }
        a();
    }

    @Override // defpackage.wpw
    public void m() {
        if (this.m || this.c) {
            return;
        }
        v();
    }

    @Override // defpackage.wpw
    public void n(k6x k6xVar) {
        ohl ohlVarX = x();
        if (ohlVarX == null) {
            ohl ohlVar = kuu.a;
            ohlVarX = new ohl();
            B(ohlVarX);
        }
        ohlVarX.a(k6xVar);
    }

    @Override // defpackage.wpw
    public final void p() {
        int length = this.k.length;
        for (int i = 0; i < length; i++) {
            cqw.t(this.k[i]);
        }
        o();
    }

    @Override // defpackage.wpw
    public void t(int i) {
        this.g = i;
    }

    @Override // defpackage.wpw
    public wpw u(Function1 function1) {
        gvm gvmVar;
        if (this.c) {
            fyq.a("Cannot use a disposed snapshot");
        }
        if (this.m && this.d < 0) {
            fyq.b("Unsupported operation on a disposed or applied snapshot");
        }
        long jG = g();
        A(g());
        Object obj = cqw.c;
        synchronized (obj) {
            long j = cqw.e;
            cqw.e = j + 1;
            cqw.d = cqw.d.n(j);
            gvmVar = new gvm(j, cqw.a(d(), jG + 1, j), cqw.i(function1, e(), true), this);
        }
        if (this.m || this.c) {
            return gvmVar;
        }
        long jG2 = g();
        synchronized (obj) {
            long j2 = cqw.e;
            cqw.e = j2 + 1;
            s(j2);
            cqw.d = cqw.d.n(g());
            Unit unit = Unit.a;
        }
        r(cqw.a(d(), jG2 + 1, g()));
        return gvmVar;
    }

    public final void v() {
        A(g());
        Unit unit = Unit.a;
        if (this.m || this.c) {
            return;
        }
        long jG = g();
        synchronized (cqw.c) {
            long j = cqw.e;
            cqw.e = j + 1;
            s(j);
            cqw.d = cqw.d.n(g());
        }
        r(cqw.a(d(), jG + 1, g()));
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0151 A[EDGE_INSN: B:102:0x0151->B:77:0x0151 BREAK  A[LOOP:4: B:66:0x0122->B:76:0x014e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x010d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x010f A[Catch: all -> 0x0104, LOOP:2: B:48:0x00dc->B:60:0x010f, LOOP_END, TryCatch #0 {all -> 0x0104, blocks: (B:43:0x00c0, B:45:0x00d0, B:48:0x00dc, B:50:0x00e8, B:52:0x00f2, B:54:0x00f8, B:57:0x0107, B:63:0x0118, B:66:0x0122, B:68:0x012c, B:70:0x0136, B:72:0x013c, B:73:0x0146, B:76:0x014e, B:77:0x0151, B:79:0x0155, B:81:0x015c, B:82:0x0168, B:60:0x010f), top: B:90:0x00c0 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0112  */
    /* JADX WARN: Code duplicated, block: B:75:0x014c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x014e A[Catch: all -> 0x0104, LOOP:4: B:66:0x0122->B:76:0x014e, LOOP_END, TryCatch #0 {all -> 0x0104, blocks: (B:43:0x00c0, B:45:0x00d0, B:48:0x00dc, B:50:0x00e8, B:52:0x00f2, B:54:0x00f8, B:57:0x0107, B:63:0x0118, B:66:0x0122, B:68:0x012c, B:70:0x0136, B:72:0x013c, B:73:0x0146, B:76:0x014e, B:77:0x0151, B:79:0x0155, B:81:0x015c, B:82:0x0168, B:60:0x010f), top: B:90:0x00c0 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x0116 A[EDGE_INSN: B:97:0x0116->B:62:0x0116 BREAK  A[LOOP:2: B:48:0x00dc->B:60:0x010f], SYNTHETIC] */
    public cn3 w() {
        HashMap mapM;
        List list;
        ohl ohlVar;
        long j;
        long j2;
        ohl ohlVarX = x();
        if (ohlVarX != null) {
            long j3 = cqw.j.b;
            mapM = cqw.m(j3, this, cqw.d.f(j3));
        } else {
            mapM = null;
        }
        y9a y9aVar = y9a.b;
        synchronized (cqw.c) {
            try {
                cqw.v(this);
                if (ohlVarX == null || ohlVarX.d == 0) {
                    b();
                    a1f a1fVar = cqw.j;
                    ohl ohlVar2 = a1fVar.h;
                    cqw.u(a1fVar, cqw.a);
                    if (ohlVar2 == null || !ohlVar2.h()) {
                        list = y9aVar;
                        ohlVar = null;
                    } else {
                        list = cqw.h;
                        ohlVar = ohlVar2;
                    }
                } else {
                    a1f a1fVar2 = cqw.j;
                    cn3 cn3VarZ = z(cqw.e, ohlVarX, mapM, cqw.d.f(a1fVar2.b));
                    if (!cn3VarZ.equals(ypw.q)) {
                        return cn3VarZ;
                    }
                    b();
                    ohlVar = a1fVar2.h;
                    cqw.u(a1fVar2, cqw.a);
                    B(null);
                    a1fVar2.h = null;
                    list = cqw.h;
                }
                Unit unit = Unit.a;
                this.m = true;
                if (ohlVar != null) {
                    luu luuVarY = zfj.Y(ohlVar);
                    if (!luuVarY.isEmpty()) {
                        int size = list.size();
                        for (int i = 0; i < size; i++) {
                            ((Function2) list.get(i)).invoke(luuVarY, this);
                        }
                    }
                }
                if (ohlVarX != null && ohlVarX.h()) {
                    luu luuVarY2 = zfj.Y(ohlVarX);
                    int size2 = list.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        ((Function2) list.get(i2)).invoke(luuVarY2, this);
                    }
                }
                synchronized (cqw.c) {
                    try {
                        p();
                        cqw.d();
                        if (ohlVar != null) {
                            Object[] objArr = ohlVar.b;
                            long[] jArr = ohlVar.a;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i3 = 0;
                                j = 128;
                                while (true) {
                                    long j4 = jArr[i3];
                                    j2 = 255;
                                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i3 != length) {
                                            break;
                                            break;
                                        }
                                        i3++;
                                    } else {
                                        int i4 = 8 - ((~(i3 - length)) >>> 31);
                                        for (int i5 = 0; i5 < i4; i5++) {
                                            if ((j4 & 255) < 128) {
                                                cqw.p((k6x) objArr[(i3 << 3) + i5]);
                                            }
                                            j4 >>= 8;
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
                            } else {
                                j = 128;
                                j2 = 255;
                            }
                        } else {
                            j = 128;
                            j2 = 255;
                        }
                        if (ohlVarX != null) {
                            Object[] objArr2 = ohlVarX.b;
                            long[] jArr2 = ohlVarX.a;
                            int length2 = jArr2.length - 2;
                            if (length2 >= 0) {
                                int i6 = 0;
                                while (true) {
                                    long j5 = jArr2[i6];
                                    if ((((~j5) << 7) & j5 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i6 != length2) {
                                            break;
                                            break;
                                        }
                                        i6++;
                                    } else {
                                        int i7 = 8 - ((~(i6 - length2)) >>> 31);
                                        for (int i8 = 0; i8 < i7; i8++) {
                                            if ((j5 & j2) < j) {
                                                cqw.p((k6x) objArr2[(i6 << 3) + i8]);
                                            }
                                            j5 >>= 8;
                                        }
                                        if (i7 != 8) {
                                            break;
                                        }
                                        if (i6 != length2) {
                                            break;
                                        }
                                        i6++;
                                    }
                                }
                            }
                        }
                        ArrayList arrayList = this.i;
                        if (arrayList != null) {
                            int size3 = arrayList.size();
                            for (int i9 = 0; i9 < size3; i9++) {
                                cqw.p((k6x) arrayList.get(i9));
                            }
                        }
                        this.i = null;
                        Unit unit2 = Unit.a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return ypw.q;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public ohl x() {
        return this.h;
    }

    @Override // defpackage.wpw
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public Function1 e() {
        return this.e;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0171  */
    /* JADX WARN: Code duplicated, block: B:69:0x017b  */
    /* JADX WARN: Code duplicated, block: B:78:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a9 A[LOOP:3: B:79:0x01a7->B:80:0x01a9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:84:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:88:0x018e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final cn3 z(long j, ohl ohlVar, HashMap map, bqw bqwVar) {
        ArrayList arrayList;
        ArrayList arrayListS0;
        ArrayList arrayList2;
        int size;
        int i;
        ArrayList arrayList3;
        int size2;
        int i2;
        k6x k6xVar;
        n6x n6xVar;
        bqw bqwVar2;
        Object[] objArr;
        long[] jArr;
        bqw bqwVar3;
        Object[] objArr2;
        long[] jArr2;
        int i3;
        long j2;
        ArrayList arrayList4;
        n6x n6xVarN;
        bqw bqwVarL = d().n(g()).l(this.j);
        Object[] objArr3 = ohlVar.b;
        long[] jArr3 = ohlVar.a;
        int length = jArr3.length - 2;
        if (length >= 0) {
            int i4 = 0;
            arrayList2 = null;
            arrayListS0 = null;
            while (true) {
                long j3 = jArr3[i4];
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i5 = 8 - ((~(i4 - length)) >>> 31);
                    int i6 = 0;
                    while (i6 < i5) {
                        if ((j3 & 255) < 128) {
                            objArr2 = objArr3;
                            k6x k6xVar2 = (k6x) objArr3[(i4 << 3) + i6];
                            jArr2 = jArr3;
                            n6x n6xVarL = k6xVar2.l();
                            i3 = i6;
                            ArrayList arrayList5 = arrayList2;
                            n6x n6xVarR = cqw.r(n6xVarL, j, bqwVar);
                            if (n6xVarR == null) {
                                arrayList4 = arrayListS0;
                                j2 = j3;
                            } else {
                                arrayList4 = arrayListS0;
                                j2 = j3;
                                n6x n6xVarR2 = cqw.r(n6xVarL, g(), bqwVarL);
                                if (n6xVarR2 != null && n6xVarR2.a != 1 && !n6xVarR.equals(n6xVarR2)) {
                                    bqwVar3 = bqwVarL;
                                    n6x n6xVarR3 = cqw.r(n6xVarL, g(), d());
                                    if (n6xVarR3 == null) {
                                        cqw.q();
                                        throw null;
                                    }
                                    if (map == null || (n6xVarN = (n6x) map.get(n6xVarR)) == null) {
                                        n6xVarN = k6xVar2.n(n6xVarR2, n6xVarR, n6xVarR3);
                                    }
                                    if (n6xVarN == null) {
                                        return new xpw(this);
                                    }
                                    if (!n6xVarN.equals(n6xVarR3)) {
                                        if (n6xVarN.equals(n6xVarR)) {
                                            ArrayList arrayList6 = arrayList5 == null ? new ArrayList() : arrayList5;
                                            arrayList6.add(new Pair(k6xVar2, n6xVarR.b(g())));
                                            arrayListS0 = arrayList4 == null ? new ArrayList() : arrayList4;
                                            arrayListS0.add(k6xVar2);
                                            arrayList2 = arrayList6;
                                        } else {
                                            arrayList2 = arrayList5 == null ? new ArrayList() : arrayList5;
                                            arrayList2.add(!n6xVarN.equals(n6xVarR2) ? new Pair(k6xVar2, n6xVarN) : new Pair(k6xVar2, n6xVarR2.b(g())));
                                        }
                                    }
                                    arrayListS0 = arrayList4;
                                }
                                arrayList2 = arrayList5;
                                arrayListS0 = arrayList4;
                            }
                            bqwVar3 = bqwVarL;
                            arrayList2 = arrayList5;
                            arrayListS0 = arrayList4;
                        } else {
                            bqwVar3 = bqwVarL;
                            objArr2 = objArr3;
                            jArr2 = jArr3;
                            i3 = i6;
                            j2 = j3;
                        }
                        j3 = j2 >> 8;
                        i6 = i3 + 1;
                        jArr3 = jArr2;
                        objArr3 = objArr2;
                        bqwVarL = bqwVar3;
                    }
                    bqwVar2 = bqwVarL;
                    objArr = objArr3;
                    jArr = jArr3;
                    if (i5 != 8) {
                        break;
                    }
                } else {
                    bqwVar2 = bqwVarL;
                    objArr = objArr3;
                    jArr = jArr3;
                }
                if (i4 != length) {
                    i4++;
                    jArr3 = jArr;
                    objArr3 = objArr;
                    bqwVarL = bqwVar2;
                } else {
                    arrayList = arrayList2;
                }
            }
            if (arrayList2 != null) {
                v();
                size2 = arrayList2.size();
                for (i2 = 0; i2 < size2; i2++) {
                    Pair pair = (Pair) arrayList2.get(i2);
                    k6xVar = (k6x) pair.b;
                    n6xVar = (n6x) pair.c;
                    n6xVar.a = j;
                    synchronized (cqw.c) {
                        n6xVar.b = k6xVar.l();
                        k6xVar.k(n6xVar);
                        Unit unit = Unit.a;
                    }
                }
            }
            if (arrayListS0 != null) {
                size = arrayListS0.size();
                for (i = 0; i < size; i++) {
                    ohlVar.l((k6x) arrayListS0.get(i));
                }
                arrayList3 = this.i;
                if (arrayList3 != null) {
                    arrayListS0 = CollectionsKt.s0(arrayList3, arrayListS0);
                }
                this.i = arrayListS0;
            }
            return ypw.q;
        }
        arrayList = null;
        arrayListS0 = null;
        arrayList2 = arrayList;
        if (arrayList2 != null) {
            v();
            size2 = arrayList2.size();
            while (i2 < size2) {
                Pair pair2 = (Pair) arrayList2.get(i2);
                k6xVar = (k6x) pair2.b;
                n6xVar = (n6x) pair2.c;
                n6xVar.a = j;
                synchronized (cqw.c) {
                    n6xVar.b = k6xVar.l();
                    k6xVar.k(n6xVar);
                    Unit unit2 = Unit.a;
                }
            }
        }
        if (arrayListS0 != null) {
            size = arrayListS0.size();
            while (i < size) {
                ohlVar.l((k6x) arrayListS0.get(i));
            }
            arrayList3 = this.i;
            if (arrayList3 != null) {
                arrayListS0 = CollectionsKt.s0(arrayList3, arrayListS0);
            }
            this.i = arrayListS0;
        }
        return ypw.q;
    }
}
