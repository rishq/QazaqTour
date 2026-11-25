package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a560 extends z560 implements Runnable {
    public static final /* synthetic */ int k = 0;
    public lpi i;
    public Object j;

    public a560(lpi lpiVar, Object obj) {
        lpiVar.getClass();
        this.i = lpiVar;
        this.j = obj;
    }

    @Override // defpackage.x460
    public final String b() {
        lpi lpiVar = this.i;
        Object obj = this.j;
        String strB = super.b();
        String strB2 = lpiVar != null ? d6e.B("inputFuture=[", lpiVar.toString(), "], ") : "";
        if (obj != null) {
            return u.j(strB2, "function=[", obj.toString(), "]");
        }
        if (strB != null) {
            return strB2.concat(strB);
        }
        return null;
    }

    @Override // defpackage.x460
    public final void c() {
        i(this.i);
        this.i = null;
        this.j = null;
    }

    @Override // java.lang.Runnable
    public final void run() {
        lpi lpiVar = this.i;
        Object obj = this.j;
        if (((this.b instanceof o460) | (lpiVar == null)) || (obj == null)) {
            return;
        }
        this.i = null;
        if (lpiVar.isCancelled()) {
            j(lpiVar);
            return;
        }
        try {
            try {
                Object objS = s(obj, ha50.j(lpiVar));
                this.j = null;
                t(objS);
            } catch (Throwable th) {
                try {
                    if (th instanceof InterruptedException) {
                        Thread.currentThread().interrupt();
                    }
                    e(th);
                } finally {
                    this.j = null;
                }
            }
        } catch (Error e) {
            e(e);
        } catch (CancellationException unused) {
            cancel(false);
        } catch (ExecutionException e2) {
            e(e2.getCause());
        } catch (Exception e3) {
            e(e3);
        }
    }

    public Object s(Object obj, Object obj2) {
        g560 g560Var = (g560) obj;
        lpi lpiVarA = g560Var.a(obj2);
        if (lpiVarA != null) {
            return lpiVarA;
        }
        k530.j(b060.b("AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", g560Var));
        return null;
    }

    public /* synthetic */ void t(Object obj) {
        j((lpi) obj);
    }
}
