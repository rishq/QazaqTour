package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class cs7 extends bl20 implements zbe {
    public final x8z c;
    public final m8z d;
    public final g1s e;

    public cs7(x8z x8zVar, a8z a8zVar, m8z m8zVar) {
        x8zVar.getClass();
        a8zVar.getClass();
        m8zVar.getClass();
        this.c = x8zVar;
        this.d = m8zVar;
        this.e = oo3.U(ut3.g0(a8zVar.m, x8zVar.c, m8zVar.c, new bs7(4, null, (byte) 0)), a930.G(this), new t4x(5000L, Long.MAX_VALUE), new e8z(true));
    }

    @Override // defpackage.zbe
    public final void Q0(boolean z) {
        this.d.a.a(Boolean.valueOf(z));
    }

    @Override // defpackage.zbe
    public final c6x b() {
        return this.e;
    }

    @Override // defpackage.zbe
    public final void v3(hhq hhqVar) {
        this.c.a(hhqVar);
    }
}
