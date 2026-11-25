package defpackage;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class e6x extends v5 implements vhl, ycd, r5e {
    public static final /* synthetic */ long g = rp.a.objectFieldOffset(e6x.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ Object _state$volatile;
    public int f;

    public e6x(Object obj) {
        this._state$volatile = obj;
    }

    @Override // defpackage.rhl
    public final boolean a(Object obj) {
        l(obj);
        return true;
    }

    @Override // defpackage.i4w
    public final List b() {
        return a.c(getValue());
    }

    @Override // defpackage.rhl
    public final void c() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00ec A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:14:0x0032, B:33:0x0082, B:35:0x008c, B:38:0x0093, B:39:0x0097, B:41:0x009a, B:51:0x00bb, B:54:0x00cb, B:55:0x00e5, B:61:0x00f9, B:64:0x0102, B:58:0x00ec, B:60:0x00f2, B:43:0x00a0, B:47:0x00a7, B:21:0x0047, B:24:0x0050, B:32:0x0073, B:27:0x005e, B:29:0x0062), top: B:69:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x00f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:? A[LOOP:0: B:55:0x00e5->B:74:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x00ca -> B:33:0x0082). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.ycd
    public final java.lang.Object collect(defpackage.add r13, kotlin.coroutines.Continuation r14) {
        /*
            Method dump skipped, instruction units count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e6x.collect(add, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // defpackage.r5e
    public final ycd e(CoroutineContext coroutineContext, int i, im3 im3Var) {
        return (((i < 0 || i >= 2) && i != -2) || im3Var != im3.DROP_OLDEST) ? cn1.O(this, coroutineContext, i, im3Var) : this;
    }

    @Override // defpackage.rhl, defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        l(obj);
        return Unit.a;
    }

    @Override // defpackage.c6x
    public final Object getValue() {
        pq8 pq8Var = o41.c;
        Object objectVolatile = rp.a.getObjectVolatile(this, g);
        if (objectVolatile == pq8Var) {
            return null;
        }
        return objectVolatile;
    }

    public final boolean k(Object obj, Object obj2) {
        pq8 pq8Var = o41.c;
        if (obj == null) {
            obj = pq8Var;
        }
        if (obj2 == null) {
            obj2 = pq8Var;
        }
        return m(obj, obj2);
    }

    public final void l(Object obj) {
        if (obj == null) {
            obj = o41.c;
        }
        m(null, obj);
    }

    public final boolean m(Object obj, Object obj2) {
        int i;
        w5[] w5VarArr;
        pq8 pq8Var;
        synchronized (this) {
            Unsafe unsafe = rp.a;
            long j = g;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (obj != null && !Intrinsics.f(objectVolatile, obj)) {
                return false;
            }
            if (Intrinsics.f(objectVolatile, obj2)) {
                return true;
            }
            unsafe.putObjectVolatile(this, j, obj2);
            int i2 = this.f;
            if ((i2 & 1) != 0) {
                this.f = i2 + 2;
                return true;
            }
            int i3 = i2 + 1;
            this.f = i3;
            w5[] w5VarArr2 = this.b;
            Unit unit = Unit.a;
            while (true) {
                f6x[] f6xVarArr = (f6x[]) w5VarArr2;
                if (f6xVarArr != null) {
                    for (f6x f6xVar : f6xVarArr) {
                        if (f6xVar != null) {
                            AtomicReference atomicReference = f6xVar.a;
                            while (true) {
                                Object objA = nie.A(atomicReference);
                                if (objA == null || objA == (pq8Var = al6.t)) {
                                    break;
                                }
                                pq8 pq8Var2 = al6.s;
                                if (objA != pq8Var2) {
                                    do {
                                        if (atomicReference.compareAndSet(objA, pq8Var2)) {
                                            Unit unit2 = Unit.a;
                                            ect ectVar = gct.c;
                                            ((d74) objA).resumeWith(unit2);
                                            break;
                                        }
                                    } while (atomicReference.get() == objA);
                                } else {
                                    do {
                                        if (atomicReference.compareAndSet(objA, pq8Var)) {
                                            break;
                                        }
                                    } while (atomicReference.get() == objA);
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i = this.f;
                    if (i == i3) {
                        this.f = i3 + 1;
                        return true;
                    }
                    w5VarArr = this.b;
                    Unit unit3 = Unit.a;
                }
                w5VarArr2 = w5VarArr;
                i3 = i;
            }
        }
    }
}
