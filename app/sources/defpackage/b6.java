package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class b6 extends g3 implements Runnable, b3 {
    public ouv i;
    public f84 j;

    @Override // defpackage.g3
    public final void b() {
        ouv ouvVar = this.i;
        boolean z = false;
        if ((ouvVar != null) & (this.b instanceof o2)) {
            Object obj = this.b;
            if ((obj instanceof o2) && ((o2) obj).a) {
                z = true;
            }
            ouvVar.cancel(z);
        }
        this.i = null;
        this.j = null;
    }

    @Override // defpackage.g3
    public final String h() {
        String str;
        ouv ouvVar = this.i;
        f84 f84Var = this.j;
        String strH = super.h();
        if (ouvVar != null) {
            str = "inputFuture=[" + ouvVar + "], ";
        } else {
            str = "";
        }
        if (f84Var == null) {
            if (strH != null) {
                return str.concat(strH);
            }
            return null;
        }
        return str + "function=[" + f84Var + "]";
    }

    @Override // defpackage.g3, java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.b instanceof o2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r2 r2Var;
        ouv ouvVar = this.i;
        f84 f84Var = this.j;
        if (((this.b instanceof o2) | (ouvVar == null)) || (f84Var == null)) {
            return;
        }
        this.i = null;
        if (ouvVar.b instanceof o2) {
            Object obj = this.b;
            if (obj == null) {
                if (ouvVar.isDone()) {
                    if (g3.g.G(this, null, g3.g(ouvVar))) {
                        g3.d(this, false);
                        return;
                    }
                    return;
                }
                x2 x2Var = new x2(this, ouvVar);
                if (g3.g.G(this, null, x2Var)) {
                    try {
                        ouvVar.k(x2Var, ng9.INSTANCE);
                        return;
                    } catch (Throwable th) {
                        try {
                            r2Var = new r2(th);
                        } catch (Error | Exception unused) {
                            r2Var = r2.b;
                        }
                        g3.g.G(this, x2Var, r2Var);
                        return;
                    }
                }
                obj = this.b;
            }
            if (obj instanceof o2) {
                ouvVar.cancel(((o2) obj).a);
                return;
            }
            return;
        }
        try {
            if (!ouvVar.isDone()) {
                throw new IllegalStateException(mcj.Z("Future was expected to be done: %s", ouvVar));
            }
            try {
                Object objApply = f84Var.apply(pgj.I(ouvVar));
                this.j = null;
                if (objApply == null) {
                    objApply = g3.h;
                }
                if (g3.g.G(this, null, objApply)) {
                    g3.d(this, false);
                }
            } catch (Throwable th2) {
                try {
                    if (th2 instanceof InterruptedException) {
                        Thread.currentThread().interrupt();
                    }
                    j(th2);
                } finally {
                    this.j = null;
                }
            }
        } catch (Error e) {
            j(e);
        } catch (CancellationException unused2) {
            cancel(false);
        } catch (ExecutionException e2) {
            j(e2.getCause());
        } catch (Exception e3) {
            j(e3);
        }
    }
}
