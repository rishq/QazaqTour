package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gg30 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ tg30 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gg30(tg30 tg30Var, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = tg30Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        tg30 tg30Var = this.i;
        switch (b) {
            case 0:
                return new gg30(tg30Var, continuation, (byte) 0);
            default:
                return new gg30(tg30Var, continuation, (byte) 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                break;
        }
        return ((gg30) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        tg30 tg30Var = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                try {
                    var.j.g.c(tg30Var.q);
                } catch (Exception e) {
                    dl30.i(tg30Var.u, "Failed to remove lifecycle observer", e.getMessage(), null, null, 60);
                }
                break;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                try {
                    var.j.g.a(tg30Var.q);
                } catch (Exception e2) {
                    dl30.i(tg30Var.u, "Failed to add lifecycle observer", e2.getMessage(), null, null, 60);
                }
                break;
        }
        return Unit.a;
    }
}
