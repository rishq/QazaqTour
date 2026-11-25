package defpackage;

import com.mapbox.geojson.Point;
import io.netty.handler.codec.http.HttpConstants;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xfy implements paj {
    public final LinkedHashSet a = new LinkedHashSet();
    public Point b;

    @Override // defpackage.paj
    public final void a(b9j b9jVar) {
        this.a.remove(b9jVar);
    }

    @Override // defpackage.paj
    public final void b(b9j b9jVar) {
        this.a.add(b9jVar);
        Point point = this.b;
        if (point != null) {
            b9jVar.k(new Point[]{point}, new byx(HttpConstants.CR));
        }
    }

    public final void c(vie vieVar) {
        for (b9j b9jVar : this.a) {
            Point pointFromLngLat = Point.fromLngLat(vieVar.c, vieVar.b);
            this.b = pointFromLngLat;
            pointFromLngLat.getClass();
            b9jVar.k(new Point[]{pointFromLngLat}, new byx((byte) 14));
        }
    }
}
