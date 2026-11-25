package defpackage;

import io.reactivex.exceptions.CompositeException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class wnh extends AtomicReference implements vid, bix, cj9 {
    public final r96 b;
    public final r96 c;
    public final wb d;
    public final r96 e;

    public wnh(r96 r96Var, r96 r96Var2, wb wbVar, r96 r96Var3) {
        this.b = r96Var;
        this.c = r96Var2;
        this.d = wbVar;
        this.e = r96Var3;
    }

    @Override // defpackage.xhx
    public final void a() {
        Object obj = get();
        zjx zjxVar = zjx.CANCELLED;
        if (obj != zjxVar) {
            lazySet(zjxVar);
            try {
                this.d.run();
            } catch (Throwable th) {
                hvo.K(th);
                eo1.E(th);
            }
        }
    }

    @Override // defpackage.bix
    public final void cancel() {
        zjx.cancel(this);
    }

    @Override // defpackage.cj9
    public final void dispose() {
        zjx.cancel(this);
    }

    @Override // defpackage.xhx
    public final void e(bix bixVar) {
        if (zjx.setOnce(this, bixVar)) {
            try {
                this.e.accept(this);
            } catch (Throwable th) {
                hvo.K(th);
                bixVar.cancel();
                onError(th);
            }
        }
    }

    @Override // defpackage.xhx
    public final void g(Object obj) {
        if (isDisposed()) {
            return;
        }
        try {
            this.b.accept(obj);
        } catch (Throwable th) {
            hvo.K(th);
            ((bix) get()).cancel();
            onError(th);
        }
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        return get() == zjx.CANCELLED;
    }

    @Override // defpackage.xhx
    public final void onError(Throwable th) {
        Object obj = get();
        zjx zjxVar = zjx.CANCELLED;
        if (obj == zjxVar) {
            eo1.E(th);
            return;
        }
        lazySet(zjxVar);
        try {
            this.c.accept(th);
        } catch (Throwable th2) {
            hvo.K(th2);
            eo1.E(new CompositeException(th, th2));
        }
    }

    @Override // defpackage.bix
    public final void request(long j) {
        ((bix) get()).request(j);
    }
}
