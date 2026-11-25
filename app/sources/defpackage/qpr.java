package defpackage;

import com.mapbox.geojson.Point;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class qpr extends npr {
    public final y8j g;

    public qpr(y8j y8jVar) {
        super(hzg.b);
        this.g = y8jVar;
    }

    @Override // defpackage.npr
    public final void c(Object obj, float f) {
        Point point = (Point) obj;
        point.getClass();
        t9j t9jVar = this.d;
        if (t9jVar != null) {
            t9jVar.p(point);
        }
        this.g.a(point);
    }
}
