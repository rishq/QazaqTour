package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class n0b extends AtomicReference implements Runnable, cj9, hfw {
    public final /* synthetic */ byte b;
    public final Object c;
    public final AtomicReference d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0b(Runnable runnable) {
        super(runnable);
        this.b = (byte) 0;
        this.c = new e74((byte) 3);
        this.d = new e74((byte) 3);
    }

    @Override // defpackage.hfw
    public void c(cj9 cj9Var) {
        jj9.setOnce(this, cj9Var);
    }

    @Override // defpackage.cj9
    public final void dispose() {
        byte b = this.b;
        AtomicReference atomicReference = this.d;
        switch (b) {
            case 0:
                if (getAndSet(null) != null) {
                    jj9.dispose((e74) this.c);
                    jj9.dispose((e74) atomicReference);
                }
                break;
            default:
                jj9.dispose(this);
                jj9.dispose(atomicReference);
                break;
        }
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        switch (this.b) {
            case 0:
                return get() == null;
            default:
                return jj9.isDisposed((cj9) get());
        }
    }

    @Override // defpackage.hfw
    public void onError(Throwable th) {
        cj9 cj9Var = (cj9) get();
        jj9 jj9Var = jj9.DISPOSED;
        if (cj9Var == jj9Var || !compareAndSet(cj9Var, jj9Var)) {
            eo1.E(th);
        } else {
            jj9.dispose(this.d);
            ((hfw) this.c).onError(th);
        }
    }

    @Override // defpackage.hfw
    public void onSuccess(Object obj) {
        cj9 cj9Var = (cj9) get();
        jj9 jj9Var = jj9.DISPOSED;
        if (cj9Var == jj9Var || !compareAndSet(cj9Var, jj9Var)) {
            return;
        }
        jj9.dispose(this.d);
        ((hfw) this.c).onSuccess(obj);
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                e74 e74Var = (e74) this.d;
                e74 e74Var2 = (e74) obj;
                Runnable runnable = (Runnable) get();
                if (runnable != null) {
                    try {
                        runnable.run();
                        lazySet(null);
                        e74Var2.lazySet(jj9.DISPOSED);
                        return;
                    } finally {
                        lazySet(null);
                        e74Var2.lazySet(jj9.DISPOSED);
                        e74Var.lazySet(jj9.DISPOSED);
                    }
                }
                return;
            default:
                cj9 cj9Var = (cj9) get();
                jj9 jj9Var = jj9.DISPOSED;
                if (cj9Var == jj9Var || !compareAndSet(cj9Var, jj9Var)) {
                    return;
                }
                if (cj9Var != null) {
                    cj9Var.dispose();
                }
                ((hfw) obj).onError(new TimeoutException(jza.c(2000L, TimeUnit.MILLISECONDS)));
                return;
        }
    }

    public n0b(hfw hfwVar) {
        this.b = (byte) 1;
        this.c = hfwVar;
        this.d = new AtomicReference();
    }
}
