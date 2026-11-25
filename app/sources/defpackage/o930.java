package defpackage;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class o930 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(o930.class, Object.class, "lastScheduledTask$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater c;
    public static final /* synthetic */ AtomicIntegerFieldUpdater d;
    public static final /* synthetic */ long e;
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long g;
    public static final /* synthetic */ long h;
    public final AtomicReferenceArray a = new AtomicReferenceArray(128);
    private volatile /* synthetic */ int blockingTasksInBuffer$volatile;
    private volatile /* synthetic */ int consumerIndex$volatile;
    private volatile /* synthetic */ Object lastScheduledTask$volatile;
    private volatile /* synthetic */ int producerIndex$volatile;

    static {
        Unsafe unsafe = rp.a;
        g = unsafe.objectFieldOffset(o930.class.getDeclaredField("lastScheduledTask$volatile"));
        c = AtomicIntegerFieldUpdater.newUpdater(o930.class, "producerIndex$volatile");
        h = unsafe.objectFieldOffset(o930.class.getDeclaredField("producerIndex$volatile"));
        f = unsafe.objectFieldOffset(o930.class.getDeclaredField("consumerIndex$volatile"));
        d = AtomicIntegerFieldUpdater.newUpdater(o930.class, "blockingTasksInBuffer$volatile");
        e = unsafe.objectFieldOffset(o930.class.getDeclaredField("blockingTasksInBuffer$volatile"));
    }

    public final eey a(eey eeyVar) {
        if (b() == 127) {
            return eeyVar;
        }
        if (eeyVar.c) {
            d.incrementAndGet(this);
        }
        int intVolatile = rp.a.getIntVolatile(this, h) & ModuleDescriptor.MODULE_VERSION;
        while (true) {
            AtomicReferenceArray atomicReferenceArray = this.a;
            if (atomicReferenceArray.get(intVolatile) == null) {
                atomicReferenceArray.lazySet(intVolatile, eeyVar);
                c.incrementAndGet(this);
                return null;
            }
            Thread.yield();
        }
    }

    public final int b() {
        return rp.a.getIntVolatile(this, h) - rp.a.getIntVolatile(this, f);
    }

    public final eey c() {
        eey eeyVar;
        while (true) {
            Unsafe unsafe = rp.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile - unsafe.getIntVolatile(this, h) == 0) {
                return null;
            }
            int i = intVolatile & ModuleDescriptor.MODULE_VERSION;
            o930 o930Var = this;
            if (unsafe.compareAndSwapInt(o930Var, j, intVolatile, intVolatile + 1) && (eeyVar = (eey) o930Var.a.getAndSet(i, null)) != null) {
                if (eeyVar.c) {
                    d.decrementAndGet(o930Var);
                }
                return eeyVar;
            }
            this = o930Var;
        }
    }

    public final eey d(int i, boolean z) {
        int i2 = i & ModuleDescriptor.MODULE_VERSION;
        AtomicReferenceArray atomicReferenceArray = this.a;
        eey eeyVar = (eey) atomicReferenceArray.get(i2);
        if (eeyVar == null || eeyVar.c != z || !n830.n(atomicReferenceArray, i2, eeyVar)) {
            return null;
        }
        if (z) {
            d.decrementAndGet(this);
        }
        return eeyVar;
    }
}
