package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class fw8 extends lwx implements Function1 {
    public boolean h;
    public final /* synthetic */ iw8 i;
    public final /* synthetic */ int j;
    public final /* synthetic */ int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fw8(iw8 iw8Var, int i, int i2, Continuation continuation) {
        super(1, continuation);
        this.i = iw8Var;
        this.j = i;
        this.k = i2;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        return new fw8(this.i, this.j, this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((fw8) create((Continuation) obj)).invokeSuspend(Unit.a);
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
        rpv rpvVar = this.i.b;
        this.h = true;
        Object objA = rpvVar.a(12, this.j, this.k, this);
        return objA == vo6Var ? vo6Var : objA;
    }
}
