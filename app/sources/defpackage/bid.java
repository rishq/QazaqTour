package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class bid extends egd implements utu {
    public final Object c;

    public bid(Object obj) {
        this.c = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return this.c;
    }

    @Override // defpackage.egd
    public final void p(xhx xhxVar) {
        xhxVar.e(new wtu(this.c, xhxVar));
    }
}
