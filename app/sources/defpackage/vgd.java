package defpackage;

import io.reactivex.exceptions.MissingBackpressureException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class vgd extends AtomicReference implements Runnable, cj9 {
    public final Object c;
    public final long d;
    public final Object f;
    public final /* synthetic */ byte b = 1;
    public final AtomicBoolean e = new AtomicBoolean();

    public vgd(Object obj, long j, jhn jhnVar) {
        this.c = obj;
        this.d = j;
        this.f = jhnVar;
    }

    public void a() {
        if (this.e.compareAndSet(false, true)) {
            wgd wgdVar = (wgd) this.f;
            long j = this.d;
            Object obj = this.c;
            if (j == wgdVar.g) {
                if (wgdVar.get() == 0) {
                    wgdVar.cancel();
                    wgdVar.b.onError(new MissingBackpressureException("Could not deliver value due to lack of requests"));
                } else {
                    wgdVar.b.g(obj);
                    isg.T(wgdVar, 1L);
                    jj9.dispose(this);
                }
            }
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
                break;
        }
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        switch (this.b) {
            case 0:
                return get() == jj9.DISPOSED;
            default:
                return get() == jj9.DISPOSED;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                a();
                break;
            default:
                if (this.e.compareAndSet(false, true)) {
                    jhn jhnVar = (jhn) this.f;
                    long j = this.d;
                    Object obj = this.c;
                    if (j == jhnVar.g) {
                        jhnVar.b.g(obj);
                        jj9.dispose(this);
                    }
                }
                break;
        }
    }

    public vgd(Object obj, long j, wgd wgdVar) {
        this.c = obj;
        this.d = j;
        this.f = wgdVar;
    }
}
