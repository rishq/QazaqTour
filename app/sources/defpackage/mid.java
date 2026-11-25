package defpackage;

import io.reactivex.exceptions.MissingBackpressureException;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class mid extends AtomicLong implements vid, bix {
    public final /* synthetic */ byte b = 1;
    public final xhx c;
    public bix d;
    public boolean e;

    public mid(xhx xhxVar) {
        this.c = xhxVar;
    }

    @Override // defpackage.xhx
    public final void a() {
        byte b = this.b;
        xhx xhxVar = this.c;
        switch (b) {
            case 0:
                if (!this.e) {
                    this.e = true;
                    xhxVar.a();
                    break;
                }
                break;
            default:
                if (!this.e) {
                    this.e = true;
                    xhxVar.a();
                    break;
                }
                break;
        }
    }

    @Override // defpackage.bix
    public final void cancel() {
        switch (this.b) {
            case 0:
                this.d.cancel();
                break;
            default:
                this.d.cancel();
                break;
        }
    }

    @Override // defpackage.xhx
    public final void e(bix bixVar) {
        byte b = this.b;
        xhx xhxVar = this.c;
        switch (b) {
            case 0:
                if (zjx.validate(this.d, bixVar)) {
                    this.d = bixVar;
                    xhxVar.e(this);
                    bixVar.request(Long.MAX_VALUE);
                }
                break;
            default:
                if (zjx.validate(this.d, bixVar)) {
                    this.d = bixVar;
                    xhxVar.e(this);
                    bixVar.request(Long.MAX_VALUE);
                }
                break;
        }
    }

    @Override // defpackage.xhx
    public final void g(Object obj) {
        byte b = this.b;
        xhx xhxVar = this.c;
        switch (b) {
            case 0:
                if (!this.e && get() != 0) {
                    xhxVar.g(obj);
                    isg.T(this, 1L);
                }
                break;
            default:
                if (!this.e) {
                    if (get() == 0) {
                        this.d.cancel();
                        onError(new MissingBackpressureException("could not emit value due to lack of requests"));
                    } else {
                        xhxVar.g(obj);
                        isg.T(this, 1L);
                    }
                    break;
                }
                break;
        }
    }

    @Override // defpackage.xhx
    public final void onError(Throwable th) {
        byte b = this.b;
        xhx xhxVar = this.c;
        switch (b) {
            case 0:
                if (!this.e) {
                    this.e = true;
                    xhxVar.onError(th);
                } else {
                    eo1.E(th);
                }
                break;
            default:
                if (!this.e) {
                    this.e = true;
                    xhxVar.onError(th);
                } else {
                    eo1.E(th);
                }
                break;
        }
    }

    @Override // defpackage.bix
    public final void request(long j) {
        switch (this.b) {
            case 0:
                if (zjx.validate(j)) {
                    isg.o(this, j);
                }
                break;
            default:
                if (zjx.validate(j)) {
                    isg.o(this, j);
                }
                break;
        }
    }

    public mid(xhx xhxVar, nid nidVar) {
        this.c = xhxVar;
    }
}
