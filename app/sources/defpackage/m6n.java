package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class m6n implements cr4 {
    public final zxg a;
    public final Function0 b;
    public final int c;
    public final long d;
    public final AtomicLong e;
    public final AtomicBoolean f;

    public m6n(zxg zxgVar) {
        k6n k6nVar = k6n.b;
        l6n l6nVar = l6n.b;
        this.a = zxgVar;
        this.b = l6nVar;
        this.c = Math.max(Runtime.getRuntime().availableProcessors() * 2, 8);
        this.d = ((Number) k6nVar.invoke()).longValue() - ((Number) l6nVar.invoke()).longValue();
        this.e = new AtomicLong(Long.MIN_VALUE);
        this.f = new AtomicBoolean(false);
    }

    @Override // defpackage.cr4
    public final long d() {
        for (int i = 0; i < this.c; i++) {
            AtomicLong atomicLong = this.e;
            long j = atomicLong.get();
            long jLongValue = ((Number) this.b.invoke()).longValue() + this.d;
            if (j != Long.MIN_VALUE && jLongValue < j - 60000 && this.f.compareAndSet(false, true)) {
                this.a.c(wwg.d, new IllegalStateException("NormalizedIntervalClock drifted back in time by more than threshold. Delivery is likely out-of-order."));
            }
            if (jLongValue <= j || atomicLong.compareAndSet(j, jLongValue)) {
                return jLongValue;
            }
        }
        return 0L;
    }
}
