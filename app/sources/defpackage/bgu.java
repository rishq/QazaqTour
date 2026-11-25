package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class bgu implements Continuation, wo6 {
    private static final agu c = new agu(null);
    public static final AtomicReferenceFieldUpdater d = AtomicReferenceFieldUpdater.newUpdater(bgu.class, Object.class, "result");
    public static final /* synthetic */ long e = rp.a.objectFieldOffset(bgu.class.getDeclaredField("result"));
    public final Continuation b;
    private volatile Object result;

    public bgu(Continuation continuation, vo6 vo6Var) {
        continuation.getClass();
        this.b = continuation;
        this.result = vo6Var;
    }

    public final Object a() throws Throwable {
        Object obj = this.result;
        vo6 vo6Var = vo6.UNDECIDED;
        if (obj == vo6Var) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = d;
            vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
            while (true) {
                atomicReferenceFieldUpdater.getClass();
                bgu bguVar = this;
                if (rp.a.compareAndSwapObject(bguVar, e, vo6Var, vo6Var2)) {
                    return vo6.COROUTINE_SUSPENDED;
                }
                if (rp.a.getObjectVolatile(bguVar, e) != vo6Var) {
                    obj = bguVar.result;
                    break;
                }
                this = bguVar;
            }
        }
        if (obj == vo6.RESUMED) {
            return vo6.COROUTINE_SUSPENDED;
        }
        if (obj instanceof fct) {
            throw ((fct) obj).b;
        }
        return obj;
    }

    @Override // defpackage.wo6
    public final wo6 getCallerFrame() {
        Continuation continuation = this.b;
        if (continuation instanceof wo6) {
            return (wo6) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public final CoroutineContext getContext() {
        return this.b.getContext();
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        bgu bguVar;
        Object obj2;
        Unsafe unsafe;
        long j;
        while (true) {
            Object obj3 = this.result;
            vo6 vo6Var = vo6.UNDECIDED;
            if (obj3 == vo6Var) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = d;
                while (true) {
                    atomicReferenceFieldUpdater.getClass();
                    Unsafe unsafe2 = rp.a;
                    long j2 = e;
                    bguVar = this;
                    obj2 = obj;
                    if (unsafe2.compareAndSwapObject(bguVar, j2, vo6Var, obj2)) {
                        return;
                    }
                    if (unsafe2.getObjectVolatile(bguVar, j2) != vo6Var) {
                        break;
                    }
                    this = bguVar;
                    obj = obj2;
                }
            } else {
                bguVar = this;
                obj2 = obj;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                if (obj3 != vo6Var2) {
                    k530.f("Already resumed");
                    return;
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = d;
                vo6 vo6Var3 = vo6.RESUMED;
                do {
                    atomicReferenceFieldUpdater2.getClass();
                    unsafe = rp.a;
                    j = e;
                    if (unsafe.compareAndSwapObject(bguVar, j, vo6Var2, vo6Var3)) {
                        bguVar.b.resumeWith(obj2);
                        return;
                    }
                } while (unsafe.getObjectVolatile(bguVar, j) == vo6Var2);
            }
            this = bguVar;
            obj = obj2;
        }
    }

    public final String toString() {
        return "SafeContinuation for " + this.b;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public bgu(Continuation continuation) {
        this(continuation, vo6.UNDECIDED);
        continuation.getClass();
    }
}
