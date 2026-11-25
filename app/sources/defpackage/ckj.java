package defpackage;

import androidx.compose.ui.node.Owner;
import ch.qos.logback.classic.Level;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class ckj extends jdq implements obl, ook {
    public zjj g;
    public Function1 h;
    public ldq i;
    public boolean j;
    public boolean k;
    public boolean l;
    public final dkj m = new dkj(this, 0);
    public uy2 n;
    public nhl o;

    public static void U0(w4n w4nVar) {
        fz fzVarA;
        w4n w4nVar2 = w4nVar.q;
        bvh bvhVar = w4nVar.p;
        if (!Intrinsics.f(w4nVar2 != null ? w4nVar2.p : null, bvhVar)) {
            bvhVar.H.p.a().g();
            return;
        }
        gz gzVarD = bvhVar.H.p.d();
        if (gzVarD == null || (fzVarA = ((lok) gzVarD).a()) == null) {
            return;
        }
        fzVarA.g();
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0050 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0052 A[LOOP:0: B:11:0x001b->B:21:0x0052, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:48:0x0055 A[EDGE_INSN: B:48:0x0055->B:22:0x0055 BREAK  A[LOOP:0: B:11:0x001b->B:21:0x0052], SYNTHETIC] */
    public final void A0(nok nokVar) {
        long j;
        long j2;
        nhl nhlVar = this.o;
        if (this.l) {
            return;
        }
        Function1 function1C = nokVar.c();
        if (function1C != null) {
            boolean z = this.h != function1C;
            if (z || !T0().a()) {
                j = 0;
                j2 = 9223372034707292159L;
            } else {
                guh guhVarK0 = K0();
                long jP = szr.P(guhVarK0.O(0L));
                long jG = guhVarK0.g();
                j2 = jP;
                j = jG;
                z = (mug.b(jP, T0().c()) && uug.a(jG, T0().d())) ? false : true;
            }
            if (z) {
                ldq ldqVar = this.i;
                if (ldqVar != null) {
                    ldqVar.a(nokVar);
                } else {
                    ldqVar = new ldq(nokVar, this);
                    this.i = ldqVar;
                }
                y0(ldqVar, j2, j);
                this.h = nokVar.c();
                return;
            }
            return;
        }
        if (nhlVar != null) {
            Object[] objArr = nhlVar.c;
            long[] jArr = nhlVar.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    long j3 = jArr[i];
                    if ((((~j3) << 7) & j3 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i != length) {
                            break;
                            break;
                        }
                        i++;
                    } else {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j3) < 128) {
                                V0((ohl) objArr[(i << 3) + i3]);
                            }
                            j3 >>= 8;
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
            nhlVar.a();
        }
    }

    @Override // defpackage.ook
    public final nok D0(int i, int i2, Map map, Function1 function1, Function1 function2) {
        if ((i & (-16777216)) != 0 || ((-16777216) & i2) != 0) {
            gmg.b("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new bkj(i, i2, map, function1, function2, this);
    }

    public abstract ckj F0();

    @Override // defpackage.azg
    public boolean H() {
        return false;
    }

    public abstract guh K0();

    public abstract boolean M0();

    public abstract bvh N0();

    public abstract nok Q0();

    public abstract ckj R0();

    public abstract long S0();

    public final zjj T0() {
        zjj zjjVar = this.g;
        if (zjjVar != null) {
            return zjjVar;
        }
        zjj zjjVar2 = new zjj(this);
        this.g = zjjVar2;
        return zjjVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void V0(ohl ohlVar) {
        bvh bvhVar;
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
                    if ((255 & j) < 128 && (bvhVar = (bvh) ((wv20) objArr[(i << 3) + i3]).get()) != null) {
                        if (H()) {
                            bvhVar.U(false);
                        } else {
                            bvhVar.W(false);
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

    public abstract void W0();

    @Override // defpackage.jdq
    public final int Z(az azVar) {
        int iV0;
        if (!M0() || (iV0 = v0(azVar)) == Integer.MIN_VALUE) {
            return Level.ALL_INT;
        }
        boolean z = azVar instanceof vf20;
        long j = this.f;
        return iV0 + ((int) (z ? j >> 32 : 4294967295L & j));
    }

    @Override // defpackage.obl
    public final void s(boolean z) {
        ckj ckjVarR0 = R0();
        bvh bvhVarN0 = ckjVarR0 != null ? ckjVarR0.N0() : null;
        if (Intrinsics.f(bvhVarN0, N0())) {
            this.j = z;
            return;
        }
        if ((bvhVarN0 != null ? bvhVarN0.H.d : null) != xuh.LayingOut) {
            if ((bvhVarN0 != null ? bvhVarN0.H.d : null) != xuh.LookaheadLayingOut) {
                return;
            }
        }
        this.j = z;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0108  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void s0(bvh bvhVar, s0g s0gVar) {
        char c;
        long j;
        long j2;
        long j3;
        long[] jArr;
        long[] jArr2;
        long j4;
        int i;
        char c2;
        long j5;
        long j6;
        int i2;
        int i3;
        int i4;
        nhl nhlVar = this.o;
        char c3 = 7;
        long j7 = -9187201950435737472L;
        int i5 = 8;
        if (nhlVar != null) {
            Object[] objArr = nhlVar.c;
            long[] jArr3 = nhlVar.a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i6 = 0;
                long j8 = 128;
                while (true) {
                    long j9 = jArr3[i6];
                    j2 = 255;
                    if ((((~j9) << c3) & j9 & j7) != j7) {
                        int i7 = 8 - ((~(i6 - length)) >>> 31);
                        int i8 = 0;
                        while (i8 < i7) {
                            if ((j9 & 255) < j8) {
                                c2 = c3;
                                ohl ohlVar = (ohl) objArr[(i6 << 3) + i8];
                                j5 = j7;
                                Object[] objArr2 = ohlVar.b;
                                long[] jArr4 = ohlVar.a;
                                int length2 = jArr4.length - 2;
                                if (length2 >= 0) {
                                    j6 = j8;
                                    int i9 = 0;
                                    int i10 = i5;
                                    while (true) {
                                        int i11 = length2;
                                        long j10 = jArr4[i9];
                                        jArr2 = jArr3;
                                        j4 = j9;
                                        if ((((~j10) << c2) & j10 & j5) != j5) {
                                            int i12 = 8 - ((~(i9 - i11)) >>> 31);
                                            int i13 = 0;
                                            while (i13 < i12) {
                                                if ((j10 & 255) < j6) {
                                                    int i14 = (i9 << 3) + i13;
                                                    bvh bvhVar2 = (bvh) ((wv20) objArr2[i14]).get();
                                                    i3 = i13;
                                                    if (bvhVar2 != null) {
                                                        boolean zI = bvhVar2.I();
                                                        i4 = i8;
                                                        if (zI) {
                                                        }
                                                    } else {
                                                        i4 = i8;
                                                    }
                                                    ohlVar.m(i14);
                                                } else {
                                                    i3 = i13;
                                                    i4 = i8;
                                                }
                                                j10 >>= i10;
                                                i13 = i3 + 1;
                                                i8 = i4;
                                            }
                                            i = i8;
                                            if (i12 != i10) {
                                                break;
                                            }
                                        } else {
                                            i = i8;
                                        }
                                        length2 = i11;
                                        if (i9 == length2) {
                                            break;
                                        }
                                        i9++;
                                        jArr3 = jArr2;
                                        j9 = j4;
                                        i8 = i;
                                        i10 = 8;
                                    }
                                } else {
                                    jArr2 = jArr3;
                                    j4 = j9;
                                    i = i8;
                                    j6 = j8;
                                }
                                i2 = 8;
                            } else {
                                jArr2 = jArr3;
                                j4 = j9;
                                i = i8;
                                c2 = c3;
                                j5 = j7;
                                j6 = j8;
                                i2 = i5;
                            }
                            i5 = i2;
                            j9 = j4 >> i2;
                            c3 = c2;
                            j7 = j5;
                            j8 = j6;
                            i8 = i + 1;
                            jArr3 = jArr2;
                        }
                        jArr = jArr3;
                        c = c3;
                        j = j7;
                        j3 = j8;
                        if (i7 != i5) {
                            break;
                        }
                    } else {
                        jArr = jArr3;
                        c = c3;
                        j = j7;
                        j3 = j8;
                    }
                    if (i6 == length) {
                        break;
                    }
                    i6++;
                    c3 = c;
                    j7 = j;
                    j8 = j3;
                    jArr3 = jArr;
                    i5 = 8;
                }
            } else {
                c = 7;
                j = -9187201950435737472L;
                j2 = 255;
                j3 = 128;
            }
        } else {
            c = 7;
            j = -9187201950435737472L;
            j2 = 255;
            j3 = 128;
        }
        nhl nhlVar2 = this.o;
        if (nhlVar2 != null) {
            long[] jArr5 = nhlVar2.a;
            int length3 = jArr5.length - 2;
            if (length3 >= 0) {
                int i15 = 0;
                while (true) {
                    long j11 = jArr5[i15];
                    if ((((~j11) << c) & j11 & j) != j) {
                        int i16 = 8 - ((~(i15 - length3)) >>> 31);
                        for (int i17 = 0; i17 < i16; i17++) {
                            if ((j11 & j2) < j3) {
                                int i18 = (i15 << 3) + i17;
                                if (((ohl) nhlVar2.c[i18]).g()) {
                                    nhlVar2.k(i18);
                                }
                            }
                            j11 >>= 8;
                        }
                        if (i16 != 8) {
                            break;
                        }
                    }
                    if (i15 == length3) {
                        break;
                    } else {
                        i15++;
                    }
                }
            }
        }
        nhl nhlVar3 = this.o;
        if (nhlVar3 == null) {
            nhlVar3 = new nhl();
            this.o = nhlVar3;
        }
        Object objG = nhlVar3.g(s0gVar);
        if (objG == null) {
            objG = new ohl();
            nhlVar3.l(s0gVar, objG);
        }
        ((ohl) objG).k(new wv20(bvhVar));
    }

    public abstract int v0(az azVar);

    public final void y0(ldq ldqVar, long j, long j2) {
        cro snapshotObserver;
        nhl nhlVar = this.o;
        uy2 uy2Var = this.n;
        if (uy2Var == null) {
            uy2Var = new uy2((byte) 5);
            this.n = uy2Var;
        }
        Owner owner = N0().o;
        if (owner != null && (snapshotObserver = ((a41) owner).getSnapshotObserver()) != null) {
            snapshotObserver.a.d(ldqVar, zoa.E, new akj(this, j, j2, ldqVar));
        }
        uy2Var.i(H(), this, nhlVar);
    }
}
