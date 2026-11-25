package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class p1g extends n7l implements fr00, vsq, fm5 {
    public jp9 p;
    public f81 q;
    public boolean r;

    public p1g(f81 f81Var, jp9 jp9Var) {
        this.p = jp9Var;
        this.q = f81Var;
    }

    @Override // defpackage.n7l
    public final void V0() {
        h1();
    }

    @Override // defpackage.vsq
    public final long b0() {
        if (this.p == null) {
            return l7z.a;
        }
        j39 j39Var = ln1.y0(this).z;
        int i = l7z.b;
        return b3j.F(j39Var.N(10.0f), j39Var.N(40.0f), j39Var.N(10.0f), j39Var.N(40.0f));
    }

    public final void c1() {
        f81 f81Var;
        els elsVar = new els();
        gr00.e(this, new vxr((Object) elsVar, (byte) 23));
        p1g p1gVar = (p1g) elsVar.b;
        if (p1gVar == null || (f81Var = p1gVar.q) == null) {
            f81Var = this.q;
        }
        d1(f81Var);
    }

    public void d1(qsq qsqVar) {
        rsq rsqVarF1 = f1();
        if (rsqVarF1 != null) {
            ((s31) rsqVarF1).a = qsqVar;
        }
    }

    public final void e1() {
        zks zksVar = new zks();
        zksVar.b = true;
        gr00.g(this, new op9(zksVar));
        if (zksVar.b) {
            c1();
        }
    }

    public final rsq f1() {
        return (rsq) yg8.u(this, lm5.v);
    }

    public boolean g1(int i) {
        return (i == 3 || i == 4) ? false : true;
    }

    public final void h1() {
        if (this.r) {
            this.r = false;
            if (this.o) {
                els elsVar = new els();
                gr00.e(this, new ta0(elsVar, (byte) 2));
                p1g p1gVar = (p1g) elsVar.b;
                if (p1gVar != null) {
                    p1gVar.c1();
                } else {
                    d1(null);
                }
            }
        }
    }

    public final void i1(f81 f81Var) {
        if (Intrinsics.f(this.q, f81Var)) {
            return;
        }
        this.q = f81Var;
        if (this.r) {
            e1();
        }
    }

    @Override // defpackage.vsq
    public final void m0() {
        h1();
    }

    @Override // defpackage.vsq
    public final void s(msq msqVar, nsq nsqVar, long j) {
        if (nsqVar == nsq.Main) {
            List list = msqVar.a;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (g1(((ssq) list.get(i)).i)) {
                    int i2 = msqVar.f;
                    if (i2 == 4) {
                        this.r = true;
                        e1();
                        return;
                    } else {
                        if (i2 == 5) {
                            h1();
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }

    public /* synthetic */ p1g(f81 f81Var) {
        this(f81Var, null);
    }
}
