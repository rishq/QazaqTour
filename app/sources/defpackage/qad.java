package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qad extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ uad j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qad(uad uadVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = uadVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        uad uadVar = this.j;
        switch (b) {
            case 0:
                qad qadVar = new qad(uadVar, continuation, (byte) 0);
                qadVar.i = obj;
                return qadVar;
            default:
                qad qadVar2 = new qad(uadVar, continuation, (byte) 1);
                qadVar2.i = obj;
                return qadVar2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((qad) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((qad) create((qvj) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        uad uadVar = this.j;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                to6 to6Var = (to6) obj2;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                String layerUid = ((l4k) uadVar.h.e.getValue()).a.getLayerUid();
                to6Var.getClass();
                gw7 gw7Var = uadVar.i;
                gw7Var.getClass();
                gw7.e(gw7Var, to6Var, new fbd(layerUid));
                break;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ln1.f0(a930.G(uadVar), null, null, new lfc((Object) uadVar, obj2, (Continuation) null, (byte) 7), 3);
                break;
        }
        return Unit.a;
    }
}
