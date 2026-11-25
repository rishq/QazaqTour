package defpackage;

import io.reactivex.exceptions.CompositeException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class rmk extends AtomicReference implements hnk, cj9 {
    public final /* synthetic */ byte b = 1;
    public final Object c;
    public final Object d;
    public Object e;

    public rmk(r96 r96Var, r96 r96Var2, wb wbVar) {
        this.c = r96Var;
        this.d = r96Var2;
        this.e = wbVar;
    }

    @Override // defpackage.hnk
    public final void a() {
        switch (this.b) {
            case 0:
                lazySet(jj9.DISPOSED);
                try {
                    ((wb) this.e).run();
                } catch (Throwable th) {
                    hvo.K(th);
                    eo1.E(th);
                    return;
                }
                break;
            default:
                ((hnk) this.c).a();
                break;
        }
    }

    @Override // defpackage.hnk, defpackage.hfw
    public final void c(cj9 cj9Var) {
        switch (this.b) {
            case 0:
                jj9.setOnce(this, cj9Var);
                break;
            default:
                if (jj9.validate((cj9) this.e, cj9Var)) {
                    this.e = cj9Var;
                    ((hnk) this.c).c(this);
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
            default:
                jj9.dispose(this);
                ((cj9) this.e).dispose();
                break;
        }
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        switch (this.b) {
            case 0:
                break;
        }
        return jj9.isDisposed((cj9) get());
    }

    @Override // defpackage.hnk, defpackage.hfw
    public final void onError(Throwable th) {
        switch (this.b) {
            case 0:
                lazySet(jj9.DISPOSED);
                try {
                    ((r96) this.d).accept(th);
                } catch (Throwable th2) {
                    hvo.K(th2);
                    eo1.E(new CompositeException(th, th2));
                    return;
                }
                break;
            default:
                ((hnk) this.c).onError(th);
                break;
        }
    }

    @Override // defpackage.hnk, defpackage.hfw
    public final void onSuccess(Object obj) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                lazySet(jj9.DISPOSED);
                try {
                    ((r96) obj2).accept(obj);
                } catch (Throwable th) {
                    hvo.K(th);
                    eo1.E(th);
                }
                break;
            default:
                try {
                    Object objApply = ((x3e) this.d).apply(obj);
                    cn1.d0(objApply, "The mapper returned a null MaybeSource");
                    qmk qmkVar = (qmk) objApply;
                    if (!isDisposed()) {
                        qmkVar.c(new j3h((Object) this, (byte) 4));
                    }
                } catch (Exception e) {
                    hvo.K(e);
                    ((hnk) obj2).onError(e);
                    return;
                }
                break;
        }
    }

    public rmk(hnk hnkVar, x3e x3eVar) {
        this.c = hnkVar;
        this.d = x3eVar;
    }
}
