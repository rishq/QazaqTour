package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class j6v extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ e1i j;
    public final /* synthetic */ uhl k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j6v(e1i e1iVar, uhl uhlVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = e1iVar;
        this.k = uhlVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        uhl uhlVar = this.k;
        e1i e1iVar = this.j;
        switch (b) {
            case 0:
                return new j6v(e1iVar, uhlVar, continuation, (byte) 0);
            default:
                return new j6v(e1iVar, uhlVar, continuation, (byte) 1);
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
        return ((j6v) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        uhl uhlVar = this.k;
        e1i e1iVar = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    cgu cguVarN0 = ut3.N0(new sd1(e1iVar, (byte) 19));
                    gs gsVar = new gs(2, null, (byte) 9);
                    this.i = true;
                    if (cn3.N(cguVarN0, gsVar, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                Function0 function0 = (Function0) uhlVar.getValue();
                if (function0 != null) {
                    function0.invoke();
                }
                return Unit.a;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    cgu cguVarN1 = ut3.N0(new sd1(e1iVar, (byte) 27));
                    gm gmVar = new gm(uhlVar, (byte) 12);
                    this.i = true;
                    if (cguVarN1.collect(gmVar, this) == vo6Var2) {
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
