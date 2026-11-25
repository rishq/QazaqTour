package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class oad extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ boolean i;
    public final /* synthetic */ uad j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oad(uad uadVar, Continuation continuation, byte b) {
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
                oad oadVar = new oad(uadVar, continuation, (byte) 0);
                oadVar.i = ((Boolean) obj).booleanValue();
                return oadVar;
            default:
                oad oadVar2 = new oad(uadVar, continuation, (byte) 1);
                oadVar2.i = ((Boolean) obj).booleanValue();
                return oadVar2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.h;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        Continuation continuation = (Continuation) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((oad) create(bool, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        uad uadVar = this.j;
        boolean z = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                uadVar.J4(new l8d(z));
                break;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                uadVar.J4(new qko(z));
                break;
        }
        return Unit.a;
    }
}
