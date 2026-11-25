package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class e8w {
    public final m2q a;
    public final dz2 b;
    public final aa c;

    public e8w(m2q m2qVar, dz2 dz2Var, aa aaVar) {
        m2qVar.getClass();
        this.a = m2qVar;
        this.b = dz2Var;
        this.c = aaVar;
    }

    public final Object a(z2x z2xVar) {
        if (this.c.a()) {
            m2q m2qVar = this.a;
            if (((Boolean) m2qVar.b.getValue(m2qVar, m2q.c[0])).booleanValue()) {
                return this.b.a(z2xVar);
            }
        }
        return Boolean.FALSE;
    }
}
