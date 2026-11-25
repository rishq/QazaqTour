package defpackage;

import com.mapbox.geojson.Point;
import com.mapbox.maps.CameraState;
import com.mapbox.maps.CoordinateBounds;
import com.mapbox.maps.EdgeInsets;
import com.mapbox.maps.ExtensionUtils;
import com.mapbox.maps.MapboxMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class v44 {
    public static final irj a(CameraState cameraState, MapboxMap mapboxMap) {
        cameraState.getClass();
        mapboxMap.getClass();
        Point center = cameraState.getCenter();
        center.getClass();
        vie vieVarQ = tsi.Q(center);
        gf30 gf30Var = new gf30(cameraState.getZoom());
        qt8 qt8Var = new qt8(cameraState.getBearing());
        qt8 qt8Var2 = new qt8(cameraState.getPitch());
        EdgeInsets padding = cameraState.getPadding();
        padding.getClass();
        d9d d9dVar = new d9d((float) padding.getLeft(), (float) padding.getTop(), (float) padding.getRight(), (float) padding.getBottom());
        CoordinateBounds coordinateBoundsCoordinateBoundsForCamera = mapboxMap.coordinateBoundsForCamera(ExtensionUtils.toCameraOptions$default(cameraState, null, 1, null));
        double dNorth = coordinateBoundsCoordinateBoundsForCamera.north();
        double dWest = coordinateBoundsCoordinateBoundsForCamera.west();
        vie vieVar = new vie(dNorth, dWest, (n3l) null);
        double dSouth = coordinateBoundsCoordinateBoundsForCamera.south();
        double dEast = coordinateBoundsCoordinateBoundsForCamera.east();
        return new irj(vieVarQ, gf30Var, qt8Var, qt8Var2, d9dVar, new rie(vieVar, new vie(dNorth, dEast, (n3l) null), new vie(dSouth, dWest, (n3l) null), new vie(dSouth, dEast, (n3l) null)), 2);
    }
}
