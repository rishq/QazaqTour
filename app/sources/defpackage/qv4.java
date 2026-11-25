package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qv4 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ bw4 j;
    public final /* synthetic */ long k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qv4(bw4 bw4Var, long j, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = bw4Var;
        this.k = j;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                return new qv4(this.j, this.k, continuation, (byte) 0);
            case 1:
                return new qv4(this.j, this.k, continuation, (byte) 1);
            default:
                return new qv4(this.j, this.k, continuation, (byte) 2);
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
        }
        return ((qv4) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        long j = this.k;
        bw4 bw4Var = this.j;
        Continuation continuation = null;
        switch (b) {
            case 0:
                qx4 qx4Var = bw4Var.n;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    y1x y1xVar = bw4Var.H;
                    if (y1xVar != null) {
                        y1xVar.a(null);
                    }
                    this.i = true;
                    if (qx4Var.d(j, false, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                bw4Var.H = uq50.O(new ced(qx4Var.f, new p1(bw4Var, null), (byte) 2), a930.G(bw4Var));
                return Unit.a;
            case 1:
                e6x e6xVar = bw4Var.u;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    e6xVar.getClass();
                    e6xVar.m(null, iu4.a);
                    vge vgeVar = bw4Var.h;
                    this.i = true;
                    obj = vgeVar.C(j, this);
                    if (obj == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                dze dzeVar = (dze) obj;
                if (dzeVar != null) {
                    if (!(dzeVar instanceof aze) && !(dzeVar instanceof bze)) {
                        if (dzeVar instanceof cze) {
                            v3w v3wVar = ((cze) dzeVar).a;
                            String str = v3wVar.a;
                            String strB = d6e.B(str, "\n", v3wVar.b);
                            dl20 dl20Var = bw4Var.c;
                            dl20Var.getClass();
                            hv4 hv4Var = new hv4(new c4w(str, strB), j);
                            qxa qxaVar = dl20Var.c;
                            if (qxaVar != null) {
                                ((p8b) qxaVar).b(hv4Var);
                            }
                            ln1.f0(a930.G(dl20Var), null, null, new qs00((Object) dl20Var, (Object) hv4Var, continuation, (byte) 29), 3);
                        }
                    }
                    e6xVar.getClass();
                    e6xVar.m(null, ju4.a);
                    return Unit.a;
                }
                k530.a();
                return null;
            default:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    hpk hpkVar = bw4Var.l;
                    qx4 qx4Var2 = bw4Var.n;
                    this.i = true;
                    if (hpkVar.B(qx4Var2, j, this) == vo6Var3) {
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
        }
    }
}
