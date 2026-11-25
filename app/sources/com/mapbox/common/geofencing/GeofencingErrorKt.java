package com.mapbox.common.geofencing;

import defpackage.unh;
import io.ktor.http.ContentType;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a8\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0019\b\u0002\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/mapbox/common/geofencing/GeofencingErrorType;", LinkHeader.Parameters.Type, "", ContentType.Message.TYPE, "Lkotlin/Function1;", "Lcom/mapbox/common/geofencing/GeofencingError$Builder;", "", "Lr5c;", "initializer", "Lcom/mapbox/common/geofencing/GeofencingError;", "geofencingError", "(Lcom/mapbox/common/geofencing/GeofencingErrorType;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lcom/mapbox/common/geofencing/GeofencingError;", "common_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class GeofencingErrorKt {
    public static final /* synthetic */ GeofencingError geofencingError(GeofencingErrorType geofencingErrorType, String str, Function1 function1) {
        geofencingErrorType.getClass();
        str.getClass();
        function1.getClass();
        GeofencingError.Builder builder = new GeofencingError.Builder(geofencingErrorType, str);
        function1.invoke(builder);
        return builder.build();
    }

    public static /* synthetic */ GeofencingError geofencingError$default(GeofencingErrorType geofencingErrorType, String str, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = AnonymousClass1.INSTANCE;
        }
        return geofencingError(geofencingErrorType, str, function1);
    }

    /* JADX INFO: renamed from: com.mapbox.common.geofencing.GeofencingErrorKt$geofencingError$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/mapbox/common/geofencing/GeofencingError$Builder;", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class AnonymousClass1 extends unh implements Function1<GeofencingError.Builder, Unit> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((GeofencingError.Builder) obj);
            return Unit.a;
        }

        public final void invoke(GeofencingError.Builder builder) {
            builder.getClass();
        }
    }
}
