package defpackage;

import com.alltrails.alltrails.community.service.privacy.a;
import io.reactivex.exceptions.CompositeException;
import java.util.Collection;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class umk implements hnk, cj9, hfw, mzn {
    public final /* synthetic */ byte b;
    public final Object c;
    public cj9 d;
    public Object e;

    public /* synthetic */ umk(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.e = obj2;
    }

    @Override // defpackage.hnk
    public void a() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                hnk hnkVar = (hnk) obj;
                this.d = jj9.DISPOSED;
                try {
                    ((lus) ((bis) this.e).c).invoke(null, null);
                    hnkVar.a();
                } catch (Throwable th) {
                    hvo.K(th);
                    hnkVar.onError(th);
                    return;
                }
                break;
            case 1:
            default:
                Collection collection = (Collection) this.e;
                this.e = null;
                mzn mznVar = (mzn) obj;
                mznVar.g(collection);
                mznVar.a();
                break;
            case 2:
                ((hnk) obj).a();
                break;
            case 3:
                ((hnk) obj).a();
                break;
            case 4:
                cj9 cj9Var = this.d;
                jj9 jj9Var = jj9.DISPOSED;
                if (cj9Var != jj9Var) {
                    try {
                        ((wb) ((vmk) this.e).d).run();
                        this.d = jj9Var;
                        ((hnk) obj).a();
                    } catch (Throwable th2) {
                        hvo.K(th2);
                        b(th2);
                        return;
                    }
                    break;
                }
                break;
            case 5:
                this.d = jj9.DISPOSED;
                ((hfw) obj).onSuccess((a.d) this.e);
                break;
            case 6:
                ((pvu) this.e).b(new vd(this, (byte) 17), 2L, TimeUnit.SECONDS);
                break;
            case 7:
                hfw hfwVar = (hfw) obj;
                this.d = jj9.DISPOSED;
                Object obj2 = this.e;
                if (obj2 == null) {
                    hfwVar.onError(new NoSuchElementException());
                } else {
                    this.e = null;
                    hfwVar.onSuccess(obj2);
                }
                break;
        }
    }

    public void b(Throwable th) {
        this.d = jj9.DISPOSED;
        ((hnk) this.c).onError(th);
    }

    @Override // defpackage.hnk, defpackage.hfw
    public final void c(cj9 cj9Var) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (jj9.validate(this.d, cj9Var)) {
                    this.d = cj9Var;
                    ((hnk) obj).c(this);
                }
                break;
            case 1:
                if (jj9.validate(this.d, cj9Var)) {
                    this.d = cj9Var;
                    ((hnk) obj).c(this);
                }
                break;
            case 2:
                if (jj9.validate(this.d, cj9Var)) {
                    this.d = cj9Var;
                    ((hnk) obj).c(this);
                }
                break;
            case 3:
                if (jj9.validate(this.d, cj9Var)) {
                    this.d = cj9Var;
                    ((hnk) obj).c(this);
                }
                break;
            case 4:
                hnk hnkVar = (hnk) obj;
                if (jj9.validate(this.d, cj9Var)) {
                    this.d = cj9Var;
                    hnkVar.c(this);
                }
                break;
            case 5:
                if (jj9.validate(this.d, cj9Var)) {
                    this.d = cj9Var;
                    ((hfw) obj).c(this);
                }
                break;
            case 6:
                if (jj9.validate(this.d, cj9Var)) {
                    this.d = cj9Var;
                    ((mzn) obj).c(this);
                }
                break;
            case 7:
                if (jj9.validate(this.d, cj9Var)) {
                    this.d = cj9Var;
                    ((hfw) obj).c(this);
                }
                break;
            default:
                if (jj9.validate(this.d, cj9Var)) {
                    this.d = cj9Var;
                    ((mzn) obj).c(this);
                }
                break;
        }
    }

    @Override // defpackage.cj9
    public final void dispose() {
        switch (this.b) {
            case 0:
                this.d.dispose();
                this.d = jj9.DISPOSED;
                break;
            case 1:
                cj9 cj9Var = this.d;
                this.d = jj9.DISPOSED;
                cj9Var.dispose();
                break;
            case 2:
                cj9 cj9Var2 = this.d;
                this.d = jj9.DISPOSED;
                cj9Var2.dispose();
                break;
            case 3:
                this.d.dispose();
                break;
            case 4:
                this.d.dispose();
                this.d = jj9.DISPOSED;
                break;
            case 5:
                this.d.dispose();
                this.d = jj9.DISPOSED;
                break;
            case 6:
                this.d.dispose();
                ((pvu) this.e).dispose();
                break;
            case 7:
                this.d.dispose();
                this.d = jj9.DISPOSED;
                break;
            default:
                this.d.dispose();
                break;
        }
    }

    @Override // defpackage.mzn
    public void g(Object obj) {
        switch (this.b) {
            case 6:
                ((pvu) this.e).b(new b6e(this, obj, false, (byte) 9), 2L, TimeUnit.SECONDS);
                break;
            case 7:
                this.e = obj;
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
                return this.d.isDisposed();
            case 1:
                return this.d.isDisposed();
            case 2:
                return this.d.isDisposed();
            case 3:
                return this.d.isDisposed();
            case 4:
                return this.d.isDisposed();
            case 5:
                return this.d.isDisposed();
            case 6:
                return ((pvu) this.e).isDisposed();
            case 7:
                return this.d == jj9.DISPOSED;
            default:
                return this.d.isDisposed();
        }
    }

    @Override // defpackage.hnk, defpackage.hfw
    public final void onError(Throwable th) {
        byte b = this.b;
        boolean z = false;
        Object obj = this.c;
        switch (b) {
            case 0:
                this.d = jj9.DISPOSED;
                try {
                    ((lus) ((bis) this.e).c).invoke(null, th);
                } catch (Throwable th2) {
                    hvo.K(th2);
                    th = new CompositeException(th, th2);
                }
                ((hnk) obj).onError(th);
                break;
            case 1:
                ((hnk) obj).onError(th);
                break;
            case 2:
                ((hnk) obj).onError(th);
                break;
            case 3:
                hnk hnkVar = (hnk) obj;
                try {
                    ((lgk) this.e).apply(th);
                    hnkVar.onSuccess(0);
                } catch (Throwable th3) {
                    hvo.K(th3);
                    hnkVar.onError(new CompositeException(th, th3));
                    return;
                }
                break;
            case 4:
                if (this.d != jj9.DISPOSED) {
                    b(th);
                } else {
                    eo1.E(th);
                }
                break;
            case 5:
                this.d = jj9.DISPOSED;
                ((hfw) obj).onError(th);
                break;
            case 6:
                ((pvu) this.e).b(new a6e(this, th, z, (byte) 9), 0L, TimeUnit.SECONDS);
                break;
            case 7:
                this.d = jj9.DISPOSED;
                this.e = null;
                ((hfw) obj).onError(th);
                break;
            default:
                this.e = null;
                ((mzn) obj).onError(th);
                break;
        }
    }

    @Override // defpackage.hnk, defpackage.hfw
    public void onSuccess(Object obj) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                hnk hnkVar = (hnk) obj2;
                this.d = jj9.DISPOSED;
                try {
                    ((lus) ((bis) this.e).c).invoke(obj, null);
                    hnkVar.onSuccess(obj);
                } catch (Throwable th) {
                    hvo.K(th);
                    hnkVar.onError(th);
                    return;
                }
                break;
            case 1:
                hnk hnkVar2 = (hnk) obj2;
                try {
                    if (!((lgk) this.e).test(obj)) {
                        hnkVar2.a();
                    } else {
                        hnkVar2.onSuccess(obj);
                    }
                } catch (Throwable th2) {
                    hvo.K(th2);
                    hnkVar2.onError(th2);
                    return;
                }
                break;
            case 2:
                hnk hnkVar3 = (hnk) obj2;
                try {
                    Object objApply = ((x3e) this.e).apply(obj);
                    cn1.d0(objApply, "The mapper returned a null item");
                    hnkVar3.onSuccess(objApply);
                } catch (Throwable th3) {
                    hvo.K(th3);
                    hnkVar3.onError(th3);
                    return;
                }
                break;
            case 3:
                ((hnk) obj2).onSuccess(obj);
                break;
            case 4:
                cj9 cj9Var = this.d;
                jj9 jj9Var = jj9.DISPOSED;
                if (cj9Var != jj9Var) {
                    this.d = jj9Var;
                    ((hnk) obj2).onSuccess(obj);
                    break;
                }
                break;
            default:
                this.d = jj9.DISPOSED;
                ((hfw) obj2).onSuccess(obj);
                break;
        }
    }

    public umk(hfw hfwVar) {
        this.b = (byte) 7;
        this.c = hfwVar;
    }
}
