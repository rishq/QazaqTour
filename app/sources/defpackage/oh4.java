package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class oh4 extends jh4 {
    public final y3e f;

    public oh4(y3e y3eVar, ycd ycdVar, CoroutineContext coroutineContext, int i, im3 im3Var) {
        super(i, im3Var, ycdVar, coroutineContext);
        this.f = y3eVar;
    }

    @Override // defpackage.gh4
    public final gh4 h(CoroutineContext coroutineContext, int i, im3 im3Var) {
        return new oh4(this.f, this.e, coroutineContext, i, im3Var);
    }

    @Override // defpackage.jh4
    public final Object k(add addVar, Continuation continuation) {
        Object objA0 = al6.a0(new lh4(this, addVar, null), continuation);
        return objA0 == vo6.COROUTINE_SUSPENDED ? objA0 : Unit.a;
    }
}
