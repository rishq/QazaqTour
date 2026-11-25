package defpackage;

import com.qazaqtour.qazaqtour.ui.homepage.c;
import com.qazaqtour.explore.header.ui.ExploreHeaderViewState;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class iv5 extends lwx implements Function2 {
    public final /* synthetic */ byte h = 1;
    public /* synthetic */ Object i;
    public final /* synthetic */ c j;
    public final /* synthetic */ nv5 k;
    public final /* synthetic */ hvb l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iv5(Continuation continuation, nv5 nv5Var, hvb hvbVar, c cVar) {
        super(2, continuation);
        this.k = nv5Var;
        this.l = hvbVar;
        this.j = cVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        hvb hvbVar = this.l;
        nv5 nv5Var = this.k;
        c cVar = this.j;
        switch (b) {
            case 0:
                iv5 iv5Var = new iv5(continuation, nv5Var, hvbVar, cVar);
                iv5Var.i = obj;
                return iv5Var;
            default:
                iv5 iv5Var2 = new iv5(continuation, cVar, nv5Var, hvbVar);
                iv5Var2.i = obj;
                return iv5Var2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((iv5) create(obj, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object value;
        ExploreHeaderViewState exploreHeaderViewStateU4;
        Object jyfVar;
        byte b = this.h;
        hvb hvbVar = this.l;
        c cVar = this.j;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                Pair pair = (Pair) obj2;
                boolean zBooleanValue = ((Boolean) pair.b).booleanValue();
                float fMax = Math.max((float) Math.pow(100.0d, hvbVar.C6(f7w.Expanded, ((s5w) pair.c).b)), 0.0f) / 100.0f;
                if (zBooleanValue) {
                    fMax = 1.0f;
                }
                float f = fMax;
                b6x b6xVar = cVar.d;
                b6xVar.getClass();
                e6x e6xVar = b6xVar.c;
                do {
                    value = e6xVar.getValue();
                    ((ExploreHeaderViewState) b6xVar.U4()).getClass();
                    ga6 ga6Var = cVar.f;
                    exploreHeaderViewStateU4 = cVar.U4();
                    ga6Var.getClass();
                    exploreHeaderViewStateU4.getClass();
                    if (f != exploreHeaderViewStateU4.g) {
                        exploreHeaderViewStateU4 = ExploreHeaderViewState.c(exploreHeaderViewStateU4, null, false, 0, false, false, f, false, null, 223);
                    }
                } while (!e6xVar.k(value, exploreHeaderViewStateU4));
                break;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                tz00 tz00Var = (tz00) obj2;
                boolean zBooleanValue2 = ((Boolean) tz00Var.b).booleanValue();
                boolean zBooleanValue3 = ((Boolean) tz00Var.c).booleanValue();
                s5w s5wVar = (s5w) tz00Var.d;
                if (zBooleanValue2 && zBooleanValue3) {
                    jyfVar = new jyf(Math.max((float) Math.pow(100.0d, hvbVar.C6(f7w.Expanded, s5wVar.b)), 0.0f) / 100.0f);
                } else {
                    jyfVar = iyf.a;
                }
                e6x e6xVar2 = cVar.H;
                e6xVar2.getClass();
                e6xVar2.m(null, jyfVar);
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iv5(Continuation continuation, c cVar, nv5 nv5Var, hvb hvbVar) {
        super(2, continuation);
        this.j = cVar;
        this.k = nv5Var;
        this.l = hvbVar;
    }
}
