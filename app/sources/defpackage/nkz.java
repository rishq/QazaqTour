package defpackage;

import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nkz extends lwx implements Function1 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ qkz j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nkz(byte b, qkz qkzVar, Continuation continuation) {
        super(1, continuation);
        this.h = b;
        this.j = qkzVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        byte b = this.h;
        qkz qkzVar = this.j;
        switch (b) {
            case 0:
                return new nkz((byte) 0, qkzVar, continuation);
            default:
                return new nkz((byte) 1, qkzVar, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.h) {
            case 0:
                break;
        }
        return ((nkz) create(continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Throwable {
        byte b = this.h;
        qkz qkzVar = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    akz akzVar = qkzVar.c;
                    this.i = true;
                    Object objEmit = akzVar.a.emit(new yjz(UpsellTrigger.Feature.Paywall.AdvancedConditionsTrailCardTapped), this);
                    if (objEmit != vo6Var) {
                        objEmit = Unit.a;
                    }
                    if (objEmit == vo6Var) {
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
                    akz akzVar2 = qkzVar.c;
                    this.i = true;
                    Object objEmit2 = akzVar2.a.emit(new yjz(UpsellTrigger.Feature.Paywall.AdvancedConditionsTrailCardTapped), this);
                    if (objEmit2 != vo6Var2) {
                        objEmit2 = Unit.a;
                    }
                    if (objEmit2 == vo6Var2) {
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
}
