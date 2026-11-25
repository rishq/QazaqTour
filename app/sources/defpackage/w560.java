package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class w560 extends h660 {
    public final Executor d;
    public final /* synthetic */ x560 e;
    public final Callable f;
    public final /* synthetic */ x560 g;

    public w560(x560 x560Var, Callable callable, Executor executor) {
        this.g = x560Var;
        this.e = x560Var;
        executor.getClass();
        this.d = executor;
        this.f = callable;
    }

    @Override // defpackage.h660
    public final Object a() {
        return this.f.call();
    }

    @Override // defpackage.h660
    public final String b() {
        return this.f.toString();
    }

    @Override // defpackage.h660
    public final void d(Throwable th) {
        x560 x560Var = this.e;
        x560Var.q = null;
        if (th instanceof ExecutionException) {
            x560Var.e(((ExecutionException) th).getCause());
        } else if (th instanceof CancellationException) {
            x560Var.cancel(false);
        } else {
            x560Var.e(th);
        }
    }

    @Override // defpackage.h660
    public final void e(Object obj) {
        this.e.q = null;
        this.g.d(obj);
    }

    @Override // defpackage.h660
    public final boolean f() {
        return this.e.isDone();
    }
}
