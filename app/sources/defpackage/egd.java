package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class egd implements ipr {
    public static final int b = Math.max(1, Integer.getInteger("rx2.buffer-size", 128).intValue());

    @Override // defpackage.ipr
    public final void b(xhx xhxVar) {
        if (xhxVar instanceof vid) {
            o((vid) xhxVar);
        } else {
            cn1.d0(xhxVar, "s is null");
            o(new ycx(xhxVar));
        }
    }

    public final Object c() {
        df3 df3Var = new df3(1);
        o(df3Var);
        if (df3Var.getCount() != 0) {
            try {
                df3Var.await();
            } catch (InterruptedException e) {
                bix bixVar = df3Var.d;
                df3Var.d = zjx.CANCELLED;
                if (bixVar != null) {
                    bixVar.cancel();
                }
                throw jza.d(e);
            }
        }
        Throwable th = df3Var.c;
        if (th != null) {
            throw jza.d(th);
        }
        Object obj = df3Var.b;
        if (obj != null) {
            return obj;
        }
        ea20.f();
        return null;
    }

    public final igd d(long j) {
        qvu qvuVar = awu.b;
        Callable callableAsCallable = b52.asCallable();
        cn1.d0(TimeUnit.MILLISECONDS, "unit is null");
        cn1.d0(qvuVar, "scheduler is null");
        cn1.d0(callableAsCallable, "bufferSupplier is null");
        cn1.u0(Integer.MAX_VALUE, "count");
        return new igd(this, j, j, qvuVar, callableAsCallable);
    }

    public final xgd f(long j) {
        qvu qvuVar = awu.b;
        cn1.d0(TimeUnit.MILLISECONDS, "unit is null");
        cn1.d0(qvuVar, "scheduler is null");
        return new xgd(this, j, qvuVar);
    }

    public final zgd h(nyq nyqVar) {
        cn1.d0(nyqVar, "predicate is null");
        return new zgd(this, nyqVar, (byte) 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final egd i(x3e x3eVar, int i, int i2) throws Exception {
        cn1.u0(i, "maxConcurrency");
        cn1.u0(i2, "bufferSize");
        if (!(this instanceof utu)) {
            return new rhd(this, x3eVar, i, i2);
        }
        Object objCall = ((utu) this).call();
        return objCall == null ? lhd.c : new sid(objCall, x3eVar);
    }

    public final gid j(qvu qvuVar) {
        cn1.d0(qvuVar, "scheduler is null");
        int i = b;
        cn1.u0(i, "bufferSize");
        return new gid(this, qvuVar, i);
    }

    public final iid k(int i, boolean z) {
        cn1.u0(i, "capacity");
        return new iid(this, i, z);
    }

    public final lid m(wb wbVar, ez2 ez2Var) {
        cn1.d0(ez2Var, "overflowStrategy is null");
        return new lid(this, wbVar, ez2Var);
    }

    public final cj9 n(r96 r96Var, r96 r96Var2, wb wbVar, r96 r96Var3) {
        cn1.d0(r96Var, "onNext is null");
        cn1.d0(r96Var2, "onError is null");
        cn1.d0(wbVar, "onComplete is null");
        cn1.d0(r96Var3, "onSubscribe is null");
        wnh wnhVar = new wnh(r96Var, r96Var2, wbVar, r96Var3);
        o(wnhVar);
        return wnhVar;
    }

    public final void o(vid vidVar) {
        try {
            p(vidVar);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            hvo.K(th);
            eo1.E(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public void p(xhx xhxVar) {
        laa.complete(xhxVar);
    }

    public final uid q(qvu qvuVar) {
        cn1.d0(qvuVar, "scheduler is null");
        return new uid(this, qvuVar, (byte) 0);
    }
}
