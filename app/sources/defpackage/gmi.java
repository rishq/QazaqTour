package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gmi extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ imi j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gmi(imi imiVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = imiVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        imi imiVar = this.j;
        switch (b) {
            case 0:
                return new gmi(imiVar, continuation, (byte) 0);
            default:
                return new gmi(imiVar, continuation, (byte) 1);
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
        return ((gmi) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = 1;
        switch (this.h) {
            case 0:
                Object obj2 = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    imi imiVar = this.j;
                    long jP = imiVar.d.a.k.p();
                    Continuation continuation = null;
                    byte b2 = 0;
                    rj4 rj4Var = new rj4(ued.c(new ced(imiVar.s, new bmi(imiVar, continuation, b2), (byte) 2), new zsd(jP, imiVar, continuation, (byte) 1)), imiVar, jP, (byte) 2);
                    e6x e6xVar = imiVar.l;
                    int i = 3;
                    nfd nfdVar = new nfd(new nfd(rj4Var, e6xVar, new fd(i, continuation, (byte) 22)), imiVar.q, new fd(i, continuation, (byte) 23));
                    nfd nfdVar2 = new nfd(imiVar.j.d, imiVar.t, cmi.b);
                    d90 d90Var = new d90(imiVar, continuation, (byte) 12);
                    dmi dmiVar = new dmi(imiVar, b2);
                    this.i = true;
                    Object objH = ln1.H(dmiVar, new ted((b4e) d90Var, continuation, (byte) 4), this, va6.e, new ycd[]{nfdVar, nfdVar2});
                    if (objH != vo6.COROUTINE_SUSPENDED) {
                        objH = Unit.a;
                    }
                    if (objH == obj2) {
                        return obj2;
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
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    imi imiVar2 = this.j;
                    g1s g1sVar = imiVar2.j.d;
                    dmi dmiVar2 = new dmi(imiVar2, b);
                    this.i = true;
                    if (g1sVar.b.collect(dmiVar2, this) == vo6Var) {
                        return vo6Var;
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
        }
    }
}
