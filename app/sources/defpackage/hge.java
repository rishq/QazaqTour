package defpackage;

import android.app.Activity;
import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hge extends lwx implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ ige i;
    public final /* synthetic */ Activity j;
    public final /* synthetic */ UpsellTrigger k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hge(ige igeVar, Activity activity, UpsellTrigger upsellTrigger, Continuation continuation, byte b) {
        super(1, continuation);
        this.h = b;
        this.i = igeVar;
        this.j = activity;
        this.k = upsellTrigger;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        switch (this.h) {
            case 0:
                return new hge(this.i, this.j, this.k, continuation, (byte) 0);
            default:
                return new hge(this.i, this.j, this.k, continuation, (byte) 1);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.h) {
            case 0:
                break;
        }
        return ((hge) create(continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        UpsellTrigger upsellTrigger = this.k;
        Activity activity = this.j;
        ige igeVar = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((car) igeVar.c).c(activity, upsellTrigger, null);
                break;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((car) igeVar.c).c(activity, upsellTrigger, null);
                break;
        }
        return Unit.a;
    }
}
