package defpackage;

import com.alltrails.alltrails.ui.map.util.MapDisplayFragment;
import com.mapbox.maps.CameraState;
import com.mapbox.maps.MapboxMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class hvj implements u5o {
    public final /* synthetic */ MapDisplayFragment a;

    public hvj(MapDisplayFragment mapDisplayFragment) {
        this.a = mapDisplayFragment;
    }

    @Override // defpackage.u5o
    public final void a(hcl hclVar) {
        CameraState cameraState;
        y.a(MapDisplayFragment.TAG, "onMoveEnd: " + hclVar);
        MapDisplayFragment mapDisplayFragment = this.a;
        mapDisplayFragment.getCancelInFlightLongPressPanUseCase$ui().d();
        MapboxMap mapboxMap = mapDisplayFragment.getMapboxMap();
        if (mapboxMap == null || (cameraState = mapboxMap.getCameraState()) == null) {
            return;
        }
        gxj viewModel = mapDisplayFragment.getViewModel();
        arj arjVar = new arj(hzg.c0(cameraState));
        viewModel.getClass();
        ln1.f0(a930.G(viewModel), null, null, new ibd(viewModel, arjVar, null, (byte) 10), 3);
        viewModel.J6(arjVar);
    }

    @Override // defpackage.u5o
    public final void c(hcl hclVar) {
        CameraState cameraState;
        y.a(MapDisplayFragment.TAG, "onMoveBegin: " + hclVar);
        MapDisplayFragment mapDisplayFragment = this.a;
        mapDisplayFragment.getCancelInFlightLongPressPanUseCase$ui().c();
        MapboxMap mapboxMap = mapDisplayFragment.getMapboxMap();
        if (mapboxMap == null || (cameraState = mapboxMap.getCameraState()) == null) {
            return;
        }
        mapDisplayFragment.getViewModel().K6(new arj(hzg.c0(cameraState)));
    }

    @Override // defpackage.u5o
    public final void b(hcl hclVar) {
    }
}
