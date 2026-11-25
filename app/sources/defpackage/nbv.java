package defpackage;

import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.CoroutineContext;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class nbv extends fn5 implements q6n {
    public static final /* synthetic */ AtomicIntegerFieldUpdater f = AtomicIntegerFieldUpdater.newUpdater(nbv.class, "cleanedAndPointers$volatile");
    public static final /* synthetic */ long g = rp.a.objectFieldOffset(nbv.class.getDeclaredField("cleanedAndPointers$volatile"));
    private volatile /* synthetic */ int cleanedAndPointers$volatile;
    public final long e;

    public nbv(long j, nbv nbvVar, int i) {
        super(nbvVar);
        this.e = j;
        this.cleanedAndPointers$volatile = i << 16;
    }

    @Override // defpackage.fn5
    public final boolean d() {
        return rp.a.getIntVolatile(this, g) == g() && c() != null;
    }

    public final boolean f() {
        return f.addAndGet(this, -65536) == g() && c() != null;
    }

    public abstract int g();

    public abstract void h(int i, CoroutineContext coroutineContext);

    public final void i() {
        if (f.incrementAndGet(this) == g()) {
            e();
        }
    }

    public final boolean j() {
        while (true) {
            Unsafe unsafe = rp.a;
            long j = g;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile == this.g() && this.c() != null) {
                return false;
            }
            nbv nbvVar = this;
            if (unsafe.compareAndSwapInt(nbvVar, j, intVolatile, intVolatile + AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM)) {
                return true;
            }
            this = nbvVar;
        }
    }
}
