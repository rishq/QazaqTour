package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class wtu extends AtomicInteger implements iur {
    public final Object b;
    public final xhx c;

    public wtu(Object obj, xhx xhxVar) {
        this.c = xhxVar;
        this.b = obj;
    }

    @Override // defpackage.bix
    public final void cancel() {
        lazySet(2);
    }

    @Override // defpackage.rcw
    public final void clear() {
        lazySet(1);
    }

    @Override // defpackage.rcw
    public final boolean isEmpty() {
        return get() != 0;
    }

    @Override // defpackage.rcw
    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // defpackage.rcw
    public final Object poll() {
        if (get() != 0) {
            return null;
        }
        lazySet(1);
        return this.b;
    }

    @Override // defpackage.bix
    public final void request(long j) {
        if (zjx.validate(j) && compareAndSet(0, 1)) {
            Object obj = this.b;
            xhx xhxVar = this.c;
            xhxVar.g(obj);
            if (get() != 2) {
                xhxVar.a();
            }
        }
    }

    @Override // defpackage.hur
    public final int requestFusion(int i) {
        return 1;
    }
}
