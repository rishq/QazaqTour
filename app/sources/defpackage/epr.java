package defpackage;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class epr extends AtomicLong implements bix {
    public final xhx b;
    public final fpr c;

    public epr(xhx xhxVar, fpr fprVar) {
        this.b = xhxVar;
        this.c = fprVar;
    }

    @Override // defpackage.bix
    public final void cancel() {
        if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
            this.c.r(this);
        }
    }

    @Override // defpackage.bix
    public final void request(long j) {
        long j2;
        if (zjx.validate(j)) {
            do {
                j2 = get();
                if (j2 == Long.MIN_VALUE || j2 == Long.MAX_VALUE) {
                    return;
                }
            } while (!compareAndSet(j2, isg.p(j2, j)));
        }
    }
}
