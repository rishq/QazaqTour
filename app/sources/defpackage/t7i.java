package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class t7i implements k8i {
    public final xs4 b;
    public final l8i c;

    public t7i(l8i l8iVar, xs4 xs4Var) {
        this.c = l8iVar;
        this.b = xs4Var;
    }

    @h5o(j7i.ON_DESTROY)
    public void onDestroy(l8i l8iVar) {
        this.b.P(l8iVar);
    }

    @h5o(j7i.ON_START)
    public void onStart(l8i l8iVar) {
        this.b.A(l8iVar);
    }

    @h5o(j7i.ON_STOP)
    public void onStop(l8i l8iVar) {
        this.b.G(l8iVar);
    }
}
