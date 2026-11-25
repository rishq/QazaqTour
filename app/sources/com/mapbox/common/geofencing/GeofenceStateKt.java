package com.mapbox.common.geofencing;

import com.mapbox.geojson.Feature;
import defpackage.ggz;
import defpackage.unh;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a0\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0019\b\u0002\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u0005¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/mapbox/geojson/Feature;", ggz.FEATURE, "Lkotlin/Function1;", "Lcom/mapbox/common/geofencing/GeofenceState$Builder;", "", "Lr5c;", "initializer", "Lcom/mapbox/common/geofencing/GeofenceState;", "geofenceState", "(Lcom/mapbox/geojson/Feature;Lkotlin/jvm/functions/Function1;)Lcom/mapbox/common/geofencing/GeofenceState;", "common_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class GeofenceStateKt {
    public static final /* synthetic */ GeofenceState geofenceState(Feature feature, Function1 function1) {
        feature.getClass();
        function1.getClass();
        GeofenceState.Builder builder = new GeofenceState.Builder(feature);
        function1.invoke(builder);
        return builder.build();
    }

    public static /* synthetic */ GeofenceState geofenceState$default(Feature feature, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = AnonymousClass1.INSTANCE;
        }
        return geofenceState(feature, function1);
    }

    /* JADX INFO: renamed from: com.mapbox.common.geofencing.GeofenceStateKt$geofenceState$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/mapbox/common/geofencing/GeofenceState$Builder;", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class AnonymousClass1 extends unh implements Function1<GeofenceState.Builder, Unit> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((GeofenceState.Builder) obj);
            return Unit.a;
        }

        public final void invoke(GeofenceState.Builder builder) {
            builder.getClass();
        }
    }
}
