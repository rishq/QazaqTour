package defpackage;

import io.reactivex.exceptions.CompositeException;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class qe5 implements oe5, cj9, mzn, hfw {
    public final /* synthetic */ byte b;
    public cj9 c;
    public final Object d;
    public Object e;

    public qe5(re5 re5Var, oe5 oe5Var) {
        this.b = (byte) 0;
        this.e = re5Var;
        this.d = oe5Var;
    }

    @Override // defpackage.oe5, defpackage.hnk
    public void a() {
        byte b = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                oe5 oe5Var = (oe5) obj;
                re5 re5Var = (re5) this.e;
                if (this.c != jj9.DISPOSED) {
                    try {
                        re5Var.e.run();
                        re5Var.f.run();
                        oe5Var.a();
                        try {
                            re5Var.g.run();
                        } catch (Throwable th) {
                            hvo.K(th);
                            eo1.E(th);
                            return;
                        }
                    } catch (Throwable th2) {
                        hvo.K(th2);
                        oe5Var.onError(th2);
                        return;
                    }
                    break;
                }
                break;
            case 1:
                cj9 cj9Var = this.c;
                jj9 jj9Var = jj9.DISPOSED;
                if (cj9Var != jj9Var) {
                    this.c = jj9Var;
                    ((mzn) obj).a();
                }
                break;
            case 2:
                ((mzn) obj).a();
                break;
            default:
                Collection collection = (Collection) this.e;
                this.e = null;
                ((hfw) obj).onSuccess(collection);
                break;
        }
    }

    @Override // defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void c(cj9 cj9Var) {
        byte b = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                oe5 oe5Var = (oe5) obj;
                try {
                    ((re5) this.e).c.accept(cj9Var);
                    if (jj9.validate(this.c, cj9Var)) {
                        this.c = cj9Var;
                        oe5Var.c(this);
                    }
                } catch (Throwable th) {
                    hvo.K(th);
                    cj9Var.dispose();
                    this.c = jj9.DISPOSED;
                    v9a.error(th, oe5Var);
                    return;
                }
                break;
            case 1:
                mzn mznVar = (mzn) obj;
                try {
                    ((r96) this.e).accept(cj9Var);
                    if (jj9.validate(this.c, cj9Var)) {
                        this.c = cj9Var;
                        mznVar.c(this);
                    }
                } catch (Throwable th2) {
                    hvo.K(th2);
                    cj9Var.dispose();
                    this.c = jj9.DISPOSED;
                    v9a.error(th2, mznVar);
                    return;
                }
                break;
            case 2:
                if (jj9.validate(this.c, cj9Var)) {
                    this.c = cj9Var;
                    ((mzn) obj).c(this);
                }
                break;
            case 3:
                if (jj9.validate(this.c, cj9Var)) {
                    this.c = cj9Var;
                    ((hfw) obj).c(this);
                }
                break;
            default:
                if (jj9.validate(this.c, cj9Var)) {
                    this.c = cj9Var;
                    ((hfw) obj).c(this);
                }
                break;
        }
    }

    @Override // defpackage.cj9
    public final void dispose() {
        switch (this.b) {
            case 0:
                this.c.dispose();
                break;
            case 1:
                cj9 cj9Var = this.c;
                jj9 jj9Var = jj9.DISPOSED;
                if (cj9Var != jj9Var) {
                    this.c = jj9Var;
                    cj9Var.dispose();
                }
                break;
            case 2:
                this.c.dispose();
                break;
            case 3:
                this.c.dispose();
                break;
            default:
                this.c.dispose();
                break;
        }
    }

    @Override // defpackage.mzn
    public void g(Object obj) {
        switch (this.b) {
            case 1:
                ((mzn) this.d).g(obj);
                break;
            case 2:
                ((mzn) this.d).g(obj);
                break;
            default:
                ((Collection) this.e).add(obj);
                break;
        }
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        switch (this.b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
        }
        return this.c.isDisposed();
    }

    @Override // defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void onError(Throwable th) {
        byte b = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                re5 re5Var = (re5) this.e;
                if (this.c == jj9.DISPOSED) {
                    eo1.E(th);
                } else {
                    try {
                        re5Var.d.accept(th);
                        re5Var.f.run();
                    } catch (Throwable th2) {
                        hvo.K(th2);
                        th = new CompositeException(th, th2);
                    }
                    ((oe5) obj).onError(th);
                    try {
                        re5Var.g.run();
                    } catch (Throwable th3) {
                        hvo.K(th3);
                        eo1.E(th3);
                        return;
                    }
                }
                break;
            case 1:
                cj9 cj9Var = this.c;
                jj9 jj9Var = jj9.DISPOSED;
                if (cj9Var == jj9Var) {
                    eo1.E(th);
                } else {
                    this.c = jj9Var;
                    ((mzn) obj).onError(th);
                }
                break;
            case 2:
                mzn mznVar = (mzn) obj;
                try {
                    Object objApply = ((x3e) this.e).apply(th);
                    if (objApply != null) {
                        mznVar.g(objApply);
                        mznVar.a();
                    } else {
                        NullPointerException nullPointerException = new NullPointerException("The supplied value is null");
                        nullPointerException.initCause(th);
                        mznVar.onError(nullPointerException);
                    }
                } catch (Throwable th4) {
                    hvo.K(th4);
                    mznVar.onError(new CompositeException(th, th4));
                    return;
                }
                break;
            case 3:
                this.e = null;
                ((hfw) obj).onError(th);
                break;
            default:
                ((hfw) obj).onError(th);
                break;
        }
    }

    @Override // defpackage.hfw
    public void onSuccess(Object obj) {
        ((hfw) this.d).onSuccess(obj);
        try {
            ((r96) this.e).accept(obj);
        } catch (Throwable th) {
            hvo.K(th);
            eo1.E(th);
        }
    }

    public /* synthetic */ qe5(Object obj, Object obj2, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
    }
}
