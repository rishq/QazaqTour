package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class p6s extends lwx implements Function2 {
    public boolean h;
    public final /* synthetic */ q6s i;
    public final /* synthetic */ b40 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p6s(q6s q6sVar, b40 b40Var, Continuation continuation) {
        super(2, continuation);
        this.i = q6sVar;
        this.j = b40Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new p6s(this.i, this.j, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((p6s) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        if (z) {
            if (z) {
                hzg.W(obj);
                return obj;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        slw slwVar = (slw) this.i.k;
        long jM30constructorimpl = b40.c.m30constructorimpl(this.j.getLocalId());
        this.h = true;
        Object objC = ((cmw) slwVar).c(jM30constructorimpl, this);
        return objC == vo6Var ? vo6Var : objC;
    }
}
