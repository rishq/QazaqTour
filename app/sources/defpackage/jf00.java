package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jf00 {
    public final dg00 a;
    public final gg00 b;
    public final ig00 c;
    public final zf00 d;
    public final bg00 e;
    public final vf00 f;
    public final xf00 g;
    public final kg00 h;
    public final fg00 i;
    public final yf00 j;
    public final cg00 k;
    public final jg00 l;
    public final eg00 m;
    public final wf00 n;
    public final ag00 o;
    public final hg00 p;
    public final lg00 q;
    public final List r;

    public jf00(dg00 dg00Var, gg00 gg00Var, ig00 ig00Var, zf00 zf00Var, bg00 bg00Var, vf00 vf00Var, xf00 xf00Var, kg00 kg00Var, fg00 fg00Var, yf00 yf00Var, cg00 cg00Var, jg00 jg00Var, eg00 eg00Var, wf00 wf00Var, ag00 ag00Var, hg00 hg00Var, lg00 lg00Var, List list) {
        list.getClass();
        this.a = dg00Var;
        this.b = gg00Var;
        this.c = ig00Var;
        this.d = zf00Var;
        this.e = bg00Var;
        this.f = vf00Var;
        this.g = xf00Var;
        this.h = kg00Var;
        this.i = fg00Var;
        this.j = yf00Var;
        this.k = cg00Var;
        this.l = jg00Var;
        this.m = eg00Var;
        this.n = wf00Var;
        this.o = ag00Var;
        this.p = hg00Var;
        this.q = lg00Var;
        this.r = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jf00)) {
            return false;
        }
        jf00 jf00Var = (jf00) obj;
        return this.a.equals(jf00Var.a) && this.b.equals(jf00Var.b) && this.c.equals(jf00Var.c) && this.d.equals(jf00Var.d) && this.e.equals(jf00Var.e) && this.f.equals(jf00Var.f) && this.g.equals(jf00Var.g) && this.h.equals(jf00Var.h) && this.i.equals(jf00Var.i) && this.j.equals(jf00Var.j) && this.k.equals(jf00Var.k) && this.l.equals(jf00Var.l) && this.m.equals(jf00Var.m) && this.n.equals(jf00Var.n) && this.o.equals(jf00Var.o) && this.p.equals(jf00Var.p) && this.q.equals(jf00Var.q) && Intrinsics.f(this.r, jf00Var.r);
    }

    public final int hashCode() {
        return this.r.hashCode() + ((this.q.hashCode() + ((this.p.hashCode() + ((this.o.hashCode() + ((this.n.hashCode() + ((this.m.hashCode() + ((this.l.hashCode() + ((this.k.hashCode() + ((this.j.hashCode() + ((this.i.hashCode() + ((this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "TrailHeadResource(default=" + this.a + ", saved=" + this.b + ", savedSelected=" + this.c + ", completed=" + this.d + ", completedSelected=" + this.e + ", closed=" + this.f + ", closedSelected=" + this.g + ", selected=" + this.h + ", defaultViewed=" + this.i + ", closedViewed=" + this.j + ", completedViewed=" + this.k + ", savedViewed=" + this.l + ", defaultCollapsed=" + this.m + ", closedCollapsed=" + this.n + ", completedCollapsed=" + this.o + ", savedCollapsed=" + this.p + ", viewedCollapsed=" + this.q + ", textOffset=" + this.r + ")";
    }
}
