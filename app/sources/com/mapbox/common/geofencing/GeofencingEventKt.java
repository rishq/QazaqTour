package com.mapbox.common.geofencing;

import com.mapbox.geojson.Feature;
import defpackage.ggz;
import defpackage.unh;
import java.util.Date;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a8\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0019\b\u0002\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/mapbox/geojson/Feature;", ggz.FEATURE, "Ljava/util/Date;", "timestamp", "Lkotlin/Function1;", "Lcom/mapbox/common/geofencing/GeofencingEvent$Builder;", "", "Lr5c;", "initializer", "Lcom/mapbox/common/geofencing/GeofencingEvent;", "geofencingEvent", "(Lcom/mapbox/geojson/Feature;Ljava/util/Date;Lkotlin/jvm/functions/Function1;)Lcom/mapbox/common/geofencing/GeofencingEvent;", "common_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class GeofencingEventKt {
    public static final /* synthetic */ GeofencingEvent geofencingEvent(Feature feature, Date date, Function1 function1) {
        feature.getClass();
        date.getClass();
        function1.getClass();
        GeofencingEvent.Builder builder = new GeofencingEvent.Builder(feature, date);
        function1.invoke(builder);
        return builder.build();
    }

    public static /* synthetic */ GeofencingEvent geofencingEvent$default(Feature feature, Date date, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = AnonymousClass1.INSTANCE;
        }
        return geofencingEvent(feature, date, function1);
    }

    /* JADX INFO: renamed from: com.mapbox.common.geofencing.GeofencingEventKt$geofencingEvent$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/mapbox/common/geofencing/GeofencingEvent$Builder;", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class AnonymousClass1 extends unh implements Function1<GeofencingEvent.Builder, Unit> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((GeofencingEvent.Builder) obj);
            return Unit.a;
        }

        public final void invoke(GeofencingEvent.Builder builder) {
            builder.getClass();
        }
    }
}
