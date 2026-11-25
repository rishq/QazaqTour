package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ajm extends lwx implements Function2 {
    public final /* synthetic */ byte h = 1;
    public boolean i;
    public final /* synthetic */ ks j;
    public final /* synthetic */ uhl k;
    public final /* synthetic */ uhl l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ajm(ks ksVar, uhl uhlVar, uhl uhlVar2, Continuation continuation) {
        super(2, continuation);
        this.j = ksVar;
        this.k = uhlVar;
        this.l = uhlVar2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        uhl uhlVar = this.l;
        uhl uhlVar2 = this.k;
        ks ksVar = this.j;
        switch (b) {
            case 0:
                return new ajm(uhlVar2, uhlVar, ksVar, continuation);
            default:
                return new ajm(ksVar, uhlVar2, uhlVar, continuation);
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
        return ((ajm) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        uhl uhlVar = this.l;
        uhl uhlVar2 = this.k;
        ks ksVar = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    if (((Boolean) uhlVar2.getValue()).booleanValue()) {
                        guh guhVar = (guh) uhlVar.getValue();
                        if (guhVar != null) {
                            this.i = true;
                            if (ksVar.a(guhVar, this) == vo6Var) {
                                return vo6Var;
                            }
                        }
                    }
                    return Unit.a;
                }
                if (!z) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                uhlVar2.setValue(Boolean.FALSE);
                return Unit.a;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    y8d y8dVar = new y8d(eo1.q(j740.v(ut3.N0(new gr(ksVar, (byte) 19))), 1), (byte) 2);
                    msj msjVar = new msj(uhlVar2, uhlVar);
                    this.i = true;
                    if (y8dVar.collect(msjVar, this) == vo6Var2) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ajm(uhl uhlVar, uhl uhlVar2, ks ksVar, Continuation continuation) {
        super(2, continuation);
        this.k = uhlVar;
        this.l = uhlVar2;
        this.j = ksVar;
    }
}
