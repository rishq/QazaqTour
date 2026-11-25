package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class e0o extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ add j;
    public /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e0o(Object obj, Object obj2, Object obj3, Continuation continuation, byte b) {
        super(3, continuation);
        this.h = b;
        this.l = obj;
        this.m = obj2;
        this.n = obj3;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.h;
        Object obj4 = this.n;
        Object obj5 = this.m;
        Object obj6 = this.l;
        add addVar = (add) obj;
        Continuation continuation = (Continuation) obj3;
        switch (b) {
            case 0:
                e0o e0oVar = new e0o((zks) obj6, (zks) obj5, (i0o) obj4, continuation, (byte) 0);
                e0oVar.j = addVar;
                e0oVar.k = obj2;
                return e0oVar.invokeSuspend(Unit.a);
            default:
                e0o e0oVar2 = new e0o((ecf) obj6, (xst) obj5, (stt) obj4, continuation, (byte) 1);
                e0oVar2.j = addVar;
                e0oVar2.k = obj2;
                return e0oVar2.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        Object obj2 = this.m;
        Object obj3 = this.l;
        Object obj4 = this.n;
        Continuation continuation = null;
        switch (b) {
            case 0:
                zks zksVar = (zks) obj2;
                zks zksVar2 = (zks) obj3;
                add addVar = this.j;
                Object obj5 = this.k;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    b0o b0oVar = (b0o) obj5;
                    zksVar2.b = zksVar2.b || b0oVar.d;
                    boolean zIsOff = b0oVar.c.isOff();
                    ycd cguVar = w9a.b;
                    if (zIsOff) {
                        zksVar.b = false;
                        zksVar2.b = false;
                    } else if (!b0oVar.c.isPaused()) {
                        if (!b0oVar.b) {
                            boolean z2 = zksVar.b;
                            zksVar.b = false;
                            if (z2) {
                                cguVar = new gv6(zzn.a, (byte) 2);
                            }
                        } else if (zksVar2.b) {
                            zksVar.b = true;
                            cguVar = new cgu(new c0o(b0oVar.a, (i0o) obj4, null));
                        }
                    }
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar, cguVar, this) == vo6Var) {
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
                stt sttVar = (stt) obj4;
                add addVar2 = this.j;
                Object obj6 = this.k;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    ntt nttVar = (ntt) obj6;
                    htt httVar = nttVar.a;
                    xst xstVar = (xst) obj2;
                    ux4 ux4Var = new ux4(1, sttVar, stt.class, "onTotalReviewsCountUpdate", "onTotalReviewsCountUpdate(I)Lkotlinx/coroutines/Job;", 8, (byte) 15);
                    xstVar.getClass();
                    e1s e1sVarR = nw4.r(new eto(new gb1(new f32((ecf) obj3, xstVar, httVar, ux4Var, (byte) 18), continuation, (byte) 7), new o0p(20, 0, 0, 58), null).e, a930.G(sttVar));
                    g1s g1sVar = sttVar.g.c;
                    g1s g1sVar2 = sttVar.h.h;
                    ycd ycdVarB = sttVar.i.b(0L);
                    roe roeVar = sttVar.j;
                    roeVar.getClass();
                    qm qmVar = new qm(new ycd[]{e1sVarR, g1sVar, g1sVar2, ycdVarB, new cgu(new ia((Object) roeVar, continuation, (byte) 27)), sttVar.k.a.a(ggc.MarkReviewAsHelpful), sttVar.l.b}, sttVar, nttVar, (byte) 20);
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar2, qmVar, this) == vo6Var2) {
                        return vo6Var2;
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
