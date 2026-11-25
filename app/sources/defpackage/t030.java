package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class t030 extends lwx implements Function1 {
    public boolean h;
    public final /* synthetic */ v030 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t030(v030 v030Var, Continuation continuation) {
        super(1, continuation);
        this.i = v030Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        return new t030(this.i, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((t030) create((Continuation) obj)).invokeSuspend(Unit.a);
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
        kfa kfaVar = this.i.a;
        this.h = true;
        Object objG = kfaVar.g(this);
        return objG == vo6Var ? vo6Var : objG;
    }
}
