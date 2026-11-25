package defpackage;

import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class cf3 extends CountDownLatch implements mzn, cj9 {
    public Object b;
    public Throwable c;
    public cj9 d;
    public volatile boolean e;
    public final /* synthetic */ byte f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cf3(int i, byte b) {
        super(i);
        this.f = b;
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk
    public final void a() {
        countDown();
    }

    public final Object b() {
        if (getCount() != 0) {
            try {
                await();
            } catch (InterruptedException e) {
                dispose();
                throw jza.d(e);
            }
        }
        Throwable th = this.c;
        if (th == null) {
            return this.b;
        }
        throw jza.d(th);
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void c(cj9 cj9Var) {
        this.d = cj9Var;
        if (this.e) {
            cj9Var.dispose();
        }
    }

    @Override // defpackage.cj9
    public final void dispose() {
        this.e = true;
        cj9 cj9Var = this.d;
        if (cj9Var != null) {
            cj9Var.dispose();
        }
    }

    @Override // defpackage.mzn
    public final void g(Object obj) {
        switch (this.f) {
            case 0:
                if (this.b == null) {
                    this.b = obj;
                    this.d.dispose();
                    countDown();
                }
                break;
            default:
                this.b = obj;
                break;
        }
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        return this.e;
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public final void onError(Throwable th) {
        switch (this.f) {
            case 0:
                if (this.b == null) {
                    this.c = th;
                }
                countDown();
                break;
            default:
                this.b = null;
                this.c = th;
                countDown();
                break;
        }
    }
}
