package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class sv6 extends lwx implements y3e {
    public final /* synthetic */ x930 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sv6(x930 x930Var, Continuation continuation) {
        super(3, continuation);
        this.h = x930Var;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return new sv6(this.h, (Continuation) obj3).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        ((a4y) this.h.c).b();
        return Unit.a;
    }
}
