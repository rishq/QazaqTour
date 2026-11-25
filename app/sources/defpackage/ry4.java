package defpackage;

import com.mapbox.maps.MapView;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ry4 extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ MapView j;
    public final /* synthetic */ uex k;
    public final /* synthetic */ uex l;
    public final /* synthetic */ uex m;
    public final /* synthetic */ uex n;
    public final /* synthetic */ uex o;
    public final /* synthetic */ ofy p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ry4(uex uexVar, uex uexVar2, uex uexVar3, uex uexVar4, uex uexVar5, ofy ofyVar, Continuation continuation, byte b) {
        super(3, continuation);
        this.h = b;
        this.k = uexVar;
        this.l = uexVar2;
        this.m = uexVar3;
        this.n = uexVar4;
        this.o = uexVar5;
        this.p = ofyVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        MapView mapView = (MapView) obj2;
        Continuation continuation = (Continuation) obj3;
        switch (this.h) {
            case 0:
                ry4 ry4Var = new ry4(this.k, this.l, this.m, this.n, this.o, this.p, continuation, (byte) 0);
                ry4Var.j = mapView;
                return ry4Var.invokeSuspend(Unit.a);
            default:
                ry4 ry4Var2 = new ry4(this.k, this.l, this.m, this.n, this.o, this.p, continuation, (byte) 1);
                ry4Var2.j = mapView;
                return ry4Var2.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        switch (this.h) {
            case 0:
                MapView mapView = this.j;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    List listJ = iz4.j(this.k, this.l, this.m, this.n, this.o);
                    this.j = null;
                    this.i = true;
                    if (yex.b(mapView, "CollapsedTrailPins", listJ, this.p, this) == vo6Var) {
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
                MapView mapView2 = this.j;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    List listJ2 = iz4.j(this.k, this.l, this.m, this.n, this.o);
                    this.j = null;
                    this.i = true;
                    if (yex.b(mapView2, "SelectedTrailPin", listJ2, this.p, this) == vo6Var2) {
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
}
