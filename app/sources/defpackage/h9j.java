package defpackage;

import com.mapbox.geojson.Point;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class h9j {
    public static final vie toGeoCoordinate(k8j k8jVar) {
        k8jVar.getClass();
        return new vie(k8jVar.getLat(), k8jVar.getLng(), (n3l) null);
    }

    public static final Point toLatLng(k8j k8jVar) {
        k8jVar.getClass();
        if (k8jVar.getLat() == 0.0d && k8jVar.getLng() == 0.0d) {
            return null;
        }
        return Point.fromLngLat(k8jVar.getLng(), k8jVar.getLat());
    }

    public static final lcw toSimpleLocation(k8j k8jVar) {
        k8jVar.getClass();
        return new lcw(k8jVar.getLat(), k8jVar.getLng());
    }

    public static final lcw toSimpleLocationCluster(k8j k8jVar) {
        k8jVar.getClass();
        return (k8jVar.getClusterLatitude() == Double.MIN_VALUE || k8jVar.getClusterLongitude() == Double.MIN_VALUE) ? new lcw(k8jVar.getLat(), k8jVar.getLng()) : new lcw(k8jVar.getClusterLatitude(), k8jVar.getClusterLongitude());
    }
}
