package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class w3a extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ dk2 j;
    public final /* synthetic */ vmd k;
    public final /* synthetic */ trw l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w3a(dk2 dk2Var, vmd vmdVar, trw trwVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = dk2Var;
        this.k = vmdVar;
        this.l = trwVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                return new w3a(this.j, this.k, this.l, continuation, (byte) 0);
            default:
                return new w3a(this.j, this.k, this.l, continuation, (byte) 1);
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
        return ((w3a) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        trw trwVar = this.l;
        vmd vmdVar = this.k;
        dk2 dk2Var = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    if (!dk2Var.b) {
                        vmd.a(vmdVar);
                        this.i = true;
                        if (cn1.I(300L, this) == vo6Var) {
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
                if (trwVar != null) {
                    ((ou8) trwVar).b();
                }
                return Unit.a;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    if (!dk2Var.b) {
                        vmd.a(vmdVar);
                        this.i = true;
                        if (cn1.I(300L, this) == vo6Var2) {
                            return vo6Var2;
                        }
                    }
                    return Unit.a;
                }
                if (!z2) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                if (trwVar != null) {
                    ((ou8) trwVar).b();
                }
                return Unit.a;
        }
    }
}
