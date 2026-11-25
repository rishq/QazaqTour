package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class uic extends lwx implements Function2 {
    public /* synthetic */ double h;
    public final /* synthetic */ wic i;
    public final /* synthetic */ pz0 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uic(wic wicVar, pz0 pz0Var, Continuation continuation) {
        super(2, continuation);
        this.i = wicVar;
        this.j = pz0Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        uic uicVar = new uic(this.i, this.j, continuation);
        uicVar.h = ((ixa) obj).a;
        return uicVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        double d = ((ixa) obj).a;
        uic uicVar = new uic(this.i, this.j, (Continuation) obj2);
        uicVar.h = d;
        return uicVar.invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        double d = this.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        this.i.a.b(new t75(this.j.l, new Double(d)));
        return Unit.a;
    }
}
