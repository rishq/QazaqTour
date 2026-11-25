package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import com.mapbox.common.Cancelable;
import com.mapbox.maps.CameraState;
import com.mapbox.maps.MapView;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.Projection;
import com.mapbox.maps.plugin.DistanceUnits;
import com.mapbox.maps.plugin.scalebar.generated.ScaleBarSettings;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class duu implements mm20, dbk {
    public final Function1 b = bro.l;
    public cuu c;
    public MapboxMap d;
    public MapboxMap e;
    public ScaleBarSettings f;
    public final o6s g;
    public Cancelable h;

    public duu() {
        DistanceUnits distanceUnits = DistanceUnits.d;
        Unit unit = Unit.a;
        this.f = new ScaleBarSettings(true, 8388659, 4.0f, 4.0f, 4.0f, 4.0f, -16777216, -16777216, -1, 2.0f, 2.0f, 8.0f, 2.0f, 8.0f, true, 15L, true, 0.5f, false, distanceUnits);
        this.g = new o6s(this, (byte) 2);
    }

    public final void a(CameraState cameraState) {
        double metersPerPixelAtLatitude = Projection.getMetersPerPixelAtLatitude(cameraState.getCenter().latitude(), cameraState.getZoom());
        cuu cuuVar = this.c;
        if (cuuVar == null) {
            Intrinsics.l("scaleBar");
            throw null;
        }
        if (cuuVar != null) {
            cuuVar.setDistancePerPixel((float) (metersPerPixelAtLatitude / ((double) cuuVar.getPixelRatio())));
        } else {
            Intrinsics.l("scaleBar");
            throw null;
        }
    }

    @Override // defpackage.mm20
    public final void b(View view) {
        view.getClass();
        cuu cuuVar = view instanceof cuu ? (cuu) view : null;
        if (cuuVar != null) {
            this.c = cuuVar;
        } else {
            k530.l("The provided view needs to implement ScaleBarContract.ScaleBarView");
        }
    }

    @Override // defpackage.d9k
    public final void c() {
        Cancelable cancelable = this.h;
        if (cancelable != null) {
            cancelable.cancel();
        }
    }

    @Override // defpackage.d9k
    public final void g(xs2 xs2Var) {
        this.e = (MapboxMap) xs2Var.c;
        this.d = (MapboxMap) xs2Var.h;
    }

    @Override // defpackage.mm20
    public final View i(MapView mapView, AttributeSet attributeSet, float f) {
        Context context = mapView.getContext();
        context.getClass();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, awr.a, 0, 0);
        typedArrayObtainStyledAttributes.getClass();
        try {
            xb2 xb2Var = new xb2(typedArrayObtainStyledAttributes, f, (byte) 2);
            euu euuVar = new euu();
            xb2Var.invoke(euuVar);
            ScaleBarSettings scaleBarSettingsA = euuVar.a();
            typedArrayObtainStyledAttributes.recycle();
            this.f = scaleBarSettingsA;
            Context context2 = mapView.getContext();
            context2.getClass();
            cuu cuuVar = (cuu) this.b.invoke(context2);
            cuuVar.getClass();
            cuuVar.setPixelRatio(f);
            return cuuVar;
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    @Override // defpackage.d9k
    public final void initialize() {
        cuu cuuVar = this.c;
        if (cuuVar == null) {
            Intrinsics.l("scaleBar");
            throw null;
        }
        cuuVar.setSettings(this.f);
        MapboxMap mapboxMap = this.e;
        if (mapboxMap == null) {
            Intrinsics.l("mapCameraManagerDelegate");
            throw null;
        }
        a(mapboxMap.getCameraState());
        MapboxMap mapboxMap2 = this.d;
        if (mapboxMap2 != null) {
            this.h = mapboxMap2.subscribeCameraChangedCoalesced(this.g);
        } else {
            Intrinsics.l("mapListenerDelegate");
            throw null;
        }
    }

    @Override // defpackage.dbk
    public final void onSizeChanged(int i, int i2) {
        cuu cuuVar = this.c;
        if (cuuVar == null) {
            Intrinsics.l("scaleBar");
            throw null;
        }
        cuuVar.setMapViewWidth(i);
        if (this.f.b) {
            MapboxMap mapboxMap = this.e;
            if (mapboxMap != null) {
                a(mapboxMap.getCameraState());
            } else {
                Intrinsics.l("mapCameraManagerDelegate");
                throw null;
            }
        }
    }
}
