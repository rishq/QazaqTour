package defpackage;

import com.qazaqtour.qazaqtour.ui.map.util.MapDisplayFragment;
import com.mapbox.maps.CameraState;
import com.mapbox.maps.MapboxMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class kvj implements p6o {
    public final /* synthetic */ MapDisplayFragment a;

    public kvj(MapDisplayFragment mapDisplayFragment) {
        this.a = mapDisplayFragment;
    }

    @Override // defpackage.p6o
    public final void a(p9w p9wVar) {
        CameraState cameraState;
        y.a(MapDisplayFragment.TAG, "onShoveEnd: " + p9wVar);
        MapDisplayFragment mapDisplayFragment = this.a;
        MapboxMap mapboxMap = mapDisplayFragment.getMapboxMap();
        if (mapboxMap == null || (cameraState = mapboxMap.getCameraState()) == null) {
            return;
        }
        mapDisplayFragment.getViewModel().J6(new brj(hzg.c0(cameraState)));
    }

    @Override // defpackage.p6o
    public final void b(p9w p9wVar) {
        CameraState cameraState;
        MapDisplayFragment mapDisplayFragment = this.a;
        MapboxMap mapboxMap = mapDisplayFragment.getMapboxMap();
        if (mapboxMap == null || (cameraState = mapboxMap.getCameraState()) == null) {
            return;
        }
        gxj viewModel = mapDisplayFragment.getViewModel();
        xq10 xq10VarC0 = hzg.c0(cameraState);
        brj brjVar = new brj(xq10VarC0);
        viewModel.getClass();
        if ((xq10VarC0.d() == 0.0d) ^ Intrinsics.a(0.0d, ((jrj) ((g1s) viewModel.i.f).b.getValue()).h)) {
            viewModel.J6(brjVar);
        }
    }

    @Override // defpackage.p6o
    public final void c(p9w p9wVar) {
        CameraState cameraState;
        y.a(MapDisplayFragment.TAG, "onShoveBegin: " + p9wVar);
        MapDisplayFragment mapDisplayFragment = this.a;
        MapboxMap mapboxMap = mapDisplayFragment.getMapboxMap();
        if (mapboxMap == null || (cameraState = mapboxMap.getCameraState()) == null) {
            return;
        }
        mapDisplayFragment.getViewModel().J6(new brj(hzg.c0(cameraState)));
    }
}
