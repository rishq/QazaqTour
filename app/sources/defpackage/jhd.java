package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class jhd implements vid, cj9 {
    public final hfw b;
    public bix c;
    public long d;
    public boolean e;

    public jhd(hfw hfwVar) {
        this.b = hfwVar;
    }

    @Override // defpackage.xhx
    public final void a() {
        this.c = zjx.CANCELLED;
        if (this.e) {
            return;
        }
        this.e = true;
        this.b.onError(new NoSuchElementException());
    }

    @Override // defpackage.cj9
    public final void dispose() {
        this.c.cancel();
        this.c = zjx.CANCELLED;
    }

    @Override // defpackage.xhx
    public final void e(bix bixVar) {
        if (zjx.validate(this.c, bixVar)) {
            this.c = bixVar;
            this.b.c(this);
            bixVar.request(Long.MAX_VALUE);
        }
    }

    @Override // defpackage.xhx
    public final void g(Object obj) {
        if (this.e) {
            return;
        }
        long j = this.d;
        if (j != 0) {
            this.d = j + 1;
            return;
        }
        this.e = true;
        this.c.cancel();
        this.c = zjx.CANCELLED;
        this.b.onSuccess(obj);
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        return this.c == zjx.CANCELLED;
    }

    @Override // defpackage.xhx
    public final void onError(Throwable th) {
        if (this.e) {
            eo1.E(th);
            return;
        }
        this.e = true;
        this.c = zjx.CANCELLED;
        this.b.onError(th);
    }
}
