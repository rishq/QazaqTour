package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jcj {
    public static final /* synthetic */ AtomicReferenceFieldUpdater e = AtomicReferenceFieldUpdater.newUpdater(jcj.class, Object.class, "_next$volatile");
    public static final pq8 f;
    public static final /* synthetic */ long g;
    public static final /* synthetic */ long h;
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ long _state$volatile;
    public final int a;
    public final boolean b;
    public final int c;
    public final /* synthetic */ AtomicReferenceArray d;

    static {
        Unsafe unsafe = rp.a;
        g = unsafe.objectFieldOffset(jcj.class.getDeclaredField("_next$volatile"));
        h = unsafe.objectFieldOffset(jcj.class.getDeclaredField("_state$volatile"));
        f = new pq8("REMOVE_FROZEN", (byte) 4);
    }

    public jcj(int i, boolean z) {
        this.a = i;
        this.b = z;
        int i2 = i - 1;
        this.c = i2;
        this.d = new AtomicReferenceArray(i);
        if (i2 > 1073741823) {
            k530.f("Check failed.");
            throw null;
        }
        if ((i & i2) == 0) {
            return;
        }
        k530.f("Check failed.");
        throw null;
    }

    public final int a(Object obj) {
        jcj jcjVar = this;
        while (true) {
            Unsafe unsafe = rp.a;
            long j = h;
            long longVolatile = unsafe.getLongVolatile(jcjVar, j);
            if ((3458764513820540928L & longVolatile) != 0) {
                return (2305843009213693952L & longVolatile) != 0 ? 2 : 1;
            }
            int i = (int) (1073741823 & longVolatile);
            int i2 = (int) ((1152921503533105152L & longVolatile) >> 30);
            int i3 = jcjVar.c;
            if (((i2 + 2) & i3) == (i & i3)) {
                return 1;
            }
            boolean z = jcjVar.b;
            AtomicReferenceArray atomicReferenceArray = jcjVar.d;
            if (z || atomicReferenceArray.get(i2 & i3) == null) {
                if (unsafe.compareAndSwapLong(jcjVar, h, longVolatile, ((-1152921503533105153L) & longVolatile) | (((long) ((i2 + 1) & 1073741823)) << 30))) {
                    atomicReferenceArray.set(i2 & i3, obj);
                    jcj jcjVarC = this;
                    while ((rp.a.getLongVolatile(jcjVarC, j) & 1152921504606846976L) != 0) {
                        jcjVarC = jcjVarC.c();
                        AtomicReferenceArray atomicReferenceArray2 = jcjVarC.d;
                        int i4 = jcjVarC.c & i2;
                        Object obj2 = atomicReferenceArray2.get(i4);
                        if ((obj2 instanceof icj) && ((icj) obj2).a == i2) {
                            atomicReferenceArray2.set(i4, obj);
                        } else {
                            jcjVarC = null;
                        }
                        if (jcjVarC == null) {
                            return 0;
                        }
                    }
                    return 0;
                }
                jcjVar = this;
            } else {
                int i5 = jcjVar.a;
                if (i5 < 1024 || ((i2 - i) & 1073741823) > (i5 >> 1)) {
                    return 1;
                }
            }
        }
    }

    public final boolean b() {
        while (true) {
            long longVolatile = rp.a.getLongVolatile(this, h);
            if ((longVolatile & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & longVolatile) != 0) {
                return false;
            }
            jcj jcjVar = this;
            if (rp.a.compareAndSwapLong(jcjVar, h, longVolatile, longVolatile | 2305843009213693952L)) {
                return true;
            }
            this = jcjVar;
        }
    }

    public final jcj c() {
        long longVolatile;
        jcj jcjVar;
        while (true) {
            Unsafe unsafe = rp.a;
            long j = h;
            longVolatile = unsafe.getLongVolatile(this, j);
            if ((longVolatile & 1152921504606846976L) != 0) {
                jcjVar = this;
                break;
            }
            long j2 = 1152921504606846976L | longVolatile;
            jcjVar = this;
            if (unsafe.compareAndSwapLong(jcjVar, j, longVolatile, j2)) {
                longVolatile = j2;
                break;
            }
            this = jcjVar;
        }
        while (true) {
            jcj jcjVar2 = (jcj) rp.a.getObjectVolatile(jcjVar, g);
            if (jcjVar2 != null) {
                return jcjVar2;
            }
            jcj jcjVar3 = new jcj(jcjVar.a * 2, jcjVar.b);
            int i = (int) (1073741823 & longVolatile);
            int i2 = (int) ((1152921503533105152L & longVolatile) >> 30);
            while (true) {
                int i3 = jcjVar.c;
                int i4 = i & i3;
                if (i4 != (i3 & i2)) {
                    Object icjVar = jcjVar.d.get(i4);
                    if (icjVar == null) {
                        icjVar = new icj(i);
                    }
                    jcjVar3.d.set(jcjVar3.c & i, icjVar);
                    i++;
                }
            }
            rp.a.putLongVolatile(jcjVar3, h, longVolatile & (-1152921504606846977L));
            coi.q(jcjVar, jcjVar3);
        }
    }

    public final Object d() {
        jcj jcjVarC = this;
        while (true) {
            Unsafe unsafe = rp.a;
            long j = h;
            long longVolatile = unsafe.getLongVolatile(jcjVarC, j);
            if ((longVolatile & 1152921504606846976L) != 0) {
                return f;
            }
            int i = (int) (longVolatile & 1073741823);
            int i2 = jcjVarC.c;
            int i3 = ((int) ((1152921503533105152L & longVolatile) >> 30)) & i2;
            int i4 = i2 & i;
            if (i3 != i4) {
                AtomicReferenceArray atomicReferenceArray = jcjVarC.d;
                Object obj = atomicReferenceArray.get(i4);
                boolean z = jcjVarC.b;
                if (obj == null) {
                    if (z) {
                    }
                } else if (!(obj instanceof icj)) {
                    long j2 = (i + 1) & 1073741823;
                    if (unsafe.compareAndSwapLong(jcjVarC, j, longVolatile, (longVolatile & (-1073741824)) | j2)) {
                        atomicReferenceArray.set(i4, null);
                        return obj;
                    }
                    jcjVarC = this;
                    if (z) {
                        while (true) {
                            Unsafe unsafe2 = rp.a;
                            long j3 = h;
                            long longVolatile2 = unsafe2.getLongVolatile(jcjVarC, j3);
                            int i5 = (int) (longVolatile2 & 1073741823);
                            if ((longVolatile2 & 1152921504606846976L) != 0) {
                                jcjVarC = jcjVarC.c();
                            } else {
                                if (unsafe2.compareAndSwapLong(jcjVarC, j3, longVolatile2, (longVolatile2 & (-1073741824)) | j2)) {
                                    jcjVarC.d.set(jcjVarC.c & i5, null);
                                    jcjVarC = null;
                                } else {
                                    continue;
                                }
                            }
                            if (jcjVarC == null) {
                                return obj;
                            }
                        }
                    }
                }
            }
            return null;
        }
    }
}
