package defpackage;

import com.alltrails.alltrails.ui.homepage.c;
import com.alltrails.explore.header.ui.ExploreHeaderViewState;
import com.alltrails.model.filter.FilterKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ddb extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ c j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ddb(c cVar, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 0;
        this.j = cVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        c cVar = this.j;
        switch (b) {
            case 0:
                ddb ddbVar = new ddb(cVar, continuation);
                ddbVar.i = obj;
                return ddbVar;
            case 1:
                ddb ddbVar2 = new ddb(cVar, continuation, (byte) 1);
                ddbVar2.i = obj;
                return ddbVar2;
            case 2:
                ddb ddbVar3 = new ddb(cVar, continuation, (byte) 2);
                ddbVar3.i = obj;
                return ddbVar3;
            case 3:
                ddb ddbVar4 = new ddb(cVar, continuation, (byte) 3);
                ddbVar4.i = obj;
                return ddbVar4;
            default:
                ddb ddbVar5 = new ddb(cVar, continuation, (byte) 4);
                ddbVar5.i = obj;
                return ddbVar5;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((ddb) create(obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((ddb) create((String) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((ddb) create((String) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((ddb) create((String) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((ddb) create((sbb) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object value;
        ExploreHeaderViewState exploreHeaderViewStateU4;
        int iAppliedFilterCount;
        Object value2;
        ExploreHeaderViewState exploreHeaderViewStateU5;
        byte b = this.h;
        Continuation continuation = null;
        c cVar = this.j;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                cVar.getClass();
                ln1.f0(a930.G(cVar), null, null, new myf(cVar, zBooleanValue, (Continuation) null), 3);
                break;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                dl20 dl20Var = cVar.c;
                dl20Var.getClass();
                eyf eyfVar = new eyf((String) obj2);
                qxa qxaVar = dl20Var.c;
                if (qxaVar != null) {
                    ((p8b) qxaVar).b(eyfVar);
                }
                ln1.f0(a930.G(dl20Var), null, null, new qs00((Object) dl20Var, (Object) eyfVar, continuation, (byte) 29), 3);
                break;
            case 2:
                String str = (String) obj2;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                str.getClass();
                cVar.F6(str);
                break;
            case 3:
                String str2 = (String) obj2;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                str2.getClass();
                cVar.F6(str2);
                break;
            default:
                sbb sbbVar = (sbb) obj2;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ga6 ga6Var = cVar.f;
                cVar.G6(sbbVar.a);
                b6x b6xVar = cVar.d;
                b6xVar.getClass();
                e6x e6xVar = b6xVar.c;
                do {
                    value = e6xVar.getValue();
                    exploreHeaderViewStateU4 = cVar.U4();
                    iAppliedFilterCount = FilterKt.appliedFilterCount(sbbVar.a);
                    ga6Var.getClass();
                    exploreHeaderViewStateU4.getClass();
                } while (!e6xVar.k(value, ExploreHeaderViewState.c(exploreHeaderViewStateU4, null, false, iAppliedFilterCount, false, false, 0.0f, false, null, 251)));
                if (!cVar.D) {
                    spu spuVar = cVar.e;
                    spuVar.getClass();
                    ExploreHeaderViewState exploreHeaderViewState = (ExploreHeaderViewState) spuVar.b.h("ArgSavedExploreHeaderViewState");
                    tfj.b(cVar.q, "HomepageHeaderViewModel", "Restoring ExploreHeaderViewState: " + exploreHeaderViewState, luv.b(pfj.a), 4);
                    b6xVar.getClass();
                    e6x e6xVar2 = b6xVar.c;
                    do {
                        value2 = e6xVar2.getValue();
                        ((ExploreHeaderViewState) b6xVar.U4()).getClass();
                        exploreHeaderViewStateU5 = cVar.U4();
                        ga6Var.getClass();
                        exploreHeaderViewStateU5.getClass();
                        if (exploreHeaderViewState != null) {
                            exploreHeaderViewStateU5 = exploreHeaderViewState;
                        }
                    } while (!e6xVar2.k(value2, exploreHeaderViewStateU5));
                    cVar.D = true;
                }
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ddb(c cVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = cVar;
    }
}
