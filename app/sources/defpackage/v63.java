package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class v63 {
    public final ofy h;
    public final fzx i;
    public final v93 j;
    public laz k;

    public v63(ofy ofyVar, fzx fzxVar) {
        ofyVar.getClass();
        fzxVar.getClass();
        this.h = ofyVar;
        this.i = fzxVar;
        v93 v93Var = new v93();
        this.j = v93Var;
        v93Var.g(Boolean.FALSE);
    }

    public final void A(Throwable th) {
        Throwable th2;
        th.getClass();
        laz lazVar = this.k;
        if (lazVar != null) {
            th2 = th;
            tfj.k(lazVar.c(), a0t.b0(x().getTaskName()), "Sync task failed", th2, null, null, 24);
        } else {
            th2 = th;
        }
        laz lazVar2 = this.k;
        if (lazVar2 != null) {
            lazVar2.i();
        }
        this.k = null;
        this.i.f(x(), th2);
    }

    public final void B(String str) {
        str.getClass();
        this.i.g(x(), str);
    }

    public final void C(Throwable th) {
        B(tos.a.b(th.getClass()).A() + ": " + th.getMessage());
    }

    public final void v() {
        this.j.g(Boolean.TRUE);
        this.k = this.h.f(daz.d(eaz.V0, rr4.l("SyncTask.", x().getTaskName()), new ij((byte) 9)));
        y("Sync task started");
        this.i.h(x());
    }

    public final void w() {
        this.j.g(Boolean.FALSE);
        y("Sync task succeeded");
        laz lazVar = this.k;
        if (lazVar != null) {
            lazVar.i();
        }
        this.k = null;
        this.i.i(x());
    }

    public i1y x() {
        return i1y.MAP;
    }

    public final void y(String str) {
        laz lazVar = this.k;
        if (lazVar != null) {
            tfj.b(lazVar.c(), a0t.b0(x().getTaskName()), str, null, 12);
        }
    }

    public qgn z(laz lazVar) {
        return new vf3(new qoi(this, lazVar, (byte) 19), (byte) 2).n(new fm2(this, (byte) 12));
    }
}
