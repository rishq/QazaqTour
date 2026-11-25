package defpackage;

import com.qazaqtour.qazaqtour.ui.map.util.MapDisplayFragment;
import com.mapbox.geojson.Point;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class gvj implements o5o {
    public final /* synthetic */ MapDisplayFragment a;

    public gvj(MapDisplayFragment mapDisplayFragment) {
        this.a = mapDisplayFragment;
    }

    @Override // defpackage.o5o
    public final boolean a(Point point) {
        point.getClass();
        return this.a.onMapClick(point);
    }
}
