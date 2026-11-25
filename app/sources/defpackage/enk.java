package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class enk extends qmk implements utu {
    public final ju6 b;

    public enk(ju6 ju6Var) {
        this.b = ju6Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return this.b;
    }

    @Override // defpackage.qmk
    public final void d(hnk hnkVar) {
        hnkVar.c(v9a.INSTANCE);
        hnkVar.onSuccess(this.b);
    }
}
