package defpackage;

import ch.qos.logback.classic.Level;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.Geometry;
import com.mapbox.geojson.Point;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.CoordinateBounds;
import com.mapbox.maps.MapView;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.RenderedQueryGeometry;
import com.mapbox.maps.RenderedQueryOptions;
import com.mapbox.maps.ScreenBox;
import com.mapbox.maps.ScreenCoordinate;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class r6c {
    public static final long a(MapboxMap mapboxMap, vie vieVar, ov3 ov3Var) {
        mapboxMap.getClass();
        if (vieVar == null) {
            return ie1.a;
        }
        Point center = mapboxMap.getCameraState().getCenter();
        center.getClass();
        double dA = ov3Var.a(tsi.Q(center), vieVar);
        CameraOptions cameraOptionsBuild = new CameraOptions.Builder().zoom(Double.valueOf(mapboxMap.getCameraState().getZoom())).center(mapboxMap.getCameraState().getCenter()).build();
        cameraOptionsBuild.getClass();
        CoordinateBounds coordinateBoundsCoordinateBoundsForCamera = mapboxMap.coordinateBoundsForCamera(cameraOptionsBuild);
        double dA2 = dA / ov3Var.a(new vie(coordinateBoundsCoordinateBoundsForCamera.north(), coordinateBoundsCoordinateBoundsForCamera.west(), (n3l) null), new vie(coordinateBoundsCoordinateBoundsForCamera.north(), coordinateBoundsCoordinateBoundsForCamera.east(), (n3l) null));
        if (dA2 > 15.0d) {
            return ie1.c;
        }
        return dA2 > 5.0d ? ie1.b : ie1.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(MapView mapView, List list, yk6 yk6Var) throws Throwable {
        k6c k6cVar;
        if (yk6Var instanceof k6c) {
            k6cVar = (k6c) yk6Var;
            int i = k6cVar.i;
            if ((i & Level.ALL_INT) != 0) {
                k6cVar.i = i - Level.ALL_INT;
            } else {
                k6cVar = new k6c(yk6Var);
            }
        } else {
            k6cVar = new k6c(yk6Var);
        }
        Object objG = k6cVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = k6cVar.i;
        if (i2 == 0) {
            hzg.W(objG);
            k6cVar.i = 1;
            objG = g(mapView, list, k6cVar);
            if (objG == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objG);
        }
        return Boolean.valueOf(!((Collection) objG).isEmpty());
    }

    public static final void c(xje xjeVar, tr4 tr4Var, long j, long j2, Long l) {
        ((nqw) xjeVar.r).setValue(new lg3(true));
        ((nqw) xjeVar.s).setValue(new ujj(j));
        ((nqw) xjeVar.t).setValue(new ujj(j2));
        if (l != null) {
            ((nqw) xjeVar.u).setValue(new ujj(l.longValue()));
        }
        if (tr4Var != null) {
            ((nqw) xjeVar.v).setValue(tr4Var);
        }
    }

    public static final boolean d(Feature feature) {
        return h(feature) != null;
    }

    public static final boolean e(Feature feature) {
        if (feature != null) {
            return feature.hasProperty(p9d.PointAnnotation.getKey());
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0069, code lost:
    
        if (r9 == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.io.Serializable f(defpackage.obk r6, com.mapbox.geojson.Point r7, java.util.List r8, defpackage.yk6 r9) {
        /*
            boolean r0 = r9 instanceof defpackage.m6c
            if (r0 == 0) goto L13
            r0 = r9
            m6c r0 = (defpackage.m6c) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            m6c r0 = new m6c
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.j
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.k
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L40
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2f
            java.util.List r6 = r0.h
            java.util.List r6 = (java.util.List) r6
            defpackage.hzg.W(r9)
            goto L6c
        L2f:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            return r5
        L35:
            obk r6 = r0.i
            java.util.List r7 = r0.h
            r8 = r7
            java.util.List r8 = (java.util.List) r8
            defpackage.hzg.W(r9)
            goto L53
        L40:
            defpackage.hzg.W(r9)
            r9 = r8
            java.util.List r9 = (java.util.List) r9
            r0.h = r9
            r0.i = r6
            r0.k = r4
            java.io.Serializable r9 = r6.c(r7, r0)
            if (r9 != r1) goto L53
            goto L6b
        L53:
            com.mapbox.maps.ScreenCoordinate r9 = (com.mapbox.maps.ScreenCoordinate) r9
            com.mapbox.maps.RenderedQueryGeometry r7 = new com.mapbox.maps.RenderedQueryGeometry
            r7.<init>(r9)
            com.mapbox.maps.RenderedQueryOptions r9 = new com.mapbox.maps.RenderedQueryOptions
            r9.<init>(r8, r5)
            r0.h = r5
            r0.i = r5
            r0.k = r3
            java.lang.Object r9 = r6.d(r7, r9, r0)
            if (r9 != r1) goto L6c
        L6b:
            return r1
        L6c:
            com.mapbox.bindgen.Expected r9 = (com.mapbox.bindgen.Expected) r9
            java.lang.Object r6 = r9.getValue()
            java.util.List r6 = (java.util.List) r6
            if (r6 == 0) goto L8f
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
        L7c:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L8f
            java.lang.Object r7 = r6.next()
            com.mapbox.maps.QueriedRenderedFeature r7 = (com.mapbox.maps.QueriedRenderedFeature) r7
            com.mapbox.maps.QueriedFeature r7 = r7.getQueriedFeature()
            if (r7 == 0) goto L7c
            return r7
        L8f:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r6c.f(obk, com.mapbox.geojson.Point, java.util.List, yk6):java.io.Serializable");
    }

    public static final Object g(MapView mapView, List list, yk6 yk6Var) throws Throwable {
        bgu bguVar = new bgu(ozg.b(yk6Var));
        mapView.getMapboxMapDeprecated().queryRenderedFeatures(new RenderedQueryGeometry(new ScreenBox(new ScreenCoordinate(mapView.getLeft(), mapView.getTop()), new ScreenCoordinate(mapView.getRight(), mapView.getBottom()))), new RenderedQueryOptions(list, null), new pxm(bguVar));
        Object objA = bguVar.a();
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        return objA;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x007e  */
    public static final x8k h(Feature feature) {
        x8k x8kVar;
        Geometry geometry = feature != null ? feature.geometry() : null;
        Point point = geometry instanceof Point ? (Point) geometry : null;
        if (feature != null) {
            p9d p9dVar = p9d.Id;
            if (feature.hasProperty(p9dVar.getKey())) {
                p9d p9dVar2 = p9d.MapPinType;
                if (feature.hasProperty(p9dVar2.getKey())) {
                    p9d p9dVar3 = p9d.Priority;
                    if (!feature.hasProperty(p9dVar3.getKey()) || point == null) {
                        x8kVar = null;
                    } else {
                        String stringProperty = feature.getStringProperty(p9dVar.getKey());
                        stringProperty.getClass();
                        long j = Long.parseLong(stringProperty);
                        double dDoubleValue = feature.getNumberProperty(p9dVar3.getKey()).doubleValue();
                        vie vieVarQ = tsi.Q(point);
                        Boolean booleanProperty = feature.getBooleanProperty(p9d.Selected.getKey());
                        booleanProperty.getClass();
                        boolean zBooleanValue = booleanProperty.booleanValue();
                        String stringProperty2 = feature.getStringProperty(p9dVar2.getKey());
                        stringProperty2.getClass();
                        x8kVar = new x8k(j, vieVarQ, c9k.valueOf(stringProperty2), zBooleanValue, dDoubleValue);
                    }
                } else {
                    x8kVar = null;
                }
            } else {
                x8kVar = null;
            }
            if (x8kVar != null) {
                return x8kVar;
            }
        }
        return null;
    }
}
