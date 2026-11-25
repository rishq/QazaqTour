package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class q8i implements i8i {
    public final /* synthetic */ m7i b;
    public final /* synthetic */ ds4 c;

    public q8i(ds4 ds4Var, m7i m7iVar) {
        this.c = ds4Var;
        this.b = m7iVar;
    }

    @Override // defpackage.i8i
    public final void onDestroy() {
        this.c.a.remove(this.b);
    }

    @Override // defpackage.i8i
    public final void onStart() {
    }

    @Override // defpackage.i8i
    public final void onStop() {
    }
}
