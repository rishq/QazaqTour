package defpackage;

import com.mapbox.geojson.LineString;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class iuq {
    public static final LineString decodeToLineString(vtq vtqVar) {
        vtqVar.getClass();
        cuq polylineData = vtqVar.toPolylineData();
        if (polylineData != null) {
            return u2j.R(polylineData);
        }
        return null;
    }
}
