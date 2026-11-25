package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b4k extends lwx implements Function2 {
    public final /* synthetic */ byte h = 1;
    public boolean i;
    public final /* synthetic */ g4k j;
    public final /* synthetic */ w23 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b4k(g4k g4kVar, w23 w23Var, Continuation continuation) {
        super(2, continuation);
        this.j = g4kVar;
        this.k = w23Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        w23 w23Var = this.k;
        g4k g4kVar = this.j;
        switch (b) {
            case 0:
                return new b4k(g4kVar, w23Var, continuation);
            default:
                return new b4k(g4kVar, continuation, w23Var);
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
        return ((b4k) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        w23 w23Var = this.k;
        g4k g4kVar = this.j;
        Continuation continuation = null;
        byte b2 = 1;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    g830 g830Var = g4kVar.m;
                    cfe cfeVar = cfe.b;
                    a4k a4kVar = new a4k(g4kVar, w23Var, continuation, (byte) 0);
                    a4k a4kVar2 = new a4k(g4kVar, w23Var, continuation, b2);
                    this.i = true;
                    g830Var.getClass();
                    if (g830.i(g830Var, cfeVar, a4kVar, a4kVar2, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    sm3 sm3Var = g4kVar.C;
                    n3k n3kVar = new n3k(w23Var.getOverlayType());
                    this.i = true;
                    if (sm3Var.send(n3kVar, this) == vo6Var2) {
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
    public b4k(g4k g4kVar, Continuation continuation, w23 w23Var) {
        super(2, continuation);
        this.j = g4kVar;
        this.k = w23Var;
    }
}
