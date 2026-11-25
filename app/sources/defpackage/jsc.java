package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class jsc extends lwx implements Function2 {
    public /* synthetic */ Object h;

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        jsc jscVar = new jsc(2, continuation);
        jscVar.h = obj;
        return jscVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((jsc) create((pfa.a) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        pfa.a aVar = (pfa.a) this.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        Object objA = wnp.a(aVar);
        hzg.W(objA);
        return objA;
    }
}
