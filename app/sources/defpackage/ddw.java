package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class ddw<T> implements lgw {
    public static pin e(Throwable th) {
        return new pin(new j5e(th), (byte) 2);
    }

    public static rew f(Object obj) {
        cn1.d0(obj, "item is null");
        return new rew(obj, (byte) 2);
    }

    public static ddw n(lgw lgwVar, ddw ddwVar, ga3 ga3Var) {
        return new ljn(new lgw[]{lgwVar, ddwVar}, new un8((Object) ga3Var, (byte) 15), (byte) 1);
    }

    public final Object d() {
        ff3 ff3Var = new ff3(1);
        j(ff3Var);
        return ff3Var.b();
    }

    public final gfw g(qvu qvuVar) {
        cn1.d0(qvuVar, "scheduler is null");
        return new gfw(this, qvuVar, (byte) 0);
    }

    public final yd5 h(r96 r96Var, r96 r96Var2) {
        cn1.d0(r96Var, "onSuccess is null");
        cn1.d0(r96Var2, "onError is null");
        yd5 yd5Var = new yd5(r96Var, r96Var2, (byte) 1);
        j(yd5Var);
        return yd5Var;
    }

    public final cj9 i() {
        return h(cn1.f, cn1.g);
    }

    public final void j(hfw hfwVar) {
        cn1.d0(hfwVar, "observer is null");
        try {
            k(hfwVar);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            hvo.K(th);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public abstract void k(hfw hfwVar);

    public final gfw l(qvu qvuVar) {
        cn1.d0(qvuVar, "scheduler is null");
        return new gfw(this, qvuVar, (byte) 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final qgn m() {
        return this instanceof m5e ? ((m5e) this).b() : new vf3(this, (byte) 6);
    }
}
