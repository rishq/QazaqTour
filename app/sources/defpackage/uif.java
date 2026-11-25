package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class uif extends lwx implements Function2 {
    public boolean h;
    public final /* synthetic */ vif i;
    public final /* synthetic */ float j;
    public final /* synthetic */ long k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uif(vif vifVar, float f, long j, Continuation continuation) {
        super(2, continuation);
        this.i = vifVar;
        this.j = f;
        this.k = j;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new uif(this.i, this.j, this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((uif) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object objL;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        if (!z) {
            hzg.W(obj);
            rf30 rf30Var = this.i.p;
            opw opwVar = new opw(0);
            this.h = true;
            z2s z2sVar = (z2s) rf30Var;
            qke qkeVarC = z2sVar.c();
            if (qkeVarC == null || (objL = z2sVar.l(qkeVarC.b * this.j, this.k, opwVar, this)) != vo6Var) {
                objL = Unit.a;
            }
            if (objL == vo6Var) {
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
    }
}
