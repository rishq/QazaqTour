package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xk5 extends uf3 {
    public final u8h d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xk5(vxg vxgVar, u8h u8hVar) {
        super(vxgVar);
        u8hVar.getClass();
        this.d = u8hVar;
    }

    @Override // defpackage.uf3
    public final void b() {
        this.b = true;
        this.e++;
    }

    @Override // defpackage.uf3
    public final void d() {
        this.b = false;
        ((vxg) this.c).f("\n");
        int i = this.e;
        for (int i2 = 0; i2 < i; i2++) {
            n(this.d.a.f);
        }
    }

    @Override // defpackage.uf3
    public final void e() {
        if (this.b) {
            this.b = false;
        } else {
            d();
        }
    }

    @Override // defpackage.uf3
    public final void q() {
        j(' ');
    }

    @Override // defpackage.uf3
    public final void r() {
        this.e--;
    }
}
