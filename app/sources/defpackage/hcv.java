package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hcv extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ dl j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hcv(dl dlVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = dlVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                hcv hcvVar = new hcv(this.j, continuation, (byte) 0);
                hcvVar.i = obj;
                return hcvVar;
            default:
                hcv hcvVar2 = new hcv(this.j, continuation, (byte) 1);
                hcvVar2.i = obj;
                return hcvVar2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((hcv) create((tcv) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((hcv) create((adv) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        dl dlVar = this.j;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((e6x) dlVar.h).l((tcv) obj2);
                break;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((e6x) dlVar.j).l((adv) obj2);
                break;
        }
        return Unit.a;
    }
}
