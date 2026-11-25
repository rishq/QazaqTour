package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hqb extends lwx implements Function2 {
    public /* synthetic */ Object h;
    public final /* synthetic */ arb i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hqb(arb arbVar, Continuation continuation) {
        super(2, continuation);
        this.i = arbVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        hqb hqbVar = new hqb(this.i, continuation);
        hqbVar.h = obj;
        return hqbVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((hqb) create((orb) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Integer count;
        orb orbVar = (orb) this.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        orb.d summary = orbVar.getSummary();
        if (summary != null && (count = summary.getCount()) != null) {
            return new Integer(Math.min(count.intValue(), this.i.c.y()));
        }
        k530.f("Count not included");
        return null;
    }
}
