package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rhv extends bl20 {
    public final long c;
    public final ast d;
    public final qgn e;
    public final kqt f;
    public final ia30 g;
    public final q0b h;
    public final gif i;
    public final mgl j;
    public final al5 k;
    public final al5 l;

    public rhv(long j, ast astVar, qgn qgnVar, kqt kqtVar, ia30 ia30Var, q0b q0bVar, gif gifVar) {
        astVar.getClass();
        qgnVar.getClass();
        kqtVar.getClass();
        ia30Var.getClass();
        this.c = j;
        this.d = astVar;
        this.e = qgnVar;
        this.f = kqtVar;
        this.g = ia30Var;
        this.h = q0bVar;
        this.i = gifVar;
        this.j = new mgl(shv.c);
        al5 al5Var = new al5();
        this.k = al5Var;
        al5 al5Var2 = new al5();
        al5Var.a(al5Var2);
        this.l = al5Var2;
    }

    @Override // defpackage.bl20
    public final void A6() {
        this.k.d();
    }

    public final void B6() {
        b7s b7sVar = new b7s(new gru((byte) 28), (byte) 20);
        h5e h5eVar = cn1.f;
        g5e g5eVar = cn1.e;
        qgn qgnVar = this.e;
        qgnVar.getClass();
        vnh vnhVarD0 = ln1.D0(new phn(qgnVar, b7sVar, h5eVar, g5eVar), "SelfReviewsViewModel", null, null, new phv(this, (byte) 1), 6);
        al5 al5Var = this.k;
        al5Var.a(vnhVarD0);
        al5Var.a(ln1.E0(new chd(this.f.j, new b7s(new gru((byte) 29), (byte) 21), h5eVar, g5eVar), "SelfReviewsViewModel", new qhv((byte) 0), 6));
    }
}
