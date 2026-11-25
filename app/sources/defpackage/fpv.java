package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class fpv implements Runnable {
    public final p8i b;
    public final j7i c;
    public boolean d;

    public fpv(p8i p8iVar, j7i j7iVar) {
        j7iVar.getClass();
        this.b = p8iVar;
        this.c = j7iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.d) {
            return;
        }
        this.b.f(this.c);
        this.d = true;
    }
}
