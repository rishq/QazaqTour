package defpackage;

import android.view.Choreographer;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.f;
import kotlin.coroutines.g;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class da1 implements lal {
    public final Choreographer b;
    public final aa1 c;

    public da1(Choreographer choreographer, aa1 aa1Var) {
        this.b = choreographer;
        this.c = aa1Var;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final Object fold(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext.Element get(g gVar) {
        return f.b(this, gVar);
    }

    @Override // defpackage.lal
    public final Object j(Function1 function1, Continuation continuation) {
        aa1 aa1Var = this.c;
        d74 d74Var = new d74(1, ozg.b(continuation));
        d74Var.q();
        ca1 ca1Var = new ca1(d74Var, this, function1);
        if (Intrinsics.f(aa1Var.b, this.b)) {
            synchronized (aa1Var.d) {
                try {
                    aa1Var.f.add(ca1Var);
                    if (!aa1Var.i) {
                        aa1Var.i = true;
                        aa1Var.b.postFrameCallback(aa1Var.j);
                    }
                    Unit unit = Unit.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            d74Var.i(new ba1(aa1Var, ca1Var, (byte) 0));
        } else {
            this.b.postFrameCallback(ca1Var);
            d74Var.i(new d81(this, ca1Var, (byte) 3));
        }
        Object objO = d74Var.o();
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        return objO;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext minusKey(g gVar) {
        return f.c(this, gVar);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext plus(CoroutineContext coroutineContext) {
        return f.d(this, coroutineContext);
    }
}
