package defpackage;

import android.location.Location;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class toe {
    public final pxm a;

    public toe(pxm pxmVar) {
        this.a = pxmVar;
    }

    public final Double a(b40 b40Var, Location location, Integer num) {
        vtq polyline;
        List<lci> lineTimedSegments;
        lci lciVar;
        Location location2;
        String indexedElevationData;
        List<bci> lineSegments;
        bci bciVar;
        b40Var.getClass();
        location.getClass();
        pbk pbkVarC = cv5.c(b40Var, num);
        if (pbkVarC != null) {
            if (n3l.j(pbkVarC.a) > 9.3d) {
                Double dValueOf = Double.valueOf(100000.0d);
                xwt xwtVar = num != null ? (xwt) CollectionsKt.W(num.intValue(), b40Var.getRoutes()) : null;
                if (xwtVar == null) {
                    xwtVar = (xwt) CollectionsKt.firstOrNull(b40Var.getRoutes());
                }
                if (xwtVar == null || (lineSegments = xwtVar.getLineSegments()) == null || (bciVar = (bci) CollectionsKt.firstOrNull(lineSegments)) == null || (polyline = bciVar.getPolyline()) == null) {
                    abz abzVar = (abz) CollectionsKt.firstOrNull(b40Var.getTracks());
                    polyline = (abzVar == null || (lineTimedSegments = abzVar.getLineTimedSegments()) == null || (lciVar = (lci) CollectionsKt.firstOrNull(lineTimedSegments)) == null) ? null : lciVar.getPolyline();
                }
                fg9 fg9Var = fg9.LATITUDE;
                fg9 fg9Var2 = fg9.LONGITUDE;
                guq guqVar = new guq(iz4.j(fg9Var, fg9Var2), iz4.j(dValueOf, dValueOf));
                String pointsData = polyline != null ? polyline.getPointsData() : null;
                cuq cuqVarD = (polyline == null || (indexedElevationData = polyline.getIndexedElevationData()) == null) ? null : l3j.D(indexedElevationData, new guq(iz4.j(fg9.REFERENCE_INDEX, fg9.ELEVATION), iz4.j(dValueOf, dValueOf)));
                if (pointsData == null || cuqVarD == null) {
                    location2 = null;
                } else {
                    double[][] dArr = l3j.D(pointsData, guqVar).a;
                    int iA = guqVar.a(fg9Var);
                    int iA2 = guqVar.a(fg9Var2);
                    int iA3 = cuqVarD.b.a(fg9.ELEVATION);
                    location2 = new Location("");
                    location2.setLatitude(dArr[0][iA]);
                    location2.setLongitude(dArr[0][iA2]);
                    location2.setAltitude(cuqVarD.a[0][iA3]);
                }
                if (location2 != null) {
                    double dJ = n3l.j(location2.distanceTo(location));
                    y.a("GetDistanceFromTrailInMiles", "User is " + dJ + " mi from trail head");
                    return Double.valueOf(dJ);
                }
            } else {
                rj00 rj00VarX = this.a.x(b40Var, num);
                if (rj00VarX != null) {
                    try {
                        Double dH = rj00VarX.h(new j8j(location.getLatitude(), location.getLongitude(), location.getAltitude()));
                        if (dH != null) {
                            double dJ2 = n3l.j(dH.doubleValue());
                            y.a("GetDistanceFromTrailInMiles", "User is " + dJ2 + " mi from trail using TrailSession");
                            return Double.valueOf(dJ2);
                        }
                    } catch (Exception e) {
                        y.b("GetDistanceFromTrailInMiles", "Error calculating distance to trail", e);
                    }
                }
            }
        }
        return null;
    }
}
