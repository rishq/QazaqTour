package defpackage;

import androidx.compose.runtime.b;
import ch.qos.logback.core.net.SyslogConstants;
import com.mapbox.geojson.Point;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.CameraState;
import com.mapbox.maps.EdgeInsets;
import com.mapbox.maps.MapView;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class rek {
    public static final fzq e = new fzq(va1.y, zoa.G, 19);
    public static final CameraState f = new CameraState(Point.fromLngLat(0.0d, 0.0d), new EdgeInsets(0.0d, 0.0d, 0.0d, 0.0d), 0.0d, 0.0d, 0.0d);
    public final sm3 a;
    public final uhl b;
    public final uhl c;
    public final uhl d;

    public rek(CameraState cameraState) {
        cameraState.getClass();
        this.a = ut3.I(Integer.MAX_VALUE, null, null, 6);
        cameraState = cameraState.equals(f) ? null : cameraState;
        vlf vlfVar = vlf.t;
        this.b = b.d(cameraState, vlfVar);
        this.c = b.d(null, vlfVar);
        this.d = b.d(null, vlfVar);
    }

    public static void e(rek rekVar, CameraOptions cameraOptions, soj sojVar, int i) {
        if ((i & 2) != 0) {
            sojVar = null;
        }
        rekVar.getClass();
        cameraOptions.getClass();
        rekVar.a.mo44trySendJP2dKIU(new d81(cameraOptions, sojVar, HttpConstants.CR));
    }

    public final void a(MapView mapView, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(696501707);
        int i2 = (i & SyslogConstants.LOG_ALERT) | 8;
        c(mapView, wceVar, i2);
        d(mapView, wceVar, i2);
        b(mapView, wceVar, i2);
        isg.f(Unit.a, new oek(this, mapView), wceVar);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new pek(this, mapView, i, (byte) 0);
    }

    public final void b(MapView mapView, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-90155546);
        isg.k(wceVar, Unit.a, new n0j(this, mapView, (Continuation) null, HttpConstants.CR));
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new pek(this, mapView, i, (byte) 1);
    }

    public final void c(MapView mapView, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1454830646);
        isg.k(wceVar, Unit.a, new v3k((Object) this, (Object) mapView, (Continuation) null, (byte) 21));
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new pek(this, mapView, i, (byte) 2);
    }

    public final void d(MapView mapView, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-212785564);
        isg.f(Unit.a, new oek(mapView, this), wceVar);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new pek(this, mapView, i, (byte) 3);
    }

    public /* synthetic */ rek() {
        this(f);
    }
}
