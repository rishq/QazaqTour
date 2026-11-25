package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hxx extends lwx implements Function2 {
    public /* synthetic */ int h;
    public final /* synthetic */ int i;
    public final /* synthetic */ Function1 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hxx(int i, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.i = i;
        this.j = function1;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        hxx hxxVar = new hxx(this.i, this.j, continuation);
        hxxVar.h = ((Number) obj).intValue();
        return hxxVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((hxx) create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        int i = this.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        if (i != this.i) {
            this.j.invoke(new Integer(i));
        }
        return Unit.a;
    }
}
