package defpackage;

import com.mapbox.maps.ClickInteraction;
import com.mapbox.maps.InteractionContext;
import com.mapbox.maps.MapView;
import com.mapbox.maps.interactions.FeaturesetFeature;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class zb5 implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ xb5 c;
    public final /* synthetic */ String d;
    public final /* synthetic */ Function1 e;

    public /* synthetic */ zb5(xb5 xb5Var, String str, Function1 function1) {
        this.c = xb5Var;
        this.d = str;
        this.e = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Function1 function1 = this.e;
        String str = this.d;
        xb5 xb5Var = this.c;
        switch (b) {
            case 0:
                MapView mapView = (MapView) obj2;
                ((gj9) obj).getClass();
                mapView.getClass();
                xb5Var.a = mapView;
                return new as(new bc5(mapView.getMapboxMapDeprecated().addInteraction(ClickInteraction.Companion.layer$default(ClickInteraction.INSTANCE, "community-waypoints-icon", null, null, new zb5(xb5Var, str, function1), 6, null))), xb5Var, mapView, (byte) 3);
            default:
                FeaturesetFeature featuresetFeature = (FeaturesetFeature) obj;
                InteractionContext interactionContext = (InteractionContext) obj2;
                featuresetFeature.getClass();
                interactionContext.getClass();
                xb5Var.getClass();
                FeaturesetFeature featuresetFeature2 = xb5Var.b;
                if (Intrinsics.f(featuresetFeature2 != null ? ec5.b(featuresetFeature2) : null, ec5.b(featuresetFeature))) {
                    xb5Var.a(featuresetFeature, false);
                    xb5Var.b = null;
                } else {
                    if (featuresetFeature2 != null) {
                        xb5Var.a(featuresetFeature2, false);
                    }
                    xb5Var.a(featuresetFeature, true);
                    xb5Var.b = featuresetFeature;
                    cgc cgcVarN = nh60.n(featuresetFeature, interactionContext, str);
                    long jOptLong = featuresetFeature.getProperties().optLong("waypoint_id");
                    Long lValueOf = jOptLong > 0 ? Long.valueOf(jOptLong) : null;
                    String strOptString = featuresetFeature.getProperties().optString("category_uid");
                    strOptString.getClass();
                    if (StringsKt.T(strOptString) || strOptString.equals("null")) {
                        strOptString = null;
                    }
                    String str2 = strOptString != null ? strOptString : null;
                    String strOptString2 = featuresetFeature.getProperties().optString("description");
                    strOptString2.getClass();
                    if (StringsKt.T(strOptString2) || strOptString2.equals("null")) {
                        strOptString2 = null;
                    }
                    String str3 = strOptString2 != null ? strOptString2 : null;
                    String strOptString3 = featuresetFeature.getProperties().optString("originally_created_at");
                    strOptString3.getClass();
                    if (StringsKt.T(strOptString3) || strOptString3.equals("null")) {
                        strOptString3 = null;
                    }
                    String str4 = strOptString3 != null ? strOptString3 : null;
                    String str5 = cgcVarN.a;
                    function1.invoke(new wb5(lValueOf, str5 != null ? str5 : null, str2, cgcVarN.c, str3, str4));
                }
                return Boolean.TRUE;
        }
    }

    public /* synthetic */ zb5(xb5 xb5Var, Function1 function1, String str) {
        this.c = xb5Var;
        this.e = function1;
        this.d = str;
    }
}
