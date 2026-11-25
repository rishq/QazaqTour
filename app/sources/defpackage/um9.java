package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class um9 extends lwx implements Function1 {
    public boolean h;
    public final /* synthetic */ o38 i;
    public final /* synthetic */ qzi j;
    public final /* synthetic */ fy10 k;
    public final /* synthetic */ h220 l;
    public final /* synthetic */ l8i m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public um9(o38 o38Var, qzi qziVar, fy10 fy10Var, h220 h220Var, l8i l8iVar, Continuation continuation) {
        super(1, continuation);
        this.i = o38Var;
        this.j = qziVar;
        this.k = fy10Var;
        this.l = h220Var;
        this.m = l8iVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        return new um9(this.i, this.j, this.k, this.l, this.m, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((um9) create((Continuation) obj)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        if (!z) {
            hzg.W(obj);
            this.h = true;
            if (this.i.d(this.j, this.k, this.l, this.m, this) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (!z) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return Unit.a;
    }
}
