package defpackage;

import io.reactivex.exceptions.OnErrorNotImplementedException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class e74 extends AtomicReference implements cj9, oe5 {
    public final /* synthetic */ byte b;

    public e74(e74 e74Var) {
        this.b = (byte) 3;
        lazySet(e74Var);
    }

    @Override // defpackage.oe5, defpackage.hnk
    public void a() {
        lazySet(jj9.DISPOSED);
    }

    @Override // defpackage.oe5, defpackage.hnk, defpackage.hfw
    public void c(cj9 cj9Var) {
        jj9.setOnce(this, cj9Var);
    }

    @Override // defpackage.cj9
    public final void dispose() {
        seu seuVar;
        Object andSet;
        switch (this.b) {
            case 0:
                if (get() != null && (seuVar = (seu) getAndSet(null)) != null) {
                    try {
                        seuVar.a.a(null);
                    } catch (Exception e) {
                        hvo.K(e);
                        eo1.E(e);
                        return;
                    }
                    break;
                }
                break;
            case 1:
                jj9.dispose(this);
                break;
            case 2:
                if (get() != null && (andSet = getAndSet(null)) != null) {
                    ((Runnable) andSet).run();
                    break;
                }
                break;
            default:
                jj9.dispose(this);
                break;
        }
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        switch (this.b) {
            case 0:
                return get() == null;
            case 1:
                return get() == jj9.DISPOSED;
            case 2:
                return get() == null;
            default:
                return jj9.isDisposed((cj9) get());
        }
    }

    @Override // defpackage.oe5, defpackage.hnk, defpackage.hfw
    public void onError(Throwable th) {
        lazySet(jj9.DISPOSED);
        eo1.E(new OnErrorNotImplementedException(th));
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public String toString() {
        switch (this.b) {
            case 2:
                return "RunnableDisposable(disposed=" + isDisposed() + ", " + get() + ")";
            default:
                return super.toString();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e74(Object obj, byte b) {
        super(obj);
        this.b = b;
    }

    public /* synthetic */ e74(byte b) {
        this.b = b;
    }
}
