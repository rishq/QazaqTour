package defpackage;

import io.reactivex.exceptions.CompositeException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class yd5 extends AtomicReference implements oe5, cj9, hfw, mzn {
    public final /* synthetic */ byte b;
    public final Object c;
    public final Object d;

    public yd5(mzn mznVar) {
        this.b = (byte) 2;
        this.c = mznVar;
        this.d = new AtomicReference();
    }

    @Override // defpackage.oe5, defpackage.hnk
    public void a() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((xd5) this.d).i(new z930(this, (oe5) obj, (byte) 3));
                break;
            case 1:
            case 3:
            default:
                ((mzn) obj).a();
                break;
            case 2:
                ((mzn) obj).a();
                break;
            case 4:
                ((oe5) obj).a();
                break;
        }
    }

    @Override // defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void c(cj9 cj9Var) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (jj9.setOnce(this, cj9Var)) {
                    ((oe5) obj).c(this);
                }
                break;
            case 1:
                jj9.setOnce(this, cj9Var);
                break;
            case 2:
                jj9.setOnce((AtomicReference) this.d, cj9Var);
                break;
            case 3:
                if (jj9.setOnce(this, cj9Var)) {
                    ((hfw) obj).c(this);
                }
                break;
            case 4:
                jj9.replace(this, cj9Var);
                break;
            default:
                jj9.replace(this, cj9Var);
                break;
        }
    }

    @Override // defpackage.cj9
    public final void dispose() {
        switch (this.b) {
            case 0:
                jj9.dispose(this);
                break;
            case 1:
                jj9.dispose(this);
                break;
            case 2:
                jj9.dispose((AtomicReference) this.d);
                jj9.dispose(this);
                break;
            case 3:
                jj9.dispose(this);
                break;
            case 4:
                jj9.dispose(this);
                break;
            default:
                jj9.dispose(this);
                break;
        }
    }

    @Override // defpackage.mzn
    public void g(Object obj) {
        switch (this.b) {
            case 2:
                ((mzn) this.c).g(obj);
                break;
            default:
                ((mzn) this.c).g(obj);
                break;
        }
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        switch (this.b) {
            case 0:
                return jj9.isDisposed((cj9) get());
            case 1:
                return get() == jj9.DISPOSED;
            case 2:
                return jj9.isDisposed((cj9) get());
            case 3:
                return jj9.isDisposed((cj9) get());
            case 4:
                return jj9.isDisposed((cj9) get());
            default:
                return jj9.isDisposed((cj9) get());
        }
    }

    @Override // defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void onError(Throwable th) {
        switch (this.b) {
            case 0:
                ((oe5) this.c).onError(th);
                break;
            case 1:
                lazySet(jj9.DISPOSED);
                try {
                    ((r96) this.d).accept(th);
                } catch (Throwable th2) {
                    hvo.K(th2);
                    eo1.E(new CompositeException(th, th2));
                    return;
                }
                break;
            case 2:
                ((mzn) this.c).onError(th);
                break;
            case 3:
                ((hfw) this.c).onError(th);
                break;
            case 4:
                ((oe5) this.c).onError(th);
                break;
            default:
                ((mzn) this.c).onError(th);
                break;
        }
    }

    @Override // defpackage.hfw
    public void onSuccess(Object obj) {
        byte b = this.b;
        Object obj2 = this.c;
        Object obj3 = this.d;
        switch (b) {
            case 1:
                lazySet(jj9.DISPOSED);
                try {
                    ((r96) obj2).accept(obj);
                } catch (Throwable th) {
                    hvo.K(th);
                    eo1.E(th);
                    return;
                }
                break;
            case 2:
            default:
                try {
                    Object objApply = ((x3e) obj3).apply(obj);
                    cn1.d0(objApply, "The mapper returned a null Publisher");
                    ((njn) objApply).b(this);
                } catch (Throwable th2) {
                    hvo.K(th2);
                    ((mzn) obj2).onError(th2);
                    return;
                }
                break;
            case 3:
                hfw hfwVar = (hfw) obj2;
                try {
                    Object objApply2 = ((x3e) obj3).apply(obj);
                    cn1.d0(objApply2, "The single returned by the mapper is null");
                    lgw lgwVar = (lgw) objApply2;
                    if (!isDisposed()) {
                        ((ddw) lgwVar).j(new s39((Object) this, (Object) hfwVar, (byte) 21));
                    }
                } catch (Throwable th3) {
                    hvo.K(th3);
                    hfwVar.onError(th3);
                }
                break;
            case 4:
                try {
                    Object objApply3 = ((x3e) obj3).apply(obj);
                    cn1.d0(objApply3, "The mapper returned a null CompletableSource");
                    xd5 xd5Var = (xd5) objApply3;
                    if (!isDisposed()) {
                        xd5Var.i(this);
                    }
                } catch (Throwable th4) {
                    hvo.K(th4);
                    onError(th4);
                    return;
                }
                break;
        }
    }

    public /* synthetic */ yd5(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }
}
