package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class q660 extends h660 {
    public final /* synthetic */ byte d = 0;
    public final /* synthetic */ r660 e;
    public final Object f;

    public q660(r660 r660Var, Callable callable) {
        this.e = r660Var;
        callable.getClass();
        this.f = callable;
    }

    @Override // defpackage.h660
    public final Object a() {
        byte b = this.d;
        Object obj = this.f;
        switch (b) {
            case 0:
                f560 f560Var = (f560) obj;
                lpi lpiVarMo550b = f560Var.mo550b();
                if (lpiVarMo550b != null) {
                    return lpiVarMo550b;
                }
                k530.j(b060.b("AsyncCallable.call returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", f560Var));
                return null;
            default:
                return ((Callable) obj).call();
        }
    }

    @Override // defpackage.h660
    public final String b() {
        byte b = this.d;
        Object obj = this.f;
        switch (b) {
            case 0:
                return ((f560) obj).toString();
            default:
                return ((Callable) obj).toString();
        }
    }

    @Override // defpackage.h660
    public final void d(Throwable th) {
        byte b = this.d;
        r660 r660Var = this.e;
        switch (b) {
            case 0:
                r660Var.e(th);
                break;
            default:
                r660Var.e(th);
                break;
        }
    }

    @Override // defpackage.h660
    public final void e(Object obj) {
        byte b = this.d;
        r660 r660Var = this.e;
        switch (b) {
            case 0:
                r660Var.j((lpi) obj);
                break;
            default:
                r660Var.d(obj);
                break;
        }
    }

    @Override // defpackage.h660
    public final boolean f() {
        byte b = this.d;
        r660 r660Var = this.e;
        switch (b) {
            case 0:
                break;
        }
        return r660Var.isDone();
    }

    public q660(r660 r660Var, f560 f560Var) {
        this.e = r660Var;
        this.f = f560Var;
    }
}
