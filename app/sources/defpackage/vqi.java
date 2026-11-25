package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class vqi extends wqi implements f8i {
    public final l8i f;
    public final /* synthetic */ xqi g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vqi(xqi xqiVar, l8i l8iVar, nzn nznVar) {
        super(xqiVar, nznVar);
        this.g = xqiVar;
        this.f = l8iVar;
    }

    @Override // defpackage.wqi
    public final void b() {
        this.f.getLifecycle().c(this);
    }

    @Override // defpackage.wqi
    public final boolean c(l8i l8iVar) {
        return this.f == l8iVar;
    }

    @Override // defpackage.wqi
    public final boolean d() {
        return this.f.getLifecycle().b().isAtLeast(k7i.STARTED);
    }

    @Override // defpackage.f8i
    public final void z4(l8i l8iVar, j7i j7iVar) {
        l8i l8iVar2 = this.f;
        k7i k7iVarB = l8iVar2.getLifecycle().b();
        if (k7iVarB == k7i.DESTROYED) {
            this.g.j(this.b);
            return;
        }
        k7i k7iVar = null;
        while (k7iVar != k7iVarB) {
            a(d());
            k7iVar = k7iVarB;
            k7iVarB = l8iVar2.getLifecycle().b();
        }
    }
}
