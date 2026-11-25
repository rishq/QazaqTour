package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class k49 extends l6x implements w5x {
    public final Function0 c;
    public final oqw d;
    public j49 e = new j49(cqw.h().g());

    public k49(Function0 function0, oqw oqwVar) {
        this.c = function0;
        this.d = oqwVar;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x009c A[EDGE_INSN: B:101:0x009c->B:31:0x009c BREAK  A[LOOP:1: B:16:0x0049->B:30:0x0099], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0097 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0099 A[Catch: all -> 0x0038, LOOP:1: B:16:0x0049->B:30:0x0099, LOOP_END, TryCatch #3 {all -> 0x0038, blocks: (B:8:0x0023, B:10:0x002f, B:13:0x003b, B:16:0x0049, B:18:0x0059, B:20:0x0065, B:22:0x006f, B:24:0x0087, B:26:0x008d, B:30:0x0099, B:31:0x009c), top: B:96:0x0023 }] */
    public final j49 g(j49 j49Var, wpw wpwVar, boolean z, Function0 function0) {
        j49 j49Var2;
        oqw oqwVar;
        int i;
        if (j49Var.c(this, wpwVar)) {
            if (z) {
                cil cilVarA = pqw.a();
                Object[] objArr = cilVarA.b;
                int i2 = cilVarA.d;
                for (int i3 = 0; i3 < i2; i3++) {
                    ((l49) objArr[i3]).start();
                }
                try {
                    ugl uglVar = j49Var.e;
                    mxt mxtVar = pqw.a;
                    rug rugVar = (rug) mxtVar.f();
                    if (rugVar == null) {
                        rugVar = new rug();
                        mxtVar.w(rugVar);
                    }
                    int i4 = rugVar.a;
                    Object[] objArr2 = uglVar.b;
                    int[] iArr = uglVar.c;
                    long[] jArr = uglVar.a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i5 = 0;
                        while (true) {
                            long j = jArr[i5];
                            if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                                if (i5 != length) {
                                    break;
                                    break;
                                }
                                i5++;
                            } else {
                                int i6 = 8;
                                int i7 = 8 - ((~(i5 - length)) >>> 31);
                                int i8 = 0;
                                while (i8 < i7) {
                                    if ((j & 255) < 128) {
                                        int i9 = (i5 << 3) + i8;
                                        k6x k6xVar = (k6x) objArr2[i9];
                                        i = i6;
                                        rugVar.a = i4 + iArr[i9];
                                        Function1 function1E = wpwVar.e();
                                        if (function1E != null) {
                                            function1E.invoke(k6xVar);
                                        }
                                    } else {
                                        i = i6;
                                    }
                                    j >>= i;
                                    i8++;
                                    i6 = i;
                                }
                                if (i7 != i6) {
                                    break;
                                }
                                if (i5 != length) {
                                    break;
                                }
                                i5++;
                            }
                        }
                    }
                    rugVar.a = i4;
                    Unit unit = Unit.a;
                } finally {
                    Object[] objArr3 = cilVarA.b;
                    int i10 = cilVarA.d;
                    for (int i11 = 0; i11 < i10; i11++) {
                        ((l49) objArr3[i11]).a();
                    }
                }
            }
            return j49Var;
        }
        ugl uglVar2 = new ugl();
        mxt mxtVar2 = pqw.a;
        rug rugVar2 = (rug) mxtVar2.f();
        if (rugVar2 == null) {
            rugVar2 = new rug();
            mxtVar2.w(rugVar2);
        }
        int i12 = rugVar2.a;
        cil cilVarA2 = pqw.a();
        Object[] objArr4 = cilVarA2.b;
        int i13 = cilVarA2.d;
        for (int i14 = 0; i14 < i13; i14++) {
            ((l49) objArr4[i14]).start();
        }
        try {
            rugVar2.a = i12 + 1;
            Object objD = eo1.D(new i49(this, rugVar2, uglVar2, i12, (byte) 0), function0);
            rugVar2.a = i12;
            Object[] objArr5 = cilVarA2.b;
            int i15 = cilVarA2.d;
            for (int i16 = 0; i16 < i15; i16++) {
                ((l49) objArr5[i16]).a();
            }
            Object obj = cqw.c;
            synchronized (obj) {
                try {
                    wpw wpwVarH = cqw.h();
                    Object obj2 = j49Var.f;
                    if (obj2 == j49.h || (oqwVar = this.d) == null || !oqwVar.p(objD, obj2)) {
                        j49 j49Var3 = this.e;
                        synchronized (obj) {
                            n6x n6xVarK = cqw.k(j49Var3, this);
                            n6xVarK.a(j49Var3);
                            n6xVarK.a = wpwVarH.g();
                            j49Var2 = (j49) n6xVarK;
                            j49Var2.e = uglVar2;
                            j49Var2.g = j49Var2.d(this, wpwVarH);
                            j49Var2.f = objD;
                        }
                        return j49Var2;
                    }
                    j49Var.e = uglVar2;
                    j49Var.g = j49Var.d(this, wpwVarH);
                    j49Var2 = j49Var;
                } catch (Throwable th) {
                    throw th;
                }
            }
            rug rugVar3 = (rug) pqw.a.f();
            if (rugVar3 == null || rugVar3.a != 0) {
                return j49Var2;
            }
            cqw.h().m();
            synchronized (obj) {
                wpw wpwVarH2 = cqw.h();
                j49Var2.c = wpwVarH2.g();
                j49Var2.d = wpwVarH2.h();
                Unit unit2 = Unit.a;
                return j49Var2;
            }
        } catch (Throwable th2) {
            Object[] objArr6 = cilVarA2.b;
            int i17 = cilVarA2.d;
            for (int i18 = 0; i18 < i17; i18++) {
                ((l49) objArr6[i18]).a();
            }
            throw th2;
        }
    }

    @Override // defpackage.w5x
    public final Object getValue() {
        Function1 function1E = cqw.h().e();
        if (function1E != null) {
            function1E.invoke(this);
        }
        wpw wpwVarH = cqw.h();
        return g((j49) cqw.g(this.e, wpwVarH), wpwVarH, true, this.c).f;
    }

    public final j49 h() {
        wpw wpwVarH = cqw.h();
        return g((j49) cqw.g(this.e, wpwVarH), wpwVarH, false, this.c);
    }

    @Override // defpackage.k6x
    public final void k(n6x n6xVar) {
        this.e = (j49) n6xVar;
    }

    @Override // defpackage.k6x
    public final n6x l() {
        return this.e;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DerivedState(value=");
        j49 j49Var = (j49) cqw.f(this.e);
        sb.append(j49Var.c(this, cqw.h()) ? String.valueOf(j49Var.f) : "<Not calculated>");
        sb.append(")@");
        sb.append(hashCode());
        return sb.toString();
    }
}
