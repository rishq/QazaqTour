package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ktc extends lwx implements Function2 {
    public /* synthetic */ Object h;

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        ktc ktcVar = new ktc(2, continuation);
        ktcVar.h = obj;
        return ktcVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ktc) create((zea.a) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        zea.a aVar = (zea.a) this.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        Object objB = d9y.b(aVar);
        hzg.W(objB);
        return objB;
    }
}
