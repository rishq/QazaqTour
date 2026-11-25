package com.alltrails.alltrails.track.util;

import android.location.Location;
import defpackage.abz;
import defpackage.b40;
import defpackage.cuq;
import defpackage.fg9;
import defpackage.guq;
import defpackage.iz4;
import defpackage.k8j;
import defpackage.l3j;
import defpackage.lbz;
import defpackage.lci;
import defpackage.oz4;
import defpackage.vtq;
import defpackage.y9a;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0019B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0014\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0018\u0010\u0013¨\u0006\u001a"}, d2 = {"Lcom/alltrails/alltrails/track/util/MapTrackUtil;", "", "<init>", "()V", "Lcom/alltrails/alltrails/track/util/MapTrackUtil$DataManager;", "dataManager", "Lb40;", b40.PRESENTATION_TYPE_MAP, "", "Llbz;", "getAllPointsForFirstTrack", "(Lcom/alltrails/alltrails/track/util/MapTrackUtil$DataManager;Lb40;)Ljava/util/List;", "Llci;", "lineSeg", "Labz;", "track", "loadPolylineData", "(Llci;Labz;)Ljava/util/List;", "getFirstTrackInMap", "(Lb40;)Labz;", "dm", "Landroid/location/Location;", "getFirstPointLocation", "(Lcom/alltrails/alltrails/track/util/MapTrackUtil$DataManager;Lb40;)Landroid/location/Location;", "getLastTrackInMap", "DataManager", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MapTrackUtil {
    public static final int $stable = 0;
    public static final MapTrackUtil INSTANCE = new MapTrackUtil();

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes.dex */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J%\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lcom/alltrails/alltrails/track/util/MapTrackUtil$DataManager;", "", "", "localId", "localId1", "Ljava/util/ArrayList;", "Llbz;", "getTrackPointLocationsByTrackAndSegmentIds", "(JJ)Ljava/util/ArrayList;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public interface DataManager {
        ArrayList<lbz> getTrackPointLocationsByTrackAndSegmentIds(long localId, long localId1);
    }

    private MapTrackUtil() {
    }

    private final List<lbz> getAllPointsForFirstTrack(DataManager dataManager, b40 map) {
        abz firstTrackInMap = getFirstTrackInMap(map);
        if (firstTrackInMap == null || firstTrackInMap.getLineTimedSegments() == null) {
            return y9a.b;
        }
        List<lci> lineTimedSegments = firstTrackInMap.getLineTimedSegments();
        lineTimedSegments.getClass();
        ArrayList arrayList = new ArrayList();
        for (lci lciVar : lineTimedSegments) {
            List<lbz> trackPointLocationsByTrackAndSegmentIds = dataManager.getTrackPointLocationsByTrackAndSegmentIds(firstTrackInMap.getLocalId(), lciVar.getLocalId());
            if (trackPointLocationsByTrackAndSegmentIds.isEmpty()) {
                trackPointLocationsByTrackAndSegmentIds = null;
            }
            if (trackPointLocationsByTrackAndSegmentIds == null) {
                trackPointLocationsByTrackAndSegmentIds = INSTANCE.loadPolylineData(lciVar, firstTrackInMap);
            }
            oz4.w(arrayList, trackPointLocationsByTrackAndSegmentIds);
        }
        return arrayList;
    }

    private final List<lbz> loadPolylineData(lci lineSeg, abz track) {
        String pointsData;
        vtq polyline = lineSeg.getPolyline();
        if (polyline == null || (pointsData = polyline.getPointsData()) == null) {
            return y9a.b;
        }
        fg9 fg9Var = fg9.LATITUDE;
        fg9 fg9Var2 = fg9.LONGITUDE;
        List listJ = iz4.j(fg9Var, fg9Var2);
        Double dValueOf = Double.valueOf(100000.0d);
        cuq cuqVarD = l3j.D(pointsData, new guq(listJ, iz4.j(dValueOf, dValueOf)));
        guq guqVar = cuqVarD.b;
        int iA = guqVar.a(fg9Var);
        int iA2 = guqVar.a(fg9Var2);
        double[][] dArr = cuqVarD.a;
        ArrayList arrayList = new ArrayList(dArr.length);
        int i = 0;
        for (double[] dArr2 : dArr) {
            arrayList.add(new lbz(dArr2[iA], dArr2[iA2]));
        }
        long timeTotal = (arrayList.size() <= 1 || track.getLineTimedGeoStats() == null) ? 0L : track.getLineTimedGeoStats().getTimeTotal() / ((long) (arrayList.size() - 1));
        for (Object obj : arrayList) {
            int i2 = i + 1;
            if (i < 0) {
                iz4.p();
                throw null;
            }
            ((lbz) obj).setTime(((long) i) * timeTotal);
            i = i2;
        }
        return arrayList;
    }

    public final Location getFirstPointLocation(DataManager dm, b40 map) {
        k8j location;
        dm.getClass();
        if (map != null && (location = map.getLocation()) != null) {
            Location location2 = new Location(k8j.class.getName());
            location2.setLatitude(location.getLat());
            location2.setLongitude(location.getLng());
            return location2;
        }
        lbz lbzVar = (lbz) CollectionsKt.firstOrNull(getAllPointsForFirstTrack(dm, map));
        if (lbzVar == null) {
            return null;
        }
        Location location3 = new Location(ServerSentEventKt.SPACE);
        lbzVar.setLatitude(lbzVar.getLatitude());
        lbzVar.setLongitude(lbzVar.getLongitude());
        return location3;
    }

    public final abz getFirstTrackInMap(b40 map) {
        List<abz> tracks;
        if (map == null || (tracks = map.getTracks()) == null || !(!tracks.isEmpty())) {
            return null;
        }
        return (abz) CollectionsKt.U(map.getTracks());
    }

    public final abz getLastTrackInMap(b40 map) {
        List<abz> tracks;
        if (map == null || (tracks = map.getTracks()) == null || !(!tracks.isEmpty())) {
            return null;
        }
        return (abz) CollectionsKt.d0(map.getTracks());
    }
}
