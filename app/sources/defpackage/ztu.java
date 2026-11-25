package defpackage;

import android.content.Context;
import android.util.AttributeSet;
import com.mapbox.common.Cancelable;
import com.mapbox.maps.CameraState;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.Projection;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ztu implements dbk, d9k, ui6 {
    public static int g;
    public final cuu b;
    public MapboxMap c;
    public MapboxMap d;
    public final bis e = new bis(this, 14);
    public Cancelable f;

    public ztu(cuu cuuVar) {
        this.b = cuuVar;
        cuuVar.setEnable(true);
    }

    public static void a(ztu ztuVar) {
        MapboxMap mapboxMap = ztuVar.d;
        if (mapboxMap == null) {
            Intrinsics.l("mapCameraManagerDelegate");
            throw null;
        }
        CameraState cameraState = mapboxMap.getCameraState();
        double metersPerPixelAtLatitude = Projection.getMetersPerPixelAtLatitude(cameraState.getCenter().latitude(), cameraState.getZoom());
        cuu cuuVar = ztuVar.b;
        cuuVar.setDistancePerPixel((float) (metersPerPixelAtLatitude / ((double) cuuVar.getPixelRatio())));
    }

    @Override // defpackage.d9k
    public final void c() {
        Cancelable cancelable = this.f;
        if (cancelable != null) {
            cancelable.cancel();
        }
    }

    @Override // defpackage.ui6
    public final void d(Context context, AttributeSet attributeSet, float f) {
        context.getClass();
        this.b.setPixelRatio(f);
        a(this);
    }

    @Override // defpackage.d9k
    public final void g(xs2 xs2Var) {
        this.d = (MapboxMap) xs2Var.c;
        this.c = (MapboxMap) xs2Var.h;
    }

    @Override // defpackage.d9k
    public final void initialize() {
        MapboxMap mapboxMap = this.c;
        if (mapboxMap == null) {
            Intrinsics.l("mapListenerDelegate");
            throw null;
        }
        this.f = mapboxMap.subscribeCameraChangedCoalesced(this.e);
        a(this);
    }

    @Override // defpackage.dbk
    public final void onSizeChanged(int i, int i2) {
        this.b.setMapViewWidth(i);
        a(this);
    }
}
