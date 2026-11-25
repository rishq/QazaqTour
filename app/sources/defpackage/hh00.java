package defpackage;

import com.mapbox.maps.MapView;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hh00 extends lwx implements y3e {
    public boolean h;
    public /* synthetic */ MapView i;
    public final /* synthetic */ uex j;
    public final /* synthetic */ uex k;
    public final /* synthetic */ uex l;
    public final /* synthetic */ uex m;
    public final /* synthetic */ uex n;
    public final /* synthetic */ uex o;
    public final /* synthetic */ uex p;
    public final /* synthetic */ uex q;
    public final /* synthetic */ uex r;
    public final /* synthetic */ ofy s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hh00(uex uexVar, uex uexVar2, uex uexVar3, uex uexVar4, uex uexVar5, uex uexVar6, uex uexVar7, uex uexVar8, uex uexVar9, ofy ofyVar, Continuation continuation) {
        super(3, continuation);
        this.j = uexVar;
        this.k = uexVar2;
        this.l = uexVar3;
        this.m = uexVar4;
        this.n = uexVar5;
        this.o = uexVar6;
        this.p = uexVar7;
        this.q = uexVar8;
        this.r = uexVar9;
        this.s = ofyVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        uex uexVar = this.r;
        ofy ofyVar = this.s;
        hh00 hh00Var = new hh00(this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, uexVar, ofyVar, (Continuation) obj3);
        hh00Var.i = (MapView) obj2;
        return hh00Var.invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        MapView mapView = this.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        if (!z) {
            hzg.W(obj);
            List listJ = iz4.j(this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r);
            this.i = null;
            this.h = true;
            if (yex.b(mapView, "TrailPins", listJ, this.s, this) == vo6Var) {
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
