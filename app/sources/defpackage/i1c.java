package defpackage;

import android.os.Bundle;
import com.alltrails.alltrails.ui.homepage.HomepageState;
import com.alltrails.model.filter.Filter;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class i1c extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ q3c j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i1c(q3c q3cVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = q3cVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        q3c q3cVar = this.j;
        switch (b) {
            case 0:
                i1c i1cVar = new i1c(q3cVar, continuation, (byte) 0);
                i1cVar.i = obj;
                return i1cVar;
            case 1:
                i1c i1cVar2 = new i1c(q3cVar, continuation, (byte) 1);
                i1cVar2.i = obj;
                return i1cVar2;
            case 2:
                i1c i1cVar3 = new i1c(q3cVar, continuation, (byte) 2);
                i1cVar3.i = obj;
                return i1cVar3;
            case 3:
                i1c i1cVar4 = new i1c(q3cVar, continuation, (byte) 3);
                i1cVar4.i = obj;
                return i1cVar4;
            case 4:
                i1c i1cVar5 = new i1c(q3cVar, continuation, (byte) 4);
                i1cVar5.i = obj;
                return i1cVar5;
            default:
                i1c i1cVar6 = new i1c(q3cVar, continuation, (byte) 5);
                i1cVar6.i = obj;
                return i1cVar6;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((i1c) create((h5n) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((i1c) create((Pair) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((i1c) create((Map) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((i1c) create((bj3) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((i1c) create((mf00) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((i1c) create((Bundle) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        Continuation continuation = null;
        q3c q3cVar = this.j;
        switch (b) {
            case 0:
                h5n h5nVar = (h5n) this.i;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                v7b v7bVar = q3cVar.v;
                ktb ktbVar = q3cVar.J1;
                v7bVar.a(uh0.MapInteraction);
                y.e("ExploreViewModel", "Map Bounds: " + h5nVar);
                tbb tbbVar = q3cVar.k;
                Filter filterD = ((dab) tbbVar).d();
                Pair pair = (q3cVar.l2 == null || psg.U(ktbVar)) ? new Pair(filterD.getDistanceAway(), filterD.getDistanceAwayIsochrone()) : q3cVar.l2;
                q3cVar.f2 = h5nVar.d ? false : h5nVar.c;
                ((dab) tbbVar).i(h5nVar.a, h5nVar.b, q3cVar.X1, psg.U(ktbVar), pair != null ? (Integer) pair.b : null, pair != null ? (rje) pair.c : null);
                q3cVar.X1 = false;
                ln1.f0(a930.G(q3cVar), null, null, new v6b((Object) q3cVar, continuation, (Object) h5nVar, (byte) 17), 3);
                e6x e6xVar = q3cVar.w2;
                e6xVar.getClass();
                e6xVar.m(null, h5nVar);
                break;
            case 1:
                Pair pair2 = (Pair) this.i;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                boolean zBooleanValue = ((Boolean) pair2.b).booleanValue();
                boolean zBooleanValue2 = ((Boolean) pair2.c).booleanValue();
                tfj.i(q3cVar.F, "ExploreViewModel", d6e.p("isOnline: ", zBooleanValue2), null, 12);
                q3cVar.d.I4(new n0c(q3cVar, zBooleanValue2, (byte) 3));
                if (zBooleanValue2 && !zBooleanValue) {
                    q3cVar.X6();
                }
                break;
            case 2:
                Map map = (Map) this.i;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                q3cVar.d.I4(new b6a((Object) q3cVar, (Object) map, (byte) 19));
                break;
            case 3:
                bj3 bj3Var = (bj3) this.i;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                q3cVar.k3(new cgb(bj3Var));
                break;
            case 4:
                mf00 mf00Var = (mf00) this.i;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                q3cVar.d.I4(new b6a((Object) q3cVar, (Object) mf00Var, (byte) 20));
                break;
            default:
                pfj pfjVar = pfj.a;
                Bundle bundle = (Bundle) this.i;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                HomepageState homepageState = (HomepageState) w7.l(bundle, "ArgSavedHomepageState", HomepageState.class);
                e6x e6xVar2 = q3cVar.k2;
                tfj tfjVar = q3cVar.F;
                if (homepageState != null) {
                    tfj.b(tfjVar, "ExploreViewModel", "restoring HomepageState: " + homepageState, luv.b(pfjVar), 4);
                    e6x e6xVar3 = q3cVar.q2;
                    e6xVar3.getClass();
                    e6xVar3.m(null, homepageState);
                } else {
                    tfj.b(tfjVar, "ExploreViewModel", "HomepageState null, skipping restore", luv.b(pfjVar), 4);
                }
                long[] longArray = bundle.getLongArray("ArgSavedViewedTrailIds");
                if (longArray != null) {
                    ArrayList arrayList = new ArrayList(longArray.length);
                    for (long j : longArray) {
                        arrayList.add(new v30(j));
                    }
                    e6xVar2.l(CollectionsKt.Q0(arrayList));
                    q3cVar.k3(new ggb((Set) e6xVar2.getValue()));
                    tfj.b(tfjVar, "ExploreViewModel", d6e.h(longArray.length, "restored ", " viewed trail IDs"), luv.b(pfjVar), 4);
                }
                break;
        }
        return Unit.a;
    }
}
