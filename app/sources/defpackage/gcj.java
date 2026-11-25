package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class gcj {
    public static final /* synthetic */ AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(gcj.class, Object.class, "_next$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater c;
    public static final /* synthetic */ long d;
    public static final /* synthetic */ long e;
    public static final /* synthetic */ long f;
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    static {
        Unsafe unsafe = rp.a;
        d = unsafe.objectFieldOffset(gcj.class.getDeclaredField("_next$volatile"));
        c = AtomicReferenceFieldUpdater.newUpdater(gcj.class, Object.class, "_prev$volatile");
        e = unsafe.objectFieldOffset(gcj.class.getDeclaredField("_prev$volatile"));
        f = unsafe.objectFieldOffset(gcj.class.getDeclaredField("_removedRef$volatile"));
    }

    public final boolean b(gcj gcjVar, int i) {
        gcj gcjVar2;
        gcj gcjVar3;
        while (true) {
            gcj gcjVarG = this.g();
            if (gcjVarG instanceof dfi) {
                return (((dfi) gcjVarG).g & i) == 0 && gcjVarG.b(gcjVar, i);
            }
            Unsafe unsafe = rp.a;
            unsafe.putObjectVolatile(gcjVar, e, gcjVarG);
            long j = d;
            unsafe.putObjectVolatile(gcjVar, j, this);
            while (true) {
                Unsafe unsafe2 = rp.a;
                gcjVar2 = this;
                gcjVar3 = gcjVar;
                if (unsafe2.compareAndSwapObject(gcjVarG, d, gcjVar2, gcjVar3)) {
                    gcjVar3.d(gcjVar2);
                    return true;
                }
                if (unsafe2.getObjectVolatile(gcjVarG, j) != gcjVar2) {
                    break;
                }
                this = gcjVar2;
                gcjVar = gcjVar3;
            }
            this = gcjVar2;
            gcjVar = gcjVar3;
        }
    }

    public final gcj c() {
        gcj gcjVar;
        Object objectVolatile;
        while (true) {
            Unsafe unsafe = rp.a;
            long j = e;
            gcj gcjVar2 = (gcj) unsafe.getObjectVolatile(this, j);
            gcjVar = gcjVar2;
            while (true) {
                gcj gcjVar3 = null;
                while (true) {
                    coi.o(gcjVar);
                    Unsafe unsafe2 = rp.a;
                    objectVolatile = unsafe2.getObjectVolatile(gcjVar, d);
                    if (objectVolatile == this) {
                        if (gcjVar2 != gcjVar && !coi.w(this, gcjVar2, gcjVar)) {
                            break;
                        }
                        break;
                    }
                    if (h()) {
                        return null;
                    }
                    if (!(objectVolatile instanceof l1t)) {
                        objectVolatile.getClass();
                        gcjVar3 = gcjVar;
                        gcjVar = (gcj) objectVolatile;
                    } else {
                        if (gcjVar3 != null) {
                            break;
                        }
                        coi.o(gcjVar);
                        gcjVar = (gcj) unsafe2.getObjectVolatile(gcjVar, j);
                    }
                }
                if (!coi.z(gcjVar3, gcjVar, ((l1t) objectVolatile).a)) {
                    break;
                }
                gcjVar = gcjVar3;
            }
        }
        return gcjVar;
    }

    public final void d(gcj gcjVar) {
        gcj gcjVar2;
        while (true) {
            Unsafe unsafe = rp.a;
            long j = e;
            gcj gcjVar3 = (gcj) unsafe.getObjectVolatile(gcjVar, j);
            if (this.e() != gcjVar) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = rp.a;
                gcjVar2 = this;
                gcj gcjVar4 = gcjVar;
                if (unsafe2.compareAndSwapObject(gcjVar4, e, gcjVar3, gcjVar2)) {
                    if (gcjVar2.h()) {
                        gcjVar4.c();
                        return;
                    }
                    return;
                } else {
                    gcjVar = gcjVar4;
                    if (unsafe2.getObjectVolatile(gcjVar4, j) != gcjVar3) {
                        break;
                    } else {
                        this = gcjVar2;
                    }
                }
            }
            this = gcjVar2;
        }
    }

    public final Object e() {
        return rp.a.getObjectVolatile(this, d);
    }

    public final gcj f() {
        Object objE = e();
        l1t l1tVar = objE instanceof l1t ? (l1t) objE : null;
        if (l1tVar != null) {
            return l1tVar.a;
        }
        objE.getClass();
        return (gcj) objE;
    }

    public final gcj g() {
        gcj gcjVarC = c();
        if (gcjVarC != null) {
            return gcjVarC;
        }
        Unsafe unsafe = rp.a;
        long j = e;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        while (true) {
            gcj gcjVar = (gcj) objectVolatile;
            if (!gcjVar.h()) {
                return gcjVar;
            }
            objectVolatile = rp.a.getObjectVolatile(gcjVar, j);
        }
    }

    public boolean h() {
        return e() instanceof l1t;
    }

    public String toString() {
        return new af7(this) + '@' + yg8.E(this);
    }
}
