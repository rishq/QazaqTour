package com.mapbox.maps;

import com.mapbox.geojson.Point;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/mapbox/maps/DelegatingViewAnnotationPositionDescriptor;", "Lcom/mapbox/maps/ViewAnnotationPositionDescriptor;", "identifier", "", "width", "", "height", "leftTopCoordinate", "Lcom/mapbox/maps/ScreenCoordinate;", "anchorCoordinate", "Lcom/mapbox/geojson/Point;", "anchorConfig", "Lcom/mapbox/maps/ViewAnnotationAnchorConfig;", "(Ljava/lang/String;DDLcom/mapbox/maps/ScreenCoordinate;Lcom/mapbox/geojson/Point;Lcom/mapbox/maps/ViewAnnotationAnchorConfig;)V", "maps-sdk_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DelegatingViewAnnotationPositionDescriptor extends ViewAnnotationPositionDescriptor {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DelegatingViewAnnotationPositionDescriptor(String str, double d, double d2, ScreenCoordinate screenCoordinate, Point point, ViewAnnotationAnchorConfig viewAnnotationAnchorConfig) {
        super(str, d, d2, screenCoordinate, point, viewAnnotationAnchorConfig);
        str.getClass();
        screenCoordinate.getClass();
        point.getClass();
        viewAnnotationAnchorConfig.getClass();
    }
}
