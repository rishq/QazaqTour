package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class b4o extends zul {
    public final c4o h;
    public boolean i;

    public b4o(c4o c4oVar, d4o d4oVar) {
        super(d4oVar, c4oVar.b, 0);
        this.h = c4oVar;
        this.i = true;
    }

    @Override // defpackage.zul
    public final void a() {
        this.h.a();
    }

    @Override // defpackage.zul
    public final void b() {
        this.h.b();
    }

    @Override // defpackage.zul
    public final void c(vul vulVar) {
        this.h.c(new ox2(vulVar));
    }

    @Override // defpackage.zul
    public final void d(vul vulVar) {
        vulVar.getClass();
        this.h.d(new ox2(vulVar));
    }

    public final boolean h() {
        return this.i;
    }

    public final void i(boolean z) {
        this.i = z;
        g(z && this.h.b);
    }
}
