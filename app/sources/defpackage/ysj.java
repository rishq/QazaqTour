package defpackage;

import com.mapbox.maps.ClickInteraction;
import com.mapbox.maps.InteractionContext;
import com.mapbox.maps.MapView;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.interactions.FeaturesetFeature;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ysj implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ to6 c;
    public final /* synthetic */ khc d;
    public final /* synthetic */ obk e;
    public final /* synthetic */ Function2 f;

    public /* synthetic */ ysj(to6 to6Var, khc khcVar, obk obkVar, Function2 function2, byte b) {
        this.b = b;
        this.c = to6Var;
        this.d = khcVar;
        this.e = obkVar;
        this.f = function2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                MapView mapView = (MapView) obj2;
                ((gj9) obj).getClass();
                mapView.getClass();
                MapboxMap mapboxMapDeprecated = mapView.getMapboxMapDeprecated();
                ClickInteraction.Companion companion = ClickInteraction.INSTANCE;
                to6 to6Var = this.c;
                khc khcVar = this.d;
                obk obkVar = this.e;
                return new d61(mapboxMapDeprecated.addInteraction(ClickInteraction.Companion.featureset$default(companion, "qazaqtour-poi", null, null, null, new ysj(to6Var, khcVar, obkVar, this.f, (byte) 1), 14, null)), khcVar, to6Var, obkVar, (byte) 2);
            default:
                FeaturesetFeature featuresetFeature = (FeaturesetFeature) obj;
                InteractionContext interactionContext = (InteractionContext) obj2;
                featuresetFeature.getClass();
                interactionContext.getClass();
                ln1.f0(this.c, null, null, new a01(this.d, this.e, featuresetFeature, this.f, interactionContext, (Continuation) null), 3);
                return Boolean.TRUE;
        }
    }
}
