package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class arq extends lwx implements Function2 {
    public boolean h;
    public /* synthetic */ Object i;
    public final /* synthetic */ erq j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public arq(erq erqVar, Continuation continuation) {
        super(2, continuation);
        this.j = erqVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        arq arqVar = new arq(this.j, continuation);
        arqVar.i = obj;
        return arqVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((arq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        erq erqVar = this.j;
        rom romVar = erqVar.h;
        to6 to6Var = (to6) this.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        if (!z) {
            hzg.W(obj);
            t23 t23VarG0 = ut3.g0(erq.H6(((pom) romVar).d, to6Var, new v30(0L)), erq.H6(((pom) romVar).e, to6Var, null), erq.H6(((pom) romVar).f, to6Var, b40.c.m29boximpl(b40.c.m30constructorimpl(0L))), new zqq(4, null));
            vkm vkmVar = new vkm(erqVar, (byte) 12);
            this.i = null;
            this.h = true;
            if (t23VarG0.collect(vkmVar, this) == vo6Var) {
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
