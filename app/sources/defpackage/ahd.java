package defpackage;

import io.reactivex.exceptions.CompositeException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class ahd extends y73 {
    public final r96 g;
    public final r96 h;
    public final wb i;

    public ahd(xo5 xo5Var, r96 r96Var, r96 r96Var2, wb wbVar) {
        super(xo5Var);
        this.g = r96Var;
        this.h = r96Var2;
        this.i = wbVar;
    }

    @Override // defpackage.y73, defpackage.xhx
    public final void a() {
        if (this.e) {
            return;
        }
        try {
            this.i.run();
            this.e = true;
            this.b.a();
        } catch (Throwable th) {
            b(th);
        }
    }

    @Override // defpackage.xhx
    public final void g(Object obj) {
        if (this.e) {
            return;
        }
        int i = this.f;
        xo5 xo5Var = this.b;
        if (i != 0) {
            xo5Var.g(null);
            return;
        }
        try {
            this.g.accept(obj);
            xo5Var.g(obj);
        } catch (Throwable th) {
            b(th);
        }
    }

    @Override // defpackage.xo5
    public final boolean l(Object obj) {
        if (this.e) {
            return false;
        }
        try {
            this.g.accept(obj);
            return this.b.l(obj);
        } catch (Throwable th) {
            b(th);
            return false;
        }
    }

    @Override // defpackage.y73, defpackage.xhx
    public final void onError(Throwable th) {
        xo5 xo5Var = this.b;
        if (this.e) {
            eo1.E(th);
            return;
        }
        this.e = true;
        try {
            this.h.accept(th);
            xo5Var.onError(th);
        } catch (Throwable th2) {
            hvo.K(th2);
            xo5Var.onError(new CompositeException(th, th2));
        }
    }

    @Override // defpackage.rcw
    public final Object poll() throws Exception {
        r96 r96Var = this.h;
        try {
            Object objPoll = this.d.poll();
            if (objPoll == null) {
                if (this.f == 1) {
                    this.i.run();
                }
                return objPoll;
            }
            try {
                this.g.accept(objPoll);
                return objPoll;
            } catch (Throwable th) {
                hvo.K(th);
                try {
                    r96Var.accept(th);
                    iza izaVar = jza.a;
                    if (th instanceof Exception) {
                        throw th;
                    }
                    throw th;
                } catch (Throwable th2) {
                    throw new CompositeException(th, th2);
                }
            }
        } catch (Throwable th3) {
            hvo.K(th3);
            try {
                r96Var.accept(th3);
                iza izaVar2 = jza.a;
                if (th3 instanceof Exception) {
                    throw th3;
                }
                throw th3;
            } catch (Throwable th4) {
                throw new CompositeException(th3, th4);
            }
        }
    }
}
