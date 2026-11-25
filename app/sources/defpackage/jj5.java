package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jj5 implements l8i {
    public final p8i b = new p8i(this, true);
    public k7i c;
    public k7i d;

    public jj5() {
        k7i k7iVar = k7i.INITIALIZED;
        this.c = k7iVar;
        this.d = k7iVar;
    }

    public final void a() {
        k7i k7iVar = this.c.ordinal() < this.d.ordinal() ? this.c : this.d;
        p8i p8iVar = this.b;
        if (p8iVar.d == k7i.INITIALIZED && k7iVar == k7i.DESTROYED) {
            return;
        }
        p8iVar.h(k7iVar);
    }

    @Override // defpackage.l8i
    public final m7i getLifecycle() {
        return this.b;
    }
}
