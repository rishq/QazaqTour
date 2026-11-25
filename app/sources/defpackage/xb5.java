package defpackage;

import com.mapbox.maps.MapView;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.interactions.FeatureStateKt;
import com.mapbox.maps.interactions.FeaturesetFeature;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xb5 {
    public MapView a;
    public FeaturesetFeature b;

    public final void a(FeaturesetFeature featuresetFeature, boolean z) {
        MapboxMap mapboxMapDeprecated;
        MapView mapView = this.a;
        if (mapView == null || (mapboxMapDeprecated = mapView.getMapboxMapDeprecated()) == null) {
            return;
        }
        MapboxMap.setFeatureState$default(mapboxMapDeprecated, featuresetFeature, FeatureStateKt.FeatureState(new vj2(z, (byte) 1)), null, 4, null);
    }
}
