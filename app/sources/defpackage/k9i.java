package defpackage;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class k9i {
    public final AtomicLong a;

    public static AtomicLong a(int i) {
        if (i < 0) {
            i = 0;
        }
        return new AtomicLong(((long) i) << 32);
    }

    public static final boolean b(AtomicLong atomicLong) {
        long j;
        int i;
        int i2;
        do {
            j = atomicLong.get();
            i = (int) ((j >>> 32) & 4294967295L);
            i2 = (int) (j & 4294967295L);
            if (i2 >= i) {
                return false;
            }
        } while (!atomicLong.weakCompareAndSet(j, (((long) i) << 32) | ((long) (i2 + 1))));
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k9i) {
            return this.a.equals(((k9i) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "LimitCounter(combined=" + this.a + ")";
    }
}
