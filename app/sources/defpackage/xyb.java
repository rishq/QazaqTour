package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class xyb implements psy, ho8, yyj, mmc {
    public final al5 b;
    public final x93 c;
    public final x93 d;
    public final x93 e;
    public final x93 f;
    public final v2y g;
    public final v2y h;
    public final v2y i;

    public xyb(hm2 hm2Var, sfk sfkVar, v1k v1kVar, cgn cgnVar, j1k j1kVar, xi50 xi50Var, mlw mlwVar) {
        hm2Var.getClass();
        sfkVar.getClass();
        v1kVar.getClass();
        cgnVar.getClass();
        j1kVar.getClass();
        mlwVar.getClass();
        this.b = new al5();
        this.c = new x93();
        this.d = new x93();
        this.e = new x93();
        this.f = new x93();
        this.g = myh.b(new aa2(hm2Var, sfkVar, cgnVar, v1kVar, j1kVar, this, xi50Var, (byte) 1));
        this.h = myh.b(new p2a(this, mlwVar, (byte) 15));
        this.i = myh.b(new p37(this, (byte) 28));
    }

    @Override // defpackage.psy
    public final ehb a() {
        return (ehb) this.i.getValue();
    }

    @Override // defpackage.yyj
    public final void b() {
        this.e.g(g().q);
    }

    @Override // defpackage.yyj
    public final void c() {
        this.c.g(g().n);
    }

    @Override // defpackage.yyj
    public final void d() {
        this.f.g(g().r);
    }

    @Override // defpackage.psy
    public final osy e() {
        return (osy) this.h.getValue();
    }

    @Override // defpackage.yyj
    public final void f() {
        this.d.g(g().p);
    }

    public final zyj g() {
        return (zyj) this.g.getValue();
    }

    public final ucb h(Map map) {
        map.getClass();
        return new ucb(cn1.i(a().a()), map, (byte) 1);
    }

    @Override // defpackage.ho8
    public final void h6(l8i l8iVar) {
        l8iVar.getClass();
        this.c.g(g().n);
        this.d.g(g().p);
        this.e.g(g().q);
        this.f.g(g().r);
    }

    @Override // defpackage.ho8
    public final void onPause(l8i l8iVar) {
        g().a();
        this.b.d();
    }

    @Override // defpackage.ho8
    public final void onResume(l8i l8iVar) {
        l8iVar.getClass();
        g().b(this.b);
    }
}
