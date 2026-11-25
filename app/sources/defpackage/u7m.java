package defpackage;

import android.util.DisplayMetrics;
import com.alltrails.alltrails.ui.navigator.NavigatorComposeFragment;
import com.mapbox.maps.MapView;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class u7m extends lwx implements Function2 {
    public final /* synthetic */ byte h = 0;
    public boolean i;
    public final /* synthetic */ float j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;
    public final /* synthetic */ Object p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u7m(un8 un8Var, k7i k7iVar, ycd ycdVar, Continuation continuation, NavigatorComposeFragment navigatorComposeFragment, DisplayMetrics displayMetrics, float f, MapView mapView) {
        super(2, continuation);
        this.k = un8Var;
        this.l = k7iVar;
        this.m = ycdVar;
        this.n = navigatorComposeFragment;
        this.o = displayMetrics;
        this.j = f;
        this.p = mapView;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.p;
        Object obj3 = this.o;
        Object obj4 = this.n;
        Object obj5 = this.m;
        Object obj6 = this.l;
        Object obj7 = this.k;
        switch (b) {
            case 0:
                return new u7m((un8) obj7, (k7i) obj6, (ycd) obj5, continuation, (NavigatorComposeFragment) obj4, (DisplayMetrics) obj3, this.j, (MapView) obj2);
            default:
                return new u7m((v100) obj7, (Function1) obj6, (ptz) obj5, (e1i) obj4, (Function0) obj3, this.j, (Function1) obj2, continuation);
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
        return ((u7m) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        Object obj2 = this.p;
        Object obj3 = this.o;
        Object obj4 = this.n;
        Object obj5 = this.m;
        Object obj6 = this.l;
        Object obj7 = this.k;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    bn8 bn8Var = new bn8((ycd) obj5, null, (NavigatorComposeFragment) obj4, (DisplayMetrics) obj3, this.j, (MapView) obj2);
                    this.i = true;
                    if (e78.Q((l8i) ((un8) obj7).c, (k7i) obj6, bn8Var, this) == vo6Var) {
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
                Function1 function1 = (Function1) obj6;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                try {
                    if (!z2) {
                        hzg.W(obj);
                        if (((v100) obj7) == null) {
                            return Unit.a;
                        }
                        function1.invoke(Boolean.TRUE);
                        this.i = true;
                        if (otz.i((v100) obj7, ((ptz) obj5).a.d, (e1i) obj4, ((Number) ((Function0) obj3).invoke()).intValue(), this.j, (Function1) obj2, this) == vo6Var2) {
                            return vo6Var2;
                        }
                    } else {
                        if (!z2) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        hzg.W(obj);
                    }
                    function1.invoke(Boolean.FALSE);
                    return Unit.a;
                } catch (Throwable th) {
                    function1.invoke(Boolean.FALSE);
                    throw th;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u7m(v100 v100Var, Function1 function1, ptz ptzVar, e1i e1iVar, Function0 function0, float f, Function1 function2, Continuation continuation) {
        super(2, continuation);
        this.k = v100Var;
        this.l = function1;
        this.m = ptzVar;
        this.n = e1iVar;
        this.o = function0;
        this.j = f;
        this.p = function2;
    }
}
