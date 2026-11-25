package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class fhd extends gt8 implements vid {
    public final boolean d;
    public bix e;
    public long f;
    public boolean g;

    public fhd(xhx xhxVar, boolean z) {
        super(xhxVar);
        this.d = z;
    }

    @Override // defpackage.xhx
    public final void a() {
        if (this.g) {
            return;
        }
        this.g = true;
        boolean z = this.d;
        xhx xhxVar = this.b;
        if (z) {
            xhxVar.onError(new NoSuchElementException());
        } else {
            xhxVar.a();
        }
    }

    @Override // defpackage.bix
    public final void cancel() {
        set(4);
        this.c = null;
        this.e.cancel();
    }

    @Override // defpackage.xhx
    public final void e(bix bixVar) {
        if (zjx.validate(this.e, bixVar)) {
            this.e = bixVar;
            this.b.e(this);
            bixVar.request(Long.MAX_VALUE);
        }
    }

    @Override // defpackage.xhx
    public final void g(Object obj) {
        if (this.g) {
            return;
        }
        long j = this.f;
        if (j != 0) {
            this.f = j + 1;
            return;
        }
        this.g = true;
        this.e.cancel();
        b(obj);
    }

    @Override // defpackage.xhx
    public final void onError(Throwable th) {
        if (this.g) {
            eo1.E(th);
        } else {
            this.g = true;
            this.b.onError(th);
        }
    }
}
