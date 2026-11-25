package defpackage;

import com.mapbox.maps.MapView;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pey extends lwx implements y3e {
    public final /* synthetic */ byte h = 0;
    public boolean i;
    public /* synthetic */ Object j;
    public /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pey(uex uexVar, uex uexVar2, uex uexVar3, uex uexVar4, ofy ofyVar, Continuation continuation) {
        super(3, continuation);
        this.k = uexVar;
        this.l = uexVar2;
        this.m = uexVar3;
        this.n = uexVar4;
        this.o = ofyVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.h;
        Object obj4 = this.o;
        Object obj5 = this.n;
        Object obj6 = this.m;
        Object obj7 = this.l;
        switch (b) {
            case 0:
                pey peyVar = new pey((Continuation) obj3, (ycd) obj7, (ycd) obj6, (oh4) obj5, (euw) obj4);
                peyVar.j = (add) obj;
                peyVar.k = obj2;
                return peyVar.invokeSuspend(Unit.a);
            default:
                pey peyVar2 = new pey((uex) this.k, (uex) obj7, (uex) obj6, (uex) obj5, (ofy) obj4, (Continuation) obj3);
                peyVar2.j = (MapView) obj2;
                return peyVar2.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        Object obj2 = this.o;
        Object obj3 = this.n;
        Object obj4 = this.m;
        Object obj5 = this.l;
        Continuation continuation = null;
        switch (b) {
            case 0:
                add addVar = (add) this.j;
                Object obj6 = this.k;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    ycd gv6Var = ((hhu) obj6) != hhu.TREATMENT ? new gv6(wey.a, (byte) 2) : ut3.g0((ycd) obj5, (ycd) obj4, (oh4) obj3, new xn7((euw) obj2, continuation, (byte) 3));
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar, gv6Var, this) == vo6Var) {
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
            default:
                MapView mapView = (MapView) this.j;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    this.j = null;
                    this.i = true;
                    if (yex.b(mapView, "SelectedTrailHead", iz4.j((uex) this.k, (uex) obj5, (uex) obj4, (uex) obj3), (ofy) obj2, this) == vo6Var2) {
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
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pey(Continuation continuation, ycd ycdVar, ycd ycdVar2, oh4 oh4Var, euw euwVar) {
        super(3, continuation);
        this.l = ycdVar;
        this.m = ycdVar2;
        this.n = oh4Var;
        this.o = euwVar;
    }
}
