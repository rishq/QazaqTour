package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class v520 extends lwx implements Function2 {
    public boolean h;
    public final /* synthetic */ w520 i;
    public final /* synthetic */ String j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v520(w520 w520Var, String str, Continuation continuation) {
        super(2, continuation);
        this.i = w520Var;
        this.j = str;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new v520(this.i, this.j, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((v520) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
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
        w520 w520Var = this.i;
        qm qmVar = new qm(cn1.i(w520Var.b.t()), w520Var, this.j, (byte) 24);
        this.h = true;
        Object objM = cn3.M(qmVar, this);
        return objM == vo6Var ? vo6Var : objM;
    }
}
