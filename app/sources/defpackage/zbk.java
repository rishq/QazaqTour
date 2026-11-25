package defpackage;

import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.Style;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zbk implements Style.OnStyleLoaded {
    public final /* synthetic */ String b;

    public zbk(String str) {
        this.b = str;
    }

    @Override // com.mapbox.maps.Style.OnStyleLoaded
    public final void onStyleLoaded(Style style) {
        style.getClass();
        MapboxLogger.logD("MapStyleNode", "loadStyle " + this.b + " finished");
    }
}
