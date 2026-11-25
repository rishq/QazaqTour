package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class cm5 implements g6s, vl5 {
    public final wl5 b;
    public final b1 c;
    public final AtomicReference d = new AtomicReference(null);
    public final Object e = new Object();
    public final qhl f;
    public final bkw g;
    public final nhl h;
    public final ohl i;
    public final ohl j;
    public final nhl k;
    public final eg4 l;
    public final eg4 m;
    public final nhl n;
    public nhl o;
    public boolean p;
    public g8w q;
    public asp r;
    public cm5 s;
    public int t;
    public final s0f u;
    public final i60 v;
    public final wce w;
    public byte x;
    public Function2 y;

    public cm5(wl5 wl5Var, b1 b1Var) {
        this.b = wl5Var;
        this.c = b1Var;
        qhl qhlVar = new qhl(new ohl());
        this.f = qhlVar;
        bkw bkwVar = new bkw();
        if (wl5Var.e()) {
            bkwVar.k();
        }
        if (wl5Var.g()) {
            bkwVar.l();
        }
        this.g = bkwVar;
        this.h = hzg.l();
        this.i = new ohl();
        this.j = new ohl();
        this.k = hzg.l();
        eg4 eg4Var = new eg4();
        this.l = eg4Var;
        eg4 eg4Var2 = new eg4();
        this.m = eg4Var2;
        this.n = hzg.l();
        this.o = hzg.l();
        s0f s0fVar = new s0f((Object) wl5Var, (byte) 20);
        this.u = s0fVar;
        this.v = new i60();
        wce wceVar = new wce(b1Var, wl5Var, dkw.a(bkwVar), qhlVar, eg4Var, eg4Var2, s0fVar, this);
        wl5Var.s(wceVar);
        this.w = wceVar;
        gh5 gh5Var = bb20.h;
    }

    public final void A(Function2 function2) {
        boolean zL = l();
        s();
        wl5 wl5Var = this.b;
        if (!zL) {
            this.y = function2;
            wl5Var.a(this, function2);
            return;
        }
        wce wceVar = this.w;
        wceVar.K0();
        this.y = function2;
        wl5Var.a(this, function2);
        wceVar.G();
    }

    @Override // defpackage.g6s
    public final void a() {
        this.p = true;
        this.u.q();
    }

    @Override // defpackage.g6s
    public final uzg b(f6s f6sVar, Object obj) {
        cm5 cm5Var;
        int i = f6sVar.b;
        if ((i & 2) != 0) {
            f6sVar.b = i | 4;
        }
        rce rceVar = f6sVar.c;
        if (rceVar == null || !rceVar.a()) {
            return uzg.IGNORED;
        }
        if (this.g.z(f6sVar)) {
            if (f6sVar.d == null) {
                return uzg.IGNORED;
            }
            uzg uzgVarU = u(f6sVar, rceVar, obj);
            if (uzgVarU != uzg.IGNORED) {
                this.u.q();
            }
            return uzgVarU;
        }
        synchronized (this.e) {
            cm5Var = this.s;
        }
        if (cm5Var != null) {
            wce wceVar = cm5Var.w;
            if (wceVar.a0() && wceVar.M0(f6sVar, obj)) {
                return uzg.IMMINENT;
            }
        }
        return uzg.IGNORED;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x00c5 A[LOOP:0: B:29:0x0077->B:44:0x00c5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:51:0x00c8 A[EDGE_INSN: B:51:0x00c8->B:45:0x00c8 BREAK  A[LOOP:0: B:29:0x0077->B:44:0x00c5], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    @Override // defpackage.g6s
    public final void c(Object obj) {
        f6s f6sVarQ;
        int i;
        boolean z;
        wce wceVar = this.w;
        if (wceVar.M() || (f6sVarQ = wceVar.Q()) == null) {
            return;
        }
        int i2 = f6sVarQ.b | 1;
        f6sVarQ.b = i2;
        if ((i2 & 32) == 0) {
            ugl uglVar = f6sVarQ.f;
            if (uglVar == null) {
                uglVar = new ugl();
                f6sVarQ.f = uglVar;
            }
            int i3 = f6sVarQ.e;
            int iC = uglVar.c(obj);
            if (iC < 0) {
                iC = ~iC;
                i = -1;
            } else {
                i = uglVar.c[iC];
            }
            uglVar.b[iC] = obj;
            uglVar.c[iC] = i3;
            if (i == f6sVarQ.e) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        this.u.q();
        if (z) {
            return;
        }
        if (obj instanceof l6x) {
            ((l6x) obj).e(1);
        }
        hzg.d(this.h, obj, f6sVarQ);
        if (obj instanceof k49) {
            k49 k49Var = (k49) obj;
            j49 j49VarH = k49Var.h();
            nhl nhlVar = this.k;
            hzg.R(nhlVar, obj);
            ugl uglVar2 = j49VarH.e;
            Object[] objArr = uglVar2.b;
            long[] jArr = uglVar2.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i4 = 0;
                while (true) {
                    long j = jArr[i4];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i4 != length) {
                            break;
                            break;
                        }
                        i4++;
                    } else {
                        int i5 = 8;
                        int i6 = 8 - ((~(i4 - length)) >>> 31);
                        int i7 = 0;
                        while (i7 < i6) {
                            if ((j & 255) < 128) {
                                k6x k6xVar = (k6x) objArr[(i4 << 3) + i7];
                                if (k6xVar instanceof l6x) {
                                    ((l6x) k6xVar).e(1);
                                }
                                hzg.d(nhlVar, k6xVar, obj);
                            }
                            j >>= i5;
                            i7++;
                            i5 = i5;
                        }
                        if (i6 != i5) {
                            break;
                        } else if (i4 != length) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                }
            }
            Object obj2 = j49VarH.f;
            nhl nhlVar2 = f6sVarQ.g;
            if (nhlVar2 == null) {
                nhlVar2 = new nhl();
                f6sVarQ.g = nhlVar2;
            }
            nhlVar2.l(k49Var, obj2);
        }
    }

    public final void d() {
        this.d.set(null);
        this.l.C();
        this.m.C();
        qhl qhlVar = this.f;
        if (qhlVar.isEmpty()) {
            return;
        }
        i60 i60Var = this.v;
        try {
            i60Var.n(qhlVar, this.w.T());
            i60Var.d();
        } finally {
            i60Var.a();
        }
    }

    @Override // defpackage.vl5
    public final void dispose() {
        synchronized (this.e) {
            try {
                if (this.w.a0()) {
                    fyq.b("Composition is disposed while composing. If dispose is triggered by a call in @Composable function, consider wrapping it with SideEffect block.");
                }
                if (this.x != 3) {
                    this.x = (byte) 3;
                    gh5 gh5Var = bb20.i;
                    eg4 eg4VarS = this.w.S();
                    if (eg4VarS != null) {
                        h(eg4VarS);
                    }
                    boolean zIsEmpty = this.g.isEmpty();
                    if (!zIsEmpty || !this.f.isEmpty()) {
                        i60 i60Var = this.v;
                        try {
                            i60Var.n(this.f, this.w.T());
                            if (!zIsEmpty) {
                                this.g.f(this.v);
                                this.c.g();
                                this.c.h();
                                i60Var.e();
                            }
                            i60Var.d();
                            i60Var.a();
                        } catch (Throwable th) {
                            i60Var.a();
                            throw th;
                        }
                    }
                    this.w.t();
                }
                Unit unit = Unit.a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.b.y(this);
    }

    public final void e(Object obj, boolean z) {
        Object objG = this.h.g(obj);
        if (objG == null) {
            return;
        }
        boolean z2 = objG instanceof ohl;
        ohl ohlVar = this.i;
        ohl ohlVar2 = this.j;
        nhl nhlVar = this.n;
        if (!z2) {
            f6s f6sVar = (f6s) objG;
            if (hzg.Q(nhlVar, obj, f6sVar) || f6sVar.b(obj) == uzg.IGNORED) {
                return;
            }
            if (f6sVar.g == null || z) {
                ohlVar.a(f6sVar);
                return;
            } else {
                ohlVar2.a(f6sVar);
                return;
            }
        }
        ohl ohlVar3 = (ohl) objG;
        Object[] objArr = ohlVar3.b;
        long[] jArr = ohlVar3.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        f6s f6sVar2 = (f6s) objArr[(i << 3) + i3];
                        if (!hzg.Q(nhlVar, obj, f6sVar2) && f6sVar2.b(obj) != uzg.IGNORED) {
                            if (f6sVar2.g == null || z) {
                                ohlVar.a(f6sVar2);
                            } else {
                                ohlVar2.a(f6sVar2);
                            }
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:217:0x0198 A[EDGE_INSN: B:217:0x0198->B:77:0x0198 BREAK  A[LOOP:13: B:64:0x015c->B:75:0x0190], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:74:0x018e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x0190 A[LOOP:13: B:64:0x015c->B:75:0x0190, LOOP_END] */
    public final void f(Set set, boolean z) {
        long j;
        long j2;
        long j3;
        char c;
        long[] jArr;
        long[] jArr2;
        long j4;
        boolean zC;
        long[] jArr3;
        long j5;
        long[] jArr4;
        long[] jArr5;
        long j6;
        boolean zG;
        long[] jArr6;
        long j7;
        long[] jArr7;
        long[] jArr8;
        char c2;
        long j8;
        int i;
        int i2;
        boolean z2 = set instanceof luu;
        nhl nhlVar = this.k;
        Object obj = null;
        int i3 = 8;
        if (z2) {
            ohl ohlVarD = ((luu) set).d();
            Object[] objArr = ohlVarD.b;
            long[] jArr9 = ohlVarD.a;
            int length = jArr9.length - 2;
            if (length >= 0) {
                int i4 = 0;
                j = 128;
                j2 = 255;
                while (true) {
                    long j9 = jArr9[i4];
                    char c3 = 7;
                    j3 = -9187201950435737472L;
                    if ((((~j9) << 7) & j9 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i5 = 8 - ((~(i4 - length)) >>> 31);
                        int i6 = 0;
                        while (i6 < i5) {
                            if ((j9 & 255) < 128) {
                                Object obj2 = objArr[(i4 << 3) + i6];
                                c2 = c3;
                                if (obj2 instanceof f6s) {
                                    ((f6s) obj2).b(obj);
                                    jArr8 = jArr9;
                                    j8 = j9;
                                    i = length;
                                } else {
                                    e(obj2, z);
                                    Object objG = nhlVar.g(obj2);
                                    if (objG == null) {
                                        jArr8 = jArr9;
                                        j8 = j9;
                                        i = length;
                                    } else if (objG instanceof ohl) {
                                        ohl ohlVar = (ohl) objG;
                                        Object[] objArr2 = ohlVar.b;
                                        long[] jArr10 = ohlVar.a;
                                        int length2 = jArr10.length - 2;
                                        if (length2 >= 0) {
                                            int i7 = i3;
                                            i = length;
                                            int i8 = 0;
                                            while (true) {
                                                long j10 = jArr10[i8];
                                                j8 = j9;
                                                long[] jArr11 = jArr10;
                                                if ((((~j10) << c2) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                    int i9 = 8 - ((~(i8 - length2)) >>> 31);
                                                    int i10 = 0;
                                                    while (i10 < i9) {
                                                        if ((j10 & 255) < 128) {
                                                            e((k49) objArr2[(i8 << 3) + i10], z);
                                                        }
                                                        j10 >>= i7;
                                                        i10++;
                                                        jArr9 = jArr9;
                                                    }
                                                    jArr8 = jArr9;
                                                    if (i9 != i7) {
                                                        break;
                                                    }
                                                } else {
                                                    jArr8 = jArr9;
                                                }
                                                if (i8 == length2) {
                                                    break;
                                                }
                                                i8++;
                                                jArr10 = jArr11;
                                                j9 = j8;
                                                jArr9 = jArr8;
                                                i7 = 8;
                                            }
                                        } else {
                                            jArr8 = jArr9;
                                            j8 = j9;
                                            i = length;
                                        }
                                    } else {
                                        jArr8 = jArr9;
                                        j8 = j9;
                                        i = length;
                                        e((k49) objG, z);
                                    }
                                    Unit unit = Unit.a;
                                }
                                i2 = 8;
                            } else {
                                jArr8 = jArr9;
                                c2 = c3;
                                j8 = j9;
                                i = length;
                                i2 = i3;
                            }
                            j9 = j8 >> i2;
                            i6++;
                            length = i;
                            i3 = i2;
                            c3 = c2;
                            jArr9 = jArr8;
                            obj = null;
                        }
                        jArr7 = jArr9;
                        c = c3;
                        int i11 = length;
                        if (i5 != i3) {
                            break;
                        } else {
                            length = i11;
                        }
                    } else {
                        jArr7 = jArr9;
                        c = 7;
                    }
                    if (i4 == length) {
                        break;
                    }
                    i4++;
                    jArr9 = jArr7;
                    obj = null;
                    i3 = 8;
                }
            } else {
                j = 128;
                j2 = 255;
                j3 = -9187201950435737472L;
                c = 7;
            }
        } else {
            j = 128;
            j2 = 255;
            j3 = -9187201950435737472L;
            c = 7;
            for (Object obj3 : set) {
                if (obj3 instanceof f6s) {
                    ((f6s) obj3).b(null);
                } else {
                    e(obj3, z);
                    Object objG2 = nhlVar.g(obj3);
                    if (objG2 != null) {
                        if (objG2 instanceof ohl) {
                            ohl ohlVar2 = (ohl) objG2;
                            Object[] objArr3 = ohlVar2.b;
                            long[] jArr12 = ohlVar2.a;
                            int length3 = jArr12.length - 2;
                            if (length3 >= 0) {
                                int i12 = 0;
                                while (true) {
                                    long j11 = jArr12[i12];
                                    if ((((~j11) << 7) & j11 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i12 != length3) {
                                            break;
                                            break;
                                        }
                                        i12++;
                                    } else {
                                        int i13 = 8 - ((~(i12 - length3)) >>> 31);
                                        for (int i14 = 0; i14 < i13; i14++) {
                                            if ((j11 & 255) < 128) {
                                                e((k49) objArr3[(i12 << 3) + i14], z);
                                            }
                                            j11 >>= 8;
                                        }
                                        if (i13 != 8) {
                                            break;
                                        } else if (i12 != length3) {
                                            break;
                                        } else {
                                            i12++;
                                        }
                                    }
                                }
                            }
                        } else {
                            e((k49) objG2, z);
                        }
                    }
                    Unit unit2 = Unit.a;
                }
            }
        }
        nhl nhlVar2 = this.h;
        ohl ohlVar3 = this.i;
        if (z) {
            ohl ohlVar4 = this.j;
            if (ohlVar4.h()) {
                long[] jArr13 = nhlVar2.a;
                int length4 = jArr13.length - 2;
                if (length4 >= 0) {
                    int i15 = 0;
                    while (true) {
                        long j12 = jArr13[i15];
                        if ((((~j12) << c) & j12 & j3) != j3) {
                            int i16 = 8 - ((~(i15 - length4)) >>> 31);
                            int i17 = 0;
                            while (i17 < i16) {
                                if ((j12 & j2) < j) {
                                    int i18 = (i15 << 3) + i17;
                                    Object obj4 = nhlVar2.b[i18];
                                    Object obj5 = nhlVar2.c[i18];
                                    if (obj5 instanceof ohl) {
                                        ohl ohlVar5 = (ohl) obj5;
                                        Object[] objArr4 = ohlVar5.b;
                                        long[] jArr14 = ohlVar5.a;
                                        int length5 = jArr14.length - 2;
                                        if (length5 >= 0) {
                                            j6 = j12;
                                            int i19 = 0;
                                            while (true) {
                                                long j13 = jArr14[i19];
                                                Object[] objArr5 = objArr4;
                                                long[] jArr15 = jArr14;
                                                if ((((~j13) << c) & j13 & j3) != j3) {
                                                    int i20 = 8 - ((~(i19 - length5)) >>> 31);
                                                    int i21 = 0;
                                                    while (i21 < i20) {
                                                        if ((j13 & j2) < j) {
                                                            jArr6 = jArr13;
                                                            int i22 = (i19 << 3) + i21;
                                                            j7 = j13;
                                                            f6s f6sVar = (f6s) objArr5[i22];
                                                            if (ohlVar4.c(f6sVar) || ohlVar3.c(f6sVar)) {
                                                                ohlVar5.m(i22);
                                                            }
                                                        } else {
                                                            jArr6 = jArr13;
                                                            j7 = j13;
                                                        }
                                                        j13 = j7 >> 8;
                                                        i21++;
                                                        jArr13 = jArr6;
                                                    }
                                                    jArr5 = jArr13;
                                                    if (i20 != 8) {
                                                        break;
                                                    }
                                                } else {
                                                    jArr5 = jArr13;
                                                }
                                                if (i19 == length5) {
                                                    break;
                                                }
                                                i19++;
                                                objArr4 = objArr5;
                                                jArr14 = jArr15;
                                                jArr13 = jArr5;
                                            }
                                        } else {
                                            jArr5 = jArr13;
                                            j6 = j12;
                                        }
                                        zG = ohlVar5.g();
                                    } else {
                                        jArr5 = jArr13;
                                        j6 = j12;
                                        obj5.getClass();
                                        f6s f6sVar2 = (f6s) obj5;
                                        zG = ohlVar4.c(f6sVar2) || ohlVar3.c(f6sVar2);
                                    }
                                    if (zG) {
                                        nhlVar2.k(i18);
                                    }
                                } else {
                                    jArr5 = jArr13;
                                    j6 = j12;
                                }
                                j12 = j6 >> 8;
                                i17++;
                                jArr13 = jArr5;
                            }
                            jArr4 = jArr13;
                            if (i16 != 8) {
                                break;
                            }
                        } else {
                            jArr4 = jArr13;
                        }
                        if (i15 == length4) {
                            break;
                        }
                        i15++;
                        jArr13 = jArr4;
                    }
                }
                ohlVar4.b();
                k();
                return;
            }
        }
        if (ohlVar3.h()) {
            long[] jArr16 = nhlVar2.a;
            int length6 = jArr16.length - 2;
            if (length6 >= 0) {
                int i23 = 0;
                while (true) {
                    long j14 = jArr16[i23];
                    if ((((~j14) << c) & j14 & j3) != j3) {
                        int i24 = 8 - ((~(i23 - length6)) >>> 31);
                        int i25 = 0;
                        while (i25 < i24) {
                            if ((j14 & j2) < j) {
                                int i26 = (i23 << 3) + i25;
                                Object obj6 = nhlVar2.b[i26];
                                Object obj7 = nhlVar2.c[i26];
                                if (obj7 instanceof ohl) {
                                    ohl ohlVar6 = (ohl) obj7;
                                    Object[] objArr6 = ohlVar6.b;
                                    long[] jArr17 = ohlVar6.a;
                                    int length7 = jArr17.length - 2;
                                    if (length7 >= 0) {
                                        j4 = j14;
                                        int i27 = 0;
                                        while (true) {
                                            long j15 = jArr17[i27];
                                            Object[] objArr7 = objArr6;
                                            long[] jArr18 = jArr17;
                                            if ((((~j15) << c) & j15 & j3) != j3) {
                                                int i28 = 8 - ((~(i27 - length7)) >>> 31);
                                                int i29 = 0;
                                                while (i29 < i28) {
                                                    if ((j15 & j2) < j) {
                                                        jArr3 = jArr16;
                                                        int i30 = (i27 << 3) + i29;
                                                        j5 = j15;
                                                        if (ohlVar3.c((f6s) objArr7[i30])) {
                                                            ohlVar6.m(i30);
                                                        }
                                                    } else {
                                                        jArr3 = jArr16;
                                                        j5 = j15;
                                                    }
                                                    j15 = j5 >> 8;
                                                    i29++;
                                                    jArr16 = jArr3;
                                                }
                                                jArr2 = jArr16;
                                                if (i28 != 8) {
                                                    break;
                                                }
                                            } else {
                                                jArr2 = jArr16;
                                            }
                                            if (i27 == length7) {
                                                break;
                                            }
                                            i27++;
                                            objArr6 = objArr7;
                                            jArr17 = jArr18;
                                            jArr16 = jArr2;
                                        }
                                    } else {
                                        jArr2 = jArr16;
                                        j4 = j14;
                                    }
                                    zC = ohlVar6.g();
                                } else {
                                    jArr2 = jArr16;
                                    j4 = j14;
                                    obj7.getClass();
                                    zC = ohlVar3.c((f6s) obj7);
                                }
                                if (zC) {
                                    nhlVar2.k(i26);
                                }
                            } else {
                                jArr2 = jArr16;
                                j4 = j14;
                            }
                            j14 = j4 >> 8;
                            i25++;
                            jArr16 = jArr2;
                        }
                        jArr = jArr16;
                        if (i24 != 8) {
                            break;
                        }
                    } else {
                        jArr = jArr16;
                    }
                    if (i23 == length6) {
                        break;
                    }
                    i23++;
                    jArr16 = jArr;
                }
            }
            k();
            ohlVar3.b();
        }
    }

    public final void g() {
        synchronized (this.e) {
            try {
                h(this.l);
                q();
                Unit unit = Unit.a;
            } catch (Throwable th) {
                try {
                    if (!this.f.isEmpty()) {
                        i60 i60Var = this.v;
                        try {
                            i60Var.n(this.f, this.w.T());
                            i60Var.d();
                        } finally {
                            i60Var.a();
                        }
                    }
                    throw th;
                } catch (Throwable th2) {
                    d();
                    throw th2;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:148:0x0132 A[EDGE_INSN: B:148:0x0132->B:76:0x0132 BREAK  A[LOOP:2: B:138:0x00e7->B:74:0x0129], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x0127 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x0129 A[Catch: all -> 0x0119, LOOP:2: B:138:0x00e7->B:74:0x0129, LOOP_END, TryCatch #6 {all -> 0x0119, blocks: (B:58:0x00e7, B:60:0x00f5, B:62:0x00ff, B:64:0x0105, B:66:0x0115, B:70:0x011e, B:76:0x0132, B:84:0x0156, B:87:0x0169, B:74:0x0129, B:79:0x013e, B:93:0x018d, B:95:0x019c), top: B:138:0x00e7 }] */
    public final void h(eg4 eg4Var) throws Throwable {
        eg4 eg4Var2;
        i60 i60Var;
        long[] jArr;
        eg4 eg4Var3;
        i60 i60Var2;
        long[] jArr2;
        long j;
        char c;
        long j2;
        int i;
        boolean zG;
        long j3;
        eg4 eg4Var4 = this.m;
        wce wceVar = this.w;
        am5 am5VarT = wceVar.T();
        i60 i60Var3 = this.v;
        i60Var3.n(this.f, am5VarT);
        try {
            if (eg4Var.N()) {
                try {
                    if (eg4Var4.N() && this.r == null) {
                        i60Var3.d();
                    }
                    return;
                } finally {
                    i60Var3.a();
                }
            }
            asp aspVar = this.r;
            dr1 dr1VarD = aspVar != null ? aspVar.d() : this.c;
            asp aspVar2 = this.r;
            l3j.y(dr1VarD.equals(aspVar2 != null ? aspVar2.d() : null) ? "Compose:recordChanges" : "Compose:applyChanges");
            try {
                try {
                    asp aspVar3 = this.r;
                    eg4Var.H(this.g, dr1VarD, aspVar3 != null ? aspVar3.e() : i60Var3, wceVar.T());
                    dr1VarD.h();
                    Unit unit = Unit.a;
                    l3j.F();
                    i60Var3.e();
                    i60Var3.f();
                    if (this.p) {
                        l3j.y("Compose:unobserve");
                        int i2 = 0;
                        try {
                            this.p = false;
                            nhl nhlVar = this.h;
                            long[] jArr3 = nhlVar.a;
                            int length = jArr3.length - 2;
                            if (length >= 0) {
                                int i3 = 0;
                                while (true) {
                                    long j4 = jArr3[i3];
                                    char c2 = 7;
                                    long j5 = -9187201950435737472L;
                                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i4 = 8;
                                        int i5 = 8 - ((~(i3 - length)) >>> 31);
                                        int i6 = i2;
                                        while (i6 < i5) {
                                            if ((j4 & 255) < 128) {
                                                int i7 = (i3 << 3) + i6;
                                                c = c2;
                                                Object obj = nhlVar.b[i7];
                                                Object obj2 = nhlVar.c[i7];
                                                j2 = j5;
                                                if (obj2 instanceof ohl) {
                                                    ohl ohlVar = (ohl) obj2;
                                                    Object[] objArr = ohlVar.b;
                                                    long[] jArr4 = ohlVar.a;
                                                    int i8 = i4;
                                                    int length2 = jArr4.length - 2;
                                                    eg4Var3 = eg4Var4;
                                                    i60Var2 = i60Var3;
                                                    jArr2 = jArr3;
                                                    if (length2 >= 0) {
                                                        int i9 = 0;
                                                        while (true) {
                                                            try {
                                                                long j6 = jArr4[i9];
                                                                j = j4;
                                                                if ((((~j6) << c) & j6 & j2) != j2) {
                                                                    int i10 = 8 - ((~(i9 - length2)) >>> 31);
                                                                    for (int i11 = 0; i11 < i10; i11++) {
                                                                        if ((j6 & 255) < 128) {
                                                                            j3 = j6;
                                                                            int i12 = (i9 << 3) + i11;
                                                                            if (!((f6s) objArr[i12]).a()) {
                                                                                ohlVar.m(i12);
                                                                            }
                                                                        } else {
                                                                            j3 = j6;
                                                                        }
                                                                        j6 = j3 >> i8;
                                                                    }
                                                                    if (i10 != i8) {
                                                                        break;
                                                                    }
                                                                    if (i9 != length2) {
                                                                        break;
                                                                    }
                                                                    i9++;
                                                                    j4 = j;
                                                                    i8 = 8;
                                                                } else if (i9 != length2) {
                                                                    break;
                                                                    break;
                                                                } else {
                                                                    i9++;
                                                                    j4 = j;
                                                                    i8 = 8;
                                                                }
                                                            } catch (Throwable th) {
                                                                th = th;
                                                                l3j.F();
                                                                throw th;
                                                            }
                                                        }
                                                    } else {
                                                        j = j4;
                                                    }
                                                    zG = ohlVar.g();
                                                } else {
                                                    eg4Var3 = eg4Var4;
                                                    i60Var2 = i60Var3;
                                                    jArr2 = jArr3;
                                                    j = j4;
                                                    obj2.getClass();
                                                    zG = !((f6s) obj2).a();
                                                }
                                                if (zG) {
                                                    nhlVar.k(i7);
                                                }
                                                i = 8;
                                            } else {
                                                eg4Var3 = eg4Var4;
                                                i60Var2 = i60Var3;
                                                jArr2 = jArr3;
                                                j = j4;
                                                c = c2;
                                                j2 = j5;
                                                i = i4;
                                            }
                                            j4 = j >> i;
                                            i6++;
                                            i4 = i;
                                            c2 = c;
                                            j5 = j2;
                                            eg4Var4 = eg4Var3;
                                            i60Var3 = i60Var2;
                                            jArr3 = jArr2;
                                        }
                                        eg4Var2 = eg4Var4;
                                        i60Var = i60Var3;
                                        jArr = jArr3;
                                        if (i5 != i4) {
                                            break;
                                        }
                                    } else {
                                        eg4Var2 = eg4Var4;
                                        i60Var = i60Var3;
                                        jArr = jArr3;
                                    }
                                    if (i3 == length) {
                                        break;
                                    }
                                    i3++;
                                    eg4Var4 = eg4Var2;
                                    i60Var3 = i60Var;
                                    jArr3 = jArr;
                                    i2 = 0;
                                }
                            } else {
                                eg4Var2 = eg4Var4;
                                i60Var = i60Var3;
                            }
                            k();
                            Unit unit2 = Unit.a;
                            l3j.F();
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } else {
                        eg4Var2 = eg4Var4;
                        i60Var = i60Var3;
                    }
                    try {
                        if (eg4Var2.N() && this.r == null) {
                            i60Var.d();
                        }
                        return;
                    } finally {
                        i60Var.a();
                    }
                } catch (Throwable th3) {
                    l3j.F();
                    throw th3;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
        }
        try {
            if (eg4Var4.N() && this.r == null) {
                i60Var3.d();
            }
            throw th;
        } finally {
            i60Var3.a();
        }
    }

    public final void i() {
        synchronized (this.e) {
            try {
                if (this.m.P()) {
                    h(this.m);
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                try {
                    if (!this.f.isEmpty()) {
                        i60 i60Var = this.v;
                        try {
                            i60Var.n(this.f, this.w.T());
                            i60Var.d();
                        } finally {
                            i60Var.a();
                        }
                    }
                    throw th;
                } catch (Throwable th2) {
                    d();
                    throw th2;
                }
            }
        }
    }

    public final void j() {
        synchronized (this.e) {
            try {
                this.w.k();
                if (!this.f.isEmpty()) {
                    i60 i60Var = this.v;
                    try {
                        i60Var.n(this.f, this.w.T());
                        i60Var.d();
                        i60Var.a();
                    } catch (Throwable th) {
                        i60Var.a();
                        throw th;
                    }
                }
                Unit unit = Unit.a;
            } catch (Throwable th2) {
                try {
                    if (!this.f.isEmpty()) {
                        i60 i60Var2 = this.v;
                        try {
                            i60Var2.n(this.f, this.w.T());
                            i60Var2.d();
                        } finally {
                            i60Var2.a();
                        }
                    }
                    throw th2;
                } catch (Throwable th3) {
                    d();
                    throw th3;
                }
            }
        }
    }

    public final void k() {
        long j;
        char c;
        long j2;
        long j3;
        long[] jArr;
        long[] jArr2;
        int i;
        int i2;
        long j4;
        char c2;
        long j5;
        long j6;
        int i3;
        boolean zG;
        int i4;
        int i5;
        nhl nhlVar = this.k;
        long[] jArr3 = nhlVar.a;
        int length = jArr3.length - 2;
        long j7 = 255;
        char c3 = 7;
        long j8 = -9187201950435737472L;
        int i6 = 8;
        if (length >= 0) {
            int i7 = 0;
            while (true) {
                long j9 = jArr3[i7];
                j3 = 128;
                if ((((~j9) << c3) & j9 & j8) != j8) {
                    int i8 = 8 - ((~(i7 - length)) >>> 31);
                    int i9 = 0;
                    while (i9 < i8) {
                        if ((j9 & j7) < 128) {
                            j4 = j7;
                            int i10 = (i7 << 3) + i9;
                            Object obj = nhlVar.b[i10];
                            Object obj2 = nhlVar.c[i10];
                            c2 = c3;
                            boolean z = obj2 instanceof ohl;
                            j5 = j8;
                            nhl nhlVar2 = this.h;
                            if (z) {
                                ohl ohlVar = (ohl) obj2;
                                Object[] objArr = ohlVar.b;
                                long[] jArr4 = ohlVar.a;
                                int length2 = jArr4.length - 2;
                                if (length2 >= 0) {
                                    int i11 = i6;
                                    j6 = j9;
                                    int i12 = 0;
                                    while (true) {
                                        long j10 = jArr4[i12];
                                        jArr2 = jArr3;
                                        i = length;
                                        if ((((~j10) << c2) & j10 & j5) != j5) {
                                            int i13 = 8 - ((~(i12 - length2)) >>> 31);
                                            int i14 = 0;
                                            while (i14 < i13) {
                                                if ((j10 & j4) < 128) {
                                                    i4 = i14;
                                                    int i15 = (i12 << 3) + i4;
                                                    i5 = i9;
                                                    if (!nhlVar2.c((k49) objArr[i15])) {
                                                        ohlVar.m(i15);
                                                    }
                                                } else {
                                                    i4 = i14;
                                                    i5 = i9;
                                                }
                                                j10 >>= i11;
                                                i14 = i4 + 1;
                                                i9 = i5;
                                            }
                                            i2 = i9;
                                            if (i13 != i11) {
                                                break;
                                            }
                                        } else {
                                            i2 = i9;
                                        }
                                        if (i12 == length2) {
                                            break;
                                        }
                                        i12++;
                                        jArr3 = jArr2;
                                        length = i;
                                        i9 = i2;
                                        i11 = 8;
                                    }
                                } else {
                                    jArr2 = jArr3;
                                    i = length;
                                    i2 = i9;
                                    j6 = j9;
                                }
                                zG = ohlVar.g();
                            } else {
                                jArr2 = jArr3;
                                i = length;
                                i2 = i9;
                                j6 = j9;
                                obj2.getClass();
                                zG = !nhlVar2.c((k49) obj2);
                            }
                            if (zG) {
                                nhlVar.k(i10);
                            }
                            i3 = 8;
                        } else {
                            jArr2 = jArr3;
                            i = length;
                            i2 = i9;
                            j4 = j7;
                            c2 = c3;
                            j5 = j8;
                            j6 = j9;
                            i3 = i6;
                        }
                        j9 = j6 >> i3;
                        i9 = i2 + 1;
                        i6 = i3;
                        c3 = c2;
                        j7 = j4;
                        j8 = j5;
                        jArr3 = jArr2;
                        length = i;
                    }
                    jArr = jArr3;
                    int i16 = length;
                    j = j7;
                    c = c3;
                    j2 = j8;
                    if (i8 != i6) {
                        break;
                    } else {
                        length = i16;
                    }
                } else {
                    jArr = jArr3;
                    j = j7;
                    c = c3;
                    j2 = j8;
                }
                if (i7 == length) {
                    break;
                }
                i7++;
                c3 = c;
                j7 = j;
                j8 = j2;
                jArr3 = jArr;
                i6 = 8;
            }
        } else {
            j = 255;
            c = 7;
            j2 = -9187201950435737472L;
            j3 = 128;
        }
        ohl ohlVar2 = this.j;
        if (!ohlVar2.h()) {
            return;
        }
        Object[] objArr2 = ohlVar2.b;
        long[] jArr5 = ohlVar2.a;
        int length3 = jArr5.length - 2;
        if (length3 < 0) {
            return;
        }
        int i17 = 0;
        while (true) {
            long j11 = jArr5[i17];
            if ((((~j11) << c) & j11 & j2) != j2) {
                int i18 = 8 - ((~(i17 - length3)) >>> 31);
                for (int i19 = 0; i19 < i18; i19++) {
                    if ((j11 & j) < j3) {
                        int i20 = (i17 << 3) + i19;
                        if (((f6s) objArr2[i20]).g == null) {
                            ohlVar2.m(i20);
                        }
                    }
                    j11 >>= 8;
                }
                if (i18 != 8) {
                    return;
                }
            }
            if (i17 == length3) {
                return;
            } else {
                i17++;
            }
        }
    }

    public final boolean l() {
        boolean z;
        synchronized (this.e) {
            z = true;
            if (this.x != 1) {
                z = false;
            }
            if (z) {
                this.x = (byte) 0;
            }
        }
        return z;
    }

    public final void m(Function2 function2) {
        try {
            synchronized (this.e) {
                p();
                nhl nhlVar = this.o;
                this.o = hzg.l();
                try {
                    this.w.m(nhlVar, function2, this.q);
                    Unit unit = Unit.a;
                } catch (Throwable th) {
                    this.o = nhlVar;
                    throw th;
                }
            }
        } catch (Throwable th2) {
            try {
                if (!this.f.isEmpty()) {
                    i60 i60Var = this.v;
                    try {
                        i60Var.n(this.f, this.w.T());
                        i60Var.d();
                    } finally {
                        i60Var.a();
                    }
                }
                throw th2;
            } catch (Throwable th3) {
                d();
                throw th3;
            }
        }
    }

    public final asp n(boolean z, Function2 function2) {
        if (this.r != null) {
            fyq.b("A pausable composition is in progress");
        }
        asp aspVar = new asp(this, this.b, this.w, this.f, function2, z, this.c, this.e);
        this.r = aspVar;
        return aspVar;
    }

    public final void o() {
        synchronized (this.e) {
            try {
                if (this.r != null) {
                    fyq.b("Deactivate is not supported while pausable composition is in progress");
                }
                boolean zIsEmpty = this.g.isEmpty();
                if (!zIsEmpty || !this.f.isEmpty()) {
                    l3j.y("Compose:deactivate");
                    try {
                        i60 i60Var = this.v;
                        try {
                            i60Var.n(this.f, this.w.T());
                            if (!zIsEmpty) {
                                this.g.n(this.v);
                                this.c.h();
                                i60Var.e();
                            }
                            i60Var.d();
                            i60Var.a();
                            Unit unit = Unit.a;
                            l3j.F();
                        } catch (Throwable th) {
                            i60Var.a();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        l3j.F();
                        throw th2;
                    }
                }
                this.h.a();
                this.k.a();
                this.o.a();
                this.l.C();
                this.m.C();
                this.w.s();
                this.x = (byte) 1;
                Unit unit2 = Unit.a;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final void p() {
        Object obj = o41.b;
        AtomicReference atomicReference = this.d;
        Object andSet = atomicReference.getAndSet(obj);
        if (andSet != null) {
            if (andSet.equals(obj)) {
                wk5.b("pending composition has not been applied");
                lr6.f();
                return;
            }
            if (andSet instanceof Set) {
                f((Set) andSet, true);
                return;
            }
            if (!(andSet instanceof Object[])) {
                wk5.b("corrupt pendingModifications drain: " + atomicReference);
                lr6.f();
                return;
            }
            for (Set set : (Set[]) andSet) {
                f(set, true);
            }
        }
    }

    public final void q() {
        AtomicReference atomicReference = this.d;
        Object andSet = atomicReference.getAndSet(null);
        if (Intrinsics.f(andSet, o41.b)) {
            return;
        }
        if (andSet instanceof Set) {
            f((Set) andSet, false);
            return;
        }
        if (andSet instanceof Object[]) {
            for (Set set : (Set[]) andSet) {
                f(set, false);
            }
            return;
        }
        if (andSet == null) {
            if (this.r == null) {
                wk5.a("calling recordModificationsOf and applyChanges concurrently is not supported");
            }
        } else {
            wk5.b("corrupt pendingModifications drain: " + atomicReference);
            lr6.f();
        }
    }

    public final void r() {
        jaa jaaVar = jaa.b;
        AtomicReference atomicReference = this.d;
        Object andSet = atomicReference.getAndSet(jaaVar);
        if (Intrinsics.f(andSet, o41.b) || andSet == null) {
            return;
        }
        if (andSet instanceof Set) {
            f((Set) andSet, false);
            return;
        }
        if (!(andSet instanceof Object[])) {
            wk5.b("corrupt pendingModifications drain: " + atomicReference);
            lr6.f();
            return;
        }
        for (Set set : (Set[]) andSet) {
            f(set, false);
        }
    }

    public final void s() {
        String str;
        byte b = this.x;
        if (b != 0) {
            if (b == 1) {
                str = "The composition should be activated before setting content.";
            } else if (b != 2) {
                str = b != 3 ? "" : "The composition is disposed";
            } else {
                str = "A previous pausable composition for this composition was cancelled. This composition must be disposed.";
            }
            fyq.b(str);
        }
        if (this.r == null) {
            return;
        }
        fyq.b("A pausable composition is in progress");
    }

    public final void t(ArrayList arrayList) {
        qhl qhlVar = this.f;
        wce wceVar = this.w;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (!((ecl) ((Pair) arrayList.get(i)).b).b().equals(this)) {
                wk5.a("Check failed");
                break;
            }
        }
        try {
            wceVar.Y(arrayList);
            Unit unit = Unit.a;
        } catch (Throwable th) {
            try {
                if (!qhlVar.isEmpty()) {
                    i60 i60Var = this.v;
                    try {
                        i60Var.n(qhlVar, wceVar.T());
                        i60Var.d();
                    } finally {
                        i60Var.a();
                    }
                }
                throw th;
            } catch (Throwable th2) {
                d();
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00a6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00a8 A[Catch: all -> 0x001e, LOOP:0: B:37:0x0067->B:51:0x00a8, LOOP_END, TryCatch #0 {all -> 0x001e, blocks: (B:4:0x000b, B:6:0x0010, B:14:0x0023, B:16:0x002b, B:21:0x0036, B:25:0x003c, B:26:0x0045, B:29:0x004b, B:30:0x0051, B:32:0x0057, B:34:0x005b, B:37:0x0067, B:39:0x0077, B:41:0x0083, B:43:0x008d, B:47:0x009c, B:51:0x00a8, B:52:0x00ab, B:55:0x00b0), top: B:68:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00b0 A[Catch: all -> 0x001e, EDGE_INSN: B:55:0x00b0->B:56:0x00b5 BREAK  A[LOOP:0: B:37:0x0067->B:51:0x00a8], TRY_LEAVE, TryCatch #0 {all -> 0x001e, blocks: (B:4:0x000b, B:6:0x0010, B:14:0x0023, B:16:0x002b, B:21:0x0036, B:25:0x003c, B:26:0x0045, B:29:0x004b, B:30:0x0051, B:32:0x0057, B:34:0x005b, B:37:0x0067, B:39:0x0077, B:41:0x0083, B:43:0x008d, B:47:0x009c, B:51:0x00a8, B:52:0x00ab, B:55:0x00b0), top: B:68:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:71:0x00b0 A[SYNTHETIC] */
    public final uzg u(f6s f6sVar, s01 s01Var, Object obj) {
        synchronized (this.e) {
            try {
                cm5 cm5Var = this.s;
                cm5 cm5Var2 = null;
                if (cm5Var != null) {
                    if (!this.g.t(this.t, s01Var)) {
                        cm5Var = null;
                    }
                    cm5Var2 = cm5Var;
                }
                if (cm5Var2 == null) {
                    wce wceVar = this.w;
                    if (!(wceVar.a0() && wceVar.M0(f6sVar, obj))) {
                        if (obj != null) {
                            boolean z = obj instanceof k49;
                            nhl nhlVar = this.o;
                            if (z) {
                                Object objG = nhlVar.g(f6sVar);
                                if (objG != null) {
                                    if (!(objG instanceof ohl)) {
                                        if (objG != s2l.s) {
                                            hzg.d(this.o, f6sVar, obj);
                                            break;
                                        }
                                    } else {
                                        ohl ohlVar = (ohl) objG;
                                        Object[] objArr = ohlVar.b;
                                        long[] jArr = ohlVar.a;
                                        int length = jArr.length - 2;
                                        if (length < 0) {
                                            hzg.d(this.o, f6sVar, obj);
                                            break;
                                        }
                                        int i = 0;
                                        loop0: while (true) {
                                            long j = jArr[i];
                                            if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                                                if (i == length) {
                                                    hzg.d(this.o, f6sVar, obj);
                                                    break;
                                                }
                                                i++;
                                            } else {
                                                int i2 = 8;
                                                int i3 = 8 - ((~(i - length)) >>> 31);
                                                int i4 = 0;
                                                while (i4 < i3) {
                                                    if ((j & 255) < 128 && objArr[(i << 3) + i4] == s2l.s) {
                                                        break loop0;
                                                    }
                                                    j >>= i2;
                                                    i4++;
                                                    i2 = i2;
                                                }
                                                if (i3 == i2) {
                                                    if (i == length) {
                                                        i++;
                                                    }
                                                }
                                                hzg.d(this.o, f6sVar, obj);
                                                break;
                                            }
                                        }
                                    }
                                } else {
                                    hzg.d(this.o, f6sVar, obj);
                                    break;
                                }
                            } else {
                                nhlVar.l(f6sVar, s2l.s);
                            }
                        } else {
                            this.o.l(f6sVar, s2l.s);
                        }
                    } else {
                        return uzg.IMMINENT;
                    }
                }
                if (cm5Var2 != null) {
                    return cm5Var2.u(f6sVar, s01Var, obj);
                }
                this.b.n(this);
                return this.w.a0() ? uzg.DEFERRED : uzg.SCHEDULED;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void v(Object obj) {
        Object objG = this.h.g(obj);
        if (objG == null) {
            return;
        }
        boolean z = objG instanceof ohl;
        nhl nhlVar = this.n;
        if (!z) {
            f6s f6sVar = (f6s) objG;
            if (f6sVar.b(obj) == uzg.IMMINENT) {
                hzg.d(nhlVar, obj, f6sVar);
                return;
            }
            return;
        }
        ohl ohlVar = (ohl) objG;
        Object[] objArr = ohlVar.b;
        long[] jArr = ohlVar.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        f6s f6sVar2 = (f6s) objArr[(i << 3) + i3];
                        if (f6sVar2.b(obj) == uzg.IMMINENT) {
                            hzg.d(nhlVar, obj, f6sVar2);
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x005d A[LOOP:0: B:7:0x001e->B:21:0x005d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x007d A[SYNTHETIC] */
    public final boolean w(Set set) {
        boolean z = set instanceof luu;
        nhl nhlVar = this.k;
        nhl nhlVar2 = this.h;
        if (z) {
            ohl ohlVarD = ((luu) set).d();
            Object[] objArr = ohlVarD.b;
            long[] jArr = ohlVarD.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                loop0: while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                Object obj = objArr[(i << 3) + i3];
                                if (nhlVar2.c(obj) || nhlVar.c(obj)) {
                                    break loop0;
                                }
                            }
                            j >>= 8;
                        }
                        if (i2 == 8) {
                            if (i != length) {
                                i++;
                            }
                        }
                    } else if (i != length) {
                        i++;
                    }
                }
                return true;
            }
        } else {
            for (Object obj2 : set) {
                if (nhlVar2.c(obj2) || nhlVar.c(obj2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean x() {
        synchronized (this.e) {
            asp aspVar = this.r;
            if (aspVar != null && !aspVar.g()) {
                aspVar.i();
                aspVar.d().P();
                return false;
            }
            p();
            try {
                nhl nhlVar = this.o;
                this.o = hzg.l();
                try {
                    boolean zG0 = this.w.g0(nhlVar, this.q);
                    if (!zG0) {
                        q();
                    }
                    return zG0;
                } catch (Throwable th) {
                    this.o = nhlVar;
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    if (!this.f.isEmpty()) {
                        i60 i60Var = this.v;
                        try {
                            i60Var.n(this.f, this.w.T());
                            i60Var.d();
                        } finally {
                            i60Var.a();
                        }
                    }
                    throw th2;
                } catch (Throwable th3) {
                    d();
                    throw th3;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void y(luu luuVar) {
        Object obj;
        while (true) {
            Object obj2 = this.d.get();
            if (obj2 == null || obj2.equals(o41.b)) {
                obj = luuVar;
            } else if (obj2 instanceof Set) {
                obj = new Set[]{obj2, luuVar};
            } else {
                if (!(obj2 instanceof Object[])) {
                    bwm.v(this.d, "corrupt pendingModifications: ");
                    return;
                }
                Set[] setArr = (Set[]) obj2;
                int length = setArr.length;
                Object[] objArrCopyOf = Arrays.copyOf(setArr, length + 1);
                objArrCopyOf[length] = luuVar;
                obj = objArrCopyOf;
            }
            AtomicReference atomicReference = this.d;
            do {
                if (atomicReference.compareAndSet(obj2, obj)) {
                    if (obj2 == null) {
                        synchronized (this.e) {
                            q();
                            Unit unit = Unit.a;
                        }
                        return;
                    }
                    return;
                }
            } while (atomicReference.get() == obj2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0057 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x0059 A[Catch: all -> 0x004f, LOOP:0: B:11:0x001f->B:23:0x0059, LOOP_END, TryCatch #0 {all -> 0x004f, blocks: (B:4:0x0003, B:6:0x000e, B:8:0x0012, B:11:0x001f, B:13:0x002f, B:15:0x003b, B:17:0x0044, B:20:0x0051, B:23:0x0059, B:24:0x005c, B:25:0x0061), top: B:30:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0061 A[EDGE_INSN: B:33:0x0061->B:25:0x0061 BREAK  A[LOOP:0: B:11:0x001f->B:23:0x0059], SYNTHETIC] */
    public final void z(Object obj) {
        synchronized (this.e) {
            try {
                v(obj);
                Object objG = this.k.g(obj);
                if (objG != null) {
                    if (objG instanceof ohl) {
                        ohl ohlVar = (ohl) objG;
                        Object[] objArr = ohlVar.b;
                        long[] jArr = ohlVar.a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i = 0;
                            while (true) {
                                long j = jArr[i];
                                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                                    if (i != length) {
                                        break;
                                        break;
                                    }
                                    i++;
                                } else {
                                    int i2 = 8 - ((~(i - length)) >>> 31);
                                    for (int i3 = 0; i3 < i2; i3++) {
                                        if ((255 & j) < 128) {
                                            v((k49) objArr[(i << 3) + i3]);
                                        }
                                        j >>= 8;
                                    }
                                    if (i2 != 8) {
                                        break;
                                    } else if (i != length) {
                                        break;
                                    } else {
                                        i++;
                                    }
                                }
                            }
                        }
                    } else {
                        v((k49) objG);
                    }
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
