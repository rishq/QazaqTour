package defpackage;

import com.alltrails.alltrails.ui.map.util.MapDisplayFragment;
import com.mapbox.geojson.Point;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.QueriedRenderedFeature;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ruj implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ MapDisplayFragment c;
    public final /* synthetic */ MapboxMap d;
    public final /* synthetic */ Point e;

    public /* synthetic */ ruj(MapDisplayFragment mapDisplayFragment, MapboxMap mapboxMap, Point point, byte b) {
        this.b = b;
        this.c = mapDisplayFragment;
        this.d = mapboxMap;
        this.e = point;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Point point = this.e;
        MapboxMap mapboxMap = this.d;
        MapDisplayFragment mapDisplayFragment = this.c;
        QueriedRenderedFeature queriedRenderedFeature = (QueriedRenderedFeature) obj;
        List list = (List) obj2;
        switch (b) {
            case 0:
                return MapDisplayFragment.onMapClick$lambda$0(mapDisplayFragment, mapboxMap, point, queriedRenderedFeature, list);
            default:
                return MapDisplayFragment.onMapLongClick$lambda$0$0(mapDisplayFragment, mapboxMap, point, queriedRenderedFeature, list);
        }
    }
}
