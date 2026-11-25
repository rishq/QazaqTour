package defpackage;

import com.alltrails.alltrails.ui.map.util.MapDisplayFragment;
import com.mapbox.maps.CameraState;
import com.mapbox.maps.MapboxMap;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class jvj implements n6o {
    public final /* synthetic */ MapDisplayFragment a;

    public jvj(MapDisplayFragment mapDisplayFragment) {
        this.a = mapDisplayFragment;
    }

    @Override // defpackage.n6o
    public final void a(m2x m2xVar) {
        CameraState cameraState;
        m2xVar.getClass();
        y.a(MapDisplayFragment.TAG, "onScaleEnd: " + m2xVar);
        MapDisplayFragment mapDisplayFragment = this.a;
        MapboxMap mapboxMap = mapDisplayFragment.getMapboxMap();
        if (mapboxMap == null || (cameraState = mapboxMap.getCameraState()) == null) {
            return;
        }
        mapDisplayFragment.getViewModel().J6(new crj(hzg.c0(cameraState)));
    }

    @Override // defpackage.n6o
    public final void b(m2x m2xVar) {
        CameraState cameraState;
        m2xVar.getClass();
        y.a(MapDisplayFragment.TAG, "onScaleBegin: " + m2xVar);
        MapDisplayFragment mapDisplayFragment = this.a;
        MapboxMap mapboxMap = mapDisplayFragment.getMapboxMap();
        if (mapboxMap == null || (cameraState = mapboxMap.getCameraState()) == null) {
            return;
        }
        gxj viewModel = mapDisplayFragment.getViewModel();
        crj crjVar = new crj(hzg.c0(cameraState));
        viewModel.getClass();
        ln1.f0(a930.G(viewModel), null, null, new lki(viewModel, crjVar, (Continuation) null, (byte) 26), 3);
        viewModel.J6(crjVar);
    }

    @Override // defpackage.n6o
    public final void c(m2x m2xVar) {
        m2xVar.getClass();
    }
}
