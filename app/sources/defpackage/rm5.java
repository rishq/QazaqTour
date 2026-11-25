package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class rm5 extends pvu {
    public final ffi b;
    public final al5 c;
    public final ffi d;
    public final tm5 e;
    public volatile boolean f;

    public rm5(tm5 tm5Var) {
        this.e = tm5Var;
        ffi ffiVar = new ffi();
        this.b = ffiVar;
        al5 al5Var = new al5();
        this.c = al5Var;
        ffi ffiVar2 = new ffi();
        this.d = ffiVar2;
        ffiVar2.a(ffiVar);
        ffiVar2.a(al5Var);
    }

    @Override // defpackage.pvu
    public final cj9 a(Runnable runnable) {
        return this.f ? v9a.INSTANCE : this.e.d(runnable, 0L, TimeUnit.MILLISECONDS, this.b);
    }

    @Override // defpackage.pvu
    public final cj9 b(Runnable runnable, long j, TimeUnit timeUnit) {
        return this.f ? v9a.INSTANCE : this.e.d(runnable, j, timeUnit, this.c);
    }

    @Override // defpackage.cj9
    public final void dispose() {
        if (this.f) {
            return;
        }
        this.f = true;
        this.d.dispose();
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        return this.f;
    }
}
