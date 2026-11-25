package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wa10 extends lwx implements Function2 {
    public final /* synthetic */ byte h = 0;
    public boolean i;
    public final /* synthetic */ uhl j;
    public final /* synthetic */ rkj k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wa10(rkj rkjVar, uhl uhlVar, Continuation continuation) {
        super(2, continuation);
        this.k = rkjVar;
        this.j = uhlVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        rkj rkjVar = this.k;
        uhl uhlVar = this.j;
        switch (b) {
            case 0:
                return new wa10(rkjVar, uhlVar, continuation);
            default:
                return new wa10(uhlVar, rkjVar, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((wa10) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        rkj rkjVar = this.k;
        uhl uhlVar = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    ycd ycdVarV = j740.v(new tr(ut3.N0(new a6h(rkjVar, (byte) 29)), (byte) 17));
                    fph fphVar = new fph(uhlVar, null, (byte) 3);
                    this.i = true;
                    if (uq50.r(ycdVarV, fphVar, this) == vo6Var) {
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
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    ycd ycdVarV2 = j740.v(new tr(ut3.N0(new xa10(uhlVar, (byte) 0)), (byte) 18));
                    j5z j5zVar = new j5z(rkjVar, null, (byte) 10);
                    this.i = true;
                    if (uq50.r(ycdVarV2, j5zVar, this) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wa10(uhl uhlVar, rkj rkjVar, Continuation continuation) {
        super(2, continuation);
        this.j = uhlVar;
        this.k = rkjVar;
    }
}
