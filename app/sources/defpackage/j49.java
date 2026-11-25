package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class j49 extends n6x {
    public static final Object h = new Object();
    public long c;
    public int d;
    public ugl e;
    public Object f;
    public int g;

    public j49(long j) {
        super(j);
        ugl uglVar = ign.a;
        uglVar.getClass();
        this.e = uglVar;
        this.f = h;
    }

    @Override // defpackage.n6x
    public final void a(n6x n6xVar) {
        n6xVar.getClass();
        j49 j49Var = (j49) n6xVar;
        this.e = j49Var.e;
        this.f = j49Var.f;
        this.g = j49Var.g;
    }

    public final boolean c(k49 k49Var, wpw wpwVar) {
        boolean z;
        boolean z2;
        Object obj = cqw.c;
        synchronized (obj) {
            z = true;
            z2 = (this.c == wpwVar.g() && this.d == wpwVar.h()) ? false : true;
        }
        if (this.f == h || (z2 && this.g != d(k49Var, wpwVar))) {
            z = false;
        }
        if (!z || !z2) {
            return z;
        }
        synchronized (obj) {
            this.c = wpwVar.g();
            this.d = wpwVar.h();
            Unit unit = Unit.a;
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00d8 A[PHI: r11
  0x00d8: PHI (r11v1 int) = (r11v0 int), (r11v2 int) binds: [B:30:0x00a9, B:40:0x00d6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:44:0x00de A[Catch: all -> 0x00cc, LOOP:3: B:29:0x009c->B:44:0x00de, LOOP_END, TryCatch #0 {all -> 0x00cc, blocks: (B:12:0x0025, B:15:0x0032, B:17:0x0041, B:19:0x004f, B:21:0x0059, B:50:0x0116, B:24:0x0076, B:26:0x007a, B:29:0x009c, B:31:0x00ab, B:33:0x00b5, B:35:0x00bb, B:38:0x00cf, B:47:0x00f8, B:44:0x00de, B:46:0x00e8, B:56:0x0135, B:60:0x0145), top: B:74:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x014e A[DONT_GENERATE, LOOP:5: B:62:0x014c->B:63:0x014e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:84:0x00f8 A[EDGE_INSN: B:84:0x00f8->B:47:0x00f8 BREAK  A[LOOP:3: B:29:0x009c->B:44:0x00de], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v10, types: [j49] */
    /* JADX WARN: Type inference failed for: r13v5, types: [n6x] */
    /* JADX WARN: Type inference failed for: r13v6, types: [java.lang.Object, n6x] */
    /* JADX WARN: Type inference failed for: r18v3, types: [int] */
    /* JADX WARN: Type inference failed for: r25v0 */
    /* JADX WARN: Type inference failed for: r25v1, types: [int] */
    /* JADX WARN: Type inference failed for: r25v2 */
    /* JADX WARN: Type inference failed for: r25v3 */
    /* JADX WARN: Type inference failed for: r25v4 */
    /* JADX WARN: Type inference failed for: r25v5 */
    /* JADX WARN: Type inference failed for: r25v6 */
    /* JADX WARN: Type inference failed for: r25v7 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [int] */
    public final int d(k49 k49Var, wpw wpwVar) {
        ugl uglVar;
        int iF0;
        long[] jArr;
        int i;
        Object[] objArr;
        long[] jArr2;
        ?? r25;
        Object[] objArr2;
        long j;
        long j2;
        int i2;
        ?? r26;
        ?? G;
        synchronized (cqw.c) {
            uglVar = this.e;
        }
        int i3 = 7;
        if (uglVar.e == 0) {
            return 7;
        }
        cil cilVarA = pqw.a();
        Object[] objArr3 = cilVarA.b;
        int i4 = cilVarA.d;
        boolean z = false;
        for (int i5 = 0; i5 < i4; i5++) {
            ((l49) objArr3[i5]).start();
        }
        try {
            Object[] objArr4 = uglVar.b;
            int[] iArr = uglVar.c;
            long[] jArr3 = uglVar.a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                iF0 = 7;
                int i6 = 0;
                while (true) {
                    long j3 = jArr3[i6];
                    long j4 = -9187201950435737472L;
                    if ((((~j3) << i3) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i7 = 8;
                        int i8 = 8 - ((~(i6 - length)) >>> 31);
                        i = i3;
                        ?? r3 = z;
                        while (r3 < i8) {
                            if ((j3 & 255) < 128) {
                                ?? r18 = (i6 << 3) + r3;
                                j2 = j4;
                                k6x k6xVar = (k6x) objArr4[r18];
                                int i9 = i7;
                                if (iArr[r18] != 1) {
                                    jArr2 = jArr3;
                                    r25 = r3;
                                    objArr2 = objArr4;
                                    j = j3;
                                } else {
                                    if (k6xVar instanceof k49) {
                                        k49 k49Var2 = (k49) k6xVar;
                                        G = k49Var2.g((j49) cqw.g(k49Var2.e, wpwVar), wpwVar, z, k49Var2.c);
                                        ugl uglVar2 = G.e;
                                        Object[] objArr5 = uglVar2.b;
                                        long[] jArr4 = uglVar2.a;
                                        int length2 = jArr4.length - 2;
                                        jArr2 = jArr3;
                                        r26 = r3;
                                        objArr2 = objArr4;
                                        if (length2 >= 0) {
                                            int i10 = 0;
                                            while (true) {
                                                long j5 = jArr4[i10];
                                                j = j3;
                                                int iF1 = iF0;
                                                if ((((~j5) << i) & j5 & j2) == j2) {
                                                    iF0 = iF1;
                                                    if (i10 != length2) {
                                                        break;
                                                        break;
                                                    }
                                                    i10++;
                                                    j3 = j;
                                                    i9 = 8;
                                                } else {
                                                    int i11 = 8 - ((~(i10 - length2)) >>> 31);
                                                    for (int i12 = 0; i12 < i11; i12++) {
                                                        if ((j5 & 255) < 128) {
                                                            iF1 = (iF1 * 31) + mbj.f0((k6x) objArr5[(i10 << 3) + i12]);
                                                        }
                                                        j5 >>= i9;
                                                    }
                                                    if (i11 != i9) {
                                                        iF0 = iF1;
                                                        break;
                                                    }
                                                    iF0 = iF1;
                                                    if (i10 != length2) {
                                                        break;
                                                    }
                                                    i10++;
                                                    j3 = j;
                                                    i9 = 8;
                                                }
                                            }
                                        } else {
                                            j = j3;
                                        }
                                    } else {
                                        jArr2 = jArr3;
                                        r26 = r3;
                                        objArr2 = objArr4;
                                        j = j3;
                                        G = cqw.g(k6xVar.l(), wpwVar);
                                    }
                                    iF0 = (((iF0 * 31) + mbj.f0(G)) * 31) + Long.hashCode(G.a);
                                    r25 = r26;
                                }
                                i2 = 8;
                            } else {
                                jArr2 = jArr3;
                                r25 = r3;
                                objArr2 = objArr4;
                                j = j3;
                                j2 = j4;
                                i2 = i7;
                            }
                            j3 = j >> i2;
                            i7 = i2;
                            j4 = j2;
                            objArr4 = objArr2;
                            z = false;
                            r3 = r25 + 1;
                            jArr3 = jArr2;
                        }
                        jArr = jArr3;
                        objArr = objArr4;
                        if (i8 != i7) {
                            break;
                        }
                    } else {
                        jArr = jArr3;
                        i = i3;
                        objArr = objArr4;
                    }
                    if (i6 != length) {
                        i6++;
                        i3 = i;
                        jArr3 = jArr;
                        objArr4 = objArr;
                        z = false;
                    } else {
                        i3 = iF0;
                    }
                }
                Unit unit = Unit.a;
                return iF0;
            }
            iF0 = i3;
            Unit unit2 = Unit.a;
            return iF0;
        } finally {
            Object[] objArr6 = cilVarA.b;
            int i13 = cilVarA.d;
            for (int i14 = 0; i14 < i13; i14++) {
                ((l49) objArr6[i14]).a();
            }
        }
    }
}
