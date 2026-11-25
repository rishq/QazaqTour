package defpackage;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.f;
import kotlin.coroutines.g;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class wl3 implements lal {
    public final h6s b;
    public final xs4 c = new xs4((byte) 9);

    public wl3(h6s h6sVar) {
        this.b = h6sVar;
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
        d74 d74Var = new d74(1, ozg.b(continuation));
        d74Var.q();
        vl3 vl3Var = new vl3();
        vl3Var.a = d74Var;
        vl3Var.b = function1;
        d74Var.i(new j1(this.c.b(vl3Var, this.b), (byte) 1));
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
