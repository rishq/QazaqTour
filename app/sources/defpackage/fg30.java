package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fg30 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ tg30 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fg30(tg30 tg30Var, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = tg30Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        tg30 tg30Var = this.j;
        switch (b) {
            case 0:
                return new fg30(tg30Var, continuation, (byte) 0);
            default:
                return new fg30(tg30Var, continuation, (byte) 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                break;
        }
        return ((fg30) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        tg30 tg30Var = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (z) {
                    if (z) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                e6x e6xVar = tg30Var.s;
                gs gsVar = new gs(2, null, (byte) 11);
                this.i = true;
                Object objN = cn3.N(e6xVar, gsVar, this);
                return objN == vo6Var ? vo6Var : objN;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                try {
                    if (!z2) {
                        hzg.W(obj);
                        tg30Var.o = System.currentTimeMillis();
                        tg30Var.h = false;
                        y1x y1xVar = tg30Var.g;
                        if (y1xVar != null) {
                            this.i = true;
                            if (cn3.z(y1xVar, this) == vo6Var2) {
                                return vo6Var2;
                            }
                        }
                    } else {
                        if (!z2) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        hzg.W(obj);
                    }
                    tg30Var.g = null;
                    break;
                } catch (Exception e) {
                    dl30.i(tg30Var.u, "Error in onBackground", e.getMessage(), null, null, 60);
                }
                return Unit.a;
        }
    }
}
