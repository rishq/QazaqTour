package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Parcelable;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import androidx.activity.result.ActivityResult;
import androidx.fragment.app.q;
import com.facebook.login.LoginClient;
import com.facebook.login.LoginFragment;
import com.mapbox.bindgen.Value;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.MapView;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.MapboxStyleManager;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class d81 extends unh implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d81(Object obj, Object obj2, byte b) {
        super(1);
        this.h = b;
        this.j = obj;
        this.i = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00cb  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        rgs rgsVar;
        rt60 rt60VarB0;
        String strY;
        byte b = 6;
        byte b2 = 1;
        Activity activity = null;
        switch (this.h) {
            case 0:
                return new nng((z5i) this.j, new hw((e81) this.i, (byte) 5));
            case 1:
                nng nngVar = (nng) this.j;
                synchronized (nngVar.c) {
                    try {
                        nngVar.e = true;
                        cil cilVar = nngVar.d;
                        Object[] objArr = cilVar.b;
                        int i = cilVar.d;
                        for (int i2 = 0; i2 < i; i2++) {
                            ven venVar = (ven) ((wv20) objArr[i2]).get();
                            if (venVar != null && (rgsVar = venVar.b) != null) {
                                rgsVar.closeConnection();
                                venVar.b = null;
                            }
                        }
                        nngVar.d.i();
                        Unit unit = Unit.a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                jmy jmyVar = ((e81) this.i).c;
                jmyVar.b.set(null);
                jmyVar.a.b();
                return Unit.a;
            case 2:
                bwq bwqVar = (bwq) this.j;
                bwqVar.setPositionProvider((ewq) this.i);
                bwqVar.q();
                return new j81((byte) 0);
            case 3:
                ((da1) this.j).b.removeFrameCallback((ca1) this.i);
                return Unit.a;
            case 4:
                ((idq) obj).h((jdq) this.j, 0, 0, ((ei6) this.i).c.g());
                return Unit.a;
            case 5:
                ((gj9) obj).getClass();
                k83 k83Var = (k83) this.j;
                ((MapboxMap) this.i).getClass();
                k83Var.getClass();
                return new ik(k83Var, b);
            case 6:
                Throwable th2 = (Throwable) obj;
                tw3 tw3Var = (tw3) this.j;
                if (th2 == null) {
                    tw3Var.a(((et8) this.i).G());
                } else if (th2 instanceof CancellationException) {
                    tw3Var.d = true;
                    ww3 ww3Var = tw3Var.b;
                    if (ww3Var != null && ww3Var.c.cancel(true)) {
                        tw3Var.a = null;
                        tw3Var.b = null;
                        tw3Var.c = null;
                    }
                } else {
                    tw3Var.b(th2);
                }
                return Unit.a;
            case 7:
                yr9 yr9Var = (yr9) obj;
                yr9 yr9Var2 = (yr9) this.j;
                j39 j39VarM = yr9Var.B0().m();
                huh huhVarN = yr9Var.B0().n();
                k74 k74VarK = yr9Var.B0().k();
                long jO = yr9Var.B0().o();
                m4f m4fVar = (m4f) yr9Var.B0().c;
                bz0 bz0Var = (bz0) this.i;
                j39 j39VarM2 = yr9Var2.B0().m();
                huh huhVarN2 = yr9Var2.B0().n();
                k74 k74VarK2 = yr9Var2.B0().k();
                long jO2 = yr9Var2.B0().o();
                m4f m4fVar2 = (m4f) yr9Var2.B0().c;
                rt60 rt60VarB1 = yr9Var2.B0();
                rt60VarB1.I(j39VarM);
                rt60VarB1.J(huhVarN);
                rt60VarB1.G(k74VarK);
                rt60VarB1.K(jO);
                rt60VarB1.c = m4fVar;
                k74VarK.q();
                try {
                    bz0Var.invoke(yr9Var2);
                    return Unit.a;
                } finally {
                    k74VarK.i();
                    rt60VarB0 = yr9Var2.B0();
                    rt60VarB0.I(j39VarM2);
                    rt60VarB0.J(huhVarN2);
                    rt60VarB0.G(k74VarK2);
                    rt60VarB0.K(jO2);
                    rt60VarB0.c = m4fVar2;
                }
            case 8:
                MapboxStyleManager mapboxStyleManager = (MapboxStyleManager) obj;
                mapboxStyleManager.getClass();
                uex uexVar = (uex) this.j;
                String str = uexVar.a;
                Float f = uexVar.c;
                mapboxStyleManager.addStyleImage(str, f != null ? f.floatValue() : mapboxStyleManager.getPixelRatio(), uexVar.b, false, uexVar.d, uexVar.e, uexVar.f).onError(new mqe(uexVar, (byte) 26)).onValue(new e30(this.i, (Object) uexVar, (byte) 28));
                return Unit.a;
            case 9:
                MapboxStyleManager mapboxStyleManager2 = (MapboxStyleManager) obj;
                mapboxStyleManager2.getClass();
                eg4.S((nth) this.j, mapboxStyleManager2, (t5k) this.i);
                return Unit.a;
            case 10:
                ActivityResult activityResult = (ActivityResult) obj;
                activityResult.getClass();
                int i3 = activityResult.b;
                if (i3 == -1) {
                    LoginClient loginClientT = ((LoginFragment) this.j).T();
                    Parcelable.Creator<LoginClient> creator = LoginClient.CREATOR;
                    loginClientT.k(rw3.Login.toRequestCode(), i3, activityResult.c);
                } else {
                    ((q) this.i).finish();
                }
                return Unit.a;
            case 11:
                ((Number) obj).intValue();
                ((Function1) this.j).invoke((wb2) this.i);
                return Unit.a;
            case 12:
                ((gj9) obj).getClass();
                obk obkVar = (obk) this.j;
                obkVar.a.l((MapboxMap) this.i);
                return new ik(obkVar, (byte) 16);
            case 13:
                MapView mapView = (MapView) obj;
                mapView.getClass();
                cny.f(uny.d(mapView), new lng((CameraOptions) this.j, new jek(mapView, b2)), new z340((Object) new w41(mapView, (soj) this.i, b), (byte) 27));
                return Unit.a;
            case 14:
                ((gj9) obj).getClass();
                fhl fhlVar = (fhl) this.j;
                fhlVar.e = (foj) this.i;
                return new ik(fhlVar, (byte) 18);
            case 15:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                fhl fhlVar2 = (fhl) this.j;
                ((nqw) fhlVar2.d).setValue(fhlVar2.a());
                ((Function1) this.i).invoke(bool);
                return Unit.a;
            case 16:
                ((gj9) obj).getClass();
                m7i m7iVar = (m7i) this.j;
                f8i f8iVar = (f8i) this.i;
                m7iVar.a(f8iVar);
                return new wx2(m7iVar, f8iVar, (byte) 14);
            case 17:
                MotionEvent motionEvent = (MotionEvent) obj;
                atq atqVar = (atq) this.i;
                if (motionEvent.getActionMasked() == 0) {
                    q3y q3yVar = (q3y) this.j;
                    la1 la1Var = atqVar.b;
                    if (la1Var == null) {
                        Intrinsics.l("onTouchEvent");
                        throw null;
                    }
                    q3yVar.c = ((Boolean) la1Var.invoke(motionEvent)).booleanValue() ? ysq.Dispatching : ysq.NotDispatching;
                } else {
                    la1 la1Var2 = atqVar.b;
                    if (la1Var2 == null) {
                        Intrinsics.l("onTouchEvent");
                        throw null;
                    }
                    la1Var2.invoke(motionEvent);
                }
                return Unit.a;
            case 18:
                se1 se1Var = (se1) obj;
                se1Var.getClass();
                fs8 fs8Var = (fs8) this.j;
                nqw nqwVar = (nqw) se1Var.e;
                long j = ((z1o) nqwVar.getValue()).a;
                dls dlsVar = (dls) this.i;
                fs8.a(fs8Var, 0.0f, z1o.h(j, dlsVar.b), 0L, 13);
                dlsVar.b = ((z1o) nqwVar.getValue()).a;
                return Unit.a;
            case 19:
                ((MapboxStyleManager) obj).getClass();
                StringBuilder sb = new StringBuilder("Setting style import config property ");
                Value value = (Value) this.j;
                sb.append(value);
                sb.append(" for ");
                nex nexVar = (nex) this.i;
                sb.append(nexVar);
                MapboxLogger.logD("StyleConfigNode", sb.toString());
                nexVar.d.setStyleImportConfigProperty(nexVar.b, nexVar.c, value);
                return Unit.a;
            case 20:
                ssq ssqVar = (ssq) obj;
                ssqVar.getClass();
                ((wdy) this.j).invoke(new rur(((ssq) this.i).c, ixr.c((z1o.g(a930.N(ssqVar, false)) * 0.004f) + 1.0f, 0.1f, 2.0f)));
                ssqVar.a();
                return Unit.a;
            case 21:
                View view = (View) obj;
                view.getClass();
                f04 f04Var = (f04) this.j;
                u61 u61Var = (u61) f04Var.e;
                Window window = (Window) this.i;
                LinkedHashMap linkedHashMap = (LinkedHashMap) f04Var.g;
                zgj zgjVar = (zgj) f04Var.f;
                if (!f04Var.b) {
                    zgjVar.debug("WindowCallbackManager stopped, skipping window wrap");
                } else if (!linkedHashMap.containsKey(window)) {
                    Context context = window.getContext();
                    context.getClass();
                    while (context instanceof ContextWrapper) {
                        if (context instanceof Activity) {
                            activity = (Activity) context;
                            if (activity != null || (strY = nn1.y(activity)) == null) {
                                zgjVar.debug("Unable to get Activity from window context, skipping window");
                            } else {
                                Window.Callback callback = window.getCallback();
                                if (callback == null) {
                                    callback = new t3n();
                                }
                                Window.Callback callback2 = callback;
                                x1e x1eVar = (x1e) f04Var.d;
                                y61 y61Var = (y61) f04Var.c;
                                Window.Callback s1eVar = x1eVar != null ? new s1e(callback2, view, strY, y61Var, (List) ((Function1) hn20.a.getValue()).invoke(zgjVar), (zgj) f04Var.f, u61Var, (x1e) f04Var.d) : new yv2(callback2, view, strY, y61Var, (List) ((Function1) hn20.a.getValue()).invoke(zgjVar), (zgj) f04Var.f, u61Var);
                                linkedHashMap.put(window, s1eVar);
                                window.setCallback(s1eVar);
                                zgjVar.debug("Wrapped window callback for ".concat(strY));
                            }
                        } else {
                            context = ((ContextWrapper) context).getBaseContext();
                            context.getClass();
                        }
                    }
                    if (activity != null) {
                        zgjVar.debug("Unable to get Activity from window context, skipping window");
                    } else {
                        zgjVar.debug("Unable to get Activity from window context, skipping window");
                    }
                }
                return Unit.a;
            default:
                ((gk30) this.j).g.remove((y1x) this.i);
                return Unit.a;
        }
    }
}
