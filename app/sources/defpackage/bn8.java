package defpackage;

import android.util.DisplayMetrics;
import com.alltrails.alltrails.ui.navigator.NavigatorComposeFragment;
import com.mapbox.maps.MapView;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class bn8 extends lwx implements Function2 {
    public final /* synthetic */ byte h = 0;
    public boolean i;
    public final /* synthetic */ float j;
    public Object k;
    public Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bn8(ycd ycdVar, Continuation continuation, NavigatorComposeFragment navigatorComposeFragment, DisplayMetrics displayMetrics, float f, MapView mapView) {
        super(2, continuation);
        this.k = ycdVar;
        this.l = navigatorComposeFragment;
        this.m = displayMetrics;
        this.j = f;
        this.n = mapView;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.n;
        Object obj3 = this.m;
        switch (b) {
            case 0:
                return new bn8(this.j, (cn8) obj3, (xyu) obj2, continuation);
            default:
                return new bn8((ycd) this.k, continuation, (NavigatorComposeFragment) this.l, (DisplayMetrics) obj3, this.j, (MapView) obj2);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((bn8) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        float f;
        ue1 ue1Var;
        bls blsVar;
        byte b = this.h;
        Object obj2 = this.n;
        Object obj3 = this.m;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (z) {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ue1Var = (ue1) this.l;
                    blsVar = (bls) this.k;
                    try {
                        hzg.W(obj);
                    } catch (CancellationException unused) {
                        blsVar.b = ((Number) ue1Var.c()).floatValue();
                    }
                    f = blsVar.b;
                    break;
                } else {
                    hzg.W(obj);
                    f = this.j;
                    if (Math.abs(f) > 1.0f) {
                        bls blsVar2 = new bls();
                        blsVar2.b = f;
                        bls blsVar3 = new bls();
                        ue1 ue1VarA = p45.a(28, 0.0f, f);
                        try {
                            cn8 cn8Var = (cn8) obj3;
                            ch8 ch8Var = cn8Var.b;
                            gd8 gd8Var = new gd8(blsVar3, (xyu) obj2, blsVar2, cn8Var);
                            this.k = blsVar2;
                            this.l = ue1VarA;
                            this.i = true;
                            if (cn3.s(ue1VarA, ch8Var, false, gd8Var, this) == vo6Var) {
                                return vo6Var;
                            }
                            blsVar = blsVar2;
                            f = blsVar.b;
                        } catch (CancellationException unused2) {
                            ue1Var = ue1VarA;
                            blsVar = blsVar2;
                            blsVar.b = ((Number) ue1Var.c()).floatValue();
                        }
                    }
                }
                return new Float(f);
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    ycd ycdVar = (ycd) this.k;
                    t7m t7mVar = new t7m((Continuation) null, (NavigatorComposeFragment) this.l, (DisplayMetrics) obj3, this.j, (MapView) obj2);
                    this.i = true;
                    if (uq50.r(ycdVar, t7mVar, this) == vo6Var2) {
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
    public bn8(float f, cn8 cn8Var, xyu xyuVar, Continuation continuation) {
        super(2, continuation);
        this.j = f;
        this.m = cn8Var;
        this.n = xyuVar;
    }
}
