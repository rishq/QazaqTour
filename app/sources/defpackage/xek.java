package defpackage;

import android.content.ContentValues;
import com.alltrails.alltrails.apiclient.IAllTrailsMapCreationService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class xek implements uin {
    public final /* synthetic */ long b;
    public final /* synthetic */ sfk c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ xek(long j, sfk sfkVar, boolean z, boolean z2) {
        this.b = j;
        this.c = sfkVar;
        this.d = z;
        this.e = z2;
    }

    @Override // defpackage.uin
    public final void f(ihn ihnVar) {
        b40 b40Var;
        qgn qgnVarCreateMap;
        long j = this.b;
        String str = "MapWorker";
        hvp hvpVar = new hvp("MapWorker", d6e.i(j, "createMapToServer "));
        sfk sfkVar = this.c;
        s5k s5kVar = sfkVar.z;
        s5kVar.a(hvpVar, j);
        Object obj = null;
        b40 b40Var2 = (b40) sfkVar.c0(j).e(null);
        hvpVar.e("dataUid: " + b40Var2.getDataUid() + ", data_uid: " + b40Var2.getData_uid());
        long j2 = 0;
        if (b40Var2.getRemoteId() != 0) {
            s5kVar.c(hvpVar, j);
            hvpVar.b("Map has remote id - " + b40Var2.getRemoteId());
            s5kVar.c(hvpVar, j);
            ihnVar.c(b40Var2);
            ihnVar.a();
            return;
        }
        hvp hvpVar2 = new hvp("MapWorker", d6e.i(b40Var2.getLocalId(), "generatePolylinesForMapIfNeeded: Map local id "));
        Iterator<abz> it = b40Var2.getTracks().iterator();
        boolean z = false;
        while (it.hasNext()) {
            abz next = it.next();
            long j3 = j2;
            hvpVar2.e("Track: " + next.getLocalId());
            if (next.getLineTimedSegments() == null) {
                hvpVar2.e("Track has no linetimedsegments");
            } else {
                Iterator<lci> it2 = next.getLineTimedSegments().iterator();
                while (it2.hasNext()) {
                    lci next2 = it2.next();
                    it = it;
                    it2 = it2;
                    hvpVar2.e("Segment: " + next2.getLocalId());
                    if (next2.getPolyline() != null) {
                        hvpVar2.e("Polyline already exists");
                        it = it;
                        it2 = it2;
                    } else {
                        ArrayList trackPointLocationsByTrackAndSegmentIds = ((v78) sfkVar.s).getTrackPointLocationsByTrackAndSegmentIds(next.getLocalId(), next2.getLocalId());
                        if (trackPointLocationsByTrackAndSegmentIds.isEmpty()) {
                            hvpVar2.e("No track point locations for line segment " + next2.getLocalId());
                        } else {
                            tfj.b(sfkVar.F, str, fbu.f(trackPointLocationsByTrackAndSegmentIds.size(), "TPL Retrieved: "), null, 12);
                            double[][] pointArray = nbz.toPointArray(trackPointLocationsByTrackAndSegmentIds);
                            fg9 fg9Var = fg9.LATITUDE;
                            fg9 fg9Var2 = fg9.LONGITUDE;
                            fg9 fg9Var3 = fg9.ELEVATION;
                            fg9 fg9Var4 = fg9.TIMESTAMP;
                            fg9 fg9Var5 = fg9.HACCURACY;
                            List listJ = iz4.j(fg9Var, fg9Var2, fg9Var3, fg9Var4, fg9Var5, fg9Var5);
                            Double dValueOf = Double.valueOf(100000.0d);
                            cuq cuqVar = new cuq(pointArray, new guq(listJ, iz4.j(dValueOf, dValueOf, dValueOf, Double.valueOf(100.0d), dValueOf, dValueOf)));
                            hvpVar2.e("data generated - " + pointArray.length);
                            vtq vtqVar = new vtq(null, null, null, vzd.m(cuqVar), 7, null);
                            hvpVar2.e("data encoded - " + vtqVar);
                            next2.setPolyline(vtqVar);
                            hvpVar2.e("Segment Data: " + pointArray.length + " locations");
                            yuf yufVar = sfkVar.G;
                            yufVar.getClass();
                            ruq ruqVarS = e9j.S(vtqVar, b40Var2);
                            v78 v78Var = (v78) ((le10) yufVar.c);
                            long jG = v78Var.t.G(ruqVarS);
                            String str2 = ruqVarS.d;
                            String str3 = str;
                            hvpVar2.e("Polyline inserted - " + jG + " - " + (str2 != null ? Integer.valueOf(str2.length()) : null));
                            long localId = next2.getLocalId();
                            long remoteId = next2.getRemoteId();
                            b40Var2.getLocalId();
                            long sequenceNum = next2.getSequenceNum();
                            rz1 rz1Var = v78Var.s;
                            rz1Var.getClass();
                            ContentValues contentValues = new ContentValues();
                            if (remoteId > j3) {
                                contentValues.put("remote_id", Long.valueOf(remoteId));
                            }
                            if (jG > j3) {
                                contentValues.put("polyline_id", Long.valueOf(jG));
                            }
                            contentValues.put("sequence_num", Long.valueOf(sequenceNum));
                            contentValues.put("is_free_draw", Boolean.FALSE);
                            int iY = contentValues.size() <= 0 ? 0 : rz1Var.b.y("line_segments", 4, contentValues, "_id = ?", new String[]{String.valueOf(localId)});
                            me10 me10Var = new me10(localId, remoteId, b40Var2.getLocalId(), sequenceNum);
                            if (iY > 0) {
                                hvpVar2.e("SKIPPING - Cleaning up track point locations for segment " + localId);
                            } else {
                                hvpVar2.e("LineSegment could not be updated - not cleaning up track point locations - " + me10Var);
                                r01.d(s39.z("LineSegment_Update_Failed"), null);
                            }
                            str = str3;
                        }
                        z = true;
                    }
                }
            }
            j2 = j3;
            obj = null;
        }
        Object obj2 = obj;
        hvpVar2.b(String.valueOf(z));
        if (z) {
            hvpVar.e("Reloading local map");
            b40Var = (b40) sfkVar.c0(j).e(obj2);
        } else {
            b40Var = b40Var2;
        }
        Iterator<T> it3 = b40Var.getWaypoints().iterator();
        while (it3.hasNext()) {
            sfk.j0(((zq20) it3.next()).getLocation());
        }
        Iterator<T> it4 = b40Var.getMapPhotos().iterator();
        while (it4.hasNext()) {
            sfk.j0(((a8k) it4.next()).getLocation());
        }
        hvpVar.e("Polylines generated");
        IAllTrailsMapCreationService.MapCreationEnvelope mapCreationEnvelope = new IAllTrailsMapCreationService.MapCreationEnvelope();
        Long l = (Long) gn1.U(h.b, new lfk(sfkVar, b40Var, null, (byte) 1));
        mapCreationEnvelope.data_uid = b40Var.getDataUid();
        mapCreationEnvelope.map = b40Var;
        if (l != null) {
            mapCreationEnvelope.lifeline_session_id = Long.valueOf(l.longValue());
        }
        List<abz> tracks = mapCreationEnvelope.map.getTracks();
        if (!(tracks instanceof Collection) || !tracks.isEmpty()) {
            Iterator<T> it5 = tracks.iterator();
            loop4: while (it5.hasNext()) {
                List<lci> lineTimedSegments = ((abz) it5.next()).getLineTimedSegments();
                if (lineTimedSegments != null) {
                    List<lci> list = lineTimedSegments;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator<T> it6 = list.iterator();
                        while (it6.hasNext()) {
                            vtq polyline = ((lci) it6.next()).getPolyline();
                            String ndimensionalData = polyline != null ? polyline.getNdimensionalData() : null;
                            if (ndimensionalData == null || ndimensionalData.length() == 0) {
                                hvpVar.e("Map creation envelope: " + mapCreationEnvelope.map);
                                tfj.h(sfkVar.F, "MapWorker", "Attempting map creation with blank polyline", new Exception() { // from class: com.alltrails.alltrails.worker.map.MapWorker$RecordingEmptyException
                                }, null, null, 24);
                                r01.d(s39.z("Recording_Empty_Error"), null);
                                break loop4;
                            }
                        }
                    }
                }
            }
        }
        boolean z2 = this.d;
        boolean z3 = this.e;
        if (z2) {
            qgnVarCreateMap = oo3.S(h.b, new a47(b40Var, l, z3, sfkVar, (Continuation) null)).m();
        } else {
            IAllTrailsMapCreationService iAllTrailsMapCreationService = sfkVar.v;
            qgnVarCreateMap = z3 ? iAllTrailsMapCreationService.createMap(mapCreationEnvelope, syx.a) : iAllTrailsMapCreationService.createMap(mapCreationEnvelope);
        }
        qgnVarCreateMap.E(tvu.b).w(tvu.c).b(new vnh(new moi(new dfk(sfkVar, ihnVar, hvpVar, j, b40Var2, b40Var), (byte) 17), new moi(new rg3((Object) sfkVar, (Object) ihnVar, (Object) hvpVar, j, (byte) 5), (byte) 18), cn1.e));
    }
}
