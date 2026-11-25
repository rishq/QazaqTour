package defpackage;

import com.mapbox.maps.MapController;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.Style;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class stj implements Style.OnStyleLoaded {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ stj(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // com.mapbox.maps.Style.OnStyleLoaded
    public final void onStyleLoaded(Style style) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                MapController._init_$lambda$2$lambda$1((MapController) obj, style);
                break;
            case 1:
                style.getClass();
                ((y31) obj).invoke(style);
                break;
            default:
                MapboxMap._init_$lambda$3((MapboxMap) obj, style);
                break;
        }
    }
}
