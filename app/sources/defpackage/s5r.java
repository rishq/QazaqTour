package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class s5r implements Runnable {
    public final /* synthetic */ Runnable b;
    public final Object c;

    public s5r(Object obj, Runnable runnable) {
        obj.getClass();
        this.b = runnable;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.run();
    }
}
