package com.mapbox.maps.dsl;

import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.CameraState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a,\u0010\u0006\u001a\u00020\u00052\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a4\u0010\u0006\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\n\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000b"}, d2 = {"Lkotlin/Function1;", "Lcom/mapbox/maps/CameraOptions$Builder;", "", "Lr5c;", "block", "Lcom/mapbox/maps/CameraOptions;", "cameraOptions", "(Lkotlin/jvm/functions/Function1;)Lcom/mapbox/maps/CameraOptions;", "Lcom/mapbox/maps/CameraState;", "cameraState", "(Lcom/mapbox/maps/CameraState;Lkotlin/jvm/functions/Function1;)Lcom/mapbox/maps/CameraOptions;", "sdk-base_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class CameraOptionsKtxKt {
    public static final CameraOptions cameraOptions(CameraState cameraState, Function1<? super CameraOptions.Builder, Unit> function1) {
        cameraState.getClass();
        function1.getClass();
        CameraOptions.Builder builderPitch = new CameraOptions.Builder().padding(cameraState.getPadding()).center(cameraState.getCenter()).bearing(Double.valueOf(cameraState.getBearing())).zoom(Double.valueOf(cameraState.getZoom())).pitch(Double.valueOf(cameraState.getPitch()));
        function1.invoke(builderPitch);
        CameraOptions cameraOptionsBuild = builderPitch.build();
        cameraOptionsBuild.getClass();
        return cameraOptionsBuild;
    }

    public static final CameraOptions cameraOptions(Function1<? super CameraOptions.Builder, Unit> function1) {
        function1.getClass();
        CameraOptions.Builder builder = new CameraOptions.Builder();
        function1.invoke(builder);
        CameraOptions cameraOptionsBuild = builder.build();
        cameraOptionsBuild.getClass();
        return cameraOptionsBuild;
    }
}
