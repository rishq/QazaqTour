package com.mapbox.maps;

import com.mapbox.maps.viewannotation.ViewAnnotationManagerImpl;
import defpackage.unh;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/mapbox/maps/viewannotation/ViewAnnotationManagerImpl;", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
public final class MapView$viewAnnotationManagerDelegate$1 extends unh implements Function0<ViewAnnotationManagerImpl> {
    final /* synthetic */ MapView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapView$viewAnnotationManagerDelegate$1(MapView mapView) {
        super(0);
        this.this$0 = mapView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final ViewAnnotationManagerImpl invoke() {
        return new ViewAnnotationManagerImpl(this.this$0, null, 2, 0 == true ? 1 : 0);
    }
}
