package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class h4o {
    public final Runnable a;
    public final v2y b = myh.b(new de1(this, 15));

    public h4o(Runnable runnable) {
        this.a = runnable;
    }

    public final void a(l8i l8iVar, c4o c4oVar) {
        l8iVar.getClass();
        c4oVar.getClass();
        final m7i lifecycle = l8iVar.getLifecycle();
        if (lifecycle.b() == k7i.DESTROYED) {
            return;
        }
        b4o b4oVar = new b4o(c4oVar, new d4o(l8iVar, c4oVar));
        c4oVar.a.add(b4oVar);
        b4oVar.i(false);
        xul.a(b(), b4oVar);
        final pp ppVar = new pp(b4oVar, this, lifecycle);
        lifecycle.a(ppVar);
        c4oVar.c.add(new AutoCloseable() { // from class: e4o
            @Override // java.lang.AutoCloseable
            public final void close() {
                lifecycle.c(ppVar);
            }
        });
    }

    public final xul b() {
        return ((f4o) this.b.getValue()).d();
    }

    public final void c() {
        ((f4o) this.b.getValue()).a();
    }
}
