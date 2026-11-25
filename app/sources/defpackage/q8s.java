package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class q8s extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ b9s j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q8s(b9s b9sVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = b9sVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        b9s b9sVar = this.j;
        switch (b) {
            case 0:
                q8s q8sVar = new q8s(b9sVar, continuation, (byte) 0);
                q8sVar.i = obj;
                return q8sVar;
            default:
                q8s q8sVar2 = new q8s(b9sVar, continuation, (byte) 1);
                q8sVar2.i = obj;
                return q8sVar2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((q8s) create((pp2) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((q8s) create((m8s) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        b9s b9sVar = this.j;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                tfj.i(b9sVar.k, "RecordingAlertsController", "autoPauseAlerts: state=" + ((pp2) obj2), null, 12);
                break;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                tfj.i(b9sVar.k, "RecordingAlertsController", "routeDirectionsAlerts: cause=" + ((m8s) obj2), null, 12);
                break;
        }
        return Unit.a;
    }
}
