package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class oin extends qgn implements utu {
    public final Object b;

    public oin(Object obj) {
        this.b = obj;
    }

    @Override // defpackage.qgn
    public final void D(mzn mznVar) {
        hjn hjnVar = new hjn(this.b, mznVar);
        mznVar.c(hjnVar);
        hjnVar.run();
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return this.b;
    }
}
