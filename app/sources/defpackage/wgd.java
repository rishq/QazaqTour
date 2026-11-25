package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class wgd extends AtomicLong implements vid, bix {
    public final anv b;
    public final short c;
    public final pvu d;
    public bix e;
    public vgd f;
    public volatile long g;
    public boolean h;

    /* JADX WARN: Type inference failed for: r1v1, types: [int, short] */
    public wgd(anv anvVar, long j, pvu pvuVar) {
        this.b = anvVar;
        this.c = (int) j;
        this.d = pvuVar;
    }

    @Override // defpackage.xhx
    public final void a() {
        if (this.h) {
            return;
        }
        this.h = true;
        vgd vgdVar = this.f;
        if (vgdVar != null) {
            jj9.dispose(vgdVar);
        }
        if (vgdVar != null) {
            vgdVar.a();
        }
        this.b.a();
        this.d.dispose();
    }

    @Override // defpackage.bix
    public final void cancel() {
        this.e.cancel();
        this.d.dispose();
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
        if (this.h) {
            return;
        }
        long j = this.g + 1;
        this.g = j;
        vgd vgdVar = this.f;
        if (vgdVar != null) {
            jj9.dispose(vgdVar);
        }
        vgd vgdVar2 = new vgd(obj, j, this);
        this.f = vgdVar2;
        jj9.replace(vgdVar2, this.d.b(vgdVar2, this.c, TimeUnit.MILLISECONDS));
    }

    @Override // defpackage.xhx
    public final void onError(Throwable th) {
        if (this.h) {
            eo1.E(th);
            return;
        }
        this.h = true;
        vgd vgdVar = this.f;
        if (vgdVar != null) {
            jj9.dispose(vgdVar);
        }
        this.b.onError(th);
        this.d.dispose();
    }

    @Override // defpackage.bix
    public final void request(long j) {
        if (zjx.validate(j)) {
            isg.o(this, j);
        }
    }
}
