package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.DispatchException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ji9 extends li9 implements wo6, Continuation {
    public static final /* synthetic */ long i = rp.a.objectFieldOffset(ji9.class.getDeclaredField("_reusableCancellableContinuation$volatile"));
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;
    public final io6 e;
    public final Continuation f;
    public Object g;
    public final Object h;

    public ji9(io6 io6Var, Continuation continuation) {
        super(-1);
        this.e = io6Var;
        this.f = continuation;
        this.g = al6.j;
        this.h = dry.b(continuation.getContext());
    }

    @Override // defpackage.li9
    public final Object g() {
        Object obj = this.g;
        this.g = al6.j;
        return obj;
    }

    @Override // defpackage.wo6
    public final wo6 getCallerFrame() {
        Continuation continuation = this.f;
        if (continuation instanceof wo6) {
            return (wo6) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public final CoroutineContext getContext() {
        return this.f.getContext();
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) throws DispatchException {
        Throwable thB = gct.b(obj);
        Object gf5Var = thB == null ? obj : new gf5(thB, false);
        Continuation continuation = this.f;
        CoroutineContext context = continuation.getContext();
        io6 io6Var = this.e;
        if (al6.Q0(io6Var, context)) {
            this.g = gf5Var;
            this.d = 0;
            al6.P0(io6Var, continuation.getContext(), this);
            return;
        }
        sxa sxaVarA = mry.a();
        if (sxaVarA.b >= 4294967296L) {
            this.g = gf5Var;
            this.d = 0;
            sxaVarA.B(this);
            return;
        }
        sxaVarA.E(true);
        try {
            CoroutineContext context2 = continuation.getContext();
            Object objC = dry.c(context2, this.h);
            try {
                continuation.resumeWith(obj);
                Unit unit = Unit.a;
                dry.a(context2, objC);
                while (sxaVarA.H()) {
                }
            } catch (Throwable th) {
                dry.a(context2, objC);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                f(th2);
            } finally {
                sxaVarA.r(true);
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.e + ", " + yg8.d0(this.f) + ']';
    }

    @Override // defpackage.li9
    public final Continuation c() {
        return this;
    }
}
