package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class yez {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final boolean g;
    public final boolean h;
    public final sfg i;
    public final sfg j;
    public final sfg k;
    public final sfg l;
    public final sfg m;
    public final int n;
    public final int o;
    public final sfg p;
    public final wez q;
    public final sfg r;
    public final sfg s;
    public final boolean t;
    public final int u;
    public final xfg v;
    public final cgg w;

    static {
        new yez(new xez());
        va20.L(1);
        va20.L(2);
        va20.L(3);
        va20.L(4);
        cy3.p(5, 6, 7, 8, 9);
        cy3.p(10, 11, 12, 13, 14);
        cy3.p(15, 16, 17, 18, 19);
        cy3.p(20, 21, 22, 23, 24);
        cy3.p(25, 26, 27, 28, 29);
        cy3.p(30, 31, 32, 33, 34);
        va20.L(35);
        va20.L(36);
        va20.L(37);
        va20.L(38);
    }

    public yez(xez xezVar) {
        this.a = xezVar.a;
        this.b = xezVar.b;
        this.c = xezVar.c;
        this.d = xezVar.d;
        this.e = xezVar.e;
        this.f = xezVar.f;
        this.g = xezVar.g;
        this.h = xezVar.h;
        this.i = xezVar.i;
        this.j = xezVar.j;
        this.k = xezVar.k;
        this.l = xezVar.l;
        this.n = xezVar.n;
        this.m = xezVar.m;
        this.o = xezVar.o;
        this.p = xezVar.p;
        this.q = xezVar.q;
        this.r = xezVar.r;
        this.t = xezVar.s;
        this.s = xezVar.t;
        this.u = xezVar.u;
        this.v = xfg.b(xezVar.v);
        this.w = cgg.t(xezVar.w);
    }

    public xez a() {
        xez xezVar = new xez();
        xezVar.c(this);
        return xezVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        yez yezVar = (yez) obj;
        if (this.a == yezVar.a && this.b == yezVar.b && this.c == yezVar.c && this.d == yezVar.d && this.h == yezVar.h && this.e == yezVar.e && this.f == yezVar.f && this.g == yezVar.g && this.i.equals(yezVar.i) && this.j.equals(yezVar.j) && this.k.equals(yezVar.k) && this.l.equals(yezVar.l) && this.n == yezVar.n && this.m.equals(yezVar.m) && this.o == yezVar.o && this.p.equals(yezVar.p) && this.q.equals(yezVar.q) && this.s.equals(yezVar.s) && this.r.equals(yezVar.r) && this.t == yezVar.t && this.u == yezVar.u) {
            return swi.u(yezVar.v, this.v) && this.w.equals(yezVar.w);
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.p.hashCode() + ((((this.m.hashCode() + ((((this.l.hashCode() + ((this.k.hashCode() + ((this.j.hashCode() + ((this.i.hashCode() + ((((((((((((((((this.a + 31) * 31) + this.b) * 31) + this.c) * 31) + this.d) * 28629151) + (this.h ? 1 : 0)) * 31) + this.e) * 31) + this.f) * 31) + (this.g ? 1 : 0)) * 31)) * 31)) * 31)) * 961)) * 961) + this.n) * 31)) * 31) + this.o) * 31)) * 31;
        this.q.getClass();
        return this.w.hashCode() + ((this.v.hashCode() + ((((this.s.hashCode() + ((((this.r.hashCode() + ((iHashCode + 29791) * 961)) * 961) + (this.t ? 1 : 0)) * 31)) * 31) + this.u) * 28629151)) * 31);
    }
}
