package defpackage;

import com.mapbox.geojson.Point;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y8j {
    public final /* synthetic */ b9j a;

    public final void a(Point point) {
        Iterator it = this.a.g.iterator();
        while (it.hasNext()) {
            ((y8j) it.next()).a(point);
        }
    }
}
