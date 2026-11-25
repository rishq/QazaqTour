package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class wa30 extends jl5 {
    public final d53 k;

    public wa30(d53 d53Var) {
        this.k = d53Var;
    }

    @Override // defpackage.d53
    public final avy f() {
        return this.k.f();
    }

    @Override // defpackage.d53
    public final hqk g() {
        return this.k.g();
    }

    @Override // defpackage.d53
    public final boolean h() {
        return this.k.h();
    }

    @Override // defpackage.d53
    public final void k(nl8 nl8Var) {
        this.j = va20.q(null);
        z();
    }

    @Override // defpackage.jl5
    public final ark s(Object obj, ark arkVar) {
        return x(arkVar);
    }

    @Override // defpackage.jl5
    public final long t(long j, Object obj) {
        return j;
    }

    @Override // defpackage.jl5
    public final int u(int i, Object obj) {
        return i;
    }

    @Override // defpackage.jl5
    public final void v(Object obj, d53 d53Var, avy avyVar) {
        y(avyVar);
    }

    public abstract void y(avy avyVar);

    public void z() {
        w(null, this.k);
    }

    public ark x(ark arkVar) {
        return arkVar;
    }
}
