package defpackage;

import android.animation.ValueAnimator;
import android.widget.TextView;
import com.amplitude.core.platform.Plugin;
import com.mapbox.bindgen.Value;
import com.mapbox.common.Cancelable;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.LayerPosition;
import com.mapbox.maps.MapView;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.MapboxStyleManager;
import com.mapbox.maps.plugin.gestures.generated.GesturesSettings;
import com.userleap.internal.data.ReplayRequest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class mng extends unh implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mng(Object obj, byte b) {
        super(1);
        this.h = b;
        this.i = obj;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.h;
        int i = 0;
        byte b2 = 1;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                ven venVar = (ven) obj;
                rgs rgsVar = venVar.b;
                if (rgsVar != null) {
                    rgsVar.closeConnection();
                    venVar.b = null;
                }
                nng nngVar = (nng) obj2;
                cil cilVar = nngVar.d;
                Object[] objArr = cilVar.b;
                int i2 = cilVar.d;
                while (true) {
                    if (i >= i2) {
                        i = -1;
                    } else if (!Intrinsics.f((wv20) objArr[i], venVar)) {
                        i++;
                    }
                }
                if (i >= 0) {
                    cilVar.n(i);
                }
                if (cilVar.d == 0) {
                    nngVar.b.invoke();
                }
                return Unit.a;
            case 1:
                Throwable th = (Throwable) obj;
                puv puvVar = ((o7h) obj2).b;
                if (th == null) {
                    if (!puvVar.isDone()) {
                        k530.l("Failed requirement.");
                        return null;
                    }
                } else if (th instanceof CancellationException) {
                    puvVar.cancel(true);
                } else {
                    Throwable cause = th.getCause();
                    if (cause != null) {
                        th = cause;
                    }
                    puvVar.i(th);
                }
                return Unit.a;
            case 2:
                MapboxStyleManager mapboxStyleManager = (MapboxStyleManager) obj;
                mapboxStyleManager.getClass();
                nth nthVar = (nth) obj2;
                t5k t5kVar = nthVar.l;
                HashMap map = nthVar.i;
                if (t5kVar == null) {
                    Intrinsics.l("parentNode");
                    throw null;
                }
                LayerPosition layerPositionL = eg4.L(nthVar, t5kVar);
                MapboxLogger.logD("LayerNode", "Adding layer: " + map + ", with layer position: " + layerPositionL);
                mapboxStyleManager.addStyleLayer(new Value((HashMap<String, Value>) map), layerPositionL).onError(new ktg((byte) 11)).onValue(new lth(nthVar, b2));
                nthVar.m = true;
                return Unit.a;
            case 3:
                ((ed4) obj2).cancel(false);
                return Unit.a;
            case 4:
                ((lpi) obj2).cancel(false);
                return Unit.a;
            case 5:
                ValueAnimator valueAnimator = (ValueAnimator) obj;
                valueAnimator.getClass();
                valueAnimator.setDuration(0L);
                valueAnimator.addListener(((saj) obj2).k);
                return Unit.a;
            case 6:
                ((List) obj2).get(((Number) obj).intValue());
                return null;
            case 7:
                tke tkeVar = (tke) obj;
                tkeVar.getClass();
                GesturesSettings gesturesSettings = (GesturesSettings) ((nqw) ((obk) obj2).b).getValue();
                gesturesSettings.getClass();
                ((fle) tkeVar).p(new mng(gesturesSettings, (byte) 18));
                return Unit.a;
            case 8:
                ((Cancelable) obj2).cancel();
                return Unit.a;
            case 9:
                MapView mapView = (MapView) obj;
                mapView.getClass();
                fo20 fo20VarD = uny.d(mapView);
                lng lngVar = new lng((CameraOptions) obj2, new jek(mapView, (byte) 2));
                xs2 xs2Var = uny.d(mapView).e;
                if (xs2Var != null) {
                    cny.f(fo20VarD, lngVar, new anc(xs2Var));
                    return Unit.a;
                }
                Intrinsics.l("delegateProvider");
                throw null;
            case 10:
                return Boolean.valueOf(((Plugin) obj) == ((Plugin) obj2));
            case 11:
                return obj == ((ygl) obj2) ? "(this)" : String.valueOf(obj);
            case 12:
                return obj == ((ahl) obj2) ? "(this)" : String.valueOf(obj);
            case 13:
                zis zisVar = (zis) obj;
                zisVar.getClass();
                n2s n2sVar = (n2s) obj2;
                long j = n2sVar.b;
                return cn1.e(cb60.I(zisVar.e(), j), yg8.c0(zisVar.d(), j)).j(n2sVar.d);
            case 14:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.getClass();
                c0a c0aVar = ((awt) obj2).b;
                c0aVar.addAll(arrayList);
                return c0aVar;
            case 15:
                return obj == ((ohl) obj2) ? "(this)" : String.valueOf(obj);
            case 16:
                vcg vcgVar = (vcg) obj;
                vcgVar.getClass();
                xxu xxuVar = (xxu) obj2;
                ((nqw) xxuVar.a).setValue(vcgVar);
                if (vcgVar instanceof ucg) {
                    ((nqw) xxuVar.b).setValue(((ucg) vcgVar).a);
                }
                return Unit.a;
            case 17:
                ((List) obj).add((Float) ((i0i) obj2).invoke());
                return true;
            case 18:
                gle gleVar = (gle) obj;
                gleVar.getClass();
                GesturesSettings gesturesSettings2 = (GesturesSettings) obj2;
                gleVar.a = gesturesSettings2.b;
                gleVar.b = gesturesSettings2.c;
                gleVar.c = gesturesSettings2.d;
                gleVar.d = gesturesSettings2.e;
                gleVar.e = gesturesSettings2.f;
                lyu lyuVar = gesturesSettings2.g;
                lyuVar.getClass();
                gleVar.f = lyuVar;
                gleVar.g = gesturesSettings2.h;
                gleVar.h = gesturesSettings2.i;
                gleVar.i = gesturesSettings2.j;
                gleVar.j = gesturesSettings2.k;
                gleVar.k = gesturesSettings2.l;
                gleVar.l = gesturesSettings2.m;
                gleVar.m = gesturesSettings2.n;
                gleVar.n = gesturesSettings2.o;
                gleVar.o = gesturesSettings2.p;
                gleVar.p = gesturesSettings2.q;
                gleVar.q = gesturesSettings2.r;
                return Unit.a;
            case 19:
                rdt rdtVar = (rdt) obj;
                gwv gwvVar = (gwv) obj2;
                rdtVar.w(rdtVar.t.b() * gwvVar.c);
                rdtVar.x(gwvVar.d);
                rdtVar.f(gwvVar.e);
                rdtVar.d(gwvVar.f);
                rdtVar.y(gwvVar.g);
                return Unit.a;
            case 20:
                rdt rdtVar2 = (rdt) obj;
                rdtVar2.getClass();
                n2s n2sVar2 = (n2s) ((zb10) obj2).invoke();
                rdtVar2.s(fuu.a(n2sVar2.b));
                rdtVar2.v(fuu.b(n2sVar2.b));
                rdtVar2.r(0.0f);
                long j2 = n2sVar2.d;
                rdtVar2.B(z1o.f(j2));
                rdtVar2.C(z1o.g(j2));
                int i3 = fo00.c;
                rdtVar2.A(go00.a(0.0f, 0.0f));
                return Unit.a;
            case 21:
                ((nqw) ((z2s) ((rf30) obj2)).i).setValue(new bhw(bb20.K0(((uug) obj).a)));
                return Unit.a;
            case 22:
                dl30.i(((tg30) obj2).u, "Replay frame processing running slow", null, d6e.h(((Number) obj).intValue(), "Background frame work averaged over ", "ms"), null, 58);
                return Unit.a;
            case 23:
                mi30 mi30Var = (mi30) obj;
                mi30Var.getClass();
                rg30.f.e((ReplayRequest) ((euw) obj2).c, mi30Var);
                return Unit.a;
            case 24:
                int iIntValue = ((Number) obj).intValue();
                gj30 gj30Var = (gj30) obj2;
                TextView textView = gj30Var.h;
                if (textView != null) {
                    if (gj30Var.x == 0.0f) {
                        gj30Var.x = textView.getTextSize();
                    }
                    int i4 = gj30Var.t;
                    float f = i4 - gj30Var.w;
                    textView.setTextSize(0, gj30Var.x * (1.0f - ((f > 0.0f ? ixr.c((i4 - iIntValue) / f, 0.0f, 1.0f) : 0.0f) * 0.25f)));
                }
                return Unit.a;
            default:
                mi30 mi30Var2 = (mi30) obj;
                mi30Var2.getClass();
                rg30.f.e((ReplayRequest) ((ne20) obj2).c, mi30Var2);
                return Unit.a;
        }
    }
}
