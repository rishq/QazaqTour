package defpackage;

import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ff3 extends CountDownLatch implements hfw, oe5, hnk {
    public Object b;
    public Throwable c;
    public cj9 d;
    public volatile boolean e;

    @Override // defpackage.oe5, defpackage.hnk
    public final void a() {
        countDown();
    }

    public final Object b() {
        if (getCount() != 0) {
            try {
                await();
            } catch (InterruptedException e) {
                this.e = true;
                cj9 cj9Var = this.d;
                if (cj9Var != null) {
                    cj9Var.dispose();
                }
                throw jza.d(e);
            }
        }
        Throwable th = this.c;
        if (th == null) {
            return this.b;
        }
        throw jza.d(th);
    }

    @Override // defpackage.hfw
    public final void c(cj9 cj9Var) {
        this.d = cj9Var;
        if (this.e) {
            cj9Var.dispose();
        }
    }

    @Override // defpackage.hfw
    public final void onError(Throwable th) {
        this.c = th;
        countDown();
    }

    @Override // defpackage.hfw
    public final void onSuccess(Object obj) {
        this.b = obj;
        countDown();
    }
}
