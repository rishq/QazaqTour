package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class n9i extends io6 implements rt8 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater h = AtomicIntegerFieldUpdater.newUpdater(n9i.class, "runningWorkers$volatile");
    public static final /* synthetic */ long i = rp.a.objectFieldOffset(n9i.class.getDeclaredField("runningWorkers$volatile"));
    public final /* synthetic */ rt8 b;
    public final io6 c;
    public final int d;
    public final String e;
    public final hcj f;
    public final Object g;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX WARN: Multi-variable type inference failed */
    public n9i(io6 io6Var, int i2, String str) {
        rt8 rt8Var = io6Var instanceof rt8 ? (rt8) io6Var : null;
        this.b = rt8Var == null ? qm8.a : rt8Var;
        this.c = io6Var;
        this.d = i2;
        this.e = str;
        this.f = new hcj();
        this.g = new Object();
    }

    public final boolean B() {
        synchronized (this.g) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = h;
            if (rp.a.getIntVolatile(this, i) >= this.d) {
                return false;
            }
            atomicIntegerFieldUpdater.incrementAndGet(this);
            return true;
        }
    }

    @Override // defpackage.io6
    public final void dispatch(CoroutineContext coroutineContext, Runnable runnable) {
        Runnable runnableR;
        this.f.a(runnable);
        if (rp.a.getIntVolatile(this, i) >= this.d || !B() || (runnableR = r()) == null) {
            return;
        }
        try {
            al6.P0(this.c, this, new g050(this, runnableR, false, (byte) 2));
        } catch (Throwable th) {
            h.decrementAndGet(this);
            throw th;
        }
    }

    @Override // defpackage.io6
    public final void dispatchYield(CoroutineContext coroutineContext, Runnable runnable) {
        Runnable runnableR;
        this.f.a(runnable);
        if (rp.a.getIntVolatile(this, i) >= this.d || !B() || (runnableR = r()) == null) {
            return;
        }
        try {
            this.c.dispatchYield(this, new g050(this, runnableR, false, (byte) 2));
        } catch (Throwable th) {
            h.decrementAndGet(this);
            throw th;
        }
    }

    @Override // defpackage.rt8
    public final void i(long j, d74 d74Var) {
        this.b.i(j, d74Var);
    }

    @Override // defpackage.io6
    public final io6 limitedParallelism(int i2, String str) {
        bb20.n(i2);
        if (i2 >= this.d) {
            return str != null ? new ikl(this, str) : this;
        }
        return super.limitedParallelism(i2, str);
    }

    @Override // defpackage.rt8
    public final ij9 o(long j, Runnable runnable, CoroutineContext coroutineContext) {
        return this.b.o(j, runnable, coroutineContext);
    }

    public final Runnable r() {
        while (true) {
            Runnable runnable = (Runnable) this.f.c();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.g) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = h;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.f.b() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    @Override // defpackage.io6
    public final String toString() {
        String str = this.e;
        if (str != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.c);
        sb.append(".limitedParallelism(");
        return rr4.p(sb, this.d, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
