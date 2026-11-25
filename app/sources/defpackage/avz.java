package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class avz extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ add j;
    public /* synthetic */ Object k;
    public final /* synthetic */ fvz l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ avz(Continuation continuation, fvz fvzVar, byte b) {
        super(3, continuation);
        this.h = b;
        this.l = fvzVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.h;
        fvz fvzVar = this.l;
        add addVar = (add) obj;
        Continuation continuation = (Continuation) obj3;
        switch (b) {
            case 0:
                avz avzVar = new avz(continuation, fvzVar, (byte) 0);
                avzVar.j = addVar;
                avzVar.k = obj2;
                return avzVar.invokeSuspend(Unit.a);
            default:
                avz avzVar2 = new avz(continuation, fvzVar, (byte) 1);
                avzVar2.j = addVar;
                avzVar2.k = obj2;
                return avzVar2.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Throwable {
        switch (this.h) {
            case 0:
                hys hysVar = this.l.d;
                add addVar = this.j;
                Object obj2 = this.k;
                Object obj3 = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    long j = ((v30) obj2).a;
                    ycd ycdVarS = hysVar.s(j);
                    ycd ycdVarM = hysVar.m(j);
                    xuz xuzVar = xuz.b;
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    cn1.L(addVar);
                    Object objH = ln1.H(addVar, new ted(xuzVar, (Continuation) null, (byte) 4), this, va6.e, new ycd[]{ycdVarS, ycdVarM});
                    if (objH != vo6.COROUTINE_SUSPENDED) {
                        objH = Unit.a;
                    }
                    if (objH != vo6.COROUTINE_SUSPENDED) {
                        objH = Unit.a;
                    }
                    if (objH == obj3) {
                        return obj3;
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
                add addVar2 = this.j;
                Object obj4 = this.k;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    cgu cguVar = new cgu(new q1(this.l, ((v30) obj4).a, null, (byte) 17));
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar2, cguVar, this) == vo6Var) {
                        return vo6Var;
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
}
