package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ofk extends lwx implements Function2 {
    public /* synthetic */ Object h;
    public final /* synthetic */ sfk i;
    public final /* synthetic */ long j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ofk(sfk sfkVar, long j, Continuation continuation) {
        super(2, continuation);
        this.i = sfkVar;
        this.j = j;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        ofk ofkVar = new ofk(this.i, this.j, continuation);
        ofkVar.h = obj;
        return ofkVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ofk) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object fctVar;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        sfk sfkVar = this.i;
        long j = this.j;
        try {
            ect ectVar = gct.c;
            fctVar = ((v78) sfkVar.s).s(j, true);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        if (gct.b(fctVar) == null) {
            return (b40) fctVar;
        }
        tfj.h(sfkVar.F, "MapWorker", d6e.i(j, "Could not find map with local ID "), null, null, null, 28);
        return null;
    }
}
