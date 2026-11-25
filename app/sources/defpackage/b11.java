package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class b11 extends lwx implements a4e {
    public final /* synthetic */ byte h = 0;
    public boolean i;
    public /* synthetic */ Object j;
    public /* synthetic */ Object k;
    public /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b11(e21 e21Var, te1 te1Var, Continuation continuation) {
        super(4, continuation);
        this.m = e21Var;
        this.n = te1Var;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.h;
        Object obj5 = this.n;
        Object obj6 = this.m;
        switch (b) {
            case 0:
                b11 b11Var = new b11((e21) obj6, (te1) obj5, (Continuation) obj4);
                b11Var.k = (z11) obj;
                b11Var.l = (hm8) obj2;
                b11Var.j = obj3;
                return b11Var.invokeSuspend(Unit.a);
            default:
                b11 b11Var2 = new b11((qcw) obj6, (Continuation) obj4, (vge) obj5);
                b11Var2.j = obj;
                b11Var2.k = obj2;
                b11Var2.l = (d15) obj3;
                return b11Var2.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        Object obj2 = this.m;
        Object obj3 = this.n;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    z11 z11Var = (z11) this.k;
                    hm8 hm8Var = (hm8) this.l;
                    Object obj4 = this.j;
                    e21 e21Var = (e21) obj2;
                    this.k = null;
                    this.l = null;
                    this.i = true;
                    if (j62.w(e21Var, e21Var.k.g(), z11Var, hm8Var, obj4, (te1) obj3, this) == vo6Var) {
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
                vge vgeVar = (vge) obj3;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    Object obj5 = this.j;
                    qcw qcwVar = (qcw) obj2;
                    Object osoVar = (sso) this.k;
                    e1j e1jVar = (e1j) obj5;
                    if (((d15) this.l) == d15.RECEIVER) {
                        osoVar = new oso(vgeVar.I(), e1jVar);
                    } else if (osoVar instanceof nso) {
                        nso nsoVar = (nso) osoVar;
                        e1j e1jVar2 = nsoVar.e;
                        vgeVar.G(e1jVar2);
                        h1j h1jVar = nsoVar.a;
                        List list = nsoVar.b;
                        int i = nsoVar.c;
                        int i2 = nsoVar.d;
                        h1jVar.getClass();
                        list.getClass();
                        osoVar = new nso(h1jVar, list, i, i2, e1jVar2, e1jVar);
                    } else if (osoVar instanceof kso) {
                        vgeVar.H(((kso) osoVar).a, b1j.c);
                    } else {
                        if (!(osoVar instanceof oso)) {
                            if (osoVar instanceof rso) {
                                k530.f("Paging generated an event to display a static list that\n originated from a paginated source. If you see this\n exception, it is most likely a bug in the library.\n Please file a bug so we can fix it at:\n https://issuetracker.google.com/issues/new?component=413106");
                                return null;
                            }
                            k530.a();
                            return null;
                        }
                        e1j e1jVar3 = ((oso) osoVar).a;
                        vgeVar.G(e1jVar3);
                        osoVar = new oso(e1jVar3, e1jVar);
                    }
                    this.i = true;
                    if (qcwVar.c.send(osoVar, this) == vo6Var2) {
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
    public b11(qcw qcwVar, Continuation continuation, vge vgeVar) {
        super(4, continuation);
        this.n = vgeVar;
        this.m = qcwVar;
    }
}
