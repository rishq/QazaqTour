package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nsu extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ osu j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nsu(byte b, osu osuVar, Continuation continuation) {
        super(2, continuation);
        this.h = b;
        this.j = osuVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        osu osuVar = this.j;
        switch (b) {
            case 0:
                return new nsu((byte) 0, osuVar, continuation);
            case 1:
                return new nsu((byte) 1, osuVar, continuation);
            default:
                return new nsu((byte) 2, osuVar, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((nsu) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object value;
        tsu tsuVar;
        Object value2;
        tsu tsuVar2;
        wo9 wo9Var;
        byte b = this.h;
        osu osuVar = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    e1s e1sVar = osuVar.v;
                    this.i = true;
                    obj = cn3.M(e1sVar, this);
                    if (obj == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                Pair pair = (Pair) obj;
                csu csuVar = (csu) pair.b;
                kru kruVar = (kru) pair.c;
                unm unmVar = osuVar.n;
                List list = (List) osuVar.o.getValue();
                boolean z2 = kruVar.a;
                unmVar.getClass();
                csuVar.getClass();
                list.getClass();
                int i = 0;
                if (z2) {
                    List list2 = list;
                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            if (!(((klu) it.next()) instanceof hlu) && (i = i + 1) < 0) {
                                iz4.o();
                                throw null;
                            }
                        }
                    }
                }
                ((hz0) unmVar.c).b(new zo9(String.valueOf(i), i > 0 ? oh0.Downloads : z2 ? oh0.ProAwareness : oh0.ProUserUpsell));
                unmVar.L0(csuVar);
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    zdk zdkVar = osuVar.l;
                    this.i = true;
                    Object objW = ((zt9) zdkVar.e).w(mx0.OfflineExplore, this);
                    if (objW != vo6Var2) {
                        objW = Unit.a;
                    }
                    if (objW == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                osuVar.getClass();
                b6x b6xVar = osuVar.c;
                b6xVar.getClass();
                e6x e6xVar = b6xVar.c;
                do {
                    value = e6xVar.getValue();
                    tsuVar = (tsu) b6xVar.U4();
                    osuVar.h.getClass();
                } while (!e6xVar.k(value, usu.f(tsuVar, yqu.a)));
                return Unit.a;
            default:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    q2h q2hVar = osuVar.g;
                    this.i = true;
                    obj = q2hVar.a(this);
                    if (obj == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z4) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                wra entries = wo9.getEntries();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : entries) {
                    if (((wo9) obj2) != wo9.Closest || zBooleanValue) {
                        arrayList.add(obj2);
                    }
                }
                if (!arrayList.contains(osuVar.q.getValue())) {
                    osuVar.q.l(wo9.RecentlyAdded);
                    osuVar.r.l(null);
                }
                b6x b6xVar2 = osuVar.c;
                b6xVar2.getClass();
                e6x e6xVar2 = b6xVar2.c;
                do {
                    value2 = e6xVar2.getValue();
                    tsuVar2 = (tsu) b6xVar2.U4();
                    osuVar.h.getClass();
                    tsuVar2.getClass();
                    wo9Var = tsuVar2.d;
                    if (!arrayList.contains(wo9Var)) {
                        wo9Var = null;
                    }
                    if (wo9Var == null) {
                        wo9Var = wo9.RecentlyAdded;
                    }
                } while (!e6xVar2.k(value2, tsu.c(tsuVar2, null, null, wo9Var, arrayList, true, null, 35)));
                return Unit.a;
        }
    }
}
