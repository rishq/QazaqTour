package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class sim extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ vim j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sim(vim vimVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = vimVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        vim vimVar = this.j;
        switch (b) {
            case 0:
                return new sim(vimVar, continuation, (byte) 0);
            case 1:
                return new sim(vimVar, continuation, (byte) 1);
            case 2:
                return new sim(vimVar, continuation, (byte) 2);
            case 3:
                return new sim(vimVar, continuation, (byte) 3);
            default:
                return new sim(vimVar, continuation, (byte) 4);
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
        return ((sim) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object value;
        byte b = this.h;
        vim vimVar = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    ycd ycdVarV = j740.v(vimVar.b.a());
                    rim rimVar = new rim(vimVar, (byte) 0);
                    this.i = true;
                    if (ycdVarV.collect(rimVar, this) == vo6Var) {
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
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    g1s g1sVarS = oo3.s(vimVar.d.c);
                    rim rimVar2 = new rim(vimVar, (byte) 2);
                    this.i = true;
                    if (g1sVarS.b.collect(rimVar2, this) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                lr6.f();
                return null;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    zct zctVar = vimVar.c;
                    ko0 ko0Var = ko0.Navigator;
                    this.i = true;
                    if (zctVar.invoke(ko0Var, this) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 3:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    this.i = true;
                    if (vimVar.a(this) == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (!z4) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    dg10 dg10Var = vimVar.e;
                    ((Number) vimVar.o.getValue()).longValue();
                    this.i = true;
                    obj = dg10Var.a(this);
                    if (obj == vo6Var5) {
                        return vo6Var5;
                    }
                } else {
                    if (!z5) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                e6x e6xVar = vimVar.k;
                do {
                    value = e6xVar.getValue();
                } while (!e6xVar.k(value, wim.a((wim) value, false, false, null, true, zBooleanValue, false, 39)));
                vimVar.g.b(new zxs(ko0.Navigator));
                return Unit.a;
        }
    }
}
