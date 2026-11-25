package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class pu7 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ uhl j;
    public final /* synthetic */ uhl k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pu7(uhl uhlVar, uhl uhlVar2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = uhlVar;
        this.k = uhlVar2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        uhl uhlVar = this.k;
        uhl uhlVar2 = this.j;
        switch (b) {
            case 0:
                return new pu7(uhlVar2, uhlVar, continuation, (byte) 0);
            case 1:
                return new pu7(uhlVar2, uhlVar, continuation, (byte) 1);
            case 2:
                return new pu7(uhlVar2, uhlVar, continuation, (byte) 2);
            default:
                return new pu7(uhlVar2, uhlVar, continuation, (byte) 3);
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
        }
        return ((pu7) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        uhl uhlVar = this.k;
        uhl uhlVar2 = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    if (((Boolean) uhlVar2.getValue()).booleanValue()) {
                        this.i = true;
                        if (cn1.I(350L, this) == vo6Var) {
                            return vo6Var;
                        }
                    }
                    return Unit.a;
                }
                if (!z) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                uhlVar.setValue(Boolean.TRUE);
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    Boolean bool = Boolean.TRUE;
                    uhlVar2.setValue(bool);
                    uhlVar.setValue(bool);
                    this.i = true;
                    if (cn1.I(300L, this) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                uhlVar.setValue(Boolean.FALSE);
                return Unit.a;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    if (((Boolean) uhlVar2.getValue()).booleanValue()) {
                        uhlVar.setValue(Boolean.TRUE);
                    } else {
                        this.i = true;
                        if (cn1.I(300L, this) == vo6Var3) {
                            return vo6Var3;
                        }
                    }
                    return Unit.a;
                }
                if (!z3) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                uhlVar.setValue(Boolean.FALSE);
                return Unit.a;
            default:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    pc2 pc2Var = wg20.a;
                    if (((Boolean) uhlVar2.getValue()).booleanValue()) {
                        this.i = true;
                        if (cn1.I(3000L, this) == vo6Var4) {
                            return vo6Var4;
                        }
                    }
                    return Unit.a;
                }
                if (!z4) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                pc2 pc2Var2 = wg20.a;
                if (((Boolean) uhlVar.getValue()).booleanValue()) {
                    uhlVar2.setValue(Boolean.FALSE);
                }
                return Unit.a;
        }
    }
}
