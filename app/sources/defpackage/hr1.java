package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hr1 extends lwx implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ ir1 i;
    public final /* synthetic */ String j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hr1(ir1 ir1Var, String str, Continuation continuation, byte b) {
        super(1, continuation);
        this.h = b;
        this.i = ir1Var;
        this.j = str;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        byte b = this.h;
        String str = this.j;
        ir1 ir1Var = this.i;
        switch (b) {
            case 0:
                return new hr1(ir1Var, str, continuation, (byte) 0);
            case 1:
                return new hr1(ir1Var, str, continuation, (byte) 1);
            default:
                return new hr1(ir1Var, str, continuation, (byte) 2);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((hr1) create(continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        String str = this.j;
        ir1 ir1Var = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ofy ofyVar = ir1Var.g;
                tfj.i(ofyVar.a(), "ApplyAuthTokenToRequestUseCase", d6e.m(str, " --- Auth token refresh succeeded"), null, 12);
                tfj.i(ofyVar.a(), "ApplyAuthTokenToRequestUseCase", "[Proactive Authentication] Auth token refresh succeeded", luv.b(pfj.a), 4);
                break;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ofy ofyVar2 = ir1Var.g;
                tfj.h(ofyVar2.a(), "ApplyAuthTokenToRequestUseCase", d6e.m(str, " --- Auth token refresh failed (AUTH)"), null, null, null, 28);
                tfj.h(ofyVar2.a(), "ApplyAuthTokenToRequestUseCase", "[Proactive Authentication] Auth token refresh failed (AUTH)", null, null, luv.b(pfj.a), 12);
                break;
            default:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ofy ofyVar3 = ir1Var.g;
                tfj.h(ofyVar3.a(), "ApplyAuthTokenToRequestUseCase", d6e.m(str, " --- Auth token refresh failed (OTHER)"), null, null, null, 28);
                tfj.h(ofyVar3.a(), "ApplyAuthTokenToRequestUseCase", "[Proactive Authentication] Auth token refresh failed (OTHER)", null, null, luv.b(pfj.a), 12);
                break;
        }
        return Unit.a;
    }
}
