package defpackage;

import com.mapbox.bindgen.Expected;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.QueryRenderedFeaturesCallback;
import com.mapbox.maps.interactions.QueryRenderedFeaturesetFeaturesCallback;
import com.mapbox.maps.interactions.TypedFeaturesetDescriptor;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class mhk implements QueryRenderedFeaturesCallback, Expected.Action {
    public final /* synthetic */ QueryRenderedFeaturesetFeaturesCallback b;
    public final /* synthetic */ TypedFeaturesetDescriptor c;

    public /* synthetic */ mhk(TypedFeaturesetDescriptor typedFeaturesetDescriptor, QueryRenderedFeaturesetFeaturesCallback queryRenderedFeaturesetFeaturesCallback) {
        this.b = queryRenderedFeaturesetFeaturesCallback;
        this.c = typedFeaturesetDescriptor;
    }

    @Override // com.mapbox.bindgen.Expected.Action
    public void run(Object obj) {
        MapboxMap.queryRenderedFeatures$lambda$44$lambda$43(this.b, this.c, (List) obj);
    }

    @Override // com.mapbox.maps.QueryRenderedFeaturesCallback
    public void run(Expected expected) {
        MapboxMap.queryRenderedFeatures$lambda$44(this.b, this.c, expected);
    }
}
