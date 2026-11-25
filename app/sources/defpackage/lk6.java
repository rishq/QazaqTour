package defpackage;

import com.qazaqtour.qazaqtour.ui.homepage.hybrid.compose.ExploreFragment;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lk6 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ uhl i;
    public final /* synthetic */ uhl j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lk6(uhl uhlVar, uhl uhlVar2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = uhlVar;
        this.j = uhlVar2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        uhl uhlVar = this.j;
        uhl uhlVar2 = this.i;
        switch (b) {
            case 0:
                return new lk6(uhlVar2, uhlVar, continuation, (byte) 0);
            case 1:
                return new lk6(uhlVar2, uhlVar, continuation, (byte) 1);
            case 2:
                return new lk6(uhlVar2, uhlVar, continuation, (byte) 2);
            case 3:
                return new lk6(uhlVar2, uhlVar, continuation, (byte) 3);
            default:
                return new lk6(uhlVar2, uhlVar, continuation, (byte) 4);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
        }
        return ((lk6) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        uhl uhlVar = this.j;
        uhl uhlVar2 = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                nk6 nk6Var = nk6.a;
                if (!((Boolean) uhlVar2.getValue()).booleanValue()) {
                    uhlVar.setValue(isg.H(new mk6[0]));
                }
                break;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                dgh[] dghVarArr = ExploreFragment.O;
                if (!((Boolean) uhlVar2.getValue()).booleanValue() && !((Boolean) uhlVar.getValue()).booleanValue()) {
                    uhlVar.setValue(Boolean.TRUE);
                }
                break;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (((Boolean) uhlVar2.getValue()).booleanValue()) {
                    uhlVar.setValue(Boolean.TRUE);
                } else {
                    uhlVar2.setValue(Boolean.TRUE);
                }
                break;
            case 3:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (!((Boolean) uhlVar2.getValue()).booleanValue() && !((Boolean) uhlVar.getValue()).booleanValue()) {
                    uhlVar2.setValue(Boolean.TRUE);
                }
                break;
            default:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (((Boolean) uhlVar2.getValue()).booleanValue()) {
                    uhlVar.setValue(Boolean.TRUE);
                } else {
                    uhlVar2.setValue(Boolean.TRUE);
                }
                break;
        }
        return Unit.a;
    }
}
