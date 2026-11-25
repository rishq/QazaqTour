package defpackage;

import ch.qos.logback.classic.Level;
import io.reactivex.exceptions.UndeliverableException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class cfu extends j2 implements acr {
    public static final /* synthetic */ long h = rp.a.objectFieldOffset(cfu.class.getDeclaredField("_signal$volatile"));
    private volatile /* synthetic */ int _signal$volatile;
    public final ihn f;
    public final oil g;

    public cfu(CoroutineContext coroutineContext, ihn ihnVar) {
        super(coroutineContext, false, true);
        this.f = ihnVar;
        this.g = uq50.f();
    }

    @Override // defpackage.j2
    public final void f0(Throwable th, boolean z) {
        if (rp.a.compareAndSwapInt(this, h, 0, -1) && this.g.tryLock()) {
            i0(th, z);
        }
    }

    @Override // defpackage.j2
    public final void g0(Object obj) {
        if (rp.a.compareAndSwapInt(this, h, 0, -1) && this.g.tryLock()) {
            i0(null, false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    public final IllegalStateException h0(Object obj) {
        boolean z;
        if (!isActive()) {
            Throwable thH = H();
            Object objM = M();
            if (objM instanceof gf5) {
                z = rp.a.getIntVolatile((gf5) objM, gf5.b) == 1;
            }
            i0(thH, z);
            return f();
        }
        try {
            this.f.c(obj);
            j0();
            return null;
        } catch (Throwable th) {
            UndeliverableException undeliverableException = new UndeliverableException(th);
            boolean zT = t(undeliverableException);
            j0();
            if (zT) {
                return undeliverableException;
            }
            fti.P(this.e, undeliverableException);
            return f();
        }
    }

    public final void i0(Throwable th, boolean z) {
        long j = h;
        oil oilVar = this.g;
        try {
            Unsafe unsafe = rp.a;
            if (unsafe.getIntVolatile(this, j) == -2) {
                oilVar.c(null);
                return;
            }
            unsafe.putIntVolatile(this, j, -2);
            Throwable th2 = th != null ? th : null;
            CoroutineContext coroutineContext = this.e;
            ihn ihnVar = this.f;
            if (th2 == null) {
                try {
                    ihnVar.a();
                } catch (Exception e) {
                    fti.P(coroutineContext, e);
                }
            } else if ((th2 instanceof UndeliverableException) && !z) {
                fti.P(coroutineContext, th);
            } else if (th2 != f() || !ihnVar.isDisposed()) {
                try {
                    ihnVar.b(th);
                } catch (Exception e2) {
                    lza.a(th, e2);
                    fti.P(coroutineContext, th);
                }
            }
            oilVar.c(null);
        } catch (Throwable th3) {
            oilVar.c(null);
            throw th3;
        }
    }

    @Override // defpackage.yiv
    public final void invokeOnClose(Function1 function1) {
        throw new UnsupportedOperationException("RxObservableCoroutine doesn't support invokeOnClose");
    }

    @Override // defpackage.yiv
    public final boolean isClosedForSend() {
        return !isActive();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002c  */
    public final void j0() {
        boolean z;
        oil oilVar = this.g;
        oilVar.c(null);
        if (isActive() || !oilVar.tryLock()) {
            return;
        }
        Throwable thH = H();
        Object objM = M();
        if (objM instanceof gf5) {
            z = rp.a.getIntVolatile((gf5) objM, gf5.b) == 1;
        }
        i0(thH, z);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.yiv
    public final Object send(Object obj, Continuation continuation) {
        bfu bfuVar;
        if (continuation instanceof bfu) {
            bfuVar = (bfu) continuation;
            int i = bfuVar.k;
            if ((i & Level.ALL_INT) != 0) {
                bfuVar.k = i - Level.ALL_INT;
            } else {
                bfuVar = new bfu(this, continuation);
            }
        } else {
            bfuVar = new bfu(this, continuation);
        }
        Object obj2 = bfuVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = bfuVar.k;
        if (i2 == 0) {
            hzg.W(obj2);
            bfuVar.h = obj;
            bfuVar.k = 1;
            if (this.g.a(bfuVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            obj = bfuVar.h;
            hzg.W(obj2);
        }
        IllegalStateException illegalStateExceptionH0 = h0(obj);
        if (illegalStateExceptionH0 == null) {
            return Unit.a;
        }
        throw illegalStateExceptionH0;
    }

    @Override // defpackage.yiv
    /* JADX INFO: renamed from: trySend-JP2dKIU, reason: not valid java name */
    public final Object mo44trySendJP2dKIU(Object obj) {
        if (!this.g.tryLock()) {
            return sh4.b;
        }
        IllegalStateException illegalStateExceptionH0 = h0(obj);
        return illegalStateExceptionH0 == null ? Unit.a : new qh4(illegalStateExceptionH0);
    }

    @Override // defpackage.acr
    public final yiv getChannel() {
        return this;
    }
}
