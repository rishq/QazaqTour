package defpackage;

import com.mapbox.maps.MapView;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.SourceRemoved;
import com.mapbox.maps.SourceRemovedCallback;
import com.mapbox.maps.StyleDataLoaded;
import com.mapbox.maps.StyleDataLoadedCallback;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class dpj implements StyleDataLoadedCallback, SourceRemovedCallback {
    public final /* synthetic */ hpj b;
    public final /* synthetic */ MapView c;
    public final /* synthetic */ yb2 d;

    public /* synthetic */ dpj(yb2 yb2Var, hpj hpjVar, MapView mapView) {
        this.d = yb2Var;
        this.b = hpjVar;
        this.c = mapView;
    }

    @Override // com.mapbox.maps.StyleDataLoadedCallback
    public void run(StyleDataLoaded styleDataLoaded) {
        styleDataLoaded.getClass();
        StringBuilder sb = new StringBuilder("AttributionComposePlugin(");
        yb2 yb2Var = this.d;
        sb.append(yb2Var.hashCode());
        sb.append(") style loaded, refresh attributions");
        MapboxLogger.logD("MapboxAttributionScope", sb.toString());
        this.b.d(this.c, yb2Var);
    }

    public /* synthetic */ dpj(hpj hpjVar, MapView mapView, yb2 yb2Var) {
        this.b = hpjVar;
        this.c = mapView;
        this.d = yb2Var;
    }

    @Override // com.mapbox.maps.SourceRemovedCallback
    public void run(SourceRemoved sourceRemoved) {
        sourceRemoved.getClass();
        this.b.d(this.c, this.d);
    }
}
