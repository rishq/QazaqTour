package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class qf30 extends du8 implements fm5 {
    public z2s r;
    public pw7 s;
    public final mqe t = new mqe(this, (byte) 14);
    public final of30 u;
    public final of30 v;
    public final zb10 w;
    public final of30 x;
    public final xdy y;
    public final no00 z;

    public qf30(z2s z2sVar, pw7 pw7Var) {
        this.r = z2sVar;
        this.s = pw7Var;
        of30 of30Var = new of30(this, (byte) 1);
        this.u = of30Var;
        of30 of30Var2 = new of30(this, (byte) 0);
        this.v = of30Var2;
        zb10 zb10Var = new zb10(this, (byte) 9);
        this.w = zb10Var;
        of30 of30Var3 = new of30(this, (byte) 2);
        this.x = of30Var3;
        gw7 gw7Var = z2sVar.n;
        new tdy(of30Var, of30Var2, zb10Var, gw7Var);
        xdy xdyVar = new xdy(of30Var, of30Var2, zb10Var, gw7Var);
        this.y = xdyVar;
        gw7 gw7Var2 = this.r.n;
        f820 f820Var = new f820(1, this.r, z2s.class, "canConsumePanChange", "canConsumePanChange-k-4lQ0M$zoomable_release(J)Z", 0, (byte) 10);
        new jo00(gw7Var2, f820Var, of30Var3);
        no00 no00Var = new no00(gw7Var2, f820Var, of30Var3);
        this.z = no00Var;
        c1(xdyVar);
        c1(no00Var);
    }
}
