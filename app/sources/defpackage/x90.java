package defpackage;

import com.mapbox.maps.Style;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class x90 implements Style.OnStyleLoaded {
    public static final x90 b = new x90();

    @Override // com.mapbox.maps.Style.OnStyleLoaded
    public final void onStyleLoaded(Style style) {
        style.getClass();
        if (style.styleLayerExists("POI-points-search")) {
            z90.a(style, null);
        }
    }
}
