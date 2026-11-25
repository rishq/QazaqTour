package defpackage;

import android.view.KeyEvent;
import java.util.ArrayList;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class g15 extends v1 {
    public long A1;
    public boolean B1;
    public String M;
    public Function0 N;
    public boolean O;
    public final qgl P;
    public final qgl Q;
    public ssq R;
    public y1x S;
    public y1x T;
    public boolean U;
    public boolean V;
    public long W;
    public boolean X;
    public cjg Y;
    public y1x Z;
    public y1x i1;
    public boolean y1;
    public boolean z1;

    public g15(lgl lglVar, String str, String str2, Function0 function0, Function0 function1, boolean z) {
        super(lglVar, null, z, true, str2, null, function0);
        this.M = str;
        this.N = function1;
        this.O = true;
        this.P = new qgl();
        this.Q = new qgl();
        this.W = -1L;
        this.A1 = -1L;
    }

    @Override // defpackage.jjg
    public final void F0(t040 t040Var, nsq nsqVar) {
        ArrayList arrayList = (ArrayList) t040Var.c;
        m1();
        if (this.w && this.A == null) {
            nke nkeVarK = e250.K(this);
            c1(nkeVarK);
            this.A = nkeVarK;
        }
        byte b = 1;
        int i = 0;
        if (nsqVar != nsq.Main) {
            if (nsqVar != nsq.Final || this.Y == null || this.z1) {
                return;
            }
            int size = arrayList.size();
            while (i < size) {
                cjg cjgVar = (cjg) arrayList.get(i);
                if (cjgVar.i && cjgVar != this.Y) {
                    r1(true);
                    return;
                }
                i++;
            }
            return;
        }
        if (this.Y == null) {
            int size2 = arrayList.size();
            for (int i2 = 0; i2 < size2; i2++) {
                if (u8o.x((cjg) arrayList.get(i2))) {
                    cjg cjgVar2 = (cjg) arrayList.get(0);
                    cjgVar2.i = true;
                    this.Y = cjgVar2;
                    if (this.w) {
                        y1x y1xVar = this.i1;
                        Continuation continuation = null;
                        if (y1xVar != null && y1xVar.isActive()) {
                            ((zj20) yg8.u(this, lm5.t)).getClass();
                            if (cjgVar2.b - this.A1 < 40) {
                                this.B1 = true;
                                return;
                            }
                            this.y1 = true;
                            y1x y1xVar2 = this.i1;
                            if (y1xVar2 != null) {
                                y1xVar2.a(null);
                            }
                            this.i1 = null;
                        }
                        this.z1 = false;
                        k1(cjgVar2);
                        if (this.N != null) {
                            this.Z = ln1.f0(Q0(), null, null, new f15(this, continuation, b), 3);
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if (this.z1) {
            int size3 = arrayList.size();
            for (int i3 = 0; i3 < size3; i3++) {
                cjg cjgVar3 = (cjg) arrayList.get(i3);
                if (!cjgVar3.h || cjgVar3.d) {
                    int size4 = arrayList.size();
                    while (i < size4) {
                        ((cjg) arrayList.get(i)).i = true;
                        i++;
                    }
                    return;
                }
            }
            cjg cjgVar4 = (cjg) arrayList.get(0);
            cjgVar4.i = true;
            long j = cjgVar4.b;
            cjg cjgVar5 = this.Y;
            cjgVar5.getClass();
            s1(j, cjgVar5);
            return;
        }
        int size5 = arrayList.size();
        for (int i4 = 0; i4 < size5; i4++) {
            cjg cjgVar6 = (cjg) arrayList.get(i4);
            if (cjgVar6.e() || !cjgVar6.d() || cjgVar6.c()) {
                float fG = ((zj20) yg8.u(this, lm5.t)).g();
                int size6 = arrayList.size();
                for (int i5 = 0; i5 < size6; i5++) {
                    cjg cjgVar7 = (cjg) arrayList.get(i5);
                    long j2 = cjgVar7.c;
                    cjg cjgVar8 = this.Y;
                    cjgVar8.getClass();
                    boolean z = Math.abs(z1o.e(z1o.h(j2, cjgVar8.c))) > fG;
                    if (cjgVar7.i || z) {
                        r1(true);
                        return;
                    }
                }
                return;
            }
        }
        cjg cjgVar9 = (cjg) arrayList.get(0);
        cjgVar9.i = true;
        long j3 = cjgVar9.b;
        cjg cjgVar10 = this.Y;
        cjgVar10.getClass();
        s1(j3, cjgVar10);
    }

    @Override // defpackage.n7l
    public final void W0() {
        u1();
    }

    @Override // defpackage.v1
    public final void f1(miv mivVar) {
        if (this.N != null) {
            String str = this.M;
            in3 in3Var = new in3(this, (byte) 6);
            dgh[] dghVarArr = jiv.a;
            mivVar.d(vhv.c, new j7(str, in3Var));
        }
    }

    @Override // defpackage.v1, defpackage.vsq
    public final void m0() {
        super.m0();
        r1(false);
    }

    @Override // defpackage.v1
    public final void n1() {
        u1();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0025  */
    @Override // defpackage.v1
    public final boolean o1(KeyEvent keyEvent) {
        boolean z;
        long jG = ta20.G(keyEvent);
        Continuation continuation = null;
        if (this.N != null) {
            qgl qglVar = this.P;
            if (qglVar.e(jG) == null) {
                qglVar.h(jG, ln1.f0(Q0(), null, null, new f15(this, continuation, (byte) 2), 3));
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        return z;
    }

    @Override // defpackage.v1
    public final void p1(KeyEvent keyEvent) {
        long jG = ta20.G(keyEvent);
        qgl qglVar = this.P;
        boolean z = false;
        if (qglVar.e(jG) != null) {
            m7h m7hVar = (m7h) qglVar.e(jG);
            if (m7hVar != null) {
                if (m7hVar.isActive()) {
                    m7hVar.a(null);
                } else {
                    z = true;
                }
            }
            qglVar.g(jG);
        }
        if (z) {
            return;
        }
        this.x.invoke();
    }

    public final void r1(boolean z) {
        if (z) {
            this.Y = null;
            y1x y1xVar = this.Z;
            if (y1xVar != null) {
                y1xVar.a(null);
            }
            this.Z = null;
            y1x y1xVar2 = this.i1;
            if (y1xVar2 != null) {
                y1xVar2.a(null);
            }
            this.i1 = null;
            this.y1 = false;
            this.z1 = false;
            this.A1 = -1L;
            this.B1 = false;
        } else {
            this.R = null;
            y1x y1xVar3 = this.S;
            if (y1xVar3 != null) {
                y1xVar3.a(null);
            }
            this.S = null;
            y1x y1xVar4 = this.T;
            if (y1xVar4 != null) {
                y1xVar4.a(null);
            }
            this.T = null;
            this.U = false;
            this.V = false;
            this.W = -1L;
            this.X = false;
        }
        i1(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.v1, defpackage.vsq
    public final void s(msq msqVar, nsq nsqVar, long j) {
        super.s(msqVar, nsqVar, j);
        Object[] objArr = 0;
        if (nsqVar != nsq.Main) {
            if (nsqVar != nsq.Final || this.R == null || this.V) {
                return;
            }
            List list = msqVar.a;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                ssq ssqVar = (ssq) list.get(i);
                if (ssqVar.b() && ssqVar != this.R) {
                    r1(false);
                    return;
                }
            }
            return;
        }
        Continuation continuation = null;
        if (this.R == null) {
            if (sdy.f(msqVar, true, false)) {
                ssq ssqVar2 = (ssq) msqVar.a.get(0);
                ssqVar2.a();
                this.R = ssqVar2;
                if (this.w) {
                    y1x y1xVar = this.T;
                    if (y1xVar != null && y1xVar.isActive()) {
                        ((zj20) yg8.u(this, lm5.t)).getClass();
                        if (ssqVar2.b - this.W < 40) {
                            this.X = true;
                            return;
                        }
                        this.U = true;
                        y1x y1xVar2 = this.T;
                        if (y1xVar2 != null) {
                            y1xVar2.a(null);
                        }
                        this.T = null;
                    }
                    this.V = false;
                    l1(ssqVar2);
                    if (this.N != null) {
                        this.S = ln1.f0(Q0(), null, null, new f15(this, continuation, objArr == true ? 1 : 0), 3);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        boolean zN = mri.N(msqVar);
        List list2 = msqVar.a;
        if (zN && !this.V && this.w && this.N != null) {
            y1x y1xVar3 = this.S;
            if (y1xVar3 != null) {
                y1xVar3.a(null);
            }
            this.S = null;
            Function0 function0 = this.N;
            if (function0 != null) {
                function0.invoke();
            }
            if (this.O) {
                ((dfq) ((kif) yg8.u(this, lm5.l))).a(0);
            }
            this.V = true;
        }
        if (this.V) {
            int size2 = list2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                if (!a930.u((ssq) list2.get(i2))) {
                    int size3 = list2.size();
                    for (int i3 = 0; i3 < size3; i3++) {
                        ((ssq) list2.get(i3)).a();
                    }
                    return;
                }
            }
            ssq ssqVar3 = (ssq) list2.get(0);
            ssqVar3.a();
            long j2 = ssqVar3.b;
            ssq ssqVar4 = this.R;
            ssqVar4.getClass();
            t1(j2, ssqVar4);
            return;
        }
        int size4 = list2.size();
        for (int i4 = 0; i4 < size4; i4++) {
            if (!a930.t((ssq) list2.get(i4))) {
                long jH1 = h1(j);
                int size5 = list2.size();
                for (int i5 = 0; i5 < size5; i5++) {
                    ssq ssqVar5 = (ssq) list2.get(i5);
                    if (ssqVar5.b() || a930.K(ssqVar5, j, jH1)) {
                        r1(false);
                        return;
                    }
                }
                return;
            }
        }
        ssq ssqVar6 = (ssq) list2.get(0);
        ssqVar6.a();
        long j3 = ssqVar6.b;
        ssq ssqVar7 = this.R;
        ssqVar7.getClass();
        t1(j3, ssqVar7);
    }

    public final void s1(long j, cjg cjgVar) {
        if (this.w && !this.B1) {
            j1(cjgVar.c, true);
            this.A1 = j;
            if (!this.z1 && !this.y1) {
                this.x.invoke();
            }
        }
        this.Y = null;
        this.B1 = false;
        this.y1 = false;
        y1x y1xVar = this.Z;
        if (y1xVar != null) {
            y1xVar.a(null);
        }
        this.Z = null;
        this.z1 = false;
    }

    public final void t1(long j, ssq ssqVar) {
        if (this.w && !this.X) {
            j1(ssqVar.c, false);
            this.W = j;
            if (!this.V && !this.U) {
                this.x.invoke();
            }
        }
        this.R = null;
        this.X = false;
        this.U = false;
        y1x y1xVar = this.S;
        if (y1xVar != null) {
            y1xVar.a(null);
        }
        this.S = null;
        this.V = false;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x009d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x009f A[LOOP:2: B:24:0x0071->B:35:0x009f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:44:0x00a2 A[EDGE_INSN: B:44:0x00a2->B:36:0x00a2 BREAK  A[LOOP:2: B:24:0x0071->B:35:0x009f], SYNTHETIC] */
    public final void u1() {
        char c;
        long j;
        long j2;
        qgl qglVar = this.P;
        Object[] objArr = qglVar.c;
        long[] jArr = qglVar.a;
        int length = jArr.length - 2;
        char c2 = 7;
        if (length >= 0) {
            int i = 0;
            j = 128;
            while (true) {
                long j3 = jArr[i];
                j2 = 255;
                if ((((~j3) << c2) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    int i3 = 0;
                    while (i3 < i2) {
                        if ((j3 & 255) < 128) {
                            ((m7h) objArr[(i << 3) + i3]).a(null);
                        }
                        j3 >>= 8;
                        i3++;
                        c2 = c2;
                    }
                    c = c2;
                    if (i2 != 8) {
                        break;
                    }
                } else {
                    c = c2;
                }
                if (i == length) {
                    break;
                }
                i++;
                c2 = c;
            }
        } else {
            c = 7;
            j = 128;
            j2 = 255;
        }
        qglVar.a();
        qgl qglVar2 = this.Q;
        Object[] objArr2 = qglVar2.c;
        long[] jArr2 = qglVar2.a;
        int length2 = jArr2.length - 2;
        if (length2 >= 0) {
            int i4 = 0;
            while (true) {
                long j4 = jArr2[i4];
                if ((((~j4) << c) & j4 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i4 != length2) {
                        break;
                        break;
                    }
                    i4++;
                } else {
                    int i5 = 8 - ((~(i4 - length2)) >>> 31);
                    for (int i6 = 0; i6 < i5; i6++) {
                        if ((j4 & j2) < j) {
                            ((e15) objArr2[(i4 << 3) + i6]).getClass();
                            throw null;
                        }
                        j4 >>= 8;
                    }
                    if (i5 != 8) {
                        break;
                    } else if (i4 != length2) {
                        break;
                    } else {
                        i4++;
                    }
                }
            }
        }
        qglVar2.a();
    }

    @Override // defpackage.jjg
    public final void y0() {
        r1(true);
    }
}
