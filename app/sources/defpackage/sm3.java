package defpackage;

import ch.qos.logback.classic.Level;
import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DispatchException;
import kotlinx.coroutines.channels.ClosedReceiveChannelException;
import kotlinx.coroutines.channels.ClosedSendChannelException;
import kotlinx.coroutines.internal.UndeliveredElementException;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class sm3 implements ch4 {
    public static final /* synthetic */ AtomicLongFieldUpdater e = AtomicLongFieldUpdater.newUpdater(sm3.class, "sendersAndCloseStatus$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater f;
    public static final /* synthetic */ AtomicLongFieldUpdater g;
    public static final /* synthetic */ AtomicLongFieldUpdater h;
    public static final /* synthetic */ AtomicReferenceFieldUpdater i;
    public static final /* synthetic */ AtomicReferenceFieldUpdater j;
    public static final /* synthetic */ AtomicReferenceFieldUpdater k;
    public static final /* synthetic */ long l;
    public static final /* synthetic */ long m;
    public static final /* synthetic */ long n;
    public static final /* synthetic */ long o;
    public static final /* synthetic */ long p;
    public static final /* synthetic */ long q;
    public static final /* synthetic */ long r;
    public static final /* synthetic */ long s;
    public static final /* synthetic */ long t;
    private volatile /* synthetic */ Object _closeCause$volatile;
    public final int b;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    public final Function1 c;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    public final km3 d;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    static {
        Unsafe unsafe = rp.a;
        t = unsafe.objectFieldOffset(sm3.class.getDeclaredField("sendersAndCloseStatus$volatile"));
        f = AtomicLongFieldUpdater.newUpdater(sm3.class, "receivers$volatile");
        r = unsafe.objectFieldOffset(sm3.class.getDeclaredField("receivers$volatile"));
        g = AtomicLongFieldUpdater.newUpdater(sm3.class, "bufferEnd$volatile");
        m = unsafe.objectFieldOffset(sm3.class.getDeclaredField("bufferEnd$volatile"));
        h = AtomicLongFieldUpdater.newUpdater(sm3.class, "completedExpandBuffersAndPauseFlag$volatile");
        p = unsafe.objectFieldOffset(sm3.class.getDeclaredField("completedExpandBuffersAndPauseFlag$volatile"));
        i = AtomicReferenceFieldUpdater.newUpdater(sm3.class, Object.class, "sendSegment$volatile");
        s = unsafe.objectFieldOffset(sm3.class.getDeclaredField("sendSegment$volatile"));
        j = AtomicReferenceFieldUpdater.newUpdater(sm3.class, Object.class, "receiveSegment$volatile");
        q = unsafe.objectFieldOffset(sm3.class.getDeclaredField("receiveSegment$volatile"));
        k = AtomicReferenceFieldUpdater.newUpdater(sm3.class, Object.class, "bufferEndSegment$volatile");
        n = unsafe.objectFieldOffset(sm3.class.getDeclaredField("bufferEndSegment$volatile"));
        l = unsafe.objectFieldOffset(sm3.class.getDeclaredField("_closeCause$volatile"));
        o = unsafe.objectFieldOffset(sm3.class.getDeclaredField("closeHandler$volatile"));
    }

    public sm3(int i2, Function1 function1) {
        long j2;
        this.b = i2;
        this.c = function1;
        if (i2 < 0) {
            wg3.l(d6e.h(i2, "Invalid channel capacity: ", ", should be >=0"));
            throw null;
        }
        th4 th4Var = um3.a;
        if (i2 != 0) {
            j2 = i2 != Integer.MAX_VALUE ? i2 : Long.MAX_VALUE;
        } else {
            j2 = 0;
        }
        this.bufferEnd$volatile = j2;
        this.completedExpandBuffersAndPauseFlag$volatile = j();
        th4 th4Var2 = new th4(0L, null, this, 3);
        this.sendSegment$volatile = th4Var2;
        this.receiveSegment$volatile = th4Var2;
        if (y()) {
            th4Var2 = um3.a;
            th4Var2.getClass();
        }
        this.bufferEndSegment$volatile = th4Var2;
        this.d = function1 != null ? new km3((Object) this, (byte) 0) : null;
        this._closeCause$volatile = um3.s;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static Object C(sm3 sm3Var, yk6 yk6Var) {
        qm3 qm3Var;
        th4 th4Var;
        if (yk6Var instanceof qm3) {
            qm3Var = (qm3) yk6Var;
            int i2 = qm3Var.j;
            if ((i2 & Level.ALL_INT) != 0) {
                qm3Var.j = i2 - Level.ALL_INT;
            } else {
                qm3Var = new qm3(sm3Var, yk6Var);
            }
        } else {
            qm3Var = new qm3(sm3Var, yk6Var);
        }
        qm3 qm3Var2 = qm3Var;
        Object obj = qm3Var2.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = qm3Var2.j;
        if (i3 != 0) {
            if (i3 == 1) {
                hzg.W(obj);
                return ((sh4) obj).a;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        if (sm3Var == null) {
            rbc.f();
            return null;
        }
        th4 th4Var2 = (th4) rp.a.getObjectVolatile(sm3Var, q);
        while (!sm3Var.w()) {
            long andIncrement = f.getAndIncrement(sm3Var);
            long j2 = um3.b;
            long j3 = andIncrement / j2;
            int i4 = (int) (andIncrement % j2);
            if (th4Var2.e != j3) {
                th4 th4VarH = sm3Var.h(j3, th4Var2);
                if (th4VarH == null) {
                    continue;
                } else {
                    th4Var = th4VarH;
                }
            } else {
                th4Var = th4Var2;
            }
            sm3 sm3Var2 = sm3Var;
            Object objI = sm3Var2.I(th4Var, i4, andIncrement, null);
            if (objI == um3.m) {
                k530.f("unexpected");
                return null;
            }
            if (objI != um3.o) {
                if (objI != um3.n) {
                    th4Var.b();
                    return objI;
                }
                qm3Var2.j = 1;
                Object objD = sm3Var2.D(th4Var, i4, andIncrement, qm3Var2);
                return objD == vo6Var ? vo6Var : objD;
            }
            if (andIncrement < sm3Var2.r()) {
                th4Var.b();
            }
            sm3Var = sm3Var2;
            th4Var2 = th4Var;
        }
        return new qh4(sm3Var.m());
    }

    public final Object A(Object obj, Continuation continuation) {
        UndeliveredElementException undeliveredElementExceptionC;
        d74 d74Var = new d74(1, ozg.b(continuation));
        d74Var.q();
        Function1 function1 = this.c;
        if (function1 == null || (undeliveredElementExceptionC = rzi.C(function1, obj, null)) == null) {
            Throwable thQ = q();
            ect ectVar = gct.c;
            d74Var.resumeWith(new fct(thQ));
        } else {
            lza.a(undeliveredElementExceptionC, q());
            ect ectVar2 = gct.c;
            d74Var.resumeWith(new fct(undeliveredElementExceptionC));
        }
        Object objO = d74Var.o();
        return objO == vo6.COROUTINE_SUSPENDED ? objO : Unit.a;
    }

    public final void B(Object obj, d74 d74Var) {
        Function1 function1 = this.c;
        if (function1 != null) {
            rzi.B(function1, obj, d74Var.f);
        }
        Throwable thQ = q();
        ect ectVar = gct.c;
        d74Var.resumeWith(new fct(thQ));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object D(th4 th4Var, int i2, long j2, yk6 yk6Var) {
        rm3 rm3Var;
        sh4 sh4Var;
        if (yk6Var instanceof rm3) {
            rm3Var = (rm3) yk6Var;
            int i3 = rm3Var.j;
            if ((i3 & Level.ALL_INT) != 0) {
                rm3Var.j = i3 - Level.ALL_INT;
            } else {
                rm3Var = new rm3(this, yk6Var);
            }
        } else {
            rm3Var = new rm3(this, yk6Var);
        }
        Object objO = rm3Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i4 = rm3Var.j;
        q31 q31Var = null;
        if (i4 == 0) {
            hzg.W(objO);
            rm3Var.j = 1;
            d74 d74VarI = uq50.I(ozg.b(rm3Var));
            try {
                c3s c3sVar = new c3s(d74VarI);
                Object objI = I(th4Var, i2, j2, c3sVar);
                if (objI != um3.m) {
                    Object obj = um3.o;
                    Function1 function1 = this.c;
                    if (objI == obj) {
                        if (j2 < r()) {
                            th4Var.b();
                        }
                        th4 th4Var2 = (th4) rp.a.getObjectVolatile(this, q);
                        while (true) {
                            if (w()) {
                                ect ectVar = gct.c;
                                d74VarI.resumeWith(new sh4(new qh4(m())));
                                break;
                            }
                            long andIncrement = f.getAndIncrement(this);
                            long j3 = um3.b;
                            long j4 = andIncrement / j3;
                            int i5 = (int) (andIncrement % j3);
                            if (th4Var2.e != j4) {
                                th4 th4VarH = h(j4, th4Var2);
                                if (th4VarH != null) {
                                    th4Var2 = th4VarH;
                                }
                            }
                            Object objI2 = I(th4Var2, i5, andIncrement, c3sVar);
                            if (objI2 == um3.m) {
                                c3sVar.b(th4Var2, i5);
                                break;
                            }
                            if (objI2 == um3.o) {
                                if (andIncrement < r()) {
                                    th4Var2.b();
                                }
                            } else {
                                if (objI2 == um3.n) {
                                    throw new IllegalStateException("unexpected");
                                }
                                th4Var2.b();
                                sh4Var = new sh4(objI2);
                                if (function1 != null) {
                                    q31Var = new q31(this, (byte) 2);
                                }
                            }
                        }
                    } else {
                        th4Var.b();
                        sh4Var = new sh4(objI);
                        if (function1 != null) {
                            q31Var = new q31(this, (byte) 2);
                        }
                    }
                    d74VarI.v(sh4Var, q31Var);
                    break;
                }
                c3sVar.b(th4Var, i2);
                objO = d74VarI.o();
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                if (objO == vo6Var) {
                    return vo6Var;
                }
            } catch (Throwable th) {
                d74VarI.A();
                throw th;
            }
        } else {
            if (i4 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objO);
        }
        return ((sh4) objO).a;
    }

    public final void E(wdv wdvVar) {
        th4 th4Var;
        th4 th4Var2 = (th4) rp.a.getObjectVolatile(this, q);
        while (!this.w()) {
            long andIncrement = f.getAndIncrement(this);
            long j2 = um3.b;
            long j3 = andIncrement / j2;
            int i2 = (int) (andIncrement % j2);
            if (th4Var2.e != j3) {
                th4 th4VarH = this.h(j3, th4Var2);
                if (th4VarH == null) {
                    continue;
                } else {
                    th4Var = th4VarH;
                }
            } else {
                th4Var = th4Var2;
            }
            Object objI = this.I(th4Var, i2, andIncrement, wdvVar);
            th4Var2 = th4Var;
            if (objI == um3.m) {
                hq20 hq20Var = wdvVar instanceof hq20 ? wdvVar : null;
                if (hq20Var != null) {
                    hq20Var.b(th4Var2, i2);
                    return;
                }
                return;
            }
            if (objI != um3.o) {
                if (objI == um3.n) {
                    k530.f("unexpected");
                    return;
                } else {
                    th4Var2.b();
                    wdvVar.f = objI;
                    return;
                }
            }
            if (andIncrement < this.r()) {
                th4Var2.b();
            }
            this = this;
            wdvVar = wdvVar;
        }
        wdvVar.f = um3.l;
    }

    public final void F(hq20 hq20Var, boolean z) {
        if (hq20Var instanceof c74) {
            Continuation continuation = (Continuation) hq20Var;
            ect ectVar = gct.c;
            continuation.resumeWith(new fct(z ? o() : q()));
            return;
        }
        if (hq20Var instanceof c3s) {
            d74 d74Var = ((c3s) hq20Var).b;
            ect ectVar2 = gct.c;
            d74Var.resumeWith(new sh4(new qh4(m())));
            return;
        }
        if (!(hq20Var instanceof lm3)) {
            if (hq20Var instanceof wdv) {
                ((wdv) hq20Var).i(this, um3.l);
                return;
            } else {
                lr6.i(hq20Var, "Unexpected waiter: ");
                return;
            }
        }
        lm3 lm3Var = (lm3) hq20Var;
        d74 d74Var2 = lm3Var.c;
        d74Var2.getClass();
        lm3Var.c = null;
        lm3Var.b = um3.l;
        Throwable thM = lm3Var.d.m();
        if (thM == null) {
            ect ectVar3 = gct.c;
            d74Var2.resumeWith(Boolean.FALSE);
        } else {
            ect ectVar4 = gct.c;
            d74Var2.resumeWith(new fct(thM));
        }
    }

    public final boolean G(Object obj, Object obj2) throws DispatchException {
        y3e q31Var;
        if (obj instanceof wdv) {
            return ((wdv) obj).i(this, obj2) == 0;
        }
        boolean z = obj instanceof c3s;
        Function1 function1 = this.c;
        if (z) {
            d74 d74Var = ((c3s) obj).b;
            sh4 sh4Var = new sh4(obj2);
            q31Var = function1 != null ? new q31(this, (byte) 2) : null;
            th4 th4Var = um3.a;
            pq8 pq8VarR = d74Var.r(sh4Var, q31Var);
            if (pq8VarR == null) {
                return false;
            }
            d74Var.x(pq8VarR);
            return true;
        }
        if (!(obj instanceof lm3)) {
            if (!(obj instanceof c74)) {
                lr6.i(obj, "Unexpected receiver type: ");
                return false;
            }
            c74 c74Var = (c74) obj;
            q31Var = function1 != null ? new q31(this, (byte) 1) : null;
            th4 th4Var2 = um3.a;
            pq8 pq8VarR2 = c74Var.r(obj2, q31Var);
            if (pq8VarR2 == null) {
                return false;
            }
            c74Var.x(pq8VarR2);
            return true;
        }
        lm3 lm3Var = (lm3) obj;
        d74 d74Var2 = lm3Var.c;
        d74Var2.getClass();
        lm3Var.c = null;
        lm3Var.b = obj2;
        Boolean bool = Boolean.TRUE;
        Function1 function2 = lm3Var.d.c;
        q31Var = function2 != null ? new vr(function2, obj2, (byte) 5) : null;
        th4 th4Var3 = um3.a;
        pq8 pq8VarR3 = d74Var2.r(bool, q31Var);
        if (pq8VarR3 == null) {
            return false;
        }
        d74Var2.x(pq8VarR3);
        return true;
    }

    public final boolean H(Object obj, th4 th4Var, int i2) {
        xz00 xz00Var;
        if (obj instanceof c74) {
            c74 c74Var = (c74) obj;
            Unit unit = Unit.a;
            th4 th4Var2 = um3.a;
            pq8 pq8VarR = c74Var.r(unit, null);
            if (pq8VarR == null) {
                return false;
            }
            c74Var.x(pq8VarR);
            return true;
        }
        if (!(obj instanceof wdv)) {
            lr6.i(obj, "Unexpected waiter: ");
            return false;
        }
        int i3 = ((wdv) obj).i(this, Unit.a);
        if (i3 == 0) {
            xz00Var = xz00.SUCCESSFUL;
        } else if (i3 == 1) {
            xz00Var = xz00.REREGISTER;
        } else if (i3 == 2) {
            xz00Var = xz00.CANCELLED;
        } else {
            if (i3 != 3) {
                throw new IllegalStateException(("Unexpected internal result: " + i3).toString());
            }
            xz00Var = xz00.ALREADY_SELECTED;
        }
        if (xz00Var == xz00.REREGISTER) {
            th4Var.n(i2, null);
        }
        return xz00Var == xz00.SUCCESSFUL;
    }

    public final Object I(th4 th4Var, int i2, long j2, Object obj) {
        Object objL = th4Var.l(i2);
        AtomicReferenceArray atomicReferenceArray = th4Var.i;
        long j3 = t;
        if (objL == null) {
            if (j2 >= (rp.a.getLongVolatile(this, j3) & 1152921504606846975L)) {
                if (obj == null) {
                    return um3.n;
                }
                if (th4Var.k(i2, objL, obj)) {
                    g();
                    return um3.m;
                }
            }
        } else if (objL == um3.d && th4Var.k(i2, objL, um3.i)) {
            g();
            Object obj2 = atomicReferenceArray.get(i2 * 2);
            th4Var.n(i2, null);
            return obj2;
        }
        while (true) {
            Object objL2 = th4Var.l(i2);
            if (objL2 == null || objL2 == um3.e) {
                if (j2 < (rp.a.getLongVolatile(this, j3) & 1152921504606846975L)) {
                    if (th4Var.k(i2, objL2, um3.h)) {
                        g();
                        return um3.o;
                    }
                } else {
                    if (obj == null) {
                        return um3.n;
                    }
                    if (th4Var.k(i2, objL2, obj)) {
                        g();
                        return um3.m;
                    }
                }
            } else if (objL2 != um3.d) {
                pq8 pq8Var = um3.j;
                if (objL2 == pq8Var) {
                    return um3.o;
                }
                if (objL2 == um3.h) {
                    return um3.o;
                }
                if (objL2 == um3.l) {
                    g();
                    return um3.o;
                }
                if (objL2 != um3.g && th4Var.k(i2, objL2, um3.f)) {
                    boolean z = objL2 instanceof iq20;
                    if (z) {
                        objL2 = ((iq20) objL2).a;
                    }
                    if (H(objL2, th4Var, i2)) {
                        th4Var.o(i2, um3.i);
                        g();
                        Object obj3 = atomicReferenceArray.get(i2 * 2);
                        th4Var.n(i2, null);
                        return obj3;
                    }
                    th4Var.o(i2, pq8Var);
                    th4Var.i();
                    if (z) {
                        g();
                    }
                    return um3.o;
                }
            } else if (th4Var.k(i2, objL2, um3.i)) {
                g();
                Object obj4 = atomicReferenceArray.get(i2 * 2);
                th4Var.n(i2, null);
                return obj4;
            }
        }
    }

    public final int J(th4 th4Var, int i2, Object obj, long j2, Object obj2, boolean z) {
        th4Var.n(i2, obj);
        if (z) {
            return K(th4Var, i2, obj, j2, obj2, z);
        }
        Object objL = th4Var.l(i2);
        if (objL == null) {
            if (b(j2)) {
                if (th4Var.k(i2, null, um3.d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (th4Var.k(i2, null, obj2)) {
                    return 2;
                }
            }
        } else if (objL instanceof hq20) {
            th4Var.n(i2, null);
            if (G(objL, obj)) {
                th4Var.o(i2, um3.i);
                return 0;
            }
            pq8 pq8Var = um3.k;
            if (th4Var.i.getAndSet((i2 * 2) + 1, pq8Var) == pq8Var) {
                return 5;
            }
            th4Var.m(i2, true);
            return 5;
        }
        return K(th4Var, i2, obj, j2, obj2, z);
    }

    public final int K(th4 th4Var, int i2, Object obj, long j2, Object obj2, boolean z) {
        while (true) {
            Object objL = th4Var.l(i2);
            if (objL == null) {
                if (!b(j2) || z) {
                    if (z) {
                        if (th4Var.k(i2, null, um3.j)) {
                            th4Var.i();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (th4Var.k(i2, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (th4Var.k(i2, null, um3.d)) {
                    break;
                }
            } else {
                if (objL != um3.e) {
                    pq8 pq8Var = um3.k;
                    if (objL == pq8Var) {
                        th4Var.n(i2, null);
                        return 5;
                    }
                    if (objL == um3.h) {
                        th4Var.n(i2, null);
                        return 5;
                    }
                    if (objL == um3.l) {
                        th4Var.n(i2, null);
                        isClosedForSend();
                        return 4;
                    }
                    th4Var.n(i2, null);
                    if (objL instanceof iq20) {
                        objL = ((iq20) objL).a;
                    }
                    if (G(objL, obj)) {
                        th4Var.o(i2, um3.i);
                        return 0;
                    }
                    if (th4Var.i.getAndSet((i2 * 2) + 1, pq8Var) != pq8Var) {
                        th4Var.m(i2, true);
                    }
                    return 5;
                }
                if (th4Var.k(i2, objL, um3.d)) {
                    break;
                }
            }
        }
        return 1;
    }

    public final void L(long j2) {
        sm3 sm3Var = this;
        if (sm3Var.y()) {
            return;
        }
        while (sm3Var.j() <= j2) {
            sm3Var = this;
        }
        int i2 = um3.c;
        int i3 = 0;
        while (true) {
            long j3 = p;
            if (i3 < i2) {
                long j4 = sm3Var.j();
                if (j4 == (rp.a.getLongVolatile(sm3Var, j3) & 4611686018427387903L) && j4 == sm3Var.j()) {
                    return;
                } else {
                    i3++;
                }
            } else {
                while (true) {
                    Unsafe unsafe = rp.a;
                    long longVolatile = unsafe.getLongVolatile(sm3Var, j3);
                    if (unsafe.compareAndSwapLong(sm3Var, p, longVolatile, 4611686018427387904L + (longVolatile & 4611686018427387903L))) {
                        break;
                    } else {
                        sm3Var = this;
                    }
                }
                while (true) {
                    long j5 = sm3Var.j();
                    Unsafe unsafe2 = rp.a;
                    long longVolatile2 = unsafe2.getLongVolatile(sm3Var, j3);
                    long j6 = longVolatile2 & 4611686018427387903L;
                    boolean z = (longVolatile2 & 4611686018427387904L) != 0;
                    if (j5 == j6 && j5 == sm3Var.j()) {
                        break;
                    }
                    if (z) {
                        sm3Var = this;
                    } else {
                        sm3Var = this;
                        unsafe2.compareAndSwapLong(sm3Var, p, longVolatile2, j6 + 4611686018427387904L);
                    }
                }
                while (true) {
                    Unsafe unsafe3 = rp.a;
                    long longVolatile3 = unsafe3.getLongVolatile(sm3Var, j3);
                    if (unsafe3.compareAndSwapLong(sm3Var, p, longVolatile3, longVolatile3 & 4611686018427387903L)) {
                        return;
                    } else {
                        sm3Var = this;
                    }
                }
            }
        }
    }

    @Override // defpackage.d3s
    public final void a(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        c(cancellationException, true);
    }

    public final boolean b(long j2) {
        return j2 < j() || j2 < p() + ((long) this.b);
    }

    public final boolean c(Throwable th, boolean z) {
        boolean z2;
        Unsafe unsafe;
        long j2;
        long longVolatile;
        long j3;
        Object objectVolatile;
        Unsafe unsafe2;
        Unsafe unsafe3;
        long j4;
        long longVolatile2;
        Unsafe unsafe4;
        long j5;
        long longVolatile3;
        if (z) {
            do {
                unsafe4 = rp.a;
                j5 = t;
                longVolatile3 = unsafe4.getLongVolatile(this, j5);
                if (((int) (longVolatile3 >> 60)) != 0) {
                    break;
                }
                th4 th4Var = um3.a;
            } while (!unsafe4.compareAndSwapLong(this, j5, longVolatile3, (longVolatile3 & 1152921504606846975L) + 1152921504606846976L));
        }
        pq8 pq8Var = um3.s;
        while (true) {
            Unsafe unsafe5 = rp.a;
            long j6 = l;
            if (unsafe5.compareAndSwapObject(this, j6, pq8Var, th)) {
                z2 = true;
                break;
            }
            if (unsafe5.getObjectVolatile(this, j6) != pq8Var) {
                z2 = false;
                break;
            }
        }
        if (z) {
            do {
                unsafe3 = rp.a;
                j4 = t;
                longVolatile2 = unsafe3.getLongVolatile(this, j4);
            } while (!unsafe3.compareAndSwapLong(this, j4, longVolatile2, (longVolatile2 & 1152921504606846975L) + 3458764513820540928L));
        } else {
            do {
                unsafe = rp.a;
                j2 = t;
                longVolatile = unsafe.getLongVolatile(this, j2);
                int i2 = (int) (longVolatile >> 60);
                if (i2 == 0) {
                    j3 = (longVolatile & 1152921504606846975L) + 2305843009213693952L;
                } else {
                    if (i2 != 1) {
                        break;
                    }
                    j3 = (longVolatile & 1152921504606846975L) + 3458764513820540928L;
                }
            } while (!unsafe.compareAndSwapLong(this, j2, longVolatile, j3));
        }
        isClosedForSend();
        if (z2) {
            loop3: while (true) {
                Unsafe unsafe6 = rp.a;
                long j7 = o;
                objectVolatile = unsafe6.getObjectVolatile(this, j7);
                pq8 pq8Var2 = objectVolatile == null ? um3.q : um3.r;
                do {
                    unsafe2 = rp.a;
                    if (unsafe2.compareAndSwapObject(this, o, objectVolatile, pq8Var2)) {
                        break loop3;
                    }
                } while (unsafe2.getObjectVolatile(this, j7) == objectVolatile);
            }
            if (objectVolatile != null) {
                p310.e(1, objectVolatile);
                ((Function1) objectVolatile).invoke(m());
                return z2;
            }
        }
        return z2;
    }

    @Override // defpackage.yiv
    public final boolean close(Throwable th) {
        return c(th, false);
    }

    @Override // defpackage.d3s
    public final Object d(lwx lwxVar) {
        return C(this, lwxVar);
    }

    public final th4 e(long j2) {
        fn5 fn5Var;
        long j3;
        Unsafe unsafe;
        long j4;
        Unsafe unsafe2 = rp.a;
        Object objectVolatile = unsafe2.getObjectVolatile(this, n);
        th4 th4Var = (th4) unsafe2.getObjectVolatile(this, s);
        if (th4Var.e > ((th4) objectVolatile).e) {
            objectVolatile = th4Var;
        }
        th4 th4Var2 = (th4) unsafe2.getObjectVolatile(this, q);
        if (th4Var2.e > ((th4) objectVolatile).e) {
            objectVolatile = th4Var2;
        }
        fn5 fn5Var2 = (fn5) objectVolatile;
        loop0: while (true) {
            fn5Var = fn5Var2;
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = fn5.b;
                fn5Var.getClass();
                Object objectVolatile2 = rp.a.getObjectVolatile(fn5Var, fn5.c);
                pq8 pq8Var = cn1.b;
                if (objectVolatile2 == pq8Var) {
                    break loop0;
                }
                fn5Var2 = (fn5) objectVolatile2;
                if (fn5Var2 == null) {
                    do {
                        unsafe = rp.a;
                        j4 = fn5.c;
                        if (unsafe.compareAndSwapObject(fn5Var, j4, (Object) null, pq8Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(fn5Var, j4) == null);
                }
            }
        }
        th4 th4Var3 = (th4) fn5Var;
        if (x()) {
            th4 th4Var4 = th4Var3;
            loop3: while (true) {
                int i2 = um3.b - 1;
                while (true) {
                    if (-1 < i2) {
                        j3 = (th4Var4.e * ((long) um3.b)) + ((long) i2);
                        if (j3 >= p()) {
                            while (true) {
                                Object objL = th4Var4.l(i2);
                                if (objL != null && objL != um3.e) {
                                    if (objL != um3.d) {
                                        break;
                                    }
                                    break loop3;
                                }
                                if (th4Var4.k(i2, objL, um3.l)) {
                                    th4Var4.i();
                                    break;
                                }
                            }
                            i2--;
                        }
                    } else {
                        th4Var4 = (th4) ((fn5) rp.a.getObjectVolatile(th4Var4, fn5.d));
                        if (th4Var4 == null) {
                        }
                    }
                    j3 = -1;
                    break;
                }
            }
            if (j3 != -1) {
                f(j3);
            }
        }
        Object objK = null;
        loop6: for (th4 th4Var5 = th4Var3; th4Var5 != null; th4Var5 = (th4) ((fn5) rp.a.getObjectVolatile(th4Var5, fn5.d))) {
            for (int i3 = um3.b - 1; -1 < i3; i3--) {
                if ((th4Var5.e * ((long) um3.b)) + ((long) i3) < j2) {
                    break loop6;
                }
                while (true) {
                    Object objL2 = th4Var5.l(i3);
                    if (objL2 != null && objL2 != um3.e) {
                        if (!(objL2 instanceof iq20)) {
                            if (!(objL2 instanceof hq20)) {
                                break;
                            }
                            if (th4Var5.k(i3, objL2, um3.l)) {
                                objK = hzg.K(objK, objL2);
                                th4Var5.m(i3, true);
                                break;
                            }
                        } else {
                            if (th4Var5.k(i3, objL2, um3.l)) {
                                objK = hzg.K(objK, ((iq20) objL2).a);
                                th4Var5.m(i3, true);
                                break;
                            }
                        }
                    } else {
                        if (th4Var5.k(i3, objL2, um3.l)) {
                            th4Var5.i();
                            break;
                        }
                    }
                }
            }
        }
        if (objK != null) {
            if (!(objK instanceof ArrayList)) {
                F((hq20) objK, true);
                return th4Var3;
            }
            ArrayList arrayList = (ArrayList) objK;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                F((hq20) arrayList.get(size), true);
            }
        }
        return th4Var3;
    }

    public final void f(long j2) {
        UndeliveredElementException undeliveredElementExceptionC;
        th4 th4Var = (th4) rp.a.getObjectVolatile(this, q);
        while (true) {
            Unsafe unsafe = rp.a;
            long j3 = r;
            long longVolatile = unsafe.getLongVolatile(this, j3);
            if (j2 < Math.max(((long) this.b) + longVolatile, this.j())) {
                return;
            }
            this = this;
            if (unsafe.compareAndSwapLong(this, j3, longVolatile, 1 + longVolatile)) {
                long j4 = um3.b;
                long j5 = longVolatile / j4;
                int i2 = (int) (longVolatile % j4);
                if (th4Var.e != j5) {
                    th4 th4VarH = this.h(j5, th4Var);
                    if (th4VarH != null) {
                        th4Var = th4VarH;
                    }
                }
                th4 th4Var2 = th4Var;
                Object objI = this.I(th4Var2, i2, longVolatile, null);
                if (objI != um3.o) {
                    th4Var2.b();
                    Function1 function1 = this.c;
                    if (function1 != null && (undeliveredElementExceptionC = rzi.C(function1, objI, null)) != null) {
                        throw undeliveredElementExceptionC;
                    }
                } else if (longVolatile < this.r()) {
                    th4Var2.b();
                }
                th4Var = th4Var2;
            }
        }
    }

    public final void g() {
        long j2;
        Object objN;
        if (y()) {
            return;
        }
        Unsafe unsafe = rp.a;
        long j3 = n;
        th4 th4Var = (th4) unsafe.getObjectVolatile(this, j3);
        while (true) {
            long andIncrement = g.getAndIncrement(this);
            long j4 = andIncrement / ((long) um3.b);
            if (r() <= andIncrement) {
                if (th4Var.e < j4 && th4Var.c() != null) {
                    z(j4, th4Var);
                }
                t(1L);
                return;
            }
            if (th4Var.e != j4) {
                tm3 tm3Var = tm3.b;
                while (true) {
                    objN = cn1.N(th4Var, j4, tm3Var);
                    if (p45.R(objN)) {
                        j2 = j3;
                        break;
                    }
                    nbv nbvVarP = p45.P(objN);
                    while (true) {
                        nbv nbvVar = (nbv) rp.a.getObjectVolatile(this, j3);
                        j2 = j3;
                        if (nbvVar.e >= nbvVarP.e) {
                            break;
                        }
                        if (!nbvVarP.j()) {
                            break;
                        }
                        if (jg3.s(this, nbvVar, nbvVarP)) {
                            if (!nbvVar.f()) {
                                break;
                            }
                            nbvVar.e();
                            break;
                        } else {
                            if (nbvVarP.f()) {
                                nbvVarP.e();
                            }
                            j3 = j2;
                        }
                    }
                    j3 = j2;
                }
                th4 th4Var2 = null;
                if (p45.R(objN)) {
                    isClosedForSend();
                    z(j4, th4Var);
                    t(1L);
                } else {
                    th4 th4Var3 = (th4) p45.P(objN);
                    long j5 = th4Var3.e;
                    if (j5 > j4) {
                        long j6 = ((long) um3.b) * j5;
                        if (rp.a.compareAndSwapLong(this, m, 1 + andIncrement, j6)) {
                            t(j6 - andIncrement);
                        } else {
                            t(1L);
                        }
                    } else {
                        th4Var2 = th4Var3;
                    }
                }
                if (th4Var2 == null) {
                    continue;
                } else {
                    th4Var = th4Var2;
                }
                j3 = j2;
            } else {
                j2 = j3;
            }
            int i2 = (int) (andIncrement % ((long) um3.b));
            Object objL = th4Var.l(i2);
            boolean z = objL instanceof hq20;
            long j7 = r;
            if (!z || andIncrement < rp.a.getLongVolatile(this, j7) || !th4Var.k(i2, objL, um3.g)) {
                while (true) {
                    Object objL2 = th4Var.l(i2);
                    if (objL2 instanceof hq20) {
                        if (andIncrement < rp.a.getLongVolatile(this, j7)) {
                            if (th4Var.k(i2, objL2, new iq20((hq20) objL2))) {
                                t(1L);
                                return;
                            }
                        } else if (th4Var.k(i2, objL2, um3.g)) {
                            if (!H(objL2, th4Var, i2)) {
                                th4Var.o(i2, um3.j);
                                th4Var.i();
                                break;
                            } else {
                                th4Var.o(i2, um3.d);
                                t(1L);
                                return;
                            }
                        }
                    } else {
                        if (objL2 == um3.j) {
                            break;
                        }
                        if (objL2 == null) {
                            if (th4Var.k(i2, objL2, um3.e)) {
                                t(1L);
                                return;
                            }
                        } else if (objL2 == um3.d || objL2 == um3.h || objL2 == um3.i || objL2 == um3.k || objL2 == um3.l) {
                            t(1L);
                            return;
                        } else if (objL2 != um3.f) {
                            lr6.i(objL2, "Unexpected cell state: ");
                            return;
                        }
                    }
                }
                t(1L);
            } else if (H(objL, th4Var, i2)) {
                th4Var.o(i2, um3.d);
                t(1L);
                return;
            } else {
                th4Var.o(i2, um3.j);
                th4Var.i();
                t(1L);
            }
            j3 = j2;
        }
    }

    public final th4 h(long j2, th4 th4Var) {
        Object objN;
        th4 th4Var2;
        Unsafe unsafe;
        long j3;
        long longVolatile;
        Unsafe unsafe2;
        th4 th4Var3 = um3.a;
        tm3 tm3Var = tm3.b;
        loop0: while (true) {
            objN = cn1.N(th4Var, j2, tm3Var);
            if (!p45.R(objN)) {
                nbv nbvVarP = p45.P(objN);
                while (true) {
                    Unsafe unsafe3 = rp.a;
                    long j4 = q;
                    nbv nbvVar = (nbv) unsafe3.getObjectVolatile(this, j4);
                    if (nbvVar.e >= nbvVarP.e) {
                        break loop0;
                    }
                    if (!nbvVarP.j()) {
                        break;
                    }
                    do {
                        unsafe2 = rp.a;
                        if (unsafe2.compareAndSwapObject(this, q, nbvVar, nbvVarP)) {
                            if (!nbvVar.f()) {
                                break loop0;
                            }
                            nbvVar.e();
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(this, j4) == nbvVar);
                    if (nbvVarP.f()) {
                        nbvVarP.e();
                    }
                }
            } else {
                break;
            }
        }
        if (p45.R(objN)) {
            isClosedForSend();
            if (th4Var.e * ((long) um3.b) < r()) {
                th4Var.b();
                return null;
            }
        } else {
            th4 th4Var4 = (th4) p45.P(objN);
            long j5 = th4Var4.e;
            if (y() || j2 > j() / ((long) um3.b)) {
                th4Var2 = th4Var4;
                break;
            }
            loop3: while (true) {
                Unsafe unsafe4 = rp.a;
                long j6 = n;
                nbv nbvVar2 = (nbv) unsafe4.getObjectVolatile(this, j6);
                if (nbvVar2.e >= j5 || !th4Var4.j()) {
                    th4Var2 = th4Var4;
                    break;
                }
                while (true) {
                    Unsafe unsafe5 = rp.a;
                    th4Var2 = th4Var4;
                    if (unsafe5.compareAndSwapObject(this, n, nbvVar2, th4Var4)) {
                        if (!nbvVar2.f()) {
                            break loop3;
                        }
                        nbvVar2.e();
                        break loop3;
                    }
                    if (unsafe5.getObjectVolatile(this, j6) != nbvVar2) {
                        break;
                    }
                    th4Var4 = th4Var2;
                }
                if (th4Var2.f()) {
                    th4Var2.e();
                }
                th4Var4 = th4Var2;
            }
            if (j5 <= j2) {
                return th4Var2;
            }
            long j7 = j5 * ((long) um3.b);
            do {
                unsafe = rp.a;
                j3 = r;
                longVolatile = unsafe.getLongVolatile(this, j3);
                if (longVolatile >= j7) {
                    break;
                }
            } while (!unsafe.compareAndSwapLong(this, j3, longVolatile, j7));
            if (j5 * ((long) um3.b) < r()) {
                th4Var2.b();
            }
        }
        return null;
    }

    public final th4 i(long j2, th4 th4Var) {
        Object objN;
        th4 th4Var2;
        long j3;
        Unsafe unsafe;
        sm3 sm3Var = this;
        th4 th4Var3 = um3.a;
        tm3 tm3Var = tm3.b;
        loop0: while (true) {
            objN = cn1.N(th4Var, j2, tm3Var);
            if (!p45.R(objN)) {
                nbv nbvVarP = p45.P(objN);
                while (true) {
                    Unsafe unsafe2 = rp.a;
                    long j4 = s;
                    nbv nbvVar = (nbv) unsafe2.getObjectVolatile(sm3Var, j4);
                    if (nbvVar.e >= nbvVarP.e) {
                        break loop0;
                    }
                    if (!nbvVarP.j()) {
                        break;
                    }
                    do {
                        unsafe = rp.a;
                        if (unsafe.compareAndSwapObject(sm3Var, s, nbvVar, nbvVarP)) {
                            if (!nbvVar.f()) {
                                break loop0;
                            }
                            nbvVar.e();
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(sm3Var, j4) == nbvVar);
                    if (nbvVarP.f()) {
                        nbvVarP.e();
                    }
                }
            } else {
                break;
            }
        }
        th4 th4Var4 = null;
        if (p45.R(objN)) {
            sm3Var.isClosedForSend();
            if (th4Var.e * ((long) um3.b) >= sm3Var.p()) {
                return null;
            }
            th4Var.b();
            return null;
        }
        th4 th4Var5 = (th4) p45.P(objN);
        long j5 = th4Var5.e;
        if (j5 <= j2) {
            return th4Var5;
        }
        long j6 = j5 * ((long) um3.b);
        while (true) {
            Unsafe unsafe3 = rp.a;
            long j7 = t;
            long longVolatile = unsafe3.getLongVolatile(sm3Var, j7);
            long j8 = 1152921504606846975L & longVolatile;
            if (j8 >= j6) {
                th4Var2 = th4Var4;
                j3 = j5;
                break;
            }
            th4Var2 = th4Var4;
            j3 = j5;
            if (unsafe3.compareAndSwapLong(sm3Var, j7, longVolatile, j8 + (((long) ((int) (longVolatile >> 60))) << 60))) {
                break;
            }
            sm3Var = this;
            th4Var4 = th4Var2;
            j5 = j3;
        }
        if (j3 * ((long) um3.b) >= p()) {
            return th4Var2;
        }
        th4Var5.b();
        return th4Var2;
    }

    @Override // defpackage.yiv
    public final void invokeOnClose(Function1 function1) {
        Unsafe unsafe;
        while (true) {
            Unsafe unsafe2 = rp.a;
            sm3 sm3Var = this;
            if (unsafe2.compareAndSwapObject(sm3Var, o, (Object) null, function1)) {
                return;
            }
            long j2 = o;
            if (unsafe2.getObjectVolatile(sm3Var, j2) != null) {
                while (true) {
                    Object objectVolatile = rp.a.getObjectVolatile(sm3Var, j2);
                    pq8 pq8Var = um3.q;
                    if (objectVolatile != pq8Var) {
                        if (objectVolatile == um3.r) {
                            k530.f("Another handler was already registered and successfully invoked");
                            return;
                        } else {
                            lr6.i(objectVolatile, "Another handler is already registered: ");
                            return;
                        }
                    }
                    pq8 pq8Var2 = um3.r;
                    do {
                        sm3 sm3Var2 = sm3Var;
                        unsafe = rp.a;
                        boolean zCompareAndSwapObject = unsafe.compareAndSwapObject(sm3Var2, o, pq8Var, pq8Var2);
                        sm3Var = sm3Var2;
                        if (zCompareAndSwapObject) {
                            function1.invoke(sm3Var.m());
                            return;
                        }
                    } while (unsafe.getObjectVolatile(sm3Var, j2) == pq8Var);
                }
            } else {
                this = sm3Var;
            }
        }
    }

    @Override // defpackage.yiv
    public final boolean isClosedForSend() {
        return v(rp.a.getLongVolatile(this, t), false);
    }

    @Override // defpackage.d3s
    public final boolean isEmpty() {
        if (w() || s()) {
            return false;
        }
        return !w();
    }

    @Override // defpackage.d3s
    public final lm3 iterator() {
        return new lm3(this);
    }

    public final long j() {
        return rp.a.getLongVolatile(this, m);
    }

    @Override // defpackage.d3s
    public final m930 k() {
        mm3 mm3Var = mm3.b;
        p310.e(3, mm3Var);
        nm3 nm3Var = nm3.b;
        p310.e(3, nm3Var);
        return new m930(this, mm3Var, nm3Var, this.d);
    }

    @Override // defpackage.d3s
    public final m930 l() {
        om3 om3Var = om3.b;
        p310.e(3, om3Var);
        pm3 pm3Var = pm3.b;
        p310.e(3, pm3Var);
        return new m930(this, om3Var, pm3Var, this.d);
    }

    public final Throwable m() {
        return (Throwable) rp.a.getObjectVolatile(this, l);
    }

    @Override // defpackage.d3s
    public final Object n() {
        th4 th4Var;
        Unsafe unsafe = rp.a;
        long longVolatile = unsafe.getLongVolatile(this, r);
        long longVolatile2 = unsafe.getLongVolatile(this, t);
        if (v(longVolatile2, true)) {
            return new qh4(m());
        }
        long j2 = longVolatile2 & 1152921504606846975L;
        rh4 rh4Var = sh4.b;
        if (longVolatile >= j2) {
            return rh4Var;
        }
        Object obj = um3.k;
        th4 th4Var2 = (th4) unsafe.getObjectVolatile(this, q);
        while (!this.w()) {
            long andIncrement = f.getAndIncrement(this);
            long j3 = um3.b;
            long j4 = andIncrement / j3;
            int i2 = (int) (andIncrement % j3);
            if (th4Var2.e != j4) {
                th4 th4VarH = this.h(j4, th4Var2);
                if (th4VarH == null) {
                    continue;
                } else {
                    th4Var = th4VarH;
                }
            } else {
                th4Var = th4Var2;
            }
            sm3 sm3Var = this;
            Object objI = sm3Var.I(th4Var, i2, andIncrement, obj);
            th4Var2 = th4Var;
            if (objI == um3.m) {
                hq20 hq20Var = obj instanceof hq20 ? (hq20) obj : null;
                if (hq20Var != null) {
                    hq20Var.b(th4Var2, i2);
                }
                sm3Var.L(andIncrement);
                th4Var2.i();
                return rh4Var;
            }
            if (objI != um3.o) {
                if (objI != um3.n) {
                    th4Var2.b();
                    return objI;
                }
                k530.f("unexpected");
                return null;
            }
            if (andIncrement < sm3Var.r()) {
                th4Var2.b();
            }
            this = sm3Var;
        }
        return new qh4(this.m());
    }

    public final Throwable o() {
        Throwable thM = m();
        return thM == null ? new ClosedReceiveChannelException() : thM;
    }

    public final long p() {
        return rp.a.getLongVolatile(this, r);
    }

    public final Throwable q() {
        Throwable thM = m();
        return thM == null ? new ClosedSendChannelException("Channel was closed") : thM;
    }

    public final long r() {
        return rp.a.getLongVolatile(this, t) & 1152921504606846975L;
    }

    @Override // defpackage.d3s
    public final Object receive(Continuation continuation) throws Throwable {
        th4 th4Var;
        Throwable th;
        th4 th4Var2;
        Unsafe unsafe = rp.a;
        long j2 = q;
        th4 th4Var3 = (th4) unsafe.getObjectVolatile(this, j2);
        while (!this.w()) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j3 = um3.b;
            long j4 = andIncrement / j3;
            int i2 = (int) (andIncrement % j3);
            if (th4Var3.e != j4) {
                th4 th4VarH = this.h(j4, th4Var3);
                if (th4VarH == null) {
                    continue;
                } else {
                    th4Var = th4VarH;
                }
            } else {
                th4Var = th4Var3;
            }
            sm3 sm3Var = this;
            Object objI = sm3Var.I(th4Var, i2, andIncrement, null);
            pq8 pq8Var = um3.m;
            q31 q31Var = null;
            if (objI == pq8Var) {
                k530.f("unexpected");
                return null;
            }
            pq8 pq8Var2 = um3.o;
            if (objI == pq8Var2) {
                if (andIncrement < sm3Var.r()) {
                    th4Var.b();
                }
                this = sm3Var;
                th4Var3 = th4Var;
            } else {
                if (objI != um3.n) {
                    th4Var.b();
                    return objI;
                }
                d74 d74VarI = uq50.I(ozg.b(continuation));
                try {
                    Object objI2 = sm3Var.I(th4Var, i2, andIncrement, d74VarI);
                    if (objI2 != pq8Var) {
                        Function1 function1 = sm3Var.c;
                        if (objI2 == pq8Var2) {
                            if (andIncrement < sm3Var.r()) {
                                th4Var.b();
                            }
                            th4 th4Var4 = (th4) rp.a.getObjectVolatile(sm3Var, j2);
                            while (true) {
                                if (sm3Var.w()) {
                                    ect ectVar = gct.c;
                                    d74VarI.resumeWith(new fct(sm3Var.o()));
                                    break;
                                }
                                d74 d74Var = d74VarI;
                                try {
                                    long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(sm3Var);
                                    long j5 = um3.b;
                                    long j6 = andIncrement2 / j5;
                                    int i3 = (int) (andIncrement2 % j5);
                                    if (th4Var4.e != j6) {
                                        try {
                                            th4 th4VarH2 = sm3Var.h(j6, th4Var4);
                                            if (th4VarH2 == null) {
                                                d74VarI = d74Var;
                                            } else {
                                                th4Var2 = th4VarH2;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            d74VarI = d74Var;
                                            d74VarI.A();
                                            throw th;
                                        }
                                    } else {
                                        th4Var2 = th4Var4;
                                    }
                                    sm3 sm3Var2 = sm3Var;
                                    objI2 = sm3Var2.I(th4Var2, i3, andIncrement2, d74Var);
                                    sm3Var = sm3Var2;
                                    th4 th4Var5 = th4Var2;
                                    d74VarI = d74Var;
                                    if (objI2 == um3.m) {
                                        d74VarI.b(th4Var5, i3);
                                        break;
                                    }
                                    if (objI2 == um3.o) {
                                        if (andIncrement2 < sm3Var.r()) {
                                            th4Var5.b();
                                        }
                                        th4Var4 = th4Var5;
                                    } else {
                                        if (objI2 == um3.n) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        th4Var5.b();
                                        if (function1 != null) {
                                            q31Var = new q31(sm3Var, (byte) 1);
                                        }
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    d74VarI = d74Var;
                                    th = th;
                                    d74VarI.A();
                                    throw th;
                                }
                            }
                        } else {
                            th4Var.b();
                            if (function1 != null) {
                                q31Var = new q31(sm3Var, (byte) 1);
                            }
                        }
                        d74VarI.v(objI2, q31Var);
                        break;
                    }
                    d74VarI.b(th4Var, i2);
                    Object objO = d74VarI.o();
                    vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                    return objO;
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        }
        Throwable thO = this.o();
        int i4 = c0x.a;
        throw thO;
    }

    public final boolean s() {
        while (true) {
            Unsafe unsafe = rp.a;
            long j2 = q;
            th4 th4VarH = (th4) unsafe.getObjectVolatile(this, j2);
            long jP = p();
            if (r() <= jP) {
                return false;
            }
            int i2 = um3.b;
            long j3 = jP / ((long) i2);
            if (th4VarH.e == j3 || (th4VarH = h(j3, th4VarH)) != null) {
                th4VarH.b();
                int i3 = (int) (jP % ((long) i2));
                while (true) {
                    Object objL = th4VarH.l(i3);
                    if (objL != null && objL != um3.e) {
                        if (objL != um3.d) {
                            if (objL != um3.j && objL != um3.l && objL != um3.i && objL != um3.h) {
                                if (objL != um3.g) {
                                    if (objL == um3.f || jP != p()) {
                                        break;
                                        break;
                                    }
                                    return true;
                                }
                                return true;
                            }
                            break;
                            break;
                            break;
                            break;
                        }
                        return true;
                    }
                    if (th4VarH.k(i3, objL, um3.h)) {
                        g();
                        break;
                    }
                }
                rp.a.compareAndSwapLong(this, r, jP, jP + 1);
            } else if (((th4) rp.a.getObjectVolatile(this, j2)).e < j3) {
                return false;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:89:0x0158  */
    /* JADX WARN: Code duplicated, block: B:91:0x015c A[RETURN] */
    @Override // defpackage.yiv
    public Object send(Object obj, Continuation continuation) {
        Object objO;
        vo6 vo6Var;
        int i2;
        sm3 sm3Var = this;
        Unsafe unsafe = rp.a;
        long j2 = s;
        th4 th4Var = (th4) unsafe.getObjectVolatile(sm3Var, j2);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = e;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(sm3Var);
            long j3 = andIncrement & 1152921504606846975L;
            boolean zV = sm3Var.v(andIncrement, false);
            int i3 = um3.b;
            long j4 = i3;
            long j5 = j3 / j4;
            int i4 = (int) (j3 % j4);
            if (th4Var.e != j5) {
                th4 th4VarI = sm3Var.i(j5, th4Var);
                if (th4VarI != null) {
                    th4Var = th4VarI;
                } else if (zV) {
                    Object objA = A(obj, continuation);
                    if (objA != vo6.COROUTINE_SUSPENDED) {
                        break;
                    }
                    return objA;
                }
            }
            int iJ = sm3Var.J(th4Var, i4, obj, j3, null, zV);
            if (iJ == 0) {
                th4Var.b();
                break;
            }
            if (iJ != 1) {
                if (iJ == 2) {
                    if (!zV) {
                        break;
                    }
                    th4Var.i();
                    Object objA2 = A(obj, continuation);
                    if (objA2 != vo6.COROUTINE_SUSPENDED) {
                        break;
                    }
                    return objA2;
                }
                if (iJ == 3) {
                    d74 d74VarI = uq50.I(ozg.b(continuation));
                    try {
                        int iJ2 = J(th4Var, i4, obj, j3, d74VarI, false);
                        if (iJ2 == 0) {
                            th4Var.b();
                            ect ectVar = gct.c;
                        } else {
                            if (iJ2 != 1) {
                                if (iJ2 != 2) {
                                    if (iJ2 != 4) {
                                        String str = "unexpected";
                                        if (iJ2 != 5) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        th4Var.b();
                                        th4 th4Var2 = (th4) rp.a.getObjectVolatile(this, j2);
                                        while (true) {
                                            long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(this);
                                            long j6 = andIncrement2 & 1152921504606846975L;
                                            boolean zV2 = v(andIncrement2, false);
                                            int i5 = um3.b;
                                            atomicLongFieldUpdater = atomicLongFieldUpdater;
                                            long j7 = i5;
                                            long j8 = j6 / j7;
                                            int i6 = (int) (j6 % j7);
                                            if (th4Var2.e != j8) {
                                                th4 th4VarI2 = i(j8, th4Var2);
                                                if (th4VarI2 != null) {
                                                    i2 = i6;
                                                    th4Var2 = th4VarI2;
                                                } else if (zV2) {
                                                }
                                            } else {
                                                i2 = i6;
                                            }
                                            int iJ3 = J(th4Var2, i2, obj, j6, d74VarI, zV2);
                                            if (iJ3 == 0) {
                                                th4Var2.b();
                                                ect ectVar2 = gct.c;
                                            } else if (iJ3 == 1) {
                                                ect ectVar3 = gct.c;
                                            } else if (iJ3 == 2) {
                                                if (!zV2) {
                                                    d74VarI.b(th4Var2, i2 + i5);
                                                    break;
                                                }
                                                th4Var2.i();
                                            } else {
                                                if (iJ3 == 3) {
                                                    throw new IllegalStateException(str);
                                                }
                                                if (iJ3 != 4) {
                                                    if (iJ3 == 5) {
                                                        th4Var2.b();
                                                    }
                                                    str = str;
                                                } else if (j6 < p()) {
                                                    th4Var2.b();
                                                }
                                            }
                                        }
                                    } else if (j3 < p()) {
                                        th4Var.b();
                                    }
                                    B(obj, d74VarI);
                                    break;
                                } else {
                                    d74VarI.b(th4Var, i4 + i3);
                                }
                                objO = d74VarI.o();
                                vo6Var = vo6.COROUTINE_SUSPENDED;
                                if (objO != vo6Var) {
                                    objO = Unit.a;
                                }
                                if (objO == vo6Var) {
                                    break;
                                }
                                return objO;
                            }
                            ect ectVar4 = gct.c;
                        }
                        d74VarI.resumeWith(Unit.a);
                        objO = d74VarI.o();
                        vo6Var = vo6.COROUTINE_SUSPENDED;
                        if (objO != vo6Var) {
                            objO = Unit.a;
                        }
                        if (objO == vo6Var) {
                            break;
                        }
                        return objO;
                    } catch (Throwable th) {
                        d74VarI.A();
                        throw th;
                    }
                }
                if (iJ == 4) {
                    if (j3 < p()) {
                        th4Var.b();
                    }
                    Object objA3 = A(obj, continuation);
                    if (objA3 != vo6.COROUTINE_SUSPENDED) {
                        break;
                    }
                    return objA3;
                }
                if (iJ == 5) {
                    th4Var.b();
                }
                sm3Var = this;
            } else {
                break;
            }
        }
        return Unit.a;
    }

    public final void t(long j2) {
        if ((h.addAndGet(this, j2) & 4611686018427387904L) != 0) {
            while ((rp.a.getLongVolatile(this, p) & 4611686018427387904L) != 0) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String string;
        StringBuilder sb = new StringBuilder();
        Unsafe unsafe = rp.a;
        int longVolatile = (int) (unsafe.getLongVolatile(this, t) >> 60);
        if (longVolatile == 2) {
            sb.append("closed,");
        } else if (longVolatile == 3) {
            sb.append("cancelled,");
        }
        sb.append("capacity=" + this.b + ',');
        sb.append("data=[");
        int i2 = 0;
        List listJ = iz4.j(unsafe.getObjectVolatile(this, q), unsafe.getObjectVolatile(this, s), unsafe.getObjectVolatile(this, n));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listJ) {
            if (((th4) obj) != um3.a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            ea20.f();
            return null;
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j2 = ((th4) next).e;
            do {
                Object next2 = it.next();
                long j3 = ((th4) next2).e;
                if (j2 > j3) {
                    next = next2;
                    j2 = j3;
                }
            } while (it.hasNext());
        }
        th4 th4Var = (th4) next;
        long jP = p();
        long jR = r();
        loop2: while (true) {
            int i3 = um3.b;
            for (int i4 = i2; i4 < i3; i4++) {
                long j4 = (th4Var.e * ((long) um3.b)) + ((long) i4);
                if (j4 >= jR && j4 >= jP) {
                    break loop2;
                }
                Object objL = th4Var.l(i4);
                Object obj2 = th4Var.i.get(i4 * 2);
                if (objL instanceof c74) {
                    string = (jR > j4 || j4 >= jP) ? (jP > j4 || j4 >= jR) ? "cont" : "send" : "receive";
                } else if (objL instanceof wdv) {
                    string = (jR > j4 || j4 >= jP) ? (jP > j4 || j4 >= jR) ? "select" : "onSend" : "onReceive";
                } else if (objL instanceof c3s) {
                    string = "receiveCatching";
                } else if (objL instanceof iq20) {
                    string = cy3.l("EB(", objL, CoreConstants.RIGHT_PARENTHESIS_CHAR);
                } else if (Intrinsics.f(objL, um3.f) || Intrinsics.f(objL, um3.g)) {
                    string = "resuming_sender";
                } else {
                    if (objL != null && !objL.equals(um3.e) && !objL.equals(um3.i) && !objL.equals(um3.h) && !objL.equals(um3.k) && !objL.equals(um3.j) && !objL.equals(um3.l)) {
                        string = objL.toString();
                    }
                }
                if (obj2 != null) {
                    sb.append("(" + string + ',' + obj2 + "),");
                } else {
                    sb.append(string + ',');
                }
            }
            th4Var = (th4) th4Var.c();
            if (th4Var == null) {
                break;
            }
            i2 = 0;
        }
        if (sdx.H(sb) == ',') {
            sb.deleteCharAt(sb.length() - 1).getClass();
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // defpackage.yiv
    /* JADX INFO: renamed from: trySend-JP2dKIU */
    public Object mo44trySendJP2dKIU(Object obj) {
        sm3 sm3Var = this;
        Unsafe unsafe = rp.a;
        long longVolatile = unsafe.getLongVolatile(sm3Var, t);
        long j2 = 1152921504606846975L;
        boolean z = sm3Var.v(longVolatile, false) ? false : !sm3Var.b(longVolatile & 1152921504606846975L);
        rh4 rh4Var = sh4.b;
        if (z) {
            return rh4Var;
        }
        Object obj2 = um3.j;
        th4 th4Var = (th4) unsafe.getObjectVolatile(sm3Var, s);
        while (true) {
            long andIncrement = e.getAndIncrement(sm3Var);
            long j3 = andIncrement & j2;
            boolean zV = sm3Var.v(andIncrement, false);
            int i2 = um3.b;
            long j4 = i2;
            long j5 = j3 / j4;
            int i3 = (int) (j3 % j4);
            if (th4Var.e != j5) {
                th4 th4VarI = sm3Var.i(j5, th4Var);
                if (th4VarI != null) {
                    th4Var = th4VarI;
                } else {
                    if (zV) {
                        return new qh4(sm3Var.q());
                    }
                    j2 = 1152921504606846975L;
                }
            }
            int iJ = sm3Var.J(th4Var, i3, obj, j3, obj2, zV);
            if (iJ == 0) {
                th4Var.b();
                return Unit.a;
            }
            if (iJ == 1) {
                return Unit.a;
            }
            if (iJ == 2) {
                if (zV) {
                    th4Var.i();
                    return new qh4(q());
                }
                hq20 hq20Var = obj2 instanceof hq20 ? (hq20) obj2 : null;
                if (hq20Var != null) {
                    hq20Var.b(th4Var, i3 + i2);
                }
                th4Var.i();
                return rh4Var;
            }
            if (iJ == 3) {
                k530.f("unexpected");
                return null;
            }
            if (iJ == 4) {
                if (j3 < p()) {
                    th4Var.b();
                }
                return new qh4(q());
            }
            if (iJ == 5) {
                th4Var.b();
            }
            j2 = 1152921504606846975L;
            sm3Var = this;
        }
    }

    public final boolean v(long j2, boolean z) {
        int i2 = (int) (j2 >> 60);
        if (i2 != 0 && i2 != 1) {
            if (i2 == 2) {
                e(j2 & 1152921504606846975L);
                if (!z || !s()) {
                }
            } else {
                if (i2 != 3) {
                    k530.d(fbu.f(i2, "unexpected close status: "));
                    return false;
                }
                th4 th4VarE = e(j2 & 1152921504606846975L);
                UndeliveredElementException undeliveredElementExceptionC = null;
                Object objK = null;
                loop0: do {
                    AtomicReferenceArray atomicReferenceArray = th4VarE.i;
                    for (int i3 = um3.b - 1; -1 < i3; i3--) {
                        long j3 = (th4VarE.e * ((long) um3.b)) + ((long) i3);
                        while (true) {
                            Object objL = th4VarE.l(i3);
                            if (objL == um3.i) {
                                break loop0;
                            }
                            pq8 pq8Var = um3.d;
                            Function1 function1 = this.c;
                            if (objL != pq8Var) {
                                if (objL != um3.e && objL != null) {
                                    if (!(objL instanceof hq20) && !(objL instanceof iq20)) {
                                        pq8 pq8Var2 = um3.g;
                                        if (objL == pq8Var2 || objL == um3.f) {
                                            break loop0;
                                        }
                                        if (objL != pq8Var2) {
                                            break;
                                        }
                                    } else {
                                        if (j3 < p()) {
                                            break loop0;
                                        }
                                        hq20 hq20Var = objL instanceof iq20 ? ((iq20) objL).a : (hq20) objL;
                                        if (th4VarE.k(i3, objL, um3.l)) {
                                            if (function1 != null) {
                                                undeliveredElementExceptionC = rzi.C(function1, atomicReferenceArray.get(i3 * 2), undeliveredElementExceptionC);
                                            }
                                            objK = hzg.K(objK, hq20Var);
                                            th4VarE.n(i3, null);
                                            th4VarE.i();
                                            break;
                                        }
                                    }
                                } else {
                                    if (th4VarE.k(i3, objL, um3.l)) {
                                        th4VarE.i();
                                        break;
                                    }
                                }
                            } else {
                                if (j3 < p()) {
                                    break loop0;
                                }
                                if (th4VarE.k(i3, objL, um3.l)) {
                                    if (function1 != null) {
                                        undeliveredElementExceptionC = rzi.C(function1, atomicReferenceArray.get(i3 * 2), undeliveredElementExceptionC);
                                    }
                                    th4VarE.n(i3, null);
                                    th4VarE.i();
                                    break;
                                }
                            }
                        }
                    }
                    th4VarE = (th4) ((fn5) rp.a.getObjectVolatile(th4VarE, fn5.d));
                } while (th4VarE != null);
                if (objK != null) {
                    if (objK instanceof ArrayList) {
                        ArrayList arrayList = (ArrayList) objK;
                        for (int size = arrayList.size() - 1; -1 < size; size--) {
                            F((hq20) arrayList.get(size), false);
                        }
                    } else {
                        F((hq20) objK, false);
                    }
                }
                if (undeliveredElementExceptionC != null) {
                    throw undeliveredElementExceptionC;
                }
            }
            return true;
        }
        return false;
    }

    public final boolean w() {
        return v(rp.a.getLongVolatile(this, t), true);
    }

    public boolean x() {
        return false;
    }

    public final boolean y() {
        long j2 = j();
        return j2 == 0 || j2 == Long.MAX_VALUE;
    }

    public final void z(long j2, th4 th4Var) {
        th4 th4Var2;
        th4 th4Var3;
        while (th4Var.e < j2 && (th4Var3 = (th4) th4Var.c()) != null) {
            th4Var = th4Var3;
        }
        while (true) {
            if (!th4Var.d() || (th4Var2 = (th4) th4Var.c()) == null) {
                while (true) {
                    nbv nbvVar = (nbv) rp.a.getObjectVolatile(this, n);
                    if (nbvVar.e >= th4Var.e) {
                        return;
                    }
                    if (!th4Var.j()) {
                        break;
                    }
                    if (jg3.r(this, nbvVar, th4Var)) {
                        if (nbvVar.f()) {
                            nbvVar.e();
                            return;
                        }
                        return;
                    } else if (th4Var.f()) {
                        th4Var.e();
                    }
                }
            } else {
                th4Var = th4Var2;
            }
        }
    }
}
