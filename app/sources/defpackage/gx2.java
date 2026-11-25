package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class gx2 extends n7l {
    public asy p;
    public final /* synthetic */ hx2 q;

    public gx2(hx2 hx2Var) {
        this.q = hx2Var;
    }

    @Override // defpackage.n7l
    public final void U0() {
        hx2 hx2Var = this.q;
        hx2Var.c = this;
        if (hx2Var.d != null) {
            c1();
        }
    }

    @Override // defpackage.n7l
    public final void V0() {
        hx2 hx2Var = this.q;
        if (hx2Var.c == this) {
            hx2Var.c = null;
        }
        asy asyVar = this.p;
        if (asyVar != null) {
            asyVar.b();
        }
        this.p = null;
    }

    public final void c1() {
        o1 o1Var = new o1(this, this.q, (byte) 19);
        bvh bvhVarY0 = ln1.y0(this);
        int i = bvhVarY0.c;
        bjs rectManager = ((a41) evh.a(bvhVarY0)).getRectManager();
        xzi xziVar = rectManager.c;
        xziVar.getClass();
        jgl jglVar = (jgl) xziVar.e;
        asy asyVar = new asy(xziVar, i, this, o1Var);
        Object objB = jglVar.b(i);
        if (objB == null) {
            jglVar.i(i, asyVar);
            objB = asyVar;
        }
        asy asyVar2 = (asy) objB;
        if (asyVar2 != asyVar) {
            while (true) {
                asy asyVar3 = asyVar2.d;
                if (asyVar3 == null) {
                    break;
                } else {
                    asyVar2 = asyVar3;
                }
            }
            asyVar2.d = asyVar;
        }
        if (ln1.y0(this.b).h) {
            rectManager.b.t(i, true);
        }
        rectManager.e = true;
        rectManager.l();
        this.p = asyVar;
    }
}
