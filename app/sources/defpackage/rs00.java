package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rs00 {
    public final to6 a;
    public final qt4 b;
    public final qhx c;
    public final wcj d;

    public rs00(to6 to6Var, qt4 qt4Var, qhx qhxVar, wcj wcjVar) {
        to6Var.getClass();
        qt4Var.getClass();
        qhxVar.getClass();
        wcjVar.getClass();
        this.a = to6Var;
        this.b = qt4Var;
        this.c = qhxVar;
        this.d = wcjVar;
    }

    public final void a(mii miiVar, nt4 nt4Var, boolean z) {
        boolean z2 = nt4Var instanceof kt4;
        qhx qhxVar = this.c;
        if (z2) {
            qhxVar.a(new mhx(miiVar, ((kt4) nt4Var).a), z);
            return;
        }
        if (!(nt4Var instanceof mt4) && !(nt4Var instanceof lt4)) {
            k530.a();
        } else if (z) {
            qhxVar.a(new nhx(miiVar), true);
        }
    }

    public final void b(long j) {
        ln1.f0(this.a, null, null, new uds(this, j, null, (byte) 12), 3);
    }
}
