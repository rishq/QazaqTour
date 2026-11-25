package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class e270 implements r250 {
    public final WeakReference b;
    public final j170 c = new j170(this);

    public e270(wy60 wy60Var) {
        this.b = new WeakReference(wy60Var);
    }

    public final boolean a(Object obj) {
        j170 j170Var = this.c;
        j170Var.getClass();
        if (obj == null) {
            obj = lx60.h;
        }
        if (!lx60.g.r(j170Var, null, obj)) {
            return false;
        }
        lx60.b(j170Var);
        return true;
    }

    public final void b(Throwable th) {
        l560 l560Var = new l560(th);
        roy royVar = lx60.g;
        j170 j170Var = this.c;
        if (royVar.r(j170Var, null, l560Var)) {
            lx60.b(j170Var);
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        wy60 wy60Var = (wy60) this.b.get();
        boolean zCancel = this.c.cancel(z);
        if (!zCancel || wy60Var == null) {
            return zCancel;
        }
        wy60Var.a = null;
        wy60Var.b = null;
        wy60Var.c.g(null);
        return true;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.c.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.c.b instanceof lf50;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.c.isDone();
    }

    @Override // defpackage.r250
    public final void l(Runnable runnable, Executor executor) {
        this.c.l(runnable, executor);
    }

    public final String toString() {
        return this.c.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.c.get(j, timeUnit);
    }
}
