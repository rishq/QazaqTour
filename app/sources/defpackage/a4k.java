package defpackage;

import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a4k extends lwx implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ g4k i;
    public final /* synthetic */ w23 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a4k(g4k g4kVar, w23 w23Var, Continuation continuation, byte b) {
        super(1, continuation);
        this.h = b;
        this.i = g4kVar;
        this.j = w23Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        byte b = this.h;
        w23 w23Var = this.j;
        g4k g4kVar = this.i;
        switch (b) {
            case 0:
                return new a4k(g4kVar, w23Var, continuation, (byte) 0);
            default:
                return new a4k(g4kVar, w23Var, continuation, (byte) 1);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.h) {
            case 0:
                break;
        }
        return ((a4k) create(continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        w23 w23Var = this.j;
        g4k g4kVar = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                g4k.H6(g4kVar, w23Var, 6);
                g4kVar.Q6(w23Var);
                break;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                g4k.H6(g4kVar, w23Var, 4);
                g4kVar.H = w23Var.getOverlayType();
                g4kVar.U6(UpsellTrigger.Feature.Paywall.SelectAdditionalMapOverlay);
                break;
        }
        return Unit.a;
    }
}
