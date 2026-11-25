package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class e110 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ r110 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e110(byte b, r110 r110Var, Continuation continuation) {
        super(2, continuation);
        this.h = b;
        this.j = r110Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        r110 r110Var = this.j;
        switch (b) {
            case 0:
                return new e110((byte) 0, r110Var, continuation);
            case 1:
                return new e110((byte) 1, r110Var, continuation);
            case 2:
                return new e110((byte) 2, r110Var, continuation);
            case 3:
                return new e110((byte) 3, r110Var, continuation);
            default:
                return new e110((byte) 4, r110Var, continuation);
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
        return ((e110) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        r110 r110Var = this.j;
        Continuation continuation = null;
        byte b2 = 1;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    this.i = true;
                    Object objCollect = ((ozq) r110Var.f.b).b(qrm.b, Boolean.TRUE).collect(new m110(r110Var, (byte) 1), this);
                    if (objCollect != vo6Var) {
                        objCollect = Unit.a;
                    }
                    if (objCollect == vo6Var) {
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
                    els elsVarC = d6e.c(obj);
                    elsVarC.b = v7s.a;
                    ycd ycdVarV = j740.v(new nrv(oo3.r(((pcz) r110Var.a).H), elsVarC, (byte) 19));
                    ddz ddzVar = new ddz(r110Var, elsVarC, (byte) 8);
                    this.i = true;
                    if (ycdVarV.collect(ddzVar, this) == vo6Var2) {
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
                Object obj2 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    this.i = true;
                    Object objR = uq50.r(r110Var.p, new qs00(r110Var, continuation, (byte) 7), this);
                    if (objR != obj2) {
                        objR = Unit.a;
                    }
                    if (objR == obj2) {
                        return obj2;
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
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    this.i = true;
                    mxt mxtVar = r110Var.g;
                    Object objCollect2 = new w8b(new atu(j740.v(new nfd(ut3.g0(((zif) ((yif) mxtVar.b)).a(lfe.b), ((w110) mxtVar.c).a.b(u110.d, Boolean.FALSE), new ubk(((dwe) mxtVar.d).a.g(p010.h), (byte) 27), new ja0(4, null, (byte) 9)), r110Var.s, new v61(3, (Continuation) null, (byte) 25))), (byte) 12), (byte) 1).collect(new m110(r110Var, (byte) 0), this);
                    if (objCollect2 != vo6Var3) {
                        objCollect2 = Unit.a;
                    }
                    if (objCollect2 == vo6Var3) {
                        return vo6Var3;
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
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    this.i = true;
                    Object objCollect3 = new w8b(new w8b(ued.c(new oed(((zif) r110Var.e).a(lfe.b), new gs(2, null, (byte) 10), (byte) 0), new o110(b2, r110Var, continuation)), (byte) 3), (byte) 1).collect(new m110(r110Var, (byte) 2), this);
                    if (objCollect3 != vo6Var4) {
                        objCollect3 = Unit.a;
                    }
                    if (objCollect3 == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (!z5) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}
