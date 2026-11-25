package defpackage;

import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class m460 extends z560 implements Runnable {
    public static final /* synthetic */ int l = 0;
    public lpi i;
    public Class j;
    public Object k;

    public m460(lpi lpiVar, Class cls, Object obj) {
        lpiVar.getClass();
        this.i = lpiVar;
        this.j = cls;
        this.k = obj;
    }

    @Override // defpackage.x460
    public final String b() {
        lpi lpiVar = this.i;
        Class cls = this.j;
        Object obj = this.k;
        String strB = super.b();
        String strB2 = lpiVar != null ? d6e.B("inputFuture=[", lpiVar.toString(), "], ") : "";
        if (cls == null || obj == null) {
            if (strB != null) {
                return strB2.concat(strB);
            }
            return null;
        }
        StringBuilder sbW = rr4.w(strB2, "exceptionType=[", cls.toString(), "], fallback=[", obj.toString());
        sbW.append("]");
        return sbW.toString();
    }

    @Override // defpackage.x460
    public final void c() {
        i(this.i);
        this.i = null;
        this.j = null;
        this.k = null;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objJ;
        lpi lpiVar = this.i;
        Class cls = this.j;
        Object obj = this.k;
        if (((obj == null) || ((lpiVar == null) | (cls == null))) || (this.b instanceof o460)) {
            return;
        }
        this.i = null;
        try {
            th = lpiVar instanceof x460 ? ((x460) lpiVar).g() : null;
            objJ = th == null ? ha50.j(lpiVar) : null;
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            if (cause == null) {
                cause = new NullPointerException(u.k("Future type ", String.valueOf(lpiVar.getClass()), " threw ", String.valueOf(e.getClass()), " without a cause"));
            }
            th = cause;
        } catch (Throwable th) {
            th = th;
        }
        if (th == null) {
            d(objJ);
            return;
        }
        if (!cls.isInstance(th)) {
            j(lpiVar);
            return;
        }
        try {
            Object objS = s(obj, th);
            this.j = null;
            this.k = null;
            t(objS);
        } catch (Throwable th2) {
            try {
                if (th2 instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                e(th2);
            } finally {
                this.j = null;
                this.k = null;
            }
        }
    }

    public Object s(Object obj, Throwable th) {
        g560 g560Var = (g560) obj;
        lpi lpiVarA = g560Var.a(th);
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
