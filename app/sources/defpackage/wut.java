package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class wut extends jsx {
    public final /* synthetic */ xut b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wut(xut xutVar, int i) {
        super(i);
        this.b = xutVar;
    }

    @Override // defpackage.jsx
    public final void c(q0e q0eVar) {
        this.b.e(new isx(q0eVar));
    }

    @Override // defpackage.jsx
    public final void d(q0e q0eVar, int i, int i2) {
        f(q0eVar, i, i2);
    }

    @Override // defpackage.jsx
    public final void e(q0e q0eVar) throws Throwable {
        isx isxVar = new isx(q0eVar);
        xut xutVar = this.b;
        xutVar.g(isxVar);
        xutVar.h = q0eVar;
    }

    @Override // defpackage.jsx
    public final void f(q0e q0eVar, int i, int i2) {
        this.b.f(new isx(q0eVar), i, i2);
    }
}
