package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class i6p extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ k6p j;
    public final /* synthetic */ d6p k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i6p(k6p k6pVar, d6p d6pVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = k6pVar;
        this.k = d6pVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        d6p d6pVar = this.k;
        k6p k6pVar = this.j;
        switch (b) {
            case 0:
                return new i6p(k6pVar, d6pVar, continuation, (byte) 0);
            case 1:
                return new i6p(k6pVar, d6pVar, continuation, (byte) 1);
            case 2:
                return new i6p(k6pVar, d6pVar, continuation, (byte) 2);
            case 3:
                return new i6p(k6pVar, d6pVar, continuation, (byte) 3);
            case 4:
                return new i6p(k6pVar, d6pVar, continuation, (byte) 4);
            case 5:
                return new i6p(k6pVar, d6pVar, continuation, (byte) 5);
            case 6:
                return new i6p(k6pVar, d6pVar, continuation, (byte) 6);
            default:
                return new i6p(k6pVar, d6pVar, continuation, (byte) 7);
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
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
        }
        return ((i6p) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object objI;
        byte b = this.h;
        d6p d6pVar = this.k;
        k6p k6pVar = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    ybp ybpVar = k6pVar.d;
                    php phpVar = new php(10106838L, "Yosemite National Park", new es3(0.0d), 0L);
                    this.i = true;
                    if (ybpVar.j(phpVar, this) == vo6Var) {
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
                    ybp ybpVar2 = k6pVar.d;
                    this.i = true;
                    if (ybpVar2.a(10106838L, this) == vo6Var2) {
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
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    kv8 kv8Var = k6pVar.e;
                    this.i = true;
                    if (kv8Var.a(10106838L, this) == vo6Var3) {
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
                    ybp ybpVar3 = k6pVar.d;
                    this.i = true;
                    objI = ybpVar3.i(10257664L, this);
                    if (objI == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (!z4) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objI = obj;
                }
                tfj.b(k6pVar.j.a(), "ParkAndAreaToolboxViewModel", "Park summary for trail: " + ((e60) objI), null, 12);
                return Unit.a;
            case 4:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    ybp ybpVar4 = k6pVar.d;
                    ycd ycdVarG = p45.G(new d1o(mwr.F(ybpVar4.b.a, false, new String[]{"table_join_park_to_trail"}, new ub8(10106838L, (byte) 2)), ybpVar4, (byte) 11), ybpVar4.g);
                    j6p j6pVar = new j6p(k6pVar, (byte) 0);
                    this.i = true;
                    if (ycdVarG.collect(j6pVar, this) == vo6Var5) {
                        return vo6Var5;
                    }
                } else {
                    if (!z5) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 5:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (!z6) {
                    hzg.W(obj);
                    ycd ycdVarH = k6pVar.d.h(10257664L);
                    j6p j6pVar2 = new j6p(k6pVar, (byte) 1);
                    this.i = true;
                    if (ycdVarH.collect(j6pVar2, this) == vo6Var6) {
                        return vo6Var6;
                    }
                } else {
                    if (!z6) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 6:
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                boolean z7 = this.i;
                if (!z7) {
                    hzg.W(obj);
                    ybp ybpVar5 = k6pVar.d;
                    php phpVar2 = new php(10106838L, "Yosemite National Park", new es3(0.0d), 0L);
                    this.i = true;
                    if (ybpVar5.j(phpVar2, this) == vo6Var7) {
                        return vo6Var7;
                    }
                } else {
                    if (!z7) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                boolean z8 = this.i;
                if (!z8) {
                    hzg.W(obj);
                    g4c g4cVar = k6pVar.f;
                    this.i = true;
                    if (ln1.K0(g4cVar.e, new ji1(g4cVar, 22317497L, (Object) null, (Continuation) null, (byte) 6), this) == vo6Var8) {
                        return vo6Var8;
                    }
                } else {
                    if (!z8) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}
