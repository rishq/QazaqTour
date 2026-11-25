package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class cmd {
    public final omd a;
    public final a41 b;
    public final ohl c;
    public final ohl d;
    public boolean e;

    public cmd(omd omdVar, a41 a41Var) {
        this.a = omdVar;
        this.b = a41Var;
        ohl ohlVar = kuu.a;
        this.c = new ohl();
        this.d = new ohl();
    }

    public final void a() {
        if (this.e) {
            return;
        }
        ijb ijbVar = new ijb(this);
        ygl yglVar = this.b.X1;
        if (!yglVar.e(ijbVar)) {
            yglVar.a(ijbVar);
        }
        this.e = true;
    }
}
