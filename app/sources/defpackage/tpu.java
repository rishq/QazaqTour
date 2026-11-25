package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class tpu implements f8i, AutoCloseable {
    public final String b;
    public final spu c;
    public boolean d;

    public tpu(spu spuVar, String str) {
        this.b = str;
        this.c = spuVar;
    }

    public final void a(fqu fquVar, m7i m7iVar) {
        fquVar.getClass();
        m7iVar.getClass();
        if (this.d) {
            k530.f("Already attached to lifecycleOwner");
            return;
        }
        this.d = true;
        m7iVar.a(this);
        eol eolVarQ = this.c.b.q();
        eolVarQ.getClass();
        fquVar.a.g(this.b, eolVarQ);
    }

    @Override // defpackage.f8i
    public final void z4(l8i l8iVar, j7i j7iVar) {
        if (j7iVar == j7i.ON_DESTROY) {
            this.d = false;
            l8iVar.getLifecycle().c(this);
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
