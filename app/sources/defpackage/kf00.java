package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kf00 {
    public final vg00 a;
    public final xg00 b;
    public final ch00 c;
    public final ng00 d;
    public final pg00 e;
    public final rg00 f;
    public final tg00 g;
    public final yg00 h;
    public final ah00 i;
    public final qg00 j;
    public final ug00 k;
    public final bh00 l;
    public final wg00 m;
    public final og00 n;
    public final sg00 o;
    public final zg00 p;
    public final dh00 q;

    public kf00(vg00 vg00Var, xg00 xg00Var, ch00 ch00Var, ng00 ng00Var, pg00 pg00Var, rg00 rg00Var, tg00 tg00Var, yg00 yg00Var, ah00 ah00Var, qg00 qg00Var, ug00 ug00Var, bh00 bh00Var, wg00 wg00Var, og00 og00Var, sg00 sg00Var, zg00 zg00Var, dh00 dh00Var) {
        this.a = vg00Var;
        this.b = xg00Var;
        this.c = ch00Var;
        this.d = ng00Var;
        this.e = pg00Var;
        this.f = rg00Var;
        this.g = tg00Var;
        this.h = yg00Var;
        this.i = ah00Var;
        this.j = qg00Var;
        this.k = ug00Var;
        this.l = bh00Var;
        this.m = wg00Var;
        this.n = og00Var;
        this.o = sg00Var;
        this.p = zg00Var;
        this.q = dh00Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kf00)) {
            return false;
        }
        kf00 kf00Var = (kf00) obj;
        return this.a.equals(kf00Var.a) && this.b.equals(kf00Var.b) && this.c.equals(kf00Var.c) && this.d.equals(kf00Var.d) && this.e.equals(kf00Var.e) && this.f.equals(kf00Var.f) && this.g.equals(kf00Var.g) && this.h.equals(kf00Var.h) && this.i.equals(kf00Var.i) && this.j.equals(kf00Var.j) && this.k.equals(kf00Var.k) && this.l.equals(kf00Var.l) && this.m.equals(kf00Var.m) && this.n.equals(kf00Var.n) && this.o.equals(kf00Var.o) && this.p.equals(kf00Var.p) && this.q.equals(kf00Var.q);
    }

    public final int hashCode() {
        return this.q.hashCode() + ((this.p.hashCode() + ((this.o.hashCode() + ((this.n.hashCode() + ((this.m.hashCode() + ((this.l.hashCode() + ((this.k.hashCode() + ((this.j.hashCode() + ((this.i.hashCode() + ((this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "TrailRouteResource(default=" + this.a + ", defaultViewed=" + this.b + ", selected=" + this.c + ", closed=" + this.d + ", closedSelected=" + this.e + ", completed=" + this.f + ", completedSelected=" + this.g + ", saved=" + this.h + ", savedSelected=" + this.i + ", closedViewed=" + this.j + ", completedViewed=" + this.k + ", savedViewed=" + this.l + ", defaultCollapsed=" + this.m + ", closedCollapsed=" + this.n + ", completedCollapsed=" + this.o + ", savedCollapsed=" + this.p + ", viewedCollapsed=" + this.q + ")";
    }
}
