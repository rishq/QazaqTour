package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.settings.advanced.AdvancedSettingsFragment;
import com.alltrails.alltrails.ui.user.editprofile.EditProfilePhotoOptionBottomSheetFragment;
import com.amplitude.android.plugins.AnalyticsConnectorIdentityPlugin;
import com.amplitude.android.plugins.AnalyticsConnectorPlugin;
import com.mapbox.common.location.DeviceLocationProvider;
import com.mapbox.geojson.Point;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.EdgeInsets;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.ScreenCoordinate;
import com.mapbox.maps.util.CameraOptionsUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ge extends unh implements Function0 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ge(Object obj, Object obj2, byte b) {
        super(0);
        this.h = b;
        this.i = obj;
        this.j = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:136:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:157:0x0354 A[Catch: Exception -> 0x0358, TryCatch #1 {Exception -> 0x0358, blocks: (B:155:0x0350, B:157:0x0354, B:160:0x035a, B:161:0x035f), top: B:232:0x0350 }] */
    /* JADX WARN: Code duplicated, block: B:160:0x035a A[Catch: Exception -> 0x0358, TryCatch #1 {Exception -> 0x0358, blocks: (B:155:0x0350, B:157:0x0354, B:160:0x035a, B:161:0x035f), top: B:232:0x0350 }] */
    /* JADX WARN: Code duplicated, block: B:232:0x0350 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24, types: [n7l] */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27, types: [n7l] */
    /* JADX WARN: Type inference failed for: r1v28, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v49 */
    /* JADX WARN: Type inference failed for: r1v50 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17, types: [cil] */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20, types: [cil] */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r6v18 */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ijf ijfVar;
        il20 defaultViewModelProviderFactory;
        zis zisVar;
        MapboxMap mapboxMap;
        il20 defaultViewModelProviderFactory2;
        Iterable<View> iterableM0;
        dg30 dg30VarA;
        switch (this.h) {
            case 0:
                ud20 ud20Var = new ud20((String) this.i);
                ((ce) this.j).invoke(ud20Var);
                return ud20Var;
            case 1:
                ol20 ol20Var = (ol20) ((xvh) this.j).getValue();
                ijfVar = ol20Var instanceof ijf ? (ijf) ol20Var : null;
                return (ijfVar == null || (defaultViewModelProviderFactory = ijfVar.getDefaultViewModelProviderFactory()) == null) ? ((AdvancedSettingsFragment) this.i).getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
            case 2:
                jc0 jc0Var = ((AnalyticsConnectorIdentityPlugin) this.i).d;
                if (jc0Var != null) {
                    jc0Var.a.m(new kag(((va0) this.j).b.a, ((va0) this.j).b.b, 4));
                    return Unit.a;
                }
                Intrinsics.l("connector");
                throw null;
            case 3:
                jc0 jc0Var2 = ((AnalyticsConnectorPlugin) this.i).d;
                if (jc0Var2 == null) {
                    Intrinsics.l("connector");
                    throw null;
                }
                m930 m930Var = jc0Var2.a;
                kag kagVarH = m930Var.h();
                String str = kagVarH.a;
                String str2 = kagVarH.b;
                Map map = kagVarH.c;
                HashMap map2 = (HashMap) this.j;
                LinkedHashMap linkedHashMapN = sjk.n(map);
                for (Map.Entry entry : map2.entrySet()) {
                    String str3 = (String) entry.getKey();
                    Map map3 = (Map) entry.getValue();
                    int iHashCode = str3.hashCode();
                    if (iHashCode != 1186238) {
                        if (iHashCode != 146417720) {
                            if (iHashCode == 1142092165 && str3.equals("$unset")) {
                                Iterator it = map3.entrySet().iterator();
                                while (it.hasNext()) {
                                    linkedHashMapN.remove(((Map.Entry) it.next()).getKey());
                                }
                            }
                        } else if (str3.equals("$clearAll")) {
                            linkedHashMapN.clear();
                        }
                    } else if (str3.equals("$set")) {
                        linkedHashMapN.putAll(map3);
                    }
                }
                m930Var.m(new kag(str, str2, linkedHashMapN));
                return Unit.a;
            case 4:
                return Boolean.valueOf(super/*android.view.ViewGroup*/.dispatchKeyEvent((KeyEvent) this.j));
            case 5:
                return Boolean.valueOf(super/*android.view.View*/.dispatchGenericMotionEvent((MotionEvent) this.j));
            case 6:
                Function0 function0 = (Function0) this.i;
                if (function0 != null && (zisVar = (zis) function0.invoke()) != null) {
                    return zisVar;
                }
                w4n w4nVar = (w4n) this.j;
                if (!w4nVar.i1().o) {
                    w4nVar = null;
                }
                if (w4nVar != null) {
                    return cn1.e(0L, bb20.K0(w4nVar.d));
                }
                return null;
            case 7:
                z04 z04Var = (z04) this.i;
                e14 e14Var = (e14) this.j;
                CameraOptions.Builder builder = z04Var.s;
                z04Var.c.add(e14Var);
                if (e14Var.k() == g14.ANCHOR) {
                    z04Var.l((ScreenCoordinate) e14Var.getAnimatedValue());
                } else {
                    isg.g0(e14Var, e14Var.getAnimatedValue(), builder);
                    CameraOptions cameraOptionsBuild = builder.anchor(z04Var.h()).build();
                    cameraOptionsBuild.getClass();
                    dgh[] dghVarArr = z04.z;
                    if (!CameraOptionsUtils.isEmpty(cameraOptionsBuild)) {
                        if (cameraOptionsBuild.getAnchor() == null) {
                            Double pitch = cameraOptionsBuild.getPitch();
                            if (pitch != null) {
                                if (pitch.doubleValue() < 60.0d) {
                                    double dDoubleValue = pitch.doubleValue();
                                    Double d = (Double) z04Var.r.getValue(z04Var, dghVarArr[5]);
                                    if (d != null && dDoubleValue == d.doubleValue()) {
                                        if (cameraOptionsBuild.getZoom() == null) {
                                        }
                                    }
                                }
                                mapboxMap = z04Var.u;
                                if (mapboxMap == null) {
                                    Intrinsics.l("mapCameraManagerDelegate");
                                    throw null;
                                }
                                mapboxMap.setCamera(cameraOptionsBuild);
                            } else if ((cameraOptionsBuild.getZoom() == null && !Intrinsics.c(cameraOptionsBuild.getZoom(), (Double) z04Var.n.getValue(z04Var, dghVarArr[1]))) || ((cameraOptionsBuild.getBearing() != null && !Intrinsics.c(cameraOptionsBuild.getBearing(), (Double) z04Var.q.getValue(z04Var, dghVarArr[4]))) || ((cameraOptionsBuild.getCenter() != null && !Intrinsics.f(cameraOptionsBuild.getCenter(), (Point) z04Var.m.getValue(z04Var, dghVarArr[0]))) || (cameraOptionsBuild.getPadding() != null && !Intrinsics.f(cameraOptionsBuild.getPadding(), (EdgeInsets) z04Var.o.getValue(z04Var, dghVarArr[2])))))) {
                                try {
                                    mapboxMap = z04Var.u;
                                    if (mapboxMap == null) {
                                        Intrinsics.l("mapCameraManagerDelegate");
                                        throw null;
                                    }
                                    mapboxMap.setCamera(cameraOptionsBuild);
                                } catch (Exception e) {
                                    MapboxLogger.logE("Mbgl-CameraManager", "Exception while setting camera options : " + e.getMessage() + " CameraOptions = " + cameraOptionsBuild);
                                }
                            }
                        } else {
                            mapboxMap = z04Var.u;
                            if (mapboxMap == null) {
                                Intrinsics.l("mapCameraManagerDelegate");
                                throw null;
                            }
                            mapboxMap.setCamera(cameraOptionsBuild);
                        }
                    }
                    builder.center(null);
                    builder.padding(null);
                    builder.anchor(null);
                    builder.zoom(null);
                    builder.bearing(null);
                    builder.pitch(null);
                }
                return Unit.a;
            case 8:
                xm8 xm8Var = (xm8) this.i;
                xm8Var.d((v5b) this.j, xm8Var.k, false);
                return Unit.a;
            case 9:
                ((DeviceLocationProvider) this.i).removeLocationObserver((zo8) this.j);
                return Unit.a;
            case 10:
                w8j w8jVar = ((ap8) this.i).a;
                yo8 yo8Var = (yo8) this.j;
                w8jVar.getClass();
                LinkedHashSet linkedHashSet = w8jVar.c;
                if (linkedHashSet.remove(yo8Var) && linkedHashSet.isEmpty()) {
                    Sensor sensor = w8jVar.e;
                    boolean z = sensor != null;
                    SensorManager sensorManager = w8jVar.b;
                    if (z) {
                        sensorManager.unregisterListener(w8jVar, sensor);
                    } else {
                        sensorManager.unregisterListener(w8jVar, w8jVar.f);
                        sensorManager.unregisterListener(w8jVar, w8jVar.g);
                    }
                }
                return Unit.a;
            case 11:
                ol20 ol20Var2 = (ol20) ((xvh) this.j).getValue();
                ijfVar = ol20Var2 instanceof ijf ? (ijf) ol20Var2 : null;
                return (ijfVar == null || (defaultViewModelProviderFactory2 = ijfVar.getDefaultViewModelProviderFactory()) == null) ? ((EditProfilePhotoOptionBottomSheetFragment) this.i).getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory2;
            case 12:
                ud20 ud20Var2 = new ud20((String) this.i);
                ((ce) this.j).invoke(ud20Var2);
                return ud20Var2;
            case 13:
                ((els) this.i).b = yg8.u((dnd) this.j, ddq.a);
                return Unit.a;
            case 14:
                ((els) this.i).b = ((gnd) this.j).e1();
                return Unit.a;
            case 15:
                ((wuf) this.i).d((n7l) this.j);
                return Unit.a;
            case 16:
                xs2 xs2Var = ((bvh) this.i).G;
                els elsVar = (els) this.j;
                if ((((n7l) xs2Var.g).e & 8) != 0) {
                    for (n7l n7lVar = (h9y) xs2Var.f; n7lVar != null; n7lVar = n7lVar.f) {
                        if ((n7lVar.d & 8) != 0) {
                            ?? T0 = n7lVar;
                            ?? cilVar = 0;
                            while (T0 != 0) {
                                if (T0 instanceof zhv) {
                                    zhv zhvVar = (zhv) T0;
                                    if (zhvVar.y()) {
                                        whv whvVar = new whv();
                                        elsVar.b = whvVar;
                                        whvVar.e = true;
                                    }
                                    if (zhvVar.N0()) {
                                        ((whv) elsVar.b).d = true;
                                    }
                                    zhvVar.T((miv) elsVar.b);
                                } else if ((T0.d & 8) != 0 && (T0 instanceof du8)) {
                                    n7l n7lVar2 = ((du8) T0).q;
                                    int i = 0;
                                    T0 = T0;
                                    cilVar = cilVar;
                                    while (n7lVar2 != null) {
                                        if ((n7lVar2.d & 8) != 0) {
                                            i++;
                                            cilVar = cilVar;
                                            if (i == 1) {
                                                T0 = n7lVar2;
                                            } else {
                                                if (cilVar == 0) {
                                                    cilVar = new cil(new n7l[16]);
                                                }
                                                if (T0 != 0) {
                                                    cilVar.c(T0);
                                                    T0 = 0;
                                                }
                                                cilVar.c(n7lVar2);
                                            }
                                        }
                                        n7lVar2 = n7lVar2.g;
                                        T0 = T0;
                                        cilVar = cilVar;
                                    }
                                    if (i == 1) {
                                    }
                                }
                                T0 = ln1.t0(cilVar);
                            }
                        }
                    }
                }
                return Unit.a;
            case 17:
                npj npjVar = (npj) this.i;
                String string = npjVar.a.getContext().getString(R.string.mapbox_telemetryLink);
                string.getClass();
                npjVar.h(string);
                ((uhl) this.j).setValue(Boolean.FALSE);
                return Unit.a;
            case 18:
                lxr lxrVar = (lxr) this.i;
                aaa aaaVar = aaa.b;
                aaaVar.getClass();
                khy khyVar = new khy(new mhy(lxrVar, aaaVar, false), rl9.b, op00.b);
                ((bek) this.j).invoke(khyVar);
                return khyVar;
            case 19:
                ud20 ud20Var3 = new ud20((String) this.i);
                ((ce) this.j).invoke(ud20Var3);
                return ud20Var3;
            case 20:
                ud20 ud20Var4 = new ud20((String) this.i);
                ((ce) this.j).invoke(ud20Var4);
                return ud20Var4;
            case 21:
                ((b2) this.i).removeOnAttachStateChangeListener((i61) this.j);
                return Unit.a;
            case 22:
                d74 d74Var = (d74) this.i;
                ect ectVar = gct.c;
                tg30 tg30Var = (tg30) this.j;
                int i2 = tg30.y;
                ArrayList arrayList = new ArrayList();
                try {
                    try {
                        pi30 pi30Var = pi30.b;
                        iterableM0 = CollectionsKt.M0(pi30.o());
                    } catch (Exception e2) {
                        dl30.i(tg30Var.u, "Error in captureModalBitmaps handler", e2.getMessage(), null, null, 60);
                    }
                    break;
                } catch (Exception e3) {
                    dl30.i(tg30Var.u, "Failed to get modal views", e3.getMessage(), null, null, 60);
                    iterableM0 = y9a.b;
                }
                for (View view : iterableM0) {
                    try {
                        dg30VarA = tg30Var.w(view) ? tg30Var.A(view) : null;
                    } catch (Exception e4) {
                        dl30.i(tg30Var.u, "Error processing modal view", e4.getMessage(), null, null, 60);
                    }
                    if (dg30VarA != null) {
                        arrayList.add(dg30VarA);
                    }
                    break;
                }
                d74Var.resumeWith(arrayList);
                return Unit.a;
            case 23:
                pk30.a.getClass();
                if (pk30.b == ((gj30) this.i)) {
                    pk30.b = null;
                }
                ((Function0) this.j).invoke();
                return Unit.a;
            default:
                zk30.b.getClass();
                zk30.u().a((String) this.i, (Function1) this.j);
                return Unit.a;
        }
    }
}
