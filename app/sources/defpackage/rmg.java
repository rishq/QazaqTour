package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class rmg extends ekj {
    public rmg(smg smgVar) {
        super(smgVar);
    }

    @Override // defpackage.znk
    public final int B(int i) {
        k930 k930VarV = this.p.p.v();
        mok mokVarO = k930VarV.o();
        bvh bvhVar = (bvh) k930VarV.c;
        return mokVarO.e((w4n) bvhVar.G.e, bvhVar.m(), i);
    }

    @Override // defpackage.znk
    public final int G(int i) {
        k930 k930VarV = this.p.p.v();
        mok mokVarO = k930VarV.o();
        bvh bvhVar = (bvh) k930VarV.c;
        return mokVarO.c((w4n) bvhVar.G.e, bvhVar.m(), i);
    }

    @Override // defpackage.znk
    public final int M(int i) {
        k930 k930VarV = this.p.p.v();
        mok mokVarO = k930VarV.o();
        bvh bvhVar = (bvh) k930VarV.c;
        return mokVarO.a((w4n) bvhVar.G.e, bvhVar.m(), i);
    }

    @Override // defpackage.znk
    public final jdq S(long j) {
        n0(j);
        w4n w4nVar = this.p;
        cil cilVarA = w4nVar.p.A();
        Object[] objArr = cilVarA.b;
        int i = cilVarA.d;
        for (int i2 = 0; i2 < i; i2++) {
            jkj jkjVar = ((bvh) objArr[i2]).H.q;
            jkjVar.getClass();
            jkjVar.k = zuh.NotUsed;
        }
        bvh bvhVar = w4nVar.p;
        a1(bvhVar.x.b(this, bvhVar.m(), j));
        return this;
    }

    @Override // defpackage.ekj
    public final void X0() {
        jkj jkjVar = this.p.p.H.q;
        jkjVar.getClass();
        jkjVar.W0();
    }

    @Override // defpackage.znk
    public final int c(int i) {
        k930 k930VarV = this.p.p.v();
        mok mokVarO = k930VarV.o();
        bvh bvhVar = (bvh) k930VarV.c;
        return mokVarO.d((w4n) bvhVar.G.e, bvhVar.m(), i);
    }

    @Override // defpackage.ckj
    public final int v0(az azVar) {
        jkj jkjVar = this.p.p.H.q;
        jkjVar.getClass();
        yjj yjjVar = jkjVar.t;
        if (!jkjVar.l) {
            fvh fvhVar = jkjVar.g;
            if (fvhVar.d == xuh.LookaheadMeasuring) {
                yjjVar.f = true;
                if (yjjVar.b) {
                    fvhVar.f = true;
                    fvhVar.g = true;
                }
            } else {
                yjjVar.g = true;
            }
        }
        rmg rmgVar = jkjVar.D().U;
        if (rmgVar != null) {
            rmgVar.l = true;
        }
        jkjVar.v();
        rmg rmgVar2 = jkjVar.D().U;
        if (rmgVar2 != null) {
            rmgVar2.l = false;
        }
        Integer num = (Integer) yjjVar.i.get(azVar);
        int iIntValue = num != null ? num.intValue() : Level.ALL_INT;
        this.u.g(iIntValue, azVar);
        return iIntValue;
    }
}
