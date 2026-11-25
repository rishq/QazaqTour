package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zj7 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Function1 i;
    public final /* synthetic */ hqw j;
    public final /* synthetic */ uhl k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zj7(Function1 function1, hqw hqwVar, uhl uhlVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = function1;
        this.j = hqwVar;
        this.k = uhlVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                return new zj7(this.i, this.j, this.k, continuation, (byte) 0);
            default:
                return new zj7(this.i, this.j, this.k, continuation, (byte) 1);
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
        return ((zj7) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        Function1 function1 = this.i;
        hqw hqwVar = this.j;
        uhl uhlVar = this.k;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (hqwVar.g() > 0) {
                    function1.invoke(new ikf(((int) (((uug) uhlVar.getValue()).a & 4294967295L)) / hqwVar.g(), hqwVar.g()));
                }
                break;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (hqwVar.g() != 0 && !((Boolean) uhlVar.getValue()).booleanValue()) {
                    function1.invoke(new Integer(hqwVar.g()));
                    uhlVar.setValue(Boolean.TRUE);
                }
                break;
        }
        return Unit.a;
    }
}
