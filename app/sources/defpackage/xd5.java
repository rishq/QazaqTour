package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class xd5 {
    public final void d() {
        ff3 ff3Var = new ff3(1);
        i(ff3Var);
        ff3Var.b();
    }

    public final Throwable e() {
        ff3 ff3Var = new ff3(1);
        i(ff3Var);
        if (ff3Var.getCount() != 0) {
            try {
                ff3Var.await();
            } catch (InterruptedException e) {
                ff3Var.e = true;
                cj9 cj9Var = ff3Var.d;
                if (cj9Var != null) {
                    cj9Var.dispose();
                }
                return e;
            }
        }
        return ff3Var.c;
    }

    public final re5 f(wb wbVar) {
        h5e h5eVar = cn1.f;
        g5e g5eVar = cn1.e;
        return new re5(this, h5eVar, h5eVar, wbVar, g5eVar, g5eVar);
    }

    public final ne5 g(qvu qvuVar) {
        cn1.d0(qvuVar, "scheduler is null");
        return new ne5(this, qvuVar, (byte) 0);
    }

    public final kw3 h(wb wbVar, r96 r96Var) {
        cn1.d0(wbVar, "onComplete is null");
        kw3 kw3Var = new kw3(wbVar, r96Var);
        i(kw3Var);
        return kw3Var;
    }

    public final void i(oe5 oe5Var) {
        cn1.d0(oe5Var, "observer is null");
        try {
            j(oe5Var);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            hvo.K(th);
            eo1.E(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't pass out an exception otherwise...");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public void j(oe5 oe5Var) {
        v9a.complete(oe5Var);
    }

    public final ne5 k(qvu qvuVar) {
        cn1.d0(qvuVar, "scheduler is null");
        return new ne5(this, qvuVar, (byte) 1);
    }

    public final xe5 l(Object obj) {
        cn1.d0(obj, "completionValue is null");
        return new xe5(this, null, obj, (byte) 0);
    }
}
