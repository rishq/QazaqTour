package defpackage;

import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.DispatchException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class li9 extends eey {
    public int d;

    public li9(int i) {
        super(0L, false);
        this.d = i;
    }

    public abstract Continuation c();

    public Throwable d(Object obj) {
        gf5 gf5Var = obj instanceof gf5 ? (gf5) obj : null;
        if (gf5Var != null) {
            return gf5Var.a;
        }
        return null;
    }

    public final void f(Throwable th) {
        si3.E(c().getContext(), new zo6("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object g();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Continuation continuationC = c();
            continuationC.getClass();
            ji9 ji9Var = (ji9) continuationC;
            Continuation continuation = ji9Var.f;
            Object obj = ji9Var.h;
            CoroutineContext context = continuation.getContext();
            Object objC = dry.c(context, obj);
            m7h m7hVar = null;
            oa10 oa10VarC = objC != dry.a ? go6.c(continuation, context, objC) : null;
            try {
                CoroutineContext context2 = continuation.getContext();
                Object objG = g();
                Throwable thD = d(objG);
                if (thD == null) {
                    int i = this.d;
                    boolean z = true;
                    if (i != 1 && i != 2) {
                        z = false;
                    }
                    if (z) {
                        m7hVar = (m7h) context2.get(hct.j);
                    }
                }
                if (m7hVar != null && !m7hVar.isActive()) {
                    CancellationException cancellationExceptionF = m7hVar.f();
                    a(cancellationExceptionF);
                    ect ectVar = gct.c;
                    continuation.resumeWith(hzg.p(cancellationExceptionF));
                } else if (thD != null) {
                    ect ectVar2 = gct.c;
                    continuation.resumeWith(new fct(thD));
                } else {
                    ect ectVar3 = gct.c;
                    continuation.resumeWith(e(objG));
                }
                Unit unit = Unit.a;
            } finally {
                if (oa10VarC == null || oa10VarC.i0()) {
                    dry.a(context, objC);
                }
            }
        } catch (DispatchException e) {
            si3.E(c().getContext(), e.getB());
        } catch (Throwable th) {
            f(th);
        }
    }

    public void a(CancellationException cancellationException) {
    }

    public Object e(Object obj) {
        return obj;
    }
}
