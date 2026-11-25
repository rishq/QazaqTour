package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class gxu implements l4f {
    public ygl a;
    public l4f b;

    @Override // defpackage.l4f
    public final void a(m4f m4fVar) {
        l4f l4fVar = this.b;
        if (l4fVar != null) {
            l4fVar.a(m4fVar);
        }
    }

    @Override // defpackage.l4f
    public final m4f b() {
        l4f l4fVar = this.b;
        if (l4fVar == null) {
            gmg.b("GraphicsContext not provided");
        }
        m4f m4fVarB = l4fVar.b();
        ygl yglVar = this.a;
        if (yglVar != null) {
            yglVar.a(m4fVarB);
            return m4fVarB;
        }
        Object[] objArr = kgn.a;
        ygl yglVar2 = new ygl(1);
        yglVar2.a(m4fVarB);
        this.a = yglVar2;
        return m4fVarB;
    }

    public final void c() {
        ygl yglVar = this.a;
        if (yglVar != null) {
            Object[] objArr = yglVar.a;
            int i = yglVar.b;
            for (int i2 = 0; i2 < i; i2++) {
                a((m4f) objArr[i2]);
            }
            yglVar.d();
        }
    }
}
