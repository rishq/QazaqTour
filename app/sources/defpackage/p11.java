package defpackage;

import android.util.DisplayMetrics;
import com.qazaqtour.qazaqtour.ui.navigator.NavigatorComposeFragment;
import com.mapbox.maps.MapView;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class p11 extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ float j;
    public /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p11(byte b, float f, Object obj, Object obj2, Continuation continuation) {
        super(3, continuation);
        this.h = b;
        this.l = obj;
        this.m = obj2;
        this.j = f;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.h;
        Object obj4 = this.m;
        Object obj5 = this.l;
        switch (b) {
            case 0:
                float f = this.j;
                byte b2 = 0;
                p11 p11Var = new p11(b2, f, (q11) obj5, (bls) obj4, (Continuation) obj3);
                p11Var.k = (z11) obj;
                return p11Var.invokeSuspend(Unit.a);
            case 1:
                float f2 = this.j;
                byte b3 = 1;
                p11 p11Var2 = new p11(b3, f2, (NavigatorComposeFragment) obj5, (DisplayMetrics) obj4, (Continuation) obj3);
                p11Var2.k = (MapView) obj2;
                return p11Var2.invokeSuspend(Unit.a);
            default:
                float f3 = this.j;
                byte b4 = 2;
                p11 p11Var3 = new p11(b4, f3, (hpw) obj5, (c7w) obj4, (Continuation) obj3);
                p11Var3.k = (z11) obj;
                return p11Var3.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        bls blsVar;
        byte b = this.h;
        float f = this.j;
        Object obj2 = this.l;
        Object obj3 = this.m;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    q11 q11Var = (q11) obj2;
                    o11 o11Var = new o11(q11Var, (z11) this.k, (byte) 0);
                    nbd nbdVar = q11Var.N;
                    if (nbdVar == null) {
                        Intrinsics.l("resolvedFlingBehavior");
                        throw null;
                    }
                    bls blsVar2 = (bls) obj3;
                    this.k = blsVar2;
                    this.i = true;
                    obj = nbdVar.b(o11Var, f, this);
                    if (obj == vo6Var) {
                        return vo6Var;
                    }
                    blsVar = blsVar2;
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    blsVar = (bls) this.k;
                    hzg.W(obj);
                }
                blsVar.b = ((Number) obj).floatValue();
                return Unit.a;
            case 1:
                NavigatorComposeFragment navigatorComposeFragment = (NavigatorComposeFragment) obj2;
                MapView mapView = (MapView) this.k;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    e1s e1sVar = navigatorComposeFragment.w0().p;
                    t7m t7mVar = new t7m(navigatorComposeFragment, (DisplayMetrics) obj3, this.j, mapView, (Continuation) null);
                    e1sVar.getClass();
                    this.k = null;
                    this.i = true;
                    if (uq50.r(e1sVar, t7mVar, this) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                k530.f("SharedFlow never completes, this call should never return.");
                return null;
            default:
                z11 z11Var = (z11) this.k;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    o11 o11Var2 = new o11(z11Var, (c7w) obj3);
                    this.k = null;
                    this.i = true;
                    if (((hpw) obj2).b(o11Var2, f, this) == vo6Var3) {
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
        }
    }
}
