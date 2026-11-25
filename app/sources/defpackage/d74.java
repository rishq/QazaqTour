package defpackage;

import ch.qos.logback.core.CoreConstants;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CompletionHandlerException;
import kotlinx.coroutines.DispatchException;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class d74 extends li9 implements c74, wo6, hq20 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater g;
    public static final /* synthetic */ long h;
    public static final /* synthetic */ long i;
    public static final /* synthetic */ long j;
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;
    public final Continuation e;
    public final CoroutineContext f;

    static {
        Unsafe unsafe = rp.a;
        h = unsafe.objectFieldOffset(d74.class.getDeclaredField("_decisionAndIndex$volatile"));
        g = AtomicReferenceFieldUpdater.newUpdater(d74.class, Object.class, "_state$volatile");
        j = unsafe.objectFieldOffset(d74.class.getDeclaredField("_state$volatile"));
        i = unsafe.objectFieldOffset(d74.class.getDeclaredField("_parentHandle$volatile"));
    }

    public d74(int i2, Continuation continuation) {
        super(i2);
        this.e = continuation;
        this.f = continuation.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = jd.b;
    }

    public static Object D(q6n q6nVar, Object obj, int i2, y3e y3eVar) {
        if (obj instanceof gf5) {
            return obj;
        }
        if (i2 != 1 && i2 != 2) {
            return obj;
        }
        if (y3eVar != null || (q6nVar instanceof m64)) {
            return new ef5(obj, q6nVar instanceof m64 ? (m64) q6nVar : null, y3eVar, (Throwable) null, 16);
        }
        return obj;
    }

    public static void y(q6n q6nVar, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + q6nVar + ", already has " + obj).toString());
    }

    public final void A() {
        d74 d74Var;
        Continuation continuation = this.e;
        Throwable th = null;
        ji9 ji9Var = continuation instanceof ji9 ? (ji9) continuation : null;
        if (ji9Var != null) {
            long j2 = ji9.i;
            loop0: while (true) {
                Object objectVolatile = rp.a.getObjectVolatile(ji9Var, j2);
                pq8 pq8Var = al6.k;
                if (objectVolatile == pq8Var) {
                    while (true) {
                        Unsafe unsafe = rp.a;
                        d74 d74Var2 = this;
                        d74Var = d74Var2;
                        if (unsafe.compareAndSwapObject(ji9Var, ji9.i, pq8Var, d74Var2)) {
                            break loop0;
                        } else if (unsafe.getObjectVolatile(ji9Var, j2) != pq8Var) {
                            break;
                        } else {
                            this = d74Var;
                        }
                    }
                    this = d74Var;
                } else {
                    d74Var = this;
                    if (!(objectVolatile instanceof Throwable)) {
                        lr6.i(objectVolatile, "Inconsistent state ");
                        return;
                    }
                    while (true) {
                        Unsafe unsafe2 = rp.a;
                        if (unsafe2.compareAndSwapObject(ji9Var, ji9.i, objectVolatile, (Object) null)) {
                            th = (Throwable) objectVolatile;
                            break;
                        } else if (unsafe2.getObjectVolatile(ji9Var, j2) != objectVolatile) {
                            k530.l("Failed requirement.");
                            return;
                        }
                    }
                }
            }
            if (th == null) {
                return;
            }
            d74Var.l();
            d74Var.cancel(th);
        }
    }

    public final void B(int i2, y3e y3eVar, Object obj) throws DispatchException {
        q6n q6nVar;
        do {
            Unsafe unsafe = rp.a;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof q6n)) {
                if (objectVolatile instanceof i74) {
                    i74 i74Var = (i74) objectVolatile;
                    if (unsafe.compareAndSwapInt(i74Var, i74.c, 0, 1)) {
                        if (y3eVar != null) {
                            j(y3eVar, i74Var.a, obj);
                            return;
                        }
                        return;
                    }
                }
                lr6.i(obj, "Already resumed, but proposed with update ");
                return;
            }
            q6nVar = (q6n) objectVolatile;
        } while (!jg3.t(this, q6nVar, D(q6nVar, obj, i2, y3eVar)));
        if (!w()) {
            l();
        }
        m(i2);
    }

    public final void C(io6 io6Var, Unit unit) {
        Continuation continuation = this.e;
        ji9 ji9Var = continuation instanceof ji9 ? (ji9) continuation : null;
        B((ji9Var != null ? ji9Var.e : null) == io6Var ? 4 : this.d, null, unit);
    }

    public final pq8 E(Object obj, y3e y3eVar) {
        q6n q6nVar;
        pq8 pq8Var = hzg.a;
        do {
            Object objectVolatile = rp.a.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof q6n)) {
                return null;
            }
            q6nVar = (q6n) objectVolatile;
        } while (!jg3.t(this, q6nVar, D(q6nVar, obj, this.d, y3eVar)));
        if (!w()) {
            l();
        }
        return pq8Var;
    }

    @Override // defpackage.li9
    public final void a(CancellationException cancellationException) {
        CancellationException cancellationException2;
        d74 d74Var;
        while (true) {
            Unsafe unsafe = rp.a;
            long j2 = j;
            Object objectVolatile = unsafe.getObjectVolatile(this, j2);
            if (objectVolatile instanceof q6n) {
                k530.f("Not completed");
                return;
            }
            if (objectVolatile instanceof gf5) {
                return;
            }
            if (objectVolatile instanceof ef5) {
                ef5 ef5Var = (ef5) objectVolatile;
                if (ef5Var.e != null) {
                    k530.f("Must be called at most once");
                    return;
                }
                ef5 ef5VarA = ef5.a(ef5Var, null, cancellationException, 15);
                while (true) {
                    Unsafe unsafe2 = rp.a;
                    d74 d74Var2 = this;
                    if (unsafe2.compareAndSwapObject(d74Var2, j, objectVolatile, ef5VarA)) {
                        m64 m64Var = ef5Var.b;
                        if (m64Var != null) {
                            d74Var2.h(m64Var, cancellationException);
                        }
                        y3e y3eVar = ef5Var.c;
                        if (y3eVar != null) {
                            d74Var2.j(y3eVar, cancellationException, ef5Var.a);
                            return;
                        }
                        return;
                    }
                    if (unsafe2.getObjectVolatile(d74Var2, j2) != objectVolatile) {
                        cancellationException2 = cancellationException;
                        d74Var = d74Var2;
                        break;
                    }
                    this = d74Var2;
                }
            } else {
                d74 d74Var3 = this;
                CancellationException cancellationException3 = cancellationException;
                ef5 ef5Var2 = new ef5(objectVolatile, (m64) null, (y3e) null, cancellationException3, 14);
                cancellationException2 = cancellationException3;
                while (true) {
                    ef5 ef5Var3 = ef5Var2;
                    Unsafe unsafe3 = rp.a;
                    d74Var = d74Var3;
                    boolean zCompareAndSwapObject = unsafe3.compareAndSwapObject(d74Var, j, objectVolatile, ef5Var3);
                    ef5Var2 = ef5Var3;
                    if (zCompareAndSwapObject) {
                        return;
                    }
                    if (unsafe3.getObjectVolatile(d74Var, j2) != objectVolatile) {
                        break;
                    } else {
                        d74Var3 = d74Var;
                    }
                }
            }
            cancellationException = cancellationException2;
            this = d74Var;
        }
    }

    @Override // defpackage.hq20
    public final void b(nbv nbvVar, int i2) {
        while (true) {
            Unsafe unsafe = rp.a;
            long j2 = h;
            int intVolatile = unsafe.getIntVolatile(this, j2);
            if ((intVolatile & 536870911) != 536870911) {
                k530.f("invokeOnCancellation should be called at most once");
                return;
            }
            d74 d74Var = this;
            if (unsafe.compareAndSwapInt(d74Var, j2, intVolatile, ((intVolatile >> 29) << 29) + i2)) {
                d74Var.t(nbvVar);
                return;
            }
            this = d74Var;
        }
    }

    @Override // defpackage.li9
    public final Continuation c() {
        return this.e;
    }

    @Override // defpackage.c74
    public final boolean cancel(Throwable th) {
        Throwable cancellationException;
        d74 d74Var;
        while (true) {
            Unsafe unsafe = rp.a;
            long j2 = j;
            Object objectVolatile = unsafe.getObjectVolatile(this, j2);
            if (!(objectVolatile instanceof q6n)) {
                return false;
            }
            boolean z = (objectVolatile instanceof m64) || (objectVolatile instanceof nbv);
            if (th == null) {
                cancellationException = new CancellationException("Continuation " + this + " was cancelled normally");
            } else {
                cancellationException = th;
            }
            i74 i74Var = new i74(cancellationException, z);
            while (true) {
                Unsafe unsafe2 = rp.a;
                d74Var = this;
                if (unsafe2.compareAndSwapObject(d74Var, j, objectVolatile, i74Var)) {
                    q6n q6nVar = (q6n) objectVolatile;
                    if (q6nVar instanceof m64) {
                        d74Var.h((m64) objectVolatile, th);
                    } else if (q6nVar instanceof nbv) {
                        d74Var.k((nbv) objectVolatile, th);
                    }
                    if (!d74Var.w()) {
                        d74Var.l();
                    }
                    d74Var.m(d74Var.d);
                    return true;
                }
                if (unsafe2.getObjectVolatile(d74Var, j2) != objectVolatile) {
                    break;
                }
                this = d74Var;
            }
            this = d74Var;
        }
    }

    @Override // defpackage.li9
    public final Throwable d(Object obj) {
        Throwable thD = super.d(obj);
        if (thD != null) {
            return thD;
        }
        return null;
    }

    @Override // defpackage.li9
    public final Object e(Object obj) {
        return obj instanceof ef5 ? ((ef5) obj).a : obj;
    }

    @Override // defpackage.li9
    public final Object g() {
        return p();
    }

    @Override // defpackage.wo6
    public final wo6 getCallerFrame() {
        Continuation continuation = this.e;
        if (continuation instanceof wo6) {
            return (wo6) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public final CoroutineContext getContext() {
        return this.f;
    }

    public final void h(m64 m64Var, Throwable th) {
        try {
            m64Var.a(th);
        } catch (Throwable th2) {
            si3.E(this.f, new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    @Override // defpackage.c74
    public final void i(Function1 function1) {
        t(new l64(function1, (byte) 1));
    }

    @Override // defpackage.c74
    public final boolean isCancelled() {
        return p() instanceof i74;
    }

    public final void j(y3e y3eVar, Throwable th, Object obj) {
        CoroutineContext coroutineContext = this.f;
        try {
            y3eVar.invoke(th, obj, coroutineContext);
        } catch (Throwable th2) {
            si3.E(coroutineContext, new CompletionHandlerException("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void k(nbv nbvVar, Throwable th) {
        CoroutineContext coroutineContext = this.f;
        int intVolatile = rp.a.getIntVolatile(this, h) & 536870911;
        if (intVolatile == 536870911) {
            k530.f("The index for Segment.onCancellation(..) is broken");
            return;
        }
        try {
            nbvVar.h(intVolatile, coroutineContext);
        } catch (Throwable th2) {
            si3.E(coroutineContext, new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void l() {
        Unsafe unsafe = rp.a;
        long j2 = i;
        ij9 ij9Var = (ij9) unsafe.getObjectVolatile(this, j2);
        if (ij9Var == null) {
            return;
        }
        ij9Var.dispose();
        unsafe.putObjectVolatile(this, j2, f5n.b);
    }

    public final void m(int i2) throws DispatchException {
        while (true) {
            Unsafe unsafe = rp.a;
            long j2 = h;
            int intVolatile = unsafe.getIntVolatile(this, j2);
            int i3 = intVolatile >> 29;
            if (i3 != 0) {
                if (i3 != 1) {
                    k530.f("Already resumed");
                    return;
                }
                boolean z = i2 == 4;
                Continuation continuation = this.e;
                if (!z && (continuation instanceof ji9)) {
                    boolean z2 = i2 == 1 || i2 == 2;
                    int i4 = this.d;
                    if (z2 == (i4 == 1 || i4 == 2)) {
                        ji9 ji9Var = (ji9) continuation;
                        io6 io6Var = ji9Var.e;
                        CoroutineContext context = ji9Var.f.getContext();
                        if (al6.Q0(io6Var, context)) {
                            al6.P0(io6Var, context, this);
                            return;
                        }
                        sxa sxaVarA = mry.a();
                        if (sxaVarA.b >= 4294967296L) {
                            sxaVarA.B(this);
                            return;
                        }
                        sxaVarA.E(true);
                        try {
                            jq6.c0(this, continuation, true);
                            do {
                            } while (sxaVarA.H());
                        } catch (Throwable th) {
                            try {
                                this.f(th);
                            } finally {
                                sxaVarA.r(true);
                            }
                        }
                        return;
                    }
                }
                jq6.c0(this, continuation, z);
                return;
            }
            d74 d74Var = this;
            if (unsafe.compareAndSwapInt(d74Var, j2, intVolatile, Pow2.MAX_POW2 + (536870911 & intVolatile))) {
                return;
            } else {
                this = d74Var;
            }
        }
    }

    public Throwable n(u7h u7hVar) {
        return u7hVar.f();
    }

    public final Object o() {
        m7h m7hVar;
        boolean zW = w();
        while (true) {
            Unsafe unsafe = rp.a;
            long j2 = h;
            int intVolatile = unsafe.getIntVolatile(this, j2);
            int i2 = intVolatile >> 29;
            if (i2 != 0) {
                if (i2 != 2) {
                    k530.f("Already suspended");
                    return null;
                }
                if (zW) {
                    this.A();
                }
                Object objP = this.p();
                if (objP instanceof gf5) {
                    throw ((gf5) objP).a;
                }
                int i3 = this.d;
                if ((i3 != 1 && i3 != 2) || (m7hVar = (m7h) this.f.get(hct.j)) == null || m7hVar.isActive()) {
                    return this.e(objP);
                }
                CancellationException cancellationExceptionF = m7hVar.f();
                this.a(cancellationExceptionF);
                throw cancellationExceptionF;
            }
            d74 d74Var = this;
            if (unsafe.compareAndSwapInt(d74Var, j2, intVolatile, 536870912 + (536870911 & intVolatile))) {
                if (((ij9) unsafe.getObjectVolatile(d74Var, i)) == null) {
                    d74Var.s();
                }
                if (zW) {
                    d74Var.A();
                }
                return vo6.COROUTINE_SUSPENDED;
            }
            this = d74Var;
        }
    }

    public final Object p() {
        return rp.a.getObjectVolatile(this, j);
    }

    public final void q() {
        ij9 ij9VarS = s();
        if (ij9VarS != null && u()) {
            ij9VarS.dispose();
            rp.a.putObjectVolatile(this, i, f5n.b);
        }
    }

    @Override // defpackage.c74
    public final pq8 r(Object obj, y3e y3eVar) {
        return E(obj, y3eVar);
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        Throwable thB = gct.b(obj);
        if (thB != null) {
            obj = new gf5(thB, false);
        }
        B(this.d, null, obj);
    }

    public final ij9 s() {
        m7h m7hVar = (m7h) this.f.get(hct.j);
        if (m7hVar == null) {
            return null;
        }
        ij9 ij9VarB0 = cn3.b0(m7hVar, new rk4(this));
        while (true) {
            Unsafe unsafe = rp.a;
            long j2 = i;
            d74 d74Var = this;
            if (unsafe.compareAndSwapObject(d74Var, j2, (Object) null, ij9VarB0) || unsafe.getObjectVolatile(d74Var, j2) != null) {
                break;
            }
            this = d74Var;
        }
        return ij9VarB0;
    }

    public final void t(q6n q6nVar) {
        q6n q6nVar2;
        d74 d74Var;
        d74 d74Var2;
        Unsafe unsafe;
        while (true) {
            Unsafe unsafe2 = rp.a;
            long j2 = j;
            Object objectVolatile = unsafe2.getObjectVolatile(this, j2);
            if (objectVolatile instanceof jd) {
                while (true) {
                    Unsafe unsafe3 = rp.a;
                    d74 d74Var3 = this;
                    q6n q6nVar3 = q6nVar;
                    d74Var = d74Var3;
                    q6nVar2 = q6nVar3;
                    if (unsafe3.compareAndSwapObject(d74Var3, j, objectVolatile, q6nVar3)) {
                        return;
                    }
                    if (unsafe3.getObjectVolatile(d74Var, j2) != objectVolatile) {
                        break;
                    }
                    this = d74Var;
                    q6nVar = q6nVar2;
                }
            } else {
                q6nVar2 = q6nVar;
                d74Var = this;
                if ((objectVolatile instanceof m64) || (objectVolatile instanceof nbv)) {
                    y(q6nVar2, objectVolatile);
                    throw null;
                }
                if (objectVolatile instanceof gf5) {
                    gf5 gf5Var = (gf5) objectVolatile;
                    if (!unsafe2.compareAndSwapInt(gf5Var, gf5.b, 0, 1)) {
                        y(q6nVar2, objectVolatile);
                        throw null;
                    }
                    if (objectVolatile instanceof i74) {
                        Throwable th = gf5Var.a;
                        if (q6nVar2 instanceof m64) {
                            d74Var.h((m64) q6nVar2, th);
                            return;
                        } else {
                            d74Var.k((nbv) q6nVar2, th);
                            return;
                        }
                    }
                    return;
                }
                if (objectVolatile instanceof ef5) {
                    ef5 ef5Var = (ef5) objectVolatile;
                    if (ef5Var.b != null) {
                        y(q6nVar2, objectVolatile);
                        throw null;
                    }
                    if (q6nVar2 instanceof nbv) {
                        return;
                    }
                    m64 m64Var = (m64) q6nVar2;
                    Throwable th2 = ef5Var.e;
                    if (th2 != null) {
                        d74Var.h(m64Var, th2);
                        return;
                    }
                    ef5 ef5VarA = ef5.a(ef5Var, m64Var, null, 29);
                    do {
                        unsafe = rp.a;
                        if (unsafe.compareAndSwapObject(d74Var, j, objectVolatile, ef5VarA)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(d74Var, j2) == objectVolatile);
                } else {
                    if (q6nVar2 instanceof nbv) {
                        return;
                    }
                    ef5 ef5Var2 = new ef5(objectVolatile, (m64) q6nVar2, (y3e) null, (Throwable) null, 28);
                    while (true) {
                        ef5 ef5Var3 = ef5Var2;
                        Unsafe unsafe4 = rp.a;
                        d74Var2 = d74Var;
                        boolean zCompareAndSwapObject = unsafe4.compareAndSwapObject(d74Var2, j, objectVolatile, ef5Var3);
                        ef5Var2 = ef5Var3;
                        if (zCompareAndSwapObject) {
                            return;
                        }
                        if (unsafe4.getObjectVolatile(d74Var2, j2) != objectVolatile) {
                            break;
                        } else {
                            d74Var = d74Var2;
                        }
                    }
                }
                this = d74Var2;
                q6nVar = q6nVar2;
            }
            d74Var2 = d74Var;
            this = d74Var2;
            q6nVar = q6nVar2;
        }
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder(z());
        sb.append(CoreConstants.LEFT_PARENTHESIS_CHAR);
        sb.append(yg8.d0(this.e));
        sb.append("){");
        Object objP = p();
        if (objP instanceof q6n) {
            str = "Active";
        } else {
            str = objP instanceof i74 ? "Cancelled" : "Completed";
        }
        sb.append(str);
        sb.append("}@");
        sb.append(yg8.E(this));
        return sb.toString();
    }

    public final boolean u() {
        return !(p() instanceof q6n);
    }

    @Override // defpackage.c74
    public final void v(Object obj, y3e y3eVar) throws DispatchException {
        B(this.d, y3eVar, obj);
    }

    public final boolean w() {
        if (this.d != 2) {
            return false;
        }
        Continuation continuation = this.e;
        continuation.getClass();
        return rp.a.getObjectVolatile((ji9) continuation, ji9.i) != null;
    }

    @Override // defpackage.c74
    public final void x(Object obj) throws DispatchException {
        m(this.d);
    }

    public String z() {
        return "CancellableContinuation";
    }
}
