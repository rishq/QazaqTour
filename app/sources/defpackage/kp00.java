package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class kp00 extends lwx implements Function2 {
    public float h;
    public boolean i;
    public /* synthetic */ Object j;
    public final /* synthetic */ pp00 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kp00(pp00 pp00Var, Continuation continuation) {
        super(2, continuation);
        this.k = pp00Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        kp00 kp00Var = new kp00(this.k, continuation);
        kp00Var.j = obj;
        return kp00Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((kp00) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        float fS;
        to6 to6Var;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.i;
        if (!z) {
            hzg.W(obj);
            to6 to6Var2 = (to6) this.j;
            fS = cn3.S(to6Var2.getCoroutineContext());
            to6Var = to6Var2;
        } else {
            if (!z) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fS = this.h;
            to6Var = (to6) this.j;
            hzg.W(obj);
        }
        while (al6.t0(to6Var)) {
            bbc bbcVar = new bbc(this.k, fS, (byte) 4);
            this.j = to6Var;
            this.h = fS;
            this.i = true;
            if (isg.F(getContext()).j(bbcVar, this) == vo6Var) {
                return vo6Var;
            }
        }
        return Unit.a;
    }
}
