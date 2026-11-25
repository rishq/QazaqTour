package defpackage;

import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.MapboxMap;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class lr1 {
    public static final long b;
    public static final /* synthetic */ int c = 0;
    public final ofy a;

    static {
        vu9 vu9Var = wu9.c;
        b = bb20.G0(500, cv9.MILLISECONDS);
    }

    public lr1(ofy ofyVar) {
        ofyVar.getClass();
        this.a = ofyVar;
    }

    public final void a(MapboxMap mapboxMap, CameraOptions cameraOptions, long j) {
        tfj.i(this.a.a(), "ApplyMapFlyToAnimationUseCase", "Applying map flyTo animation of " + wu9.r(j) + " with options " + cameraOptions, null, 12);
        Long lValueOf = Long.valueOf(wu9.f(j));
        kbc kbcVar = new kbc((byte) 1);
        Unit unit = Unit.a;
        isg.B(mapboxMap, cameraOptions, new soj(null, lValueOf, null, kbcVar), null);
    }
}
