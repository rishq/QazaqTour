package defpackage;

import com.qazaqtour.qazaqtour.ui.map.util.MapDisplayFragment;
import com.mapbox.maps.CameraState;
import com.mapbox.maps.MapboxMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ivj implements l6o {
    public final /* synthetic */ MapDisplayFragment a;

    public ivj(MapDisplayFragment mapDisplayFragment) {
        this.a = mapDisplayFragment;
    }

    @Override // defpackage.l6o
    public final void a(gwt gwtVar) {
        CameraState cameraState;
        y.a(MapDisplayFragment.TAG, "onRotateEnd: " + gwtVar);
        MapDisplayFragment mapDisplayFragment = this.a;
        MapboxMap mapboxMap = mapDisplayFragment.getMapboxMap();
        if (mapboxMap == null || (cameraState = mapboxMap.getCameraState()) == null) {
            return;
        }
        mapDisplayFragment.getViewModel().J6(new brj(hzg.c0(cameraState)));
    }

    @Override // defpackage.l6o
    public final void b(gwt gwtVar) {
        CameraState cameraState;
        MapDisplayFragment mapDisplayFragment = this.a;
        MapboxMap mapboxMap = mapDisplayFragment.getMapboxMap();
        if (mapboxMap == null || (cameraState = mapboxMap.getCameraState()) == null) {
            return;
        }
        mapDisplayFragment.getViewModel().J6(new brj(hzg.c0(cameraState)));
    }

    @Override // defpackage.l6o
    public final void c(gwt gwtVar) {
        CameraState cameraState;
        y.a(MapDisplayFragment.TAG, "onRotateBegin: " + gwtVar);
        MapDisplayFragment mapDisplayFragment = this.a;
        MapboxMap mapboxMap = mapDisplayFragment.getMapboxMap();
        if (mapboxMap == null || (cameraState = mapboxMap.getCameraState()) == null) {
            return;
        }
        mapDisplayFragment.getViewModel().J6(new brj(hzg.c0(cameraState)));
    }
}
