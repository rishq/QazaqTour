package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class d1z extends rm20 {
    public boolean a = false;
    public final /* synthetic */ byte b;
    public final /* synthetic */ e1z c;

    /* JADX WARN: Multi-variable type inference failed */
    public d1z(e1z e1zVar, int i) {
        this.c = e1zVar;
        this.b = i;
    }

    @Override // defpackage.rm20, defpackage.qm20
    public final void a() {
        this.a = true;
    }

    @Override // defpackage.rm20, defpackage.qm20
    public final void b() {
        this.c.a.setVisibility(0);
    }

    @Override // defpackage.qm20
    public final void c() {
        if (this.a) {
            return;
        }
        this.c.a.setVisibility(this.b);
    }
}
