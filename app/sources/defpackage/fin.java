package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class fin extends xd5 implements m5e {
    public final qgn b;
    public final x3e c;

    public fin(qgn qgnVar, x3e x3eVar) {
        this.b = qgnVar;
        this.c = x3eVar;
    }

    @Override // defpackage.m5e
    public final qgn b() {
        return new din(this.b, this.c, (byte) 0);
    }

    @Override // defpackage.xd5
    public final void j(oe5 oe5Var) {
        this.b.b(new ein(oe5Var, this.c));
    }
}
