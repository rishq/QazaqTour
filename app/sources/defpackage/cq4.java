package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class cq4 extends v1 {
    public ssq M;
    public cjg N;

    @Override // defpackage.jjg
    public final void F0(t040 t040Var, nsq nsqVar) {
        m1();
        if (this.w && this.A == null) {
            nke nkeVarK = e250.K(this);
            c1(nkeVarK);
            this.A = nkeVarK;
        }
        if (nsqVar != nsq.Main) {
            if (nsqVar != nsq.Final || this.N == null) {
                return;
            }
            List listM = t040Var.m();
            int size = listM.size();
            for (int i = 0; i < size; i++) {
                cjg cjgVar = (cjg) ((ArrayList) listM).get(i);
                if (cjgVar.e() && cjgVar != this.N) {
                    r1(true);
                    return;
                }
            }
            return;
        }
        if (this.N == null) {
            List listM2 = t040Var.m();
            int size2 = listM2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                if (u8o.x((cjg) ((ArrayList) listM2).get(i2))) {
                    cjg cjgVar2 = (cjg) ((ArrayList) t040Var.m()).get(0);
                    cjgVar2.a();
                    this.N = cjgVar2;
                    if (this.w) {
                        k1(cjgVar2);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        List listM3 = t040Var.m();
        int size3 = listM3.size();
        for (int i3 = 0; i3 < size3; i3++) {
            cjg cjgVar3 = (cjg) ((ArrayList) listM3).get(i3);
            if (cjgVar3.e() || !cjgVar3.d() || cjgVar3.c()) {
                float fG = ((zj20) yg8.u(this, lm5.t)).g();
                List listM4 = t040Var.m();
                int size4 = listM4.size();
                for (int i4 = 0; i4 < size4; i4++) {
                    cjg cjgVar4 = (cjg) ((ArrayList) listM4).get(i4);
                    long jB = cjgVar4.b();
                    cjg cjgVar5 = this.N;
                    cjgVar5.getClass();
                    boolean z = Math.abs(z1o.e(z1o.h(jB, cjgVar5.b()))) > fG;
                    if (cjgVar4.e() || z) {
                        r1(true);
                        return;
                    }
                }
                return;
            }
        }
        ((cjg) ((ArrayList) t040Var.m()).get(0)).a();
        if (this.w) {
            cjg cjgVar6 = this.N;
            cjgVar6.getClass();
            j1(cjgVar6.b(), true);
            this.x.invoke();
        }
        this.N = null;
    }

    @Override // defpackage.v1, defpackage.vsq
    public final void m0() {
        super.m0();
        r1(false);
    }

    public final void r1(boolean z) {
        if (z) {
            this.N = null;
        } else {
            this.M = null;
        }
        i1(z);
    }

    @Override // defpackage.v1, defpackage.vsq
    public final void s(msq msqVar, nsq nsqVar, long j) {
        super.s(msqVar, nsqVar, j);
        if (nsqVar != nsq.Main) {
            if (nsqVar != nsq.Final || this.M == null) {
                return;
            }
            List list = msqVar.a;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                ssq ssqVar = (ssq) list.get(i);
                if (ssqVar.b() && ssqVar != this.M) {
                    r1(false);
                    return;
                }
            }
            return;
        }
        if (this.M == null) {
            if (sdy.f(msqVar, true, false)) {
                ssq ssqVar2 = (ssq) msqVar.a.get(0);
                ssqVar2.a();
                this.M = ssqVar2;
                if (this.w) {
                    l1(ssqVar2);
                    return;
                }
                return;
            }
            return;
        }
        List list2 = msqVar.a;
        int size2 = list2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            if (!a930.t((ssq) list2.get(i2))) {
                long jH1 = h1(j);
                int size3 = list2.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    ssq ssqVar3 = (ssq) list2.get(i3);
                    if (ssqVar3.b() || a930.K(ssqVar3, j, jH1)) {
                        r1(false);
                        return;
                    }
                }
                return;
            }
        }
        ((ssq) list2.get(0)).a();
        if (this.w) {
            ssq ssqVar4 = this.M;
            ssqVar4.getClass();
            j1(ssqVar4.c, false);
            this.x.invoke();
        }
        this.M = null;
    }

    @Override // defpackage.jjg
    public final void y0() {
        r1(true);
    }
}
