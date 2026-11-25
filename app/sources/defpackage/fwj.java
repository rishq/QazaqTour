package defpackage;

import com.alltrails.alltrails.ui.map.util.state.ManualCameraMode$Location;
import com.mapbox.geojson.Point;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fwj extends lwx implements Function2 {
    public boolean h;
    public final /* synthetic */ gxj i;
    public final /* synthetic */ vie j;
    public final /* synthetic */ double k;
    public final /* synthetic */ boolean l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fwj(gxj gxjVar, vie vieVar, double d, boolean z, Continuation continuation) {
        super(2, continuation);
        this.i = gxjVar;
        this.j = vieVar;
        this.k = d;
        this.l = z;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new fwj(this.i, this.j, this.k, this.l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((fwj) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        if (!z) {
            hzg.W(obj);
            g7 g7Var = this.i.i;
            Point pointR = tsi.R(this.j);
            this.h = true;
            g7Var.getClass();
            Unit unitV = g7Var.v(new y34(new ManualCameraMode$Location(pointR, this.k, this.l)));
            if (unitV != vo6Var) {
                unitV = Unit.a;
            }
            if (unitV == vo6Var) {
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
