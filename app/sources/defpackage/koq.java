package defpackage;

import com.mapbox.maps.MapIdle;
import com.mapbox.maps.MapIdleCallback;
import com.mapbox.maps.MapView;
import com.mapbox.maps.SourceDataLoaded;
import com.mapbox.maps.SourceDataLoadedCallback;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class koq implements SourceDataLoadedCallback, MapIdleCallback {
    public final /* synthetic */ els b;
    public final /* synthetic */ to6 c;
    public final /* synthetic */ MapView d;
    public final /* synthetic */ uhl e;

    public /* synthetic */ koq(els elsVar, to6 to6Var, MapView mapView, uhl uhlVar) {
        this.b = elsVar;
        this.c = to6Var;
        this.d = mapView;
        this.e = uhlVar;
    }

    @Override // com.mapbox.maps.SourceDataLoadedCallback
    public void run(SourceDataLoaded sourceDataLoaded) {
        sourceDataLoaded.getClass();
        if (Intrinsics.f(sourceDataLoaded.getSourceId(), "pois")) {
            bti.c0(this.b, this.c, this.d, this.e);
        }
    }

    @Override // com.mapbox.maps.MapIdleCallback
    public void run(MapIdle mapIdle) {
        mapIdle.getClass();
        bti.c0(this.b, this.c, this.d, this.e);
    }
}
