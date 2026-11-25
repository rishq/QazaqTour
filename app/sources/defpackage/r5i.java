package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class r5i {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Object, xwt] */
    /* JADX WARN: Type inference failed for: r8v14, types: [y9a] */
    /* JADX WARN: Type inference failed for: r8v15, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v16, types: [java.util.ArrayList] */
    public static final Object a(ec00.h hVar) {
        ej3 ej3Var;
        ArrayList arrayList;
        Long id;
        ?? arrayList2;
        ec00.h.d.c.a lineGeoStats;
        ec00.h.d.c.b polyline;
        Long sequenceNum;
        try {
            ect ectVar = gct.c;
            b40 b40Var = new b40();
            Long id2 = hVar.getId();
            if (id2 == null) {
                throw new IllegalStateException("Default map ID is a required field");
            }
            b40Var.setRemoteId(id2.longValue());
            ec00.h.c metadata = hVar.getMetadata();
            String created = metadata != null ? metadata.getCreated() : null;
            ec00.h.c metadata2 = hVar.getMetadata();
            String updated = metadata2 != null ? metadata2.getUpdated() : null;
            ec00.h.c metadata3 = hVar.getMetadata();
            String status = metadata3 != null ? metadata3.getStatus() : null;
            ec00.h.c metadata4 = hVar.getMetadata();
            b40Var.setMetadata(new i2l(created, updated, metadata4 != null ? metadata4.getTimezone() : null, status, null, 16, null));
            b40Var.setPresentationType(hVar.getPresentationType());
            b40Var.setName(hVar.getName());
            b40Var.setDescription(hVar.getDescription());
            b40Var.setDescriptionSource(hVar.getDescriptionSource());
            b40Var.setSlug(hVar.getSlug());
            ec00.h.b location = hVar.getLocation();
            b40Var.setLocation(location != null ? b(location) : null);
            ec00.h.a bounds = hVar.getBounds();
            if (bounds != null) {
                ej3Var = new ej3();
                Double latitudeTopLeft = bounds.getLatitudeTopLeft();
                ej3Var.setTopLeftLatitude(latitudeTopLeft != null ? latitudeTopLeft.doubleValue() : 0.0d);
                Double longitudeTopLeft = bounds.getLongitudeTopLeft();
                ej3Var.setTopLeftLongitude(longitudeTopLeft != null ? longitudeTopLeft.doubleValue() : 0.0d);
                Double latitudeBottomRight = bounds.getLatitudeBottomRight();
                ej3Var.setBottomRightLatitude(latitudeBottomRight != null ? latitudeBottomRight.doubleValue() : 0.0d);
                Double longitudeBottomRight = bounds.getLongitudeBottomRight();
                ej3Var.setBottomRightLongitude(longitudeBottomRight != null ? longitudeBottomRight.doubleValue() : 0.0d);
            } else {
                ej3Var = null;
            }
            b40Var.setBounds(ej3Var);
            t620 user = hVar.getUser();
            b40Var.setUser(user != null ? f(user) : null);
            List routes = hVar.getRoutes();
            if (routes != null) {
                List<ec00.h.d> list = routes;
                ArrayList arrayList3 = new ArrayList(jz4.q(10, list));
                for (ec00.h.d dVar : list) {
                    ?? xwtVar = new xwt();
                    if (dVar == null || (id = dVar.getId()) == null) {
                        throw new IllegalStateException("Route must have an ID");
                    }
                    xwtVar.setRemoteId(id.longValue());
                    Integer canonicalTrailId = dVar.getCanonicalTrailId();
                    xwtVar.setTrailRemoteId(canonicalTrailId != null ? canonicalTrailId.intValue() : 0L);
                    xwtVar.setName(dVar.getName());
                    xwtVar.setDescription(dVar.getDescription());
                    Integer rating = dVar.getRating();
                    xwtVar.setRating(rating != null ? rating.intValue() : 0);
                    ec00.h.d.b lineGeoStats2 = dVar.getLineGeoStats();
                    xwtVar.setLineGeoStats(lineGeoStats2 != null ? d(lineGeoStats2) : null);
                    List<ec00.h.d.c> lineSegments = dVar.getLineSegments();
                    if (lineSegments != null) {
                        arrayList2 = new ArrayList();
                        for (ec00.h.d.c cVar : lineSegments) {
                            bci bciVar = new bci();
                            bciVar.setSequenceNum((cVar == null || (sequenceNum = cVar.getSequenceNum()) == null) ? 0L : sequenceNum.longValue());
                            bciVar.setPolyline((cVar == null || (polyline = cVar.getPolyline()) == null) ? null : new vtq(null, polyline.getPointsData(), polyline.getIndexedElevationData(), null, 1, null));
                            bciVar.setLineGeoStats((cVar == null || (lineGeoStats = cVar.getLineGeoStats()) == null) ? null : c(lineGeoStats));
                            arrayList2.add(bciVar);
                        }
                    } else {
                        arrayList2 = y9a.b;
                    }
                    xwtVar.setLineSegments(arrayList2);
                    arrayList3.add(xwtVar);
                }
                arrayList = new ArrayList(arrayList3);
            } else {
                arrayList = new ArrayList();
            }
            b40Var.setRoutes(arrayList);
            ec00.h.e summaryStats = hVar.getSummaryStats();
            b40Var.setMapSummaryStats(summaryStats != null ? e(summaryStats) : null);
            Integer canonicalTrailId2 = hVar.getCanonicalTrailId();
            b40Var.setTrailId(canonicalTrailId2 != null ? canonicalTrailId2.intValue() : 0L);
            if (!b40Var.getRoutes().isEmpty()) {
                b40Var.setDetailLevel(100);
            }
            return b40Var;
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public static final k8j b(ec00.h.b bVar) {
        k8j k8jVar = new k8j();
        Double latitude = bVar.getLatitude();
        if (latitude == null) {
            k530.f("Latitude for default map is a required field");
            return null;
        }
        k8jVar.setLat(latitude.doubleValue());
        Double longitude = bVar.getLongitude();
        if (longitude == null) {
            k530.f("Longitude for default map is a required field");
            return null;
        }
        k8jVar.setLng(longitude.doubleValue());
        k8jVar.setCity(bVar.getCity());
        k8jVar.setRegion(bVar.getRegion());
        k8jVar.setCountry(bVar.getCom.appsflyer.AdRevenueScheme.COUNTRY java.lang.String());
        k8jVar.setPostalCode(bVar.getPostalCode());
        return k8jVar;
    }

    public static final x9i c(ec00.h.d.c.a aVar) {
        x9i x9iVar = new x9i();
        Double distanceTotal = aVar.getDistanceTotal();
        x9iVar.setDistanceTotal(distanceTotal != null ? distanceTotal.doubleValue() : 0.0d);
        Double elevationGain = aVar.getElevationGain();
        x9iVar.setElevationGain(elevationGain != null ? (long) elevationGain.doubleValue() : 0L);
        Double elevationLoss = aVar.getElevationLoss();
        x9iVar.setElevationLoss(elevationLoss != null ? (long) elevationLoss.doubleValue() : 0L);
        Double elevationMin = aVar.getElevationMin();
        x9iVar.setElevationMin(elevationMin != null ? (long) elevationMin.doubleValue() : 0L);
        Double elevationMax = aVar.getElevationMax();
        x9iVar.setElevationMax(elevationMax != null ? (long) elevationMax.doubleValue() : 0L);
        Double elevationStart = aVar.getElevationStart();
        x9iVar.setElevationStart(elevationStart != null ? (long) elevationStart.doubleValue() : 0L);
        Double elevationEnd = aVar.getElevationEnd();
        x9iVar.setElevationEnd(elevationEnd != null ? (long) elevationEnd.doubleValue() : 0L);
        return x9iVar;
    }

    public static final x9i d(ec00.h.d.b bVar) {
        x9i x9iVar = new x9i();
        Double distanceTotal = bVar.getDistanceTotal();
        x9iVar.setDistanceTotal(distanceTotal != null ? distanceTotal.doubleValue() : 0.0d);
        Double elevationGain = bVar.getElevationGain();
        x9iVar.setElevationGain(elevationGain != null ? (long) elevationGain.doubleValue() : 0L);
        Double elevationLoss = bVar.getElevationLoss();
        x9iVar.setElevationLoss(elevationLoss != null ? (long) elevationLoss.doubleValue() : 0L);
        Double elevationMin = bVar.getElevationMin();
        x9iVar.setElevationMin(elevationMin != null ? (long) elevationMin.doubleValue() : 0L);
        Double elevationMax = bVar.getElevationMax();
        x9iVar.setElevationMax(elevationMax != null ? (long) elevationMax.doubleValue() : 0L);
        Double elevationStart = bVar.getElevationStart();
        x9iVar.setElevationStart(elevationStart != null ? (long) elevationStart.doubleValue() : 0L);
        Double elevationEnd = bVar.getElevationEnd();
        x9iVar.setElevationEnd(elevationEnd != null ? (long) elevationEnd.doubleValue() : 0L);
        return x9iVar;
    }

    public static final cck e(ec00.h.e eVar) {
        Double calories = eVar.getCalories();
        Double dValueOf = Double.valueOf(calories != null ? calories.doubleValue() : 0.0d);
        Long timeTotal = eVar.getTimeTotal();
        Long lValueOf = Long.valueOf(timeTotal != null ? timeTotal.longValue() : 0L);
        Long timeMoving = eVar.getTimeMoving();
        Long lValueOf2 = Long.valueOf(timeMoving != null ? timeMoving.longValue() : 0L);
        Double paceAverage = eVar.getPaceAverage();
        Double dValueOf2 = Double.valueOf(paceAverage != null ? paceAverage.doubleValue() : 0.0d);
        Double speedAverage = eVar.getSpeedAverage();
        Double dValueOf3 = Double.valueOf(speedAverage != null ? speedAverage.doubleValue() : 0.0d);
        Double distanceTotal = eVar.getDistanceTotal();
        Double dValueOf4 = Double.valueOf(distanceTotal != null ? distanceTotal.doubleValue() : 0.0d);
        Long duration = eVar.getDuration();
        Long lValueOf3 = Long.valueOf(duration != null ? duration.longValue() : 0L);
        Double elevationGain = eVar.getElevationGain();
        Double dValueOf5 = Double.valueOf(elevationGain != null ? elevationGain.doubleValue() : 0.0d);
        double dDoubleValue = 0.0d;
        Double dValueOf6 = Double.valueOf(0.0d);
        Double elevationLoss = eVar.getElevationLoss();
        if (elevationLoss != null) {
            dDoubleValue = elevationLoss.doubleValue();
        }
        return new cck(dValueOf, lValueOf, lValueOf2, dValueOf2, dValueOf3, dValueOf4, lValueOf3, dValueOf5, dValueOf6, Double.valueOf(dDoubleValue));
    }

    public static final wq10 f(t620 t620Var) {
        wq10 wq10Var = new wq10();
        Long id = t620Var.getId();
        if (id == null) {
            k530.f("User ID required");
            return null;
        }
        wq10Var.setRemoteId(id.longValue());
        String username = t620Var.getUsername();
        if (username == null) {
            username = "";
        }
        wq10Var.setUsername(username);
        String firstName = t620Var.getFirstName();
        if (firstName == null) {
            firstName = "";
        }
        wq10Var.setFirstName(firstName);
        String lastName = t620Var.getLastName();
        wq10Var.setLastName(lastName != null ? lastName : "");
        Boolean pro = t620Var.getPro();
        wq10Var.setPro(pro != null ? pro.booleanValue() : false);
        return wq10Var;
    }
}
