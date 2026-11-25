package defpackage;

import com.qazaqtour.qazaqtour.ui.map.util.MapDisplayFragment;
import com.mapbox.bindgen.Expected;
import com.mapbox.common.EventsServiceResponseCallback;
import com.mapbox.maps.CameraChanged;
import com.mapbox.maps.CameraChangedCallback;
import com.mapbox.maps.NativeObserver;
import com.mapbox.maps.module.telemetry.MapTelemetryImpl;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i1f implements ga3, EventsServiceResponseCallback, CameraChangedCallback {
    public final /* synthetic */ byte b;

    public /* synthetic */ i1f(byte b) {
        this.b = b;
    }

    public static /* synthetic */ void d(double d, String str) {
        throw new IllegalArgumentException(str + d);
    }

    public static /* synthetic */ void e(int i, Object obj) {
        throw new IllegalStateException("Source subfield " + i + ((Object) " is present but null: ") + obj);
    }

    public static /* synthetic */ void f(int i, String str) throws IOException {
        throw new IOException(str + i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void g(int i, String str, Object obj) {
        throw new IllegalArgumentException((str + obj + ((char) i)).toString());
    }

    public static /* synthetic */ void h(Object obj, Object obj2) {
        StringBuilder sb = new StringBuilder();
        sb.append(obj);
        sb.append(obj2);
        throw new IllegalArgumentException(sb.toString());
    }

    public static /* synthetic */ void i(Object obj, String str) {
        throw new IllegalArgumentException(str + obj);
    }

    public static /* synthetic */ void j(String str, Object obj, Object obj2) {
        throw new IllegalArgumentException(str + obj + obj2);
    }

    public static /* synthetic */ void k(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void l(String str, Object obj, Object obj2, Object obj3, int i) {
        throw new IllegalArgumentException((str + obj + obj2 + obj3 + ((char) i)).toString());
    }

    public static /* synthetic */ void m(String str, Object obj, Object obj2, Object obj3, Object obj4) {
        throw new IllegalStateException((str + obj + obj2 + obj3 + obj4).toString());
    }

    public static /* synthetic */ void n(String str, Throwable th) {
        throw new IllegalStateException(str, th);
    }

    public static /* synthetic */ void o(String str, Object[] objArr) {
        throw new IllegalArgumentException(String.format(str, objArr));
    }

    public static /* synthetic */ void p(StringBuilder sb, Object obj) {
        sb.append(" at path ");
        sb.append(obj);
        throw new cl5(sb.toString(), (byte) 2);
    }

    public static /* synthetic */ void q(Throwable th) {
        throw new RuntimeException(th);
    }

    public static /* synthetic */ void s(int i, String str) {
        throw new IllegalStateException(str + i);
    }

    public static /* synthetic */ void t(Object obj, String str) throws IOException {
        throw new IOException(str + obj);
    }

    public static /* synthetic */ void u(String str, Object obj, Object obj2) {
        throw new UnsupportedOperationException(str + obj + obj2);
    }

    public static /* synthetic */ void v(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalStateException((str + obj + obj2 + obj3).toString());
    }

    public static /* synthetic */ void w(String str, Object obj, Object obj2) {
        throw new IllegalArgumentException(str + obj + obj2);
    }

    @Override // defpackage.ga3
    public Object apply(Object obj, Object obj2) {
        zuj zujVar = zuj.b;
        return MapDisplayFragment.observeCameraChanges$lambda$0(zuj.b, obj, obj2);
    }

    @Override // com.mapbox.common.EventsServiceResponseCallback
    public void run(Expected expected) {
        switch (this.b) {
            case 23:
                MapTelemetryImpl.onAppUserTurnstileEvent$lambda$0(expected);
                break;
            default:
                MapTelemetryImpl.sendEvent$lambda$2(expected);
                break;
        }
    }

    @Override // com.mapbox.maps.CameraChangedCallback
    public void run(CameraChanged cameraChanged) {
        NativeObserver.addOnCameraChangeListener$lambda$2(null, cameraChanged);
    }
}
