package defpackage;

import io.reactivex.exceptions.CompositeException;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class ae5 extends AtomicReference implements mzn, oe5, cj9, hnk, hfw {
    public final /* synthetic */ byte b;
    public final Object c;
    public Object d;

    public ae5(hnk hnkVar) {
        this.b = (byte) 3;
        this.d = hnkVar;
        this.c = new e74((byte) 3);
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk
    public void a() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                qgn qgnVar = (qgn) this.d;
                if (qgnVar != null) {
                    this.d = null;
                    qgnVar.b(this);
                } else {
                    ((mzn) obj).a();
                }
                break;
            case 1:
                ((oe5) obj).a();
                break;
            case 2:
                ((hfw) obj).onError(new NoSuchElementException());
                break;
            case 3:
                ((hnk) this.d).a();
                break;
            default:
                ((rew) this.d).j(new unm((Object) this, obj, (byte) 12));
                break;
        }
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void c(cj9 cj9Var) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                jj9.replace(this, cj9Var);
                break;
            case 1:
                jj9.replace(this, cj9Var);
                break;
            case 2:
                if (jj9.setOnce(this, cj9Var)) {
                    ((hfw) obj).c(this);
                }
                break;
            case 3:
                jj9.setOnce(this, cj9Var);
                break;
            case 4:
                if (jj9.setOnce(this, cj9Var)) {
                    ((hfw) obj).c(this);
                }
                break;
            case 5:
                if (jj9.setOnce(this, cj9Var)) {
                    ((hnk) obj).c(this);
                }
                break;
            default:
                if (jj9.setOnce(this, cj9Var)) {
                    ((hfw) obj).c(this);
                }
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
                jj9.dispose(this);
                break;
            case 3:
                jj9.dispose(this);
                jj9.dispose((e74) this.c);
                break;
            case 4:
                jj9.dispose(this);
                break;
            case 5:
                jj9.dispose(this);
                break;
            default:
                jj9.dispose(this);
                break;
        }
    }

    @Override // defpackage.mzn
    public void g(Object obj) {
        ((mzn) this.c).g(obj);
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
            case 4:
                break;
            case 5:
                break;
        }
        return jj9.isDisposed((cj9) get());
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void onError(Throwable th) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((mzn) obj).onError(th);
                break;
            case 1:
                ((oe5) obj).onError(th);
                break;
            case 2:
                ((hfw) obj).onError(th);
                break;
            case 3:
                ((hnk) this.d).onError(th);
                break;
            case 4:
                ((hfw) obj).onError(th);
                break;
            case 5:
                ((hnk) obj).onError(th);
                break;
            default:
                hfw hfwVar = (hfw) obj;
                try {
                    ((ddw) ((lgw) ((k8c) this.d).apply(th))).j(new unm((Object) this, (Object) hfwVar, (byte) 12));
                } catch (Throwable th2) {
                    hvo.K(th2);
                    hfwVar.onError(new CompositeException(th, th2));
                }
                break;
        }
    }

    @Override // defpackage.hnk, defpackage.hfw
    public void onSuccess(Object obj) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 1:
                try {
                    Object objApply = ((x3e) this.d).apply(obj);
                    cn1.d0(objApply, "The mapper returned a null CompletableSource");
                    xd5 xd5Var = (xd5) objApply;
                    if (!isDisposed()) {
                        xd5Var.i(this);
                    }
                } catch (Throwable th) {
                    hvo.K(th);
                    onError(th);
                    return;
                }
                break;
            case 2:
                try {
                    lgw lgwVar = (lgw) ((bis) this.d).apply(obj);
                    if (!isDisposed()) {
                        ((ddw) lgwVar).j(new ijc(this, (hfw) obj2));
                    }
                } catch (Throwable th2) {
                    hvo.K(th2);
                    onError(th2);
                    return;
                }
                break;
            case 3:
                ((hnk) this.d).onSuccess(obj);
                break;
            case 4:
            default:
                ((hfw) obj2).onSuccess(obj);
                break;
            case 5:
                try {
                    Object objApply2 = ((x3e) this.d).apply(obj);
                    cn1.d0(objApply2, "The mapper returned a null MaybeSource");
                    qmk qmkVar = (qmk) objApply2;
                    if (!isDisposed()) {
                        qmkVar.c(new phm(this, (hnk) obj2, (byte) 21));
                    }
                } catch (Throwable th3) {
                    hvo.K(th3);
                    onError(th3);
                    return;
                }
                break;
        }
    }

    public /* synthetic */ ae5(Object obj, Object obj2, byte b) {
        this.b = b;
        this.d = obj2;
        this.c = obj;
    }
}
