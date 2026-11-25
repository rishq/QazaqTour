package defpackage;

import com.mapbox.maps.CameraChanged;
import com.mapbox.maps.CameraChangedCallback;
import com.mapbox.maps.CameraState;
import com.mapbox.maps.MapIdle;
import com.mapbox.maps.MapIdleCallback;
import com.mapbox.maps.MapLoaded;
import com.mapbox.maps.MapLoadedCallback;
import com.mapbox.maps.MapboxMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class thk implements CameraChangedCallback, MapIdleCallback, MapLoadedCallback {
    public final /* synthetic */ acr b;
    public final /* synthetic */ MapboxMap c;

    public /* synthetic */ thk(acr acrVar, MapboxMap mapboxMap) {
        this.b = acrVar;
        this.c = mapboxMap;
    }

    @Override // com.mapbox.maps.CameraChangedCallback
    public void run(CameraChanged cameraChanged) {
        CameraState cameraState = cameraChanged.getCameraState();
        cameraState.getClass();
        this.b.mo44trySendJP2dKIU(v44.a(cameraState, this.c));
    }

    @Override // com.mapbox.maps.MapLoadedCallback
    public void run(MapLoaded mapLoaded) {
        MapboxMap mapboxMap = this.c;
        this.b.mo44trySendJP2dKIU(v44.a(mapboxMap.getCameraState(), mapboxMap));
    }

    @Override // com.mapbox.maps.MapIdleCallback
    public void run(MapIdle mapIdle) {
        MapboxMap mapboxMap = this.c;
        this.b.mo44trySendJP2dKIU(v44.a(mapboxMap.getCameraState(), mapboxMap));
    }
}
