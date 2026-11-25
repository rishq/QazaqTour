package defpackage;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class szw extends AtomicReferenceArray implements ocw {
    public static final Integer g = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096);
    public final int b;
    public final AtomicLong c;
    public long d;
    public final AtomicLong e;
    public final int f;

    public szw(int i) {
        super(1 << (32 - Integer.numberOfLeadingZeros(i - 1)));
        this.b = length() - 1;
        this.c = new AtomicLong();
        this.e = new AtomicLong();
        this.f = Math.min(i / 4, g.intValue());
    }

    @Override // defpackage.rcw
    public final void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    @Override // defpackage.rcw
    public final boolean isEmpty() {
        return this.c.get() == this.e.get();
    }

    @Override // defpackage.rcw
    public final boolean offer(Object obj) {
        if (obj == null) {
            k530.j("Null is not a valid element");
            return false;
        }
        AtomicLong atomicLong = this.c;
        long j = atomicLong.get();
        int i = this.b;
        int i2 = ((int) j) & i;
        if (j >= this.d) {
            long j2 = ((long) this.f) + j;
            if (get(i & ((int) j2)) == null) {
                this.d = j2;
            } else if (get(i2) != null) {
                return false;
            }
        }
        lazySet(i2, obj);
        atomicLong.lazySet(j + 1);
        return true;
    }

    @Override // defpackage.rcw
    public final Object poll() {
        AtomicLong atomicLong = this.e;
        long j = atomicLong.get();
        int i = ((int) j) & this.b;
        Object obj = get(i);
        if (obj == null) {
            return null;
        }
        atomicLong.lazySet(j + 1);
        lazySet(i, null);
        return obj;
    }
}
