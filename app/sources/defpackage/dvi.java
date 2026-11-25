package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class dvi extends lwx implements Function1 {
    public boolean h;
    public final /* synthetic */ gvi i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dvi(gvi gviVar, Continuation continuation) {
        super(1, continuation);
        this.i = gviVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        return new dvi(this.i, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((dvi) create((Continuation) obj)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        if (z) {
            if (z) {
                hzg.W(obj);
                return obj;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        jti jtiVar = this.i.a;
        this.h = true;
        Object objA = jtiVar.a(syx.a, this);
        return objA == vo6Var ? vo6Var : objA;
    }
}
