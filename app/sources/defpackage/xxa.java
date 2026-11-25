package defpackage;

import java.util.concurrent.locks.LockSupport;
import kotlin.coroutines.CoroutineContext;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class xxa extends sxa implements rt8 {
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long g;
    public static final /* synthetic */ long h;
    public static final /* synthetic */ int i = 0;
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile;
    private volatile /* synthetic */ Object _queue$volatile;

    static {
        Unsafe unsafe = rp.a;
        h = unsafe.objectFieldOffset(xxa.class.getDeclaredField("_queue$volatile"));
        f = unsafe.objectFieldOffset(xxa.class.getDeclaredField("_delayed$volatile"));
        g = unsafe.objectFieldOffset(xxa.class.getDeclaredField("_isCompleted$volatile"));
    }

    @Override // defpackage.sxa
    public final long G() {
        Unsafe unsafe;
        xxa xxaVar;
        Unsafe unsafe2;
        Runnable runnable;
        vxa vxaVar;
        pq8 pq8Var = vbh.c;
        long j = h;
        if (!H()) {
            Q();
            loop0: while (true) {
                unsafe = rp.a;
                Object objectVolatile = unsafe.getObjectVolatile(this, j);
                if (objectVolatile == null) {
                    xxaVar = this;
                } else if (objectVolatile instanceof jcj) {
                    jcj jcjVar = (jcj) objectVolatile;
                    Object objD = jcjVar.d();
                    if (objD != jcj.f) {
                        Runnable runnable2 = (Runnable) objD;
                        xxaVar = this;
                        runnable = runnable2;
                        unsafe2 = unsafe;
                        break;
                    }
                    jcj jcjVarC = jcjVar.c();
                    while (true) {
                        Unsafe unsafe3 = rp.a;
                        xxaVar = this;
                        if (unsafe3.compareAndSwapObject(xxaVar, h, objectVolatile, jcjVarC) || unsafe3.getObjectVolatile(xxaVar, j) != objectVolatile) {
                            break;
                        }
                        this = xxaVar;
                    }
                    this = xxaVar;
                } else {
                    xxaVar = this;
                    if (objectVolatile != pq8Var) {
                        do {
                            unsafe2 = rp.a;
                            if (unsafe2.compareAndSwapObject(xxaVar, h, objectVolatile, (Object) null)) {
                                runnable = (Runnable) objectVolatile;
                                unsafe = unsafe2;
                                break loop0;
                            }
                        } while (unsafe2.getObjectVolatile(xxaVar, j) == objectVolatile);
                        this = xxaVar;
                    }
                }
                unsafe2 = unsafe;
                runnable = null;
                break;
            }
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            x42 x42Var = xxaVar.d;
            if (((x42Var == null || x42Var.isEmpty()) ? Long.MAX_VALUE : 0L) != 0) {
                Object objectVolatile2 = unsafe.getObjectVolatile(xxaVar, j);
                if (objectVolatile2 != null) {
                    if (objectVolatile2 instanceof jcj) {
                        long longVolatile = unsafe2.getLongVolatile((jcj) objectVolatile2, jcj.h);
                        if (((int) (1073741823 & longVolatile)) != ((int) ((longVolatile & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (objectVolatile2 == pq8Var) {
                        return Long.MAX_VALUE;
                    }
                }
                wxa wxaVar = (wxa) unsafe.getObjectVolatile(xxaVar, f);
                if (wxaVar != null) {
                    synchronized (wxaVar) {
                        vxa[] vxaVarArr = wxaVar.a;
                        vxaVar = vxaVarArr != null ? vxaVarArr[0] : null;
                    }
                    if (vxaVar != null) {
                        long jNanoTime = vxaVar.b - System.nanoTime();
                        if (jNanoTime >= 0) {
                            return jNanoTime;
                        }
                    }
                }
                return Long.MAX_VALUE;
            }
        }
        return 0L;
    }

    public void P(Runnable runnable) {
        Q();
        if (!R(runnable)) {
            pm8.j.P(runnable);
            return;
        }
        Thread threadT = T();
        if (Thread.currentThread() != threadT) {
            LockSupport.unpark(threadT);
        }
    }

    public final void Q() {
        vxa vxaVarC;
        wxa wxaVar = (wxa) rp.a.getObjectVolatile(this, f);
        if (wxaVar == null || wxaVar.b() == 0) {
            return;
        }
        long jNanoTime = System.nanoTime();
        do {
            synchronized (wxaVar) {
                try {
                    vxa[] vxaVarArr = wxaVar.a;
                    vxaVarC = null;
                    vxa vxaVar = vxaVarArr != null ? vxaVarArr[0] : null;
                    if (vxaVar != null) {
                        if (jNanoTime - vxaVar.b >= 0 ? R(vxaVar) : false) {
                            vxaVarC = wxaVar.c(0);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } while (vxaVarC != null);
    }

    public final boolean R(Runnable runnable) {
        Unsafe unsafe;
        Unsafe unsafe2;
        Unsafe unsafe3;
        while (true) {
            Unsafe unsafe4 = rp.a;
            long j = h;
            Object objectVolatile = unsafe4.getObjectVolatile(this, j);
            if (unsafe4.getIntVolatile(this, g) == 1) {
                return false;
            }
            if (objectVolatile == null) {
                do {
                    unsafe = rp.a;
                    if (unsafe.compareAndSwapObject(this, h, (Object) null, runnable)) {
                        return true;
                    }
                } while (unsafe.getObjectVolatile(this, j) == null);
            } else if (objectVolatile instanceof jcj) {
                jcj jcjVar = (jcj) objectVolatile;
                int iA = jcjVar.a(runnable);
                if (iA == 0) {
                    return true;
                }
                if (iA == 1) {
                    jcj jcjVarC = jcjVar.c();
                    do {
                        unsafe2 = rp.a;
                        if (unsafe2.compareAndSwapObject(this, h, objectVolatile, jcjVarC)) {
                            break;
                        }
                    } while (unsafe2.getObjectVolatile(this, j) == objectVolatile);
                } else if (iA == 2) {
                    return false;
                }
            } else {
                if (objectVolatile == vbh.c) {
                    return false;
                }
                jcj jcjVar2 = new jcj(8, true);
                jcjVar2.a((Runnable) objectVolatile);
                jcjVar2.a(runnable);
                do {
                    unsafe3 = rp.a;
                    if (unsafe3.compareAndSwapObject(this, h, objectVolatile, jcjVar2)) {
                        return true;
                    }
                } while (unsafe3.getObjectVolatile(this, j) == objectVolatile);
            }
        }
    }

    public abstract Thread T();

    public final boolean X() {
        x42 x42Var = this.d;
        if (x42Var != null ? x42Var.isEmpty() : true) {
            Unsafe unsafe = rp.a;
            wxa wxaVar = (wxa) unsafe.getObjectVolatile(this, f);
            if (wxaVar != null && wxaVar.b() != 0) {
                return false;
            }
            Object objectVolatile = unsafe.getObjectVolatile(this, h);
            if (objectVolatile != null) {
                if (objectVolatile instanceof jcj) {
                    long longVolatile = unsafe.getLongVolatile((jcj) objectVolatile, jcj.h);
                    return ((int) (1073741823 & longVolatile)) == ((int) ((longVolatile & 1152921503533105152L) >> 30));
                }
                if (objectVolatile == vbh.c) {
                }
            }
            return true;
        }
        return false;
    }

    public void Y(long j, vxa vxaVar) {
        pm8.j.Z(j, vxaVar);
    }

    public final void Z(long j, vxa vxaVar) {
        xxa xxaVar;
        int iB;
        Unsafe unsafe;
        Thread threadT;
        long j2 = f;
        Unsafe unsafe2 = rp.a;
        if (unsafe2.getIntVolatile(this, g) == 1) {
            xxaVar = this;
            iB = 1;
        } else {
            wxa wxaVar = (wxa) unsafe2.getObjectVolatile(this, j2);
            if (wxaVar == null) {
                wxa wxaVar2 = new wxa();
                wxaVar2.c = j;
                while (true) {
                    unsafe = rp.a;
                    xxaVar = this;
                    if (unsafe.compareAndSwapObject(xxaVar, f, (Object) null, wxaVar2) || unsafe.getObjectVolatile(xxaVar, j2) != null) {
                        break;
                    } else {
                        this = xxaVar;
                    }
                }
                Object objectVolatile = unsafe.getObjectVolatile(xxaVar, j2);
                objectVolatile.getClass();
                wxaVar = (wxa) objectVolatile;
                unsafe2 = unsafe;
            } else {
                xxaVar = this;
            }
            iB = vxaVar.b(j, wxaVar, xxaVar);
        }
        if (iB != 0) {
            if (iB == 1) {
                xxaVar.Y(j, vxaVar);
                return;
            } else {
                if (iB == 2) {
                    return;
                }
                k530.f("unexpected result");
                return;
            }
        }
        wxa wxaVar3 = (wxa) unsafe2.getObjectVolatile(xxaVar, j2);
        vxa vxaVar2 = null;
        if (wxaVar3 != null) {
            synchronized (wxaVar3) {
                vxa[] vxaVarArr = wxaVar3.a;
                vxaVar2 = vxaVarArr != null ? vxaVarArr[0] : null;
            }
        }
        if (vxaVar2 != vxaVar || Thread.currentThread() == (threadT = xxaVar.T())) {
            return;
        }
        LockSupport.unpark(threadT);
    }

    @Override // defpackage.io6
    public final void dispatch(CoroutineContext coroutineContext, Runnable runnable) {
        P(runnable);
    }

    @Override // defpackage.rt8
    public final void i(long j, d74 d74Var) {
        long j2 = 0;
        if (j > 0) {
            j2 = j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j;
        }
        if (j2 < 4611686018427387903L) {
            long jNanoTime = System.nanoTime();
            txa txaVar = new txa(this, j2 + jNanoTime, d74Var);
            Z(jNanoTime, txaVar);
            d74Var.t(new oj9(txaVar));
        }
    }

    @Override // defpackage.sxa
    public void shutdown() {
        pq8 pq8Var;
        Unsafe unsafe;
        vxa vxaVarC;
        mry.a.set(null);
        rp.a.putIntVolatile(this, g, 1);
        pq8 pq8Var2 = vbh.c;
        long j = h;
        loop0: while (true) {
            Object objectVolatile = rp.a.getObjectVolatile(this, j);
            if (objectVolatile == null) {
                while (true) {
                    Unsafe unsafe2 = rp.a;
                    pq8Var = pq8Var2;
                    if (unsafe2.compareAndSwapObject(this, h, (Object) null, pq8Var2)) {
                        break loop0;
                    } else if (unsafe2.getObjectVolatile(this, j) != null) {
                        break;
                    } else {
                        pq8Var2 = pq8Var;
                    }
                }
                pq8Var2 = pq8Var;
            } else {
                pq8Var = pq8Var2;
                if (objectVolatile instanceof jcj) {
                    ((jcj) objectVolatile).b();
                    break;
                }
                if (objectVolatile == pq8Var) {
                    break;
                }
                jcj jcjVar = new jcj(8, true);
                jcjVar.a((Runnable) objectVolatile);
                do {
                    unsafe = rp.a;
                    if (unsafe.compareAndSwapObject(this, h, objectVolatile, jcjVar)) {
                        break loop0;
                    }
                } while (unsafe.getObjectVolatile(this, j) == objectVolatile);
                pq8Var2 = pq8Var;
            }
        }
        while (G() <= 0) {
        }
        long jNanoTime = System.nanoTime();
        while (true) {
            wxa wxaVar = (wxa) rp.a.getObjectVolatile(this, f);
            if (wxaVar == null) {
                return;
            }
            synchronized (wxaVar) {
                vxaVarC = wxaVar.b() > 0 ? wxaVar.c(0) : null;
            }
            if (vxaVarC == null) {
                return;
            } else {
                Y(jNanoTime, vxaVarC);
            }
        }
    }
}
