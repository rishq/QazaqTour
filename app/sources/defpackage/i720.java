package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class i720 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ l720 j;
    public final /* synthetic */ d820 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i720(l720 l720Var, d820 d820Var, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = l720Var;
        this.k = d820Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        d820 d820Var = this.k;
        l720 l720Var = this.j;
        switch (b) {
            case 0:
                i720 i720Var = new i720(l720Var, d820Var, continuation, (byte) 0);
                i720Var.i = obj;
                return i720Var;
            default:
                i720 i720Var2 = new i720(l720Var, d820Var, continuation, (byte) 1);
                i720Var2.i = obj;
                return i720Var2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ghl ghlVar = (ghl) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((i720) create(ghlVar, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        d820 d820Var = this.k;
        l720 l720Var = this.j;
        ghl ghlVar = (ghl) this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                String str = l720.d;
                d0r d0rVarA = l720Var.a();
                String string = l720Var.c.toJson(d820Var).toString();
                ghlVar.getClass();
                ghlVar.f(d0rVarA, string);
                break;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                String str2 = l720.d;
                d0r d0rVar = new d0r(d6e.i(l720Var.b.k.p(), "stats_cache_full_"));
                String string2 = l720Var.c.toJson(d820Var).toString();
                ghlVar.getClass();
                ghlVar.f(d0rVar, string2);
                break;
        }
        return Unit.a;
    }
}
