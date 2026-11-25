package defpackage;

import com.qazaqtour.model.filter.Filter;
import com.qazaqtour.model.filter.LocationFilter;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class kbb extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ float j;
    public Object k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kbb(byte b, float f, Object obj, Object obj2, Continuation continuation) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
        this.j = f;
        this.l = obj2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        float f = this.j;
        Object obj2 = this.l;
        switch (b) {
            case 0:
                return new kbb((nbb) obj2, f, continuation, (byte) 0);
            case 1:
                return new kbb((byte) 1, this.j, (gbv) this.k, (nuu) obj2, continuation);
            case 2:
                kbb kbbVar = new kbb((qke) obj2, f, continuation, (byte) 2);
                kbbVar.k = obj;
                return kbbVar;
            default:
                return new kbb((byte) 3, this.j, (xs3) this.k, (te1) obj2, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((kbb) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((kbb) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((kbb) create((fs8) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((kbb) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object objF;
        rj9 rj9Var;
        byte b = this.h;
        Object obj2 = this.l;
        float f = this.j;
        switch (b) {
            case 0:
                nbb nbbVar = (nbb) obj2;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    List list = nbbVar.m;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : list) {
                        if (obj3 instanceof rj9) {
                            arrayList.add(obj3);
                        }
                    }
                    rj9 rj9Var2 = (rj9) CollectionsKt.firstOrNull(arrayList);
                    if (rj9Var2 == null) {
                        return Unit.a;
                    }
                    Object objFirstOrNull = CollectionsKt.firstOrNull(rj9Var2.d);
                    sj9 sj9Var = objFirstOrNull instanceof sj9 ? (sj9) objFirstOrNull : null;
                    if (sj9Var == null) {
                        return Unit.a;
                    }
                    sj9Var.d = (int) f;
                    nbbVar.n = rj9Var2.a(nbbVar.n, sj9Var);
                    nbbVar.B6();
                    y1x y1xVar = nbbVar.w;
                    if (y1xVar != null) {
                        y1xVar.a(null);
                    }
                    e6x e6xVar = nbbVar.q;
                    e6xVar.m(null, obb.a((obb) e6xVar.getValue(), null, null, false, 5));
                    if (nbbVar.n.getDistanceAway() != null) {
                        mq50 mq50Var = nbbVar.j;
                        Filter filter = nbbVar.n;
                        this.k = rj9Var2;
                        this.i = true;
                        objF = mq50Var.f(filter, this);
                        if (objF == vo6Var) {
                            return vo6Var;
                        }
                        rj9Var = rj9Var2;
                    }
                    nbbVar.B6();
                    nbbVar.C6();
                    return Unit.a;
                }
                if (!z) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                rj9Var = (rj9) this.k;
                hzg.W(obj);
                objF = obj;
                Filter filter2 = (Filter) objF;
                if (filter2.getDistanceAwayIsochrone() != null) {
                    LocationFilter location = filter2.getLocation();
                    nbbVar.n = Filter.copy$default(filter2, null, null, false, location != null ? LocationFilter.copy$default(location, null, null, null, null, null, false, 57, null) : null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, 33554423, null);
                } else {
                    nbbVar.n = rj9Var.b(nbbVar.n);
                    int i = nbbVar.v;
                    nbbVar.v = i + 1;
                    new Integer(i);
                }
                nbbVar.B6();
                nbbVar.C6();
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    this.i = true;
                    if (((gbv) this.k).w0(f, (nuu) obj2, this) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 2:
                qke qkeVar = (qke) obj2;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    fs8 fs8Var = (fs8) this.k;
                    bls blsVar = new bls();
                    float f2 = qkeVar.b;
                    blsVar.b = f2;
                    ue1 ue1VarA = p45.a(30, f2, 0.0f);
                    Float f3 = new Float(f);
                    qzw qzwVarB0 = uq50.b0(0.0f, 7, null);
                    cc1 cc1Var = new cc1((Object) qkeVar, (Object) blsVar, (Object) fs8Var, (byte) 10);
                    this.i = true;
                    if (cn3.u(ue1VarA, f3, qzwVarB0, false, cc1Var, this, 4) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    this.i = true;
                    if (hb1.b((hb1) ((xs3) this.k).d, new Float(f), (te1) obj2, null, this, 12) == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (!z4) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kbb(Object obj, float f, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.l = obj;
        this.j = f;
    }
}
