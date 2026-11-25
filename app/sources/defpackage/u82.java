package defpackage;

import com.alltrails.alltrails.apiclient.IAllTrailsAuthenticationService;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.None;
import com.mapbox.bindgen.Value;
import com.mapbox.common.Cancelable;
import com.mapbox.maps.MapView;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.SourceAdded;
import com.mapbox.maps.SourceAddedCallback;
import com.mapbox.maps.SourceDataLoaded;
import com.mapbox.maps.SourceDataLoadedCallback;
import com.mapbox.maps.SourceDataLoadedType;
import com.mapbox.maps.StyleLoaded;
import com.mapbox.maps.StyleLoadedCallback;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class u82 implements Expected.Action, uin, wks, SourceAddedCallback, SourceDataLoadedCallback, StyleLoadedCallback {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ u82(String str, String str2, pg2 pg2Var, String str3, en2 en2Var) {
        this.b = (byte) 1;
        this.c = str;
        this.d = str2;
        this.e = pg2Var;
        this.f = str3;
        this.g = en2Var;
    }

    @Override // defpackage.uin
    public void f(ihn ihnVar) {
        String str = (String) this.c;
        String str2 = (String) this.d;
        pg2 pg2Var = (pg2) this.e;
        String str3 = (String) this.f;
        en2 en2Var = (en2) this.g;
        hvp hvpVar = new hvp("AuthenticationWorker", "login");
        IAllTrailsAuthenticationService.LoginRequest loginRequest = new IAllTrailsAuthenticationService.LoginRequest(str, str2, pg2Var.a, str3, pg2Var.b);
        en2Var.b.b();
        en2Var.h.a(cn1.k0(ln1.l0(en2Var.a.login(loginRequest)), new wm2(hvpVar, ihnVar, (byte) 2), null, new xm2(hvpVar, en2Var, ihnVar, (byte) 2), 2));
    }

    @Override // defpackage.wks
    public void invoke() {
        Object value;
        yq7 yq7Var = (yq7) this.e;
        List list = (List) this.f;
        br7 br7Var = (br7) this.c;
        bfl bflVar = (bfl) this.d;
        uz uzVar = (uz) this.g;
        e6x e6xVar = yq7Var.V;
        at7 at7Var = yq7Var.N;
        do {
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, br7Var));
        yq7Var.O7(list, false);
        at7Var.i(br7Var.a, list);
        at7Var.v(bflVar.a);
        at7Var.w(bflVar.b);
        at7Var.x(list);
        yq7Var.L7(uzVar);
        yq7Var.P7();
    }

    @Override // com.mapbox.bindgen.Expected.Action
    public void run(Object obj) {
        byte b = this.b;
        final byte b2 = 2;
        Object obj2 = this.d;
        Object obj3 = this.g;
        Object obj4 = this.c;
        Object obj5 = this.f;
        Object obj6 = this.e;
        final byte b3 = 1;
        switch (b) {
            case 0:
                w82 w82Var = (w82) obj6;
                MapboxMap mapboxMap = (MapboxMap) obj5;
                final String str = (String) obj4;
                final Value value = (Value) obj3;
                final String str2 = (String) obj2;
                w82Var.getClass();
                mapboxMap.getClass();
                str.getClass();
                value.getClass();
                ((None) obj).getClass();
                w82Var.c = true;
                final byte b4 = 0;
                mapboxMap.setStyleAtmosphereProperty(str, value).onError(new Expected.Action() { // from class: v82
                    @Override // com.mapbox.bindgen.Expected.Action
                    public final void run(Object obj7) {
                        byte b5 = b4;
                        String str3 = str2;
                        Value value2 = value;
                        String str4 = str;
                        String str5 = (String) obj7;
                        switch (b5) {
                            case 0:
                                str4.getClass();
                                value2.getClass();
                                str5.getClass();
                                MapboxLogger.logW("AtmosphereStateApplier", "Failed to set atmosphere property " + str4 + " as " + value2 + ": " + str3);
                                break;
                            case 1:
                                str4.getClass();
                                value2.getClass();
                                str5.getClass();
                                MapboxLogger.logW("RainStateApplier", "Failed to set rain property " + str4 + " as " + value2 + ": " + str3);
                                break;
                            default:
                                str4.getClass();
                                value2.getClass();
                                str5.getClass();
                                MapboxLogger.logW("SnowStateApplier", "Failed to set snow property " + str4 + " as " + value2 + ": " + str3);
                                break;
                        }
                    }
                }).onValue(new t82(str, value, (byte) 2));
                break;
            case 6:
                zwr zwrVar = (zwr) obj6;
                MapboxMap mapboxMap2 = (MapboxMap) obj5;
                final String str3 = (String) obj4;
                final Value value2 = (Value) obj3;
                final String str4 = (String) obj2;
                zwrVar.getClass();
                mapboxMap2.getClass();
                str3.getClass();
                value2.getClass();
                ((None) obj).getClass();
                zwrVar.d = true;
                mapboxMap2.setStyleRainProperty(str3, value2).onError(new Expected.Action() { // from class: v82
                    @Override // com.mapbox.bindgen.Expected.Action
                    public final void run(Object obj7) {
                        byte b5 = b3;
                        String str5 = str4;
                        Value value3 = value2;
                        String str6 = str3;
                        String str7 = (String) obj7;
                        switch (b5) {
                            case 0:
                                str6.getClass();
                                value3.getClass();
                                str7.getClass();
                                MapboxLogger.logW("AtmosphereStateApplier", "Failed to set atmosphere property " + str6 + " as " + value3 + ": " + str5);
                                break;
                            case 1:
                                str6.getClass();
                                value3.getClass();
                                str7.getClass();
                                MapboxLogger.logW("RainStateApplier", "Failed to set rain property " + str6 + " as " + value3 + ": " + str5);
                                break;
                            default:
                                str6.getClass();
                                value3.getClass();
                                str7.getClass();
                                MapboxLogger.logW("SnowStateApplier", "Failed to set snow property " + str6 + " as " + value3 + ": " + str5);
                                break;
                        }
                    }
                }).onValue(new t82(str3, value2, (byte) 5));
                break;
            default:
                brw brwVar = (brw) obj6;
                MapboxMap mapboxMap3 = (MapboxMap) obj5;
                final String str5 = (String) obj4;
                final Value value3 = (Value) obj3;
                final String str6 = (String) obj2;
                brwVar.getClass();
                mapboxMap3.getClass();
                str5.getClass();
                value3.getClass();
                ((None) obj).getClass();
                brwVar.d = true;
                mapboxMap3.setStyleSnowProperty(str5, value3).onError(new Expected.Action() { // from class: v82
                    @Override // com.mapbox.bindgen.Expected.Action
                    public final void run(Object obj7) {
                        byte b5 = b2;
                        String str7 = str6;
                        Value value4 = value3;
                        String str8 = str5;
                        String str9 = (String) obj7;
                        switch (b5) {
                            case 0:
                                str8.getClass();
                                value4.getClass();
                                str9.getClass();
                                MapboxLogger.logW("AtmosphereStateApplier", "Failed to set atmosphere property " + str8 + " as " + value4 + ": " + str7);
                                break;
                            case 1:
                                str8.getClass();
                                value4.getClass();
                                str9.getClass();
                                MapboxLogger.logW("RainStateApplier", "Failed to set rain property " + str8 + " as " + value4 + ": " + str7);
                                break;
                            default:
                                str8.getClass();
                                value4.getClass();
                                str9.getClass();
                                MapboxLogger.logW("SnowStateApplier", "Failed to set snow property " + str8 + " as " + value4 + ": " + str7);
                                break;
                        }
                    }
                }).onValue(new t82(str5, value3, (byte) 8));
                break;
        }
    }

    public /* synthetic */ u82(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.b = b;
        this.e = obj;
        this.f = obj2;
        this.c = obj3;
        this.d = obj4;
        this.g = obj5;
    }

    public /* synthetic */ u82(Object obj, MapboxMap mapboxMap, String str, Value value, String str2, byte b) {
        this.b = b;
        this.e = obj;
        this.f = mapboxMap;
        this.c = str;
        this.g = value;
        this.d = str2;
    }

    @Override // com.mapbox.maps.SourceDataLoadedCallback
    public void run(SourceDataLoaded sourceDataLoaded) {
        SourceAdded sourceAdded = (SourceAdded) this.e;
        yb2 yb2Var = (yb2) this.f;
        hpj hpjVar = (hpj) this.c;
        MapView mapView = (MapView) this.d;
        HashMap map = (HashMap) this.g;
        sourceDataLoaded.getClass();
        if (sourceDataLoaded.getType() == SourceDataLoadedType.METADATA && Intrinsics.f(sourceDataLoaded.getSourceId(), sourceAdded.getSourceId())) {
            MapboxLogger.logD("MapboxAttributionScope", "AttributionComposePlugin(" + yb2Var.hashCode() + ") source metadata loaded, refresh attributions");
            hpjVar.d(mapView, yb2Var);
            Cancelable cancelable = (Cancelable) map.remove(sourceAdded.getSourceId());
            if (cancelable != null) {
                cancelable.cancel();
            }
        }
    }

    @Override // com.mapbox.maps.StyleLoadedCallback
    public void run(StyleLoaded styleLoaded) {
        MapView mapView = (MapView) this.e;
        zks zksVar = (zks) this.f;
        els elsVar = (els) this.c;
        Function1 function1 = (Function1) this.d;
        uhl uhlVar = (uhl) this.g;
        styleLoaded.getClass();
        mapView.getMapboxMapDeprecated().getStyle(new qsj(zksVar, elsVar, function1, uhlVar, (byte) 0));
    }

    @Override // com.mapbox.maps.SourceAddedCallback
    public void run(SourceAdded sourceAdded) {
        HashMap map = (HashMap) this.e;
        MapboxMap mapboxMap = (MapboxMap) this.f;
        yb2 yb2Var = (yb2) this.c;
        hpj hpjVar = (hpj) this.d;
        MapView mapView = (MapView) this.g;
        mapboxMap.getClass();
        sourceAdded.getClass();
        String sourceId = sourceAdded.getSourceId();
        sourceId.getClass();
        map.put(sourceId, mapboxMap.subscribeSourceDataLoaded(new u82((Object) sourceAdded, (Object) yb2Var, (Object) hpjVar, (Object) mapView, (Object) map, (byte) 4)));
    }
}
