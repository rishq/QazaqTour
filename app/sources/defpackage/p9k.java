package defpackage;

import com.mapbox.geojson.Point;
import com.mapbox.maps.MercatorCoordinate;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public interface p9k {
    double getMetersPerPixelAtLatitude(double d, double d2);

    MercatorCoordinate project(Point point, double d);

    Point unproject(MercatorCoordinate mercatorCoordinate, double d);
}
