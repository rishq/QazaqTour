package defpackage;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import ch.qos.logback.core.CoreConstants;
import com.alltrails.alltrails.db.MetadataUpdater$DataManager;
import com.alltrails.alltrails.track.util.MapTrackUtil;
import com.alltrails.infra.db.BaseStartStop;
import com.alltrails.infra.db.database.user.UserDatabase;
import com.google.gson.Gson;
import com.mapbox.common.MapboxServices;
import io.ktor.http.LinkHeader;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class v78 extends BaseStartStop implements we, c30, n92, pa2, lgz, kgz, gm2, q43, z63, mj4, by6, fv8, e3t, vng, xu7, pz9, moe, xhf, qhg, b5i, nqh, cpi, zzi, MapTrackUtil.DataManager, MetadataUpdater$DataManager, edm, p0c, su6, xco, c7s, h9s, trt, xhu, xdz, ffz, tlz, wd00, be00, f6i, p120, rd00, le10, tv8, dgk, ole {
    public final sd00 A;
    public final Gson B;
    public final vlf C;
    public final rd8 D;
    public final l3t E;
    public final eor F;
    public final eor G;
    public long H;
    public HashMap I;
    public final s78 b = new s78(this);
    public final Context c;
    public final UserDatabase d;
    public q0e e;
    public rz1 f;
    public jgz g;
    public rz1 h;
    public rz1 i;
    public rz1 j;
    public rz1 k;
    public rz1 l;
    public ly10 m;
    public rz1 n;
    public rz1 o;
    public muj p;
    public rz1 q;
    public rz1 r;
    public rz1 s;
    public rz1 t;
    public rz1 u;
    public rz1 v;
    public rz1 w;
    public rz1 x;
    public rz1 y;
    public rz1 z;

    public v78(Context context, UserDatabase userDatabase, Gson gson, vlf vlfVar, rd8 rd8Var, l3t l3tVar, o28 o28Var, o28 o28Var2) {
        sl5 sl5VarA = fp1.a();
        daz dazVar = eaz.V0;
        HashSet hashSetQ = rzi.Q(egc.y, s2l.u);
        dazVar.getClass();
        caz cazVarA = daz.a("DataManager", hashSetQ);
        laz lazVarF = sl5VarA.f(cazVarA);
        lazVarF.b("DataManager init started");
        this.c = context;
        this.d = userDatabase;
        userDatabase.getClass();
        userDatabase.Q();
        userDatabase.P();
        this.H = 0L;
        this.B = gson;
        this.C = vlfVar;
        this.D = rd8Var;
        this.E = l3tVar;
        this.F = o28Var;
        this.G = o28Var2;
        pi9 pi9Var = pi9.a;
        this.A = new sd00(this, userDatabase, yn8.b, awu.c);
        lazVarF.b("DataManager init ended");
        lazVarF.h("start()", new z64(this, (byte) 23));
        sl5VarA.c(cazVarA);
        sl5VarA.d(m7a.a);
    }

    public final wq10 A(long j) {
        ca20 ca20VarV = this.x.v(j);
        if (ca20VarV == null) {
            return null;
        }
        return z(ca20VarV, false);
    }

    public final ArrayList B() {
        rz1 rz1Var = this.u;
        rz1Var.getClass();
        ArrayList<n5k> arrayList = new ArrayList();
        osx osxVar = new osx("map_markers");
        osxVar.b = rz1.i;
        String[] strArr = {zq20.MAP_MARKER_TYPE};
        osxVar.c = "type = ? AND isMarkedForDeletion <> 0";
        osxVar.d = strArr;
        Cursor cursorO = rz1Var.b.o(osxVar.a());
        if (cursorO.moveToFirst()) {
            do {
                arrayList.add(rz1.f(cursorO));
            } while (cursorO.moveToNext());
        }
        if (!cursorO.isClosed()) {
            cursorO.close();
        }
        ArrayList arrayList2 = new ArrayList();
        for (n5k n5kVar : arrayList) {
            zq20 zq20VarR = c88.r(n5kVar);
            if (zq20VarR != null) {
                zq20VarR.setLocation(c88.d(this.k.o(n5kVar.f)));
                arrayList2.add(zq20VarR);
            }
        }
        return arrayList2;
    }

    public final ArrayList C() {
        rz1 rz1Var = this.u;
        rz1Var.getClass();
        ArrayList<n5k> arrayList = new ArrayList();
        osx osxVar = new osx("map_markers");
        osxVar.b = rz1.i;
        String[] strArr = {zq20.MAP_MARKER_TYPE};
        osxVar.c = "type = ? AND isMarkedForSync = 1";
        osxVar.d = strArr;
        Cursor cursorO = rz1Var.b.o(osxVar.a());
        if (cursorO.moveToFirst()) {
            do {
                arrayList.add(rz1.f(cursorO));
            } while (cursorO.moveToNext());
        }
        if (!cursorO.isClosed()) {
            cursorO.close();
        }
        ArrayList arrayList2 = new ArrayList();
        for (n5k n5kVar : arrayList) {
            zq20 zq20VarR = c88.r(n5kVar);
            if (zq20VarR != null) {
                zq20VarR.setLocation(c88.d(this.k.o(n5kVar.f)));
                arrayList2.add(zq20VarR);
            }
        }
        return arrayList2;
    }

    public final long D(b40 b40Var) {
        y.a("DataManager", "DataManager insertMap name:" + b40Var.getName());
        this.e.a();
        try {
            long jI = I(b40Var);
            this.e.w();
            return jI;
        } finally {
            this.e.f();
        }
    }

    public final void E(b40 b40Var) {
        long localId;
        n5k n5kVar;
        adi adiVar;
        gci gciVar;
        igz igzVarF;
        List<abz> tracks = b40Var.getTracks();
        if (tracks != null) {
            for (abz abzVar : tracks) {
                adi adiVarH = c88.h(abzVar, b40Var);
                adiVarH.c = b40Var.getLocalId();
                if (abzVar.getLineTimedGeoStats() != null) {
                    long jA = this.r.A(c88.n(abzVar.getLineTimedGeoStats(), b40Var));
                    if (abzVar.getActivity() != null && (igzVarF = this.g.f(ggz.ACTIVITY, abzVar.getActivity().getUid())) != null) {
                        adiVarH.k = igzVarF.a;
                    }
                    adiVarH.j = jA;
                }
                long jC = this.q.C(adiVarH);
                List<lci> lineTimedSegments = abzVar.getLineTimedSegments();
                if (lineTimedSegments != null) {
                    for (lci lciVar : lineTimedSegments) {
                        gci gciVarB = c88.b(lciVar, b40Var);
                        gciVarB.d = jC;
                        if (lciVar.getLineTimedGeoStats() != null) {
                            gciVarB.g = this.r.A(c88.n(lciVar.getLineTimedGeoStats(), b40Var));
                        }
                        if (lciVar.getPolyline() != null) {
                            gciVarB.h = this.t.G(e9j.S(lciVar.getPolyline(), b40Var));
                        }
                        gciVarB.a = this.s.B(gciVarB);
                        if (lciVar.getTrackPointLocationList() != null && !lciVar.getTrackPointLocationList().isEmpty()) {
                            Locale locale = Locale.US;
                            int size = lciVar.getTrackPointLocationList().size();
                            long localId2 = b40Var.getLocalId();
                            long j = gciVarB.a;
                            StringBuilder sb = new StringBuilder("Updating ");
                            sb.append(size);
                            sb.append(" TPLs for Map ");
                            sb.append(localId2);
                            u.B(jC, " to Track ", " LineSegment ", sb);
                            sb.append(j);
                            y.e("DataManager", sb.toString());
                            for (lbz lbzVar : lciVar.getTrackPointLocationList()) {
                                lbzVar.setSegmentLocalId(gciVarB.a);
                                lbzVar.setTrackLocalId(jC);
                                long id = lbzVar.getId();
                                rz1 rz1Var = this.w;
                                if (id > 0) {
                                    rz1Var.getClass();
                                    ContentValues contentValues = new ContentValues();
                                    contentValues.put("segment_id", Long.valueOf(lbzVar.getSegmentLocalId()));
                                    contentValues.put("track_id", Long.valueOf(lbzVar.getTrackLocalId()));
                                    contentValues.put("map_id", Long.valueOf(lbzVar.getMapId()));
                                    contentValues.put("lat", Integer.valueOf((int) (lbzVar.getLatitude() * 1000000.0d)));
                                    contentValues.put("lng", Integer.valueOf((int) (lbzVar.getLongitude() * 1000000.0d)));
                                    contentValues.put(RtspHeaders.Values.TIME, Long.valueOf(lbzVar.getTime()));
                                    contentValues.put("systemtime", Long.valueOf(lbzVar.getSystemTime()));
                                    contentValues.put("elevation", Double.valueOf(lbzVar.getAltitude()));
                                    contentValues.put("accuracy", Float.valueOf(lbzVar.getAccuracy()));
                                    contentValues.put("speed", Float.valueOf(lbzVar.getSpeed()));
                                    contentValues.put("bearing", Float.valueOf(lbzVar.getBearing()));
                                    rz1Var.b.y("trackpoints", 4, contentValues, "_id = ?", new String[]{String.valueOf(lbzVar.getId())});
                                } else {
                                    rz1Var.I(lbzVar);
                                }
                            }
                        }
                    }
                }
            }
        }
        List<xwt> routes = b40Var.getRoutes();
        if (routes != null) {
            for (xwt xwtVar : routes) {
                if (xwtVar != null) {
                    adiVar = new adi();
                    adiVar.a = xwtVar.getLocalId();
                    adiVar.b = xwtVar.getRemoteId();
                    adiVar.d = xwt.TYPE;
                    adiVar.e = xwtVar.getName();
                    adiVar.f = xwtVar.getDescription();
                    adiVar.c = b40Var.getLocalId();
                    adiVar.m = xwtVar.getSequenceNum();
                    adiVar.o = xwtVar.isLinkedToNextSegment();
                    adiVar.l = xwtVar.getTrailRemoteId();
                    if (xwtVar.getLineDisplayProperty() == null || TextUtils.isEmpty(xwtVar.getLineDisplayProperty().getColor())) {
                        adiVar.n = null;
                    } else {
                        adiVar.n = xwtVar.getLineDisplayProperty().getColor();
                    }
                } else {
                    adiVar = null;
                }
                adiVar.c = b40Var.getLocalId();
                if (xwtVar.getLineGeoStats() != null) {
                    adiVar.j = this.r.A(c88.m(xwtVar.getLineGeoStats(), b40Var));
                }
                long jC2 = this.q.C(adiVar);
                List<bci> lineSegments = xwtVar.getLineSegments();
                if (lineSegments != null) {
                    LinkedList linkedList = new LinkedList();
                    for (bci bciVar : lineSegments) {
                        if (bciVar != null) {
                            gciVar = new gci();
                            gciVar.a = bciVar.getLocalId();
                            gciVar.b = bciVar.getRemoteId();
                            gciVar.c = b40Var.getLocalId();
                            gciVar.i = bciVar.getSequenceNum();
                            gciVar.j = bciVar.getIsFreeDrawSegment();
                        } else {
                            gciVar = null;
                        }
                        gciVar.d = jC2;
                        if (bciVar.getLineGeoStats() != null) {
                            gciVar.g = this.r.A(c88.m(bciVar.getLineGeoStats(), b40Var));
                        }
                        if (bciVar.getPolyline() != null) {
                            gciVar.h = this.t.G(e9j.S(bciVar.getPolyline(), b40Var));
                        }
                        linkedList.add(gciVar);
                    }
                    rz1 rz1Var2 = this.s;
                    q0e q0eVar = rz1Var2.b;
                    try {
                        q0eVar.b();
                        Iterator it = linkedList.iterator();
                        while (it.hasNext()) {
                            rz1Var2.B((gci) it.next());
                        }
                        q0eVar.w();
                        q0eVar.f();
                    } catch (Throwable th) {
                        q0eVar.f();
                        throw th;
                    }
                }
            }
        }
        List<zq20> waypoints = b40Var.getWaypoints();
        if (waypoints != null) {
            for (zq20 zq20Var : waypoints) {
                zq20Var.setMapLocalId(b40Var.getLocalId());
                n5k n5kVarL = c88.l(zq20Var);
                n5kVarL.h = b40Var.getLocalId();
                k8j location = zq20Var.getLocation();
                if (location != null) {
                    ubj ubjVarC = c88.c(location);
                    ubjVarC.n = b40Var.getLocalId();
                    n5kVarL.f = this.k.D(ubjVarC);
                }
                this.u.E(n5kVarL, true);
            }
        }
        List<onh> labels = b40Var.getLabels();
        byte b = 0;
        if (labels != null) {
            LinkedList linkedList2 = new LinkedList();
            for (onh onhVar : labels) {
                if (onhVar != null) {
                    n5kVar = new n5k();
                    n5kVar.b = onhVar.getRemoteId();
                    n5kVar.a = onhVar.getLocalId();
                    n5kVar.c = onhVar.getName();
                    n5kVar.d = onhVar.getDescription();
                    n5kVar.e = onh.MAP_MARKER_TYPE;
                    n5kVar.h = b40Var.getLocalId();
                } else {
                    n5kVar = null;
                }
                n5kVar.h = b40Var.getLocalId();
                k8j location2 = onhVar.getLocation();
                if (location2 != null) {
                    ubj ubjVarC2 = c88.c(location2);
                    ubjVarC2.n = b40Var.getLocalId();
                    n5kVar.f = this.k.D(ubjVarC2);
                }
                linkedList2.add(n5kVar);
            }
            rz1 rz1Var3 = this.u;
            q0e q0eVar2 = rz1Var3.b;
            try {
                q0eVar2.b();
                Iterator it2 = linkedList2.iterator();
                while (it2.hasNext()) {
                    rz1Var3.E((n5k) it2.next(), false);
                }
                q0eVar2.w();
                q0eVar2.f();
            } catch (Throwable th2) {
                q0eVar2.f();
                throw th2;
            }
        }
        List<a8k> mapPhotos = b40Var.getMapPhotos();
        if (mapPhotos != null) {
            for (a8k a8kVar : mapPhotos) {
                if (b40Var.getUser() == null) {
                    y.c("DataManager", "photo with remote id " + a8kVar.getMapRemoteId() + " does not have a user while processing", true);
                    localId = 0L;
                } else {
                    localId = b40Var.getUser().getLocalId();
                }
                H(b40Var.getLocalId(), a8kVar, localId);
            }
        }
        List<nz1> areas = b40Var.getAreas();
        if (areas != null) {
            for (nz1 nz1Var : areas) {
                c42 c42VarA = c88.a(nz1Var);
                c42VarA.e = 0;
                c42VarA.l = b40Var.getLocalId();
                k8j location3 = nz1Var.getLocation();
                if (location3 != null) {
                    c42VarA.f = this.k.D(c88.c(location3));
                }
                if (nz1Var.getBounds() != null) {
                    long jZ = this.v.z(nz1Var.getBounds());
                    c42VarA.g = jZ;
                    nz1Var.setLocalId(jZ);
                }
                this.y.y(c42VarA);
            }
        }
        List<ggz> obstacles = b40Var.getObstacles();
        if (obstacles != null) {
            ArrayList arrayList = new ArrayList();
            for (ggz ggzVar : obstacles) {
                checkAttributeExists(ggzVar);
                arrayList.add(new u5k(0L, b40Var.getLocalId(), ggzVar.getLocalId()));
            }
            w5k w5kVarD = this.d.D();
            w5kVarD.getClass();
            khg.x0(w5kVarD.a, false, true, new v5k(w5kVarD, arrayList, b));
        }
    }

    public final void F(b40 b40Var, ekk ekkVar) {
        igz igzVarF;
        if (b40Var.getLocation() != null) {
            long jD = this.k.D(c88.c(b40Var.getLocation()));
            b40Var.getLocation().setLocalId(jD);
            ekkVar.k = jD;
        }
        if (b40Var.getBounds() != null) {
            long jZ = this.v.z(b40Var.getBounds());
            b40Var.getBounds().setLocalId(jZ);
            ekkVar.l = jZ;
        }
        if (b40Var.getUser() != null) {
            long jK = K(b40Var.getUser());
            b40Var.getUser().setLocalId(jK);
            ekkVar.j = jK;
        }
        if (b40Var.getActivity() == null || (igzVarF = this.g.f(ggz.ACTIVITY, b40Var.getActivity().getUid())) == null) {
            return;
        }
        long j = igzVarF.a;
        b40Var.getActivity().setLocalId(j);
        ekkVar.w = Long.valueOf(j);
    }

    public final long G(long j, a8k a8kVar) {
        if (a8kVar == null) {
            k530.l("insertMapPhoto: parameter cannot be null");
            return 0L;
        }
        if (j <= 0) {
            k530.l("insertMapPhoto: mapLocalId should be > 0");
            return 0L;
        }
        w8k w8kVar = new w8k();
        if (a8kVar.getTrailPhoto() == null || a8kVar.getTrailPhoto().getMetadata() == null || TextUtils.isEmpty(a8kVar.getTrailPhoto().getMetadata().getCreatedAt())) {
            w8kVar.e = hyg.a();
        } else {
            w8kVar.e = a8kVar.getTrailPhoto().getMetadata().getCreatedAt();
            w8kVar.f = a8kVar.getTrailPhoto().getMetadata().getUpdatedAt();
        }
        w8kVar.d = j;
        if (a8kVar.getLocation() != null) {
            k8j location = a8kVar.getLocation();
            if (location.getLocalId() > 0) {
                w8kVar.i = location.getLocalId();
            } else {
                ubj ubjVarU = this.k.u(location.getLat(), location.getLng());
                if (ubjVarU != null) {
                    w8kVar.i = ubjVarU.a;
                } else {
                    ubj ubjVarC = c88.c(location);
                    if (ubjVarC != null) {
                        w8kVar.i = this.k.D(ubjVarC);
                    }
                }
            }
        }
        pd00 trailPhoto = a8kVar.getTrailPhoto();
        if (trailPhoto != null) {
            if (trailPhoto.getUser() != null) {
                wq10 user = trailPhoto.getUser();
                if (user.getLocalId() > 0) {
                    w8kVar.j = user.getLocalId();
                } else if (user.getRemoteId() > 0) {
                    w8kVar.j = this.x.v(user.getRemoteId()).a;
                } else {
                    w8kVar.j = this.x.H(c88.k(user, this.B));
                }
            }
            if (trailPhoto.getDescription() != null) {
                w8kVar.h = trailPhoto.getDescription();
            }
            if (trailPhoto.getLocalPath() != null) {
                w8kVar.k = trailPhoto.getLocalPath();
            }
            a8kVar.getLocation();
            if (trailPhoto.getTitle() != null) {
                w8kVar.g = trailPhoto.getTitle();
            }
        }
        long jF = this.l.F(w8kVar);
        n5k n5kVar = new n5k();
        n5kVar.h = j;
        n5kVar.g = jF;
        n5kVar.e = a8k.MAP_MARKER_TYPE;
        n5kVar.i = false;
        this.u.E(n5kVar, true);
        return jF;
    }

    public final void H(long j, a8k a8kVar, long j2) {
        if (a8kVar.getMapLocalId() <= 0) {
            a8kVar.setMapLocalId(j);
        }
        w8k w8kVar = new w8k();
        if (a8kVar.getLocation() != null) {
            ubj ubjVarC = c88.c(a8kVar.getLocation());
            ubj ubjVarU = this.k.u(ubjVarC.b, ubjVarC.c);
            if (ubjVarU != null) {
                w8kVar.i = ubjVarU.a;
            } else {
                w8kVar.i = this.k.D(ubjVarC);
            }
        }
        w8kVar.d = j;
        w8kVar.c = a8kVar.getRemoteId();
        w8kVar.j = j2;
        pd00 trailPhoto = a8kVar.getTrailPhoto();
        if (trailPhoto == null || trailPhoto.getMetadata() == null || TextUtils.isEmpty(trailPhoto.getMetadata().getCreatedAt())) {
            w8kVar.e = hyg.a();
            trailPhoto.getMetadata().setCreatedAt(w8kVar.e);
        } else {
            w8kVar.e = trailPhoto.getMetadata().getCreatedAt();
            w8kVar.f = trailPhoto.getMetadata().getUpdatedAt();
        }
        long jF = this.l.F(w8kVar);
        w8kVar.a = jF;
        n5k n5kVar = new n5k();
        n5kVar.h = j;
        n5kVar.e = a8k.MAP_MARKER_TYPE;
        n5kVar.g = jF;
        this.u.E(n5kVar, true);
        if (trailPhoto != null) {
            w8kVar.b = trailPhoto.getRemoteId();
            w8kVar.h = trailPhoto.getDescription();
            w8kVar.k = trailPhoto.getLocalPath();
            w8kVar.g = trailPhoto.getTitle();
            w8kVar.l = trailPhoto.getLikeCount();
            if (w8kVar.j == 0) {
                wq10 wq10VarA = A(trailPhoto.getUser().getRemoteId());
                if (wq10VarA == null) {
                    wq10VarA = trailPhoto.getUser();
                    wq10VarA.setLocalId(K(trailPhoto.getUser()));
                }
                w8kVar.j = wq10VarA.getLocalId();
            }
            this.l.L(w8kVar);
        }
    }

    public final long I(b40 b40Var) {
        hvp hvpVar = new hvp("DataManager", String.format("insertMapWithoutTransaction - %d", Long.valueOf(b40Var.getRemoteId())));
        ekk ekkVarE = c88.e(b40Var, this.B);
        F(b40Var, ekkVarE);
        y0e y0eVarC = this.p.a.c("insert into maps(remote_id, created_at, type, slug, name, description, user_id, location_id, bounds_id, trail_id, is_marked_for_deletion, is_marked_for_modification, original_map_remote_id, detail_level, splits_json, rating, activity_id, review_comment, description_source, data_uid, summary_stats_json, photo_count, privacy_level, profile_photo_id, do_not_delete, navigator_do_not_delete, rating_reason_uids, difficulty, parking_condition_uids, attribution) values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
        try {
            y0eVarC.p(1, ekkVarE.b);
            String str = ekkVarE.c;
            if (str != null) {
                y0eVarC.r0(2, str);
            } else {
                y0eVarC.r0(2, hyg.a());
            }
            String str2 = ekkVarE.e;
            if (str2 != null) {
                y0eVarC.r0(3, str2.trim());
            }
            String str3 = ekkVarE.f;
            if (str3 != null) {
                y0eVarC.r0(4, str3.trim());
            }
            String str4 = ekkVarE.g;
            if (str4 != null) {
                y0eVarC.r0(5, str4);
            }
            String str5 = ekkVarE.h;
            if (str5 != null) {
                y0eVarC.r0(6, str5);
            }
            long j = ekkVarE.j;
            if (j > 0) {
                y0eVarC.p(7, j);
            }
            long j2 = ekkVarE.k;
            if (j2 > 0) {
                y0eVarC.p(8, j2);
            }
            long j3 = ekkVarE.l;
            if (j3 > 0) {
                y0eVarC.p(9, j3);
            }
            long j4 = ekkVarE.m;
            if (j4 > 0) {
                y0eVarC.p(10, j4);
            }
            y0eVarC.p(11, ekkVarE.n ? 1L : 0L);
            y0eVarC.p(12, ekkVarE.r ? 1L : 0L);
            y0eVarC.p(13, ekkVarE.s);
            y0eVarC.p(14, ekkVarE.t);
            String str6 = ekkVarE.u;
            if (str6 != null) {
                y0eVarC.r0(15, str6);
            }
            y0eVarC.p(16, ekkVarE.v);
            Long l = ekkVarE.w;
            if (l != null) {
                y0eVarC.p(17, l.longValue());
            }
            String str7 = ekkVarE.x;
            if (str7 != null) {
                y0eVarC.r0(18, str7);
            }
            String str8 = ekkVarE.i;
            if (str8 != null) {
                y0eVarC.r0(19, str8);
            }
            String str9 = ekkVarE.y;
            if (str9 != null) {
                y0eVarC.r0(20, str9);
            }
            String str10 = ekkVarE.z;
            if (str10 != null) {
                y0eVarC.r0(21, str10);
            }
            y0eVarC.p(22, ekkVarE.A);
            String str11 = ekkVarE.B;
            if (str11 != null) {
                y0eVarC.r0(23, str11);
            }
            y0eVarC.p(24, ekkVarE.C);
            y0eVarC.p(25, ekkVarE.o ? 1L : 0L);
            String str12 = ekkVarE.F;
            if (str12 != null) {
                y0eVarC.r0(30, str12);
            }
            long jB = y0eVarC.b();
            try {
                y0eVarC.close();
            } catch (IOException e) {
                y.b("MapDao", "Unable to close statement", e);
            }
            b40Var.setLocalId(jB);
            E(b40Var);
            y.a("DataManager", "DataManager insertMap completed, mapLocalId:" + jB);
            hvpVar.a();
            return jB;
        } catch (Throwable th) {
            try {
                y0eVarC.close();
            } catch (IOException e2) {
                y.b("MapDao", "Unable to close statement", e2);
            }
            throw th;
        }
    }

    public final long J(jsy jsyVar, long j) {
        c42 c42VarL = this.y.l(jsyVar.getLocalId());
        if (c42VarL != null) {
            rz1 rz1Var = this.y;
            long j2 = c42VarL.a;
            if (j2 != 0) {
                rz1Var.b.e("areas", "_id = ?", new String[]{String.valueOf(j2)});
            } else {
                rz1Var.getClass();
            }
        }
        c42 c42VarA = c88.a(jsyVar);
        if (c42VarA == null) {
            return 0L;
        }
        c42VarA.e = 1;
        c42VarA.l = j;
        if (j == 0) {
            k530.l("tileCacheAreaDb.mapId=0");
            return 0L;
        }
        k8j location = jsyVar.getLocation();
        if (location != null) {
            c42VarA.f = this.k.D(c88.c(location));
        }
        if (jsyVar.getBounds() != null) {
            c42VarA.g = this.v.z(jsyVar.getBounds());
        }
        if (jsyVar.getTileLayer() != null) {
            c42VarA.m = jsyVar.getTileLayer().getUid();
        }
        long jY = this.y.y(c42VarA);
        jsyVar.setLocalId(jY);
        return jY;
    }

    public final long K(wq10 wq10Var) {
        ca20 ca20VarV = this.x.v(wq10Var.getRemoteId());
        if (ca20VarV == null) {
            return M(wq10Var);
        }
        if (wq10Var.getRemoteId() != this.H) {
            wq10Var.setLocalId(ca20VarV.a);
            V(wq10Var);
        }
        return ca20VarV.a;
    }

    public final long L(zq20 zq20Var) {
        n5k n5kVarL = c88.l(zq20Var);
        k8j location = zq20Var.getLocation();
        if (location != null) {
            if (location.getLocalId() > 0) {
                n5kVarL.f = location.getLocalId();
                this.k.K(c88.c(location));
            } else {
                ubj ubjVarU = this.k.u(location.getLat(), location.getLng());
                if (ubjVarU != null) {
                    n5kVarL.f = ubjVarU.a;
                } else {
                    ubj ubjVarC = c88.c(location);
                    if (ubjVarC != null) {
                        n5kVarL.f = this.k.D(ubjVarC);
                    }
                }
            }
        }
        long localId = zq20Var.getLocalId();
        rz1 rz1Var = this.u;
        if (localId == 0) {
            return rz1Var.E(n5kVarL, true);
        }
        rz1Var.getClass();
        ContentValues contentValues = new ContentValues();
        long j = n5kVarL.b;
        if (j > 0) {
            contentValues.put("remote_id", Long.valueOf(j));
        }
        String str = n5kVarL.c;
        if (str != null) {
            contentValues.put("name", str);
        }
        String str2 = n5kVarL.d;
        if (str2 != null) {
            contentValues.put("description", str2);
        }
        String str3 = n5kVarL.e;
        if (str3 != null) {
            contentValues.put(LinkHeader.Parameters.Type, str3);
        }
        long j2 = n5kVarL.f;
        if (j2 > 0) {
            contentValues.put("location_id", Long.valueOf(j2));
        }
        long j3 = n5kVarL.g;
        if (j3 > 0) {
            contentValues.put("photo_id", Long.valueOf(j3));
        }
        long j4 = n5kVarL.h;
        if (j4 > 0) {
            contentValues.put("map_id", Long.valueOf(j4));
        }
        contentValues.put("show_title", Integer.valueOf(n5kVarL.i ? 1 : 0));
        contentValues.put("isMarkedForSync", Integer.valueOf(n5kVarL.j ? 1 : 0));
        contentValues.put("isMarkedForDeletion", Integer.valueOf(n5kVarL.k ? 1 : 0));
        contentValues.put("sort_order", Integer.valueOf(n5kVarL.l));
        String str4 = n5kVarL.m;
        if (str4 != null) {
            contentValues.put("name_original", str4);
        }
        String str5 = n5kVarL.n;
        if (str5 != null) {
            contentValues.put("name_lang", str5);
        }
        String str6 = n5kVarL.o;
        if (str6 != null) {
            contentValues.put("description_original", str6);
        }
        String str7 = n5kVarL.p;
        if (str7 != null) {
            contentValues.put("description_lang", str7);
        }
        Long lA = n5kVarL.a();
        if (lA != null) {
            contentValues.put("waypoint_category_id", lA);
        }
        String str8 = n5kVarL.r;
        if (str8 != null) {
            contentValues.put("content_privacy", str8);
        }
        contentValues.put("is_global", Integer.valueOf(n5kVarL.s ? 1 : 0));
        rz1Var.b.y("map_markers", 4, contentValues, "_id = ?", new String[]{String.valueOf(n5kVarL.a)});
        return zq20Var.getLocalId();
    }

    public final long M(wq10 wq10Var) {
        ca20 ca20VarK = c88.k(wq10Var, this.B);
        ca20VarK.x = this.k.K(c88.c(wq10Var.getLocation()));
        return this.x.H(ca20VarK);
    }

    public final long N(long j) {
        muj mujVar = this.p;
        mujVar.getClass();
        osx osxVar = new osx(MapboxServices.MAPS);
        osxVar.b = new String[]{"_id"};
        String[] strArr = {String.valueOf(j)};
        osxVar.c = "remote_id = ?";
        osxVar.d = strArr;
        osxVar.b("1");
        Cursor cursorO = mujVar.a.o(osxVar.a());
        long j2 = cursorO.moveToFirst() ? cursorO.getLong(0) : -1L;
        if (!cursorO.isClosed()) {
            cursorO.close();
        }
        return j2;
    }

    public final long O(long j) {
        muj mujVar = this.p;
        mujVar.getClass();
        osx osxVar = new osx(MapboxServices.MAPS);
        osxVar.b = new String[]{"remote_id"};
        String[] strArr = {String.valueOf(j)};
        osxVar.c = "_id = ?";
        osxVar.d = strArr;
        osxVar.b("1");
        Cursor cursorO = mujVar.a.o(osxVar.a());
        long j2 = cursorO.moveToFirst() ? cursorO.getLong(0) : -1L;
        if (!cursorO.isClosed()) {
            cursorO.close();
        }
        return j2;
    }

    public final void P(long j, ArrayList arrayList, long j2) {
        w8k w8kVarP;
        y.a("DataManager", "DataManager insertOrUpdateMap processing LOCAL PATH photos during update, size:" + arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            w8k w8kVar = (w8k) it.next();
            long j3 = w8kVar.b;
            if (j3 != 0) {
                rz1 rz1Var = this.l;
                rz1Var.getClass();
                osx osxVar = new osx("map_photos");
                osxVar.b = rz1.j;
                String[] strArr = {String.valueOf(j3)};
                osxVar.c = "remote_id = ?";
                osxVar.d = strArr;
                osxVar.b("1");
                Cursor cursorO = rz1Var.b.o(osxVar.a());
                w8kVarP = cursorO.moveToFirst() ? rz1.g(cursorO) : null;
                if (!cursorO.isClosed()) {
                    cursorO.close();
                }
            } else {
                long j4 = w8kVar.a;
                w8kVarP = j4 != 0 ? this.l.p(j4) : null;
            }
            if (w8kVarP != null) {
                y.a("DataManager", "   photo exists with remoteId, updating local path only:" + w8kVarP.a);
                w8kVarP.k = w8kVar.k;
                this.l.L(w8kVarP);
            } else {
                y.a("DataManager", "   photo does NOT exist, insert mapMarker and photo with local path");
                a8k a8kVarG = c88.g(w8kVar);
                long j5 = w8kVar.i;
                if (j5 != 0) {
                    ubj ubjVarO = this.k.o(j5);
                    a8kVarG.setLocation(ubjVarO != null ? c88.d(ubjVarO) : null);
                }
                H(j, a8kVarG, j2);
            }
        }
    }

    public final void Q(long j, long j2, String str) {
        x0y x0yVarW = this.n.w(j, str);
        if (x0yVarW != null) {
            x0yVarW.b = j2;
            rz1 rz1Var = this.n;
            rz1Var.getClass();
            ContentValues contentValues = new ContentValues();
            contentValues.put("timestamp", Long.valueOf(x0yVarW.b));
            rz1Var.b.y("sync_status_overall", 4, contentValues, "_id = ?", new String[]{String.valueOf(x0yVarW.a)});
            return;
        }
        StringBuilder sbS = rr4.s(j, "DataManager lastOverallSyncTimestamp doesn't exist for userRemoteId:", " and type:", str);
        sbS.append(" (inserting it)");
        y.a("DataManager", sbS.toString());
        y0e y0eVarC = this.n.b.c("insert into sync_status_overall(user_id, type, timestamp) values (?, ?, ?)");
        try {
            y0eVarC.p(1, j);
            y0eVarC.r0(2, str);
            y0eVarC.p(3, j2);
            y0eVarC.b();
        } finally {
            try {
                y0eVarC.close();
            } catch (IOException e) {
                y.b("SyncStatusOverallDao", "Error closing insert statement", e);
            }
        }
    }

    public final void R(a8k a8kVar) {
        w8k w8kVar;
        if (a8kVar != null) {
            w8kVar = new w8k();
            w8kVar.a = a8kVar.getLocalId();
            w8kVar.c = a8kVar.getRemoteId();
            w8kVar.d = a8kVar.getMapLocalId();
            w8kVar.o = a8kVar.isMarkedForDeletion();
            w8kVar.n = a8kVar.isMarkedForSync();
            pd00 trailPhoto = a8kVar.getTrailPhoto();
            if (trailPhoto != null) {
                w8kVar.b = trailPhoto.getRemoteId();
                w8kVar.h = trailPhoto.getDescription();
                w8kVar.k = trailPhoto.getLocalPath();
                if (trailPhoto.getLocation() != null) {
                    w8kVar.i = trailPhoto.getLocation().getLocalId();
                }
                w8kVar.g = trailPhoto.getTitle();
                if (trailPhoto.getMetadata() != null) {
                    w8kVar.e = trailPhoto.getMetadata().getCreatedAt();
                    w8kVar.f = trailPhoto.getMetadata().getUpdatedAt();
                }
                if (trailPhoto.getUser() != null) {
                    w8kVar.j = trailPhoto.getUser().getLocalId();
                }
                w8kVar.l = trailPhoto.getLikeCount();
                w8kVar.m = trailPhoto.getUploadAttemptCount();
            }
        } else {
            w8kVar = null;
        }
        this.l.L(w8kVar);
    }

    public final void S(long j, String str) {
        w8k w8kVarP = this.l.p(j);
        if (w8kVarP == null) {
            k530.f(d6e.i(j, "can't retrieve photo to update:"));
        } else {
            w8kVarP.k = str;
            this.l.L(w8kVarP);
        }
    }

    public final void T(abz abzVar, b40 b40Var) {
        rz1 rz1Var = this.q;
        adi adiVarH = c88.h(abzVar, b40Var);
        rz1Var.getClass();
        ContentValues contentValues = new ContentValues();
        long j = adiVarH.c;
        if (j > 0) {
            contentValues.put("map_id", Long.valueOf(j));
        }
        String str = adiVarH.d;
        if (str != null) {
            contentValues.put(LinkHeader.Parameters.Type, str.trim());
        }
        contentValues.put("name", adiVarH.e);
        String str2 = adiVarH.f;
        if (str2 != null) {
            contentValues.put("description", str2);
        }
        int i = adiVarH.g;
        if (i > 0) {
            contentValues.put("rating", Integer.valueOf(i));
        }
        contentValues.put("activity_id", Long.valueOf(adiVarH.k));
        contentValues.put("trail_id", Long.valueOf(adiVarH.l));
        long j2 = adiVarH.h;
        if (j2 > 0) {
            contentValues.put("location_id", Long.valueOf(j2));
        }
        long j3 = adiVarH.i;
        if (j3 > 0) {
            contentValues.put("bounds_id", Long.valueOf(j3));
        }
        long j4 = adiVarH.j;
        if (j4 > 0) {
            contentValues.put("line_geo_stats_id", Long.valueOf(j4));
        }
        contentValues.put("sequenceNum", Integer.valueOf(adiVarH.m));
        if (!TextUtils.isEmpty(adiVarH.n)) {
            contentValues.put("color", adiVarH.n);
        }
        contentValues.put("is_linked_to_next_segment", Integer.valueOf(adiVarH.o ? 1 : 0));
        if (contentValues.size() > 0) {
            rz1Var.b.y("lines", 4, contentValues, "_id = ?", new String[]{String.valueOf(adiVarH.a)});
        }
        this.r.J(c88.n(abzVar.getLineTimedGeoStats(), b40Var));
    }

    public final void U(long j, String str) {
        UserDatabase userDatabase = this.A.b;
        xd00 xd00VarA = userDatabase.Q().a(j);
        af00 af00VarW = xd00VarA != null ? wgj.W(xd00VarA) : null;
        if (af00VarW == null) {
            k530.d(d6e.i(j, "can't retrieve photo to update:"));
            return;
        }
        af00VarW.j = str;
        qe00 qe00VarQ = userDatabase.Q();
        khg.x0(qe00VarQ.a, false, true, new pe00(qe00VarQ, af00VarW.a(), (byte) 0));
    }

    public final void V(wq10 wq10Var) {
        ca20 ca20VarK = c88.k(wq10Var, this.B);
        y.e("DataManager", String.format("User %d - %s", Long.valueOf(wq10Var.getRemoteId()), Boolean.valueOf(wq10Var.isFacebookConnected())));
        ubj ubjVarC = c88.c(wq10Var.getLocation());
        if (ubjVarC != null) {
            ca20VarK.x = this.k.D(ubjVarC);
        }
        rz1 rz1Var = this.x;
        rz1Var.getClass();
        ContentValues contentValues = new ContentValues();
        long j = ca20VarK.b;
        if (j > 0) {
            contentValues.put("remote_id", Long.valueOf(j));
        }
        String str = ca20VarK.c;
        if (str != null) {
            contentValues.put("user_name", str);
        }
        String str2 = ca20VarK.d;
        if (str2 != null) {
            contentValues.put("first_name", str2);
        }
        String str3 = ca20VarK.e;
        if (str3 != null) {
            contentValues.put("last_name", str3);
        }
        int i = ca20VarK.o;
        if (i >= 0) {
            contentValues.put("reputation_score", Integer.valueOf(i));
        }
        int i2 = ca20VarK.p;
        if (i2 >= 0) {
            contentValues.put("review_count", Integer.valueOf(i2));
        }
        int i3 = ca20VarK.q;
        if (i3 >= 0) {
            contentValues.put("completed_count", Integer.valueOf(i3));
        }
        Integer num = ca20VarK.s;
        if (num == null) {
            contentValues.putNull("following_count");
        } else if (num.intValue() >= 0) {
            contentValues.put("following_count", ca20VarK.s);
        }
        Integer num2 = ca20VarK.r;
        if (num2 == null) {
            contentValues.putNull("follower_count");
        } else if (num2.intValue() >= 0) {
            contentValues.put("follower_count", ca20VarK.r);
        }
        int i4 = ca20VarK.t;
        if (i4 >= 0) {
            contentValues.put("track_count", Integer.valueOf(i4));
        }
        int i5 = ca20VarK.u;
        if (i5 >= 0) {
            contentValues.put("map_count", Integer.valueOf(i5));
        }
        int i6 = ca20VarK.v;
        if (i6 >= 0) {
            contentValues.put("list_count", Integer.valueOf(i6));
        }
        int i7 = ca20VarK.w;
        if (i7 >= 0) {
            contentValues.put("photo_count", Integer.valueOf(i7));
        }
        if (ca20VarK.f) {
            contentValues.put("pro", (Integer) 1);
        } else {
            contentValues.put("pro", (Integer) 0);
        }
        long j2 = ca20VarK.x;
        if (j2 > 0) {
            contentValues.put("location_id", Long.valueOf(j2));
        }
        contentValues.put("metric", Integer.valueOf(ca20VarK.z ? 1 : 0));
        contentValues.put("isMarkedForSync", Integer.valueOf(ca20VarK.y ? 1 : 0));
        contentValues.put("slug", ca20VarK.A);
        contentValues.put("garmin_connected", Integer.valueOf(ca20VarK.B ? 1 : 0));
        contentValues.put("facebook_connected", Integer.valueOf(ca20VarK.C ? 1 : 0));
        contentValues.put("calorie_info", ca20VarK.D);
        contentValues.put("referral_link", ca20VarK.E);
        contentValues.put("trees_planted", Integer.valueOf(ca20VarK.F));
        contentValues.put("is_promo_eligible", Integer.valueOf(ca20VarK.g ? 1 : 0));
        contentValues.put("feature_audiences", ca20VarK.G);
        contentValues.put("referral_code", ca20VarK.H);
        contentValues.put("subscription_tier", ca20VarK.h);
        contentValues.put("feature_entitlements", ca20VarK.i);
        contentValues.put("server_feature_previews", ca20VarK.j);
        contentValues.put("is_plus_to_peak_discount_eligible", Integer.valueOf(ca20VarK.l ? 1 : 0));
        contentValues.put("can_purchase_new_subscription", Integer.valueOf(ca20VarK.k ? 1 : 0));
        contentValues.put("rei_member_id", ca20VarK.m);
        contentValues.put("phone_number", ca20VarK.n);
        rz1Var.b.y("users", 4, contentValues, "_id = ?", new String[]{String.valueOf(ca20VarK.a)});
    }

    public final void W(long j, j36 j36Var) {
        rz1 rz1Var = this.x;
        rz1Var.getClass();
        ContentValues contentValues = new ContentValues();
        if (j36Var.b() >= 0) {
            contentValues.put("following_count", Integer.valueOf(j36Var.b()));
        }
        if (j36Var.a() >= 0) {
            contentValues.put("follower_count", Integer.valueOf(j36Var.a()));
        }
        rz1Var.b.y("users", 4, contentValues, "remote_id = ?", new String[]{String.valueOf(j)});
    }

    @Override // defpackage.kgz
    public final ArrayList a(long j) {
        return this.b.a(j);
    }

    public final void b() {
        UserDatabase userDatabase = this.d;
        try {
            hvp hvpVar = new hvp("DataManager", "clearUserDatabase");
            userDatabase.c();
            userDatabase.d();
            userDatabase.E().s();
            this.y.b.e("areas", null, null);
            this.u.b.e("map_markers", null, null);
            this.v.b.e("bounds", null, null);
            this.t.b.e("polylines", null, null);
            this.s.b.e("line_segments", null, null);
            this.r.b.e("line_geo_stats", null, null);
            this.q.b.e("lines", null, null);
            this.p.a.e(MapboxServices.MAPS, null, null);
            this.o.b.e("sync_status_individual", null, null);
            this.n.b.e("sync_status_overall", null, null);
            khg.x0(this.m.a.a, false, true, new ftu((byte) 29));
            khg.x0(userDatabase.Q().a, false, true, new ftu((byte) 28));
            khg.x0(userDatabase.P().a, false, true, new ftu((byte) 26));
            this.k.b.e("locations", null, null);
            this.f.k();
            this.x.b.e("users", null, null);
            userDatabase.x();
            hvpVar.a();
        } catch (Exception e) {
            y.b("DataManager", "Error clearing user data", e);
        } finally {
            userDatabase.t();
        }
    }

    public final void c() {
        y.e("DataManager", "createDaos");
        q0e q0eVar = this.e;
        rz1 rz1Var = new rz1(HttpConstants.CR);
        rz1Var.b = q0eVar;
        this.f = rz1Var;
        jgz jgzVar = new jgz();
        jgzVar.a = q0eVar;
        this.g = jgzVar;
        rz1 rz1Var2 = new rz1((byte) 12);
        rz1Var2.b = q0eVar;
        this.h = rz1Var2;
        rz1 rz1Var3 = new rz1((byte) 9);
        rz1Var3.b = q0eVar;
        this.j = rz1Var3;
        rz1 rz1Var4 = new rz1((byte) 14);
        rz1Var4.b = q0eVar;
        this.i = rz1Var4;
        rz1 rz1Var5 = new rz1((byte) 5);
        rz1Var5.b = q0eVar;
        this.k = rz1Var5;
        rz1 rz1Var6 = new rz1((byte) 7);
        rz1Var6.b = q0eVar;
        this.l = rz1Var6;
        this.m = new ly10(this.d.T());
        q0e q0eVar2 = this.e;
        rz1 rz1Var7 = new rz1((byte) 10);
        rz1Var7.b = q0eVar2;
        this.n = rz1Var7;
        rz1 rz1Var8 = new rz1((byte) 18);
        rz1Var8.b = q0eVar2;
        this.o = rz1Var8;
        q0e q0eVar3 = this.e;
        muj mujVar = new muj();
        mujVar.a = q0eVar3;
        this.p = mujVar;
        rz1 rz1Var9 = new rz1((byte) 1);
        rz1Var9.b = q0eVar3;
        this.v = rz1Var9;
        rz1 rz1Var10 = new rz1((byte) 2);
        rz1Var10.b = q0eVar3;
        this.q = rz1Var10;
        rz1 rz1Var11 = new rz1((byte) 3);
        rz1Var11.b = q0eVar3;
        this.r = rz1Var11;
        rz1 rz1Var12 = new rz1((byte) 4);
        rz1Var12.b = q0eVar3;
        this.s = rz1Var12;
        rz1 rz1Var13 = new rz1((byte) 8);
        rz1Var13.b = q0eVar3;
        this.t = rz1Var13;
        rz1 rz1Var14 = new rz1((byte) 6);
        rz1Var14.b = q0eVar3;
        this.u = rz1Var14;
        rz1 rz1Var15 = new rz1((byte) 11);
        rz1Var15.b = q0eVar3;
        this.w = rz1Var15;
        rz1 rz1Var16 = new rz1((byte) 15);
        rz1Var16.b = q0eVar3;
        this.x = rz1Var16;
        rz1 rz1Var17 = new rz1((byte) 0);
        rz1Var17.b = q0eVar3;
        this.y = rz1Var17;
        this.z = new rz1(q0eVar3);
    }

    @Override // com.alltrails.alltrails.db.MetadataUpdater$DataManager
    public final ggz checkAttributeExists(ggz ggzVar) {
        if (this.I == null) {
            this.I = new HashMap();
        }
        if (ggzVar.getAttributeType() == ggz.b.Unknown) {
            y.c("DataManager", "Trail Attribute has no type! - " + ggzVar.getUid(), true);
            k530.m(rr4.l("Trail Attribute has no type! - ", ggzVar.getUid()));
            return null;
        }
        Long l = (Long) this.I.get(ggzVar);
        if (l != null) {
            ggzVar.setLocalId(l.longValue());
            return ggzVar;
        }
        igz igzVarF = this.g.f(jgz.e(ggzVar.getAttributeType()), ggzVar.getUid());
        if (igzVarF == null) {
            ggzVar.setLocalId(this.g.g(igz.a(ggzVar)));
        } else {
            ggzVar.setLocalId(igzVarF.a);
        }
        this.I.put(ggzVar, Long.valueOf(ggzVar.getLocalId()));
        return ggzVar;
    }

    @Override // com.alltrails.alltrails.db.MetadataUpdater$DataManager
    public final ggz checkAttributeExistsAndIsActiveAndNamedCorrectlyAndOrdered(ggz ggzVar) {
        if (this.I == null) {
            this.I = new HashMap();
        }
        if (ggzVar.getAttributeType() == ggz.b.Unknown) {
            y.c("DataManager", "Trail Attribute has no type! - " + ggzVar.getUid(), true);
            k530.m(rr4.l("Trail Attribute has no type! - ", ggzVar.getUid()));
            return null;
        }
        igz igzVarF = this.g.f(jgz.e(ggzVar.getAttributeType()), ggzVar.getUid());
        if (igzVarF == null) {
            ggzVar.setLocalId(this.g.g(igz.a(ggzVar)));
        } else {
            String str = igzVarF.c;
            if (!igzVarF.e || !igzVarF.d.equals(ggzVar.getName()) || igzVarF.f != ggzVar.getSortOrder()) {
                igzVarF.e = true;
                igzVarF.d = ggzVar.getName();
                igzVarF.f = ggzVar.getSortOrder();
                jgz jgzVar = this.g;
                jgzVar.getClass();
                ContentValues contentValues = new ContentValues();
                String str2 = igzVarF.d;
                String str3 = igzVarF.b;
                y.e("TrailAttributeDao", String.format("update - %s - %s - %s- %d", str, str2, str3, Integer.valueOf(igzVarF.f)));
                contentValues.put("active", Integer.valueOf(igzVarF.e ? 1 : 0));
                contentValues.put("name", igzVarF.d);
                contentValues.put("sort_order", Integer.valueOf(igzVarF.f));
                jgzVar.a.y("trail_attributes", 4, contentValues, "uid = ? AND type = ?", new String[]{str, str3});
            }
            ggzVar.setLocalId(igzVarF.a);
        }
        this.I.put(ggzVar, Long.valueOf(ggzVar.getLocalId()));
        return ggzVar;
    }

    @Override // com.alltrails.alltrails.db.MetadataUpdater$DataManager
    public final void checkCountriesExist(List list) {
        try {
            this.e.a();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                fp6 fp6Var = (fp6) it.next();
                rz1 rz1Var = this.z;
                rz1Var.getClass();
                if (fp6Var != null) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("name", fp6Var.getName());
                    contentValues.put("iso_code", fp6Var.getIsoCode());
                    rz1Var.b.b.insertWithOnConflict("countries_metadata", null, contentValues, 5);
                }
            }
            this.e.w();
        } finally {
            this.e.f();
        }
    }

    @Override // defpackage.lgz
    public final void checkTrailAttributesExist(mgz mgzVar) {
        Iterator<ggz> it = mgzVar.getAllAttributes().iterator();
        while (it.hasNext()) {
            checkAttributeExists(it.next());
        }
    }

    public final long d(long j, long j2) {
        fy10.b bVar = fy10.b.USER_BUILT_IN;
        fy10 fy10VarC = this.m.c(j, j2);
        if (fy10VarC == null) {
            fy10VarC = new fy10();
        }
        fy10VarC.setUserId(j);
        fy10VarC.setRemoteId(j2);
        fy10VarC.setName("");
        fy10VarC.setDescription("");
        fy10VarC.setType(bVar);
        long localId = fy10VarC.getLocalId();
        ly10 ly10Var = this.m;
        if (localId == 0) {
            return ly10Var.d(fy10VarC);
        }
        ly10Var.e(fy10VarC);
        return fy10VarC.getLocalId();
    }

    public final long e(b40 b40Var) {
        y.a("DataManager", "DataManager insertMap name:" + b40Var.getName());
        this.e.a();
        try {
            long jF = f(b40Var);
            this.e.w();
            return jF;
        } finally {
            this.e.f();
        }
    }

    public final long f(b40 b40Var) {
        ekk ekkVarE = c88.e(b40Var, this.B);
        F(b40Var, ekkVarE);
        this.p.i(ekkVarE);
        E(b40Var);
        y.a("DataManager", "DataManager updateMap completed, mapId:" + b40Var.getLocalId());
        return b40Var.getLocalId();
    }

    public final int g(List list) {
        rz1 rz1Var = this.f;
        rz1Var.getClass();
        if (list == null || list.isEmpty()) {
            return 0;
        }
        StringBuilder sb = new StringBuilder("remote_id IN (");
        String[] strArr = new String[list.size()];
        for (int i = 0; i < list.size(); i++) {
            if (i > 0) {
                sb.append(',');
            }
            sb.append('?');
            strArr[i] = String.valueOf(list.get(i));
        }
        sb.append(CoreConstants.RIGHT_PARENTHESIS_CHAR);
        return rz1Var.b.e("trails", sb.toString(), strArr);
    }

    @Override // com.alltrails.alltrails.db.MetadataUpdater$DataManager
    public final List getAllTrailAttributeUidsExceptDefault(String str) {
        ArrayList<igz> arrayListD = this.g.d();
        ArrayList arrayList = new ArrayList(arrayListD.size());
        for (igz igzVar : arrayListD) {
            if (igzVar.b.equals(str) && !igzVar.d.equalsIgnoreCase("default") && igzVar.e) {
                arrayList.add(c88.q(igzVar));
            }
        }
        return arrayList;
    }

    @Override // com.alltrails.alltrails.track.util.MapTrackUtil.DataManager
    public final ArrayList getTrackPointLocationsByTrackAndSegmentIds(long j, long j2) {
        rz1 rz1Var = this.w;
        rz1Var.getClass();
        osx osxVar = new osx("trackpoints");
        osxVar.b = rz1.n;
        String[] strArr = {String.valueOf(j), String.valueOf(j2)};
        osxVar.c = "track_id = ? AND segment_id = ?";
        osxVar.d = strArr;
        osxVar.e = "_id";
        Cursor cursorO = rz1Var.b.o(osxVar.a());
        ArrayList arrayList = new ArrayList();
        if (cursorO.moveToFirst()) {
            do {
                lbz lbzVar = new lbz();
                lbzVar.setId(cursorO.getLong(0));
                lbzVar.setMapId(cursorO.getLong(1));
                lbzVar.setTrackLocalId(cursorO.getLong(2));
                lbzVar.setSegmentLocalId(cursorO.getLong(3));
                lbzVar.setLatitude(cursorO.getLong(4) / 1000000.0d);
                lbzVar.setLongitude(cursorO.getLong(5) / 1000000.0d);
                lbzVar.setTime(cursorO.getLong(6));
                lbzVar.setSystemTime(cursorO.getLong(7));
                lbzVar.setAltitude(cursorO.getDouble(8));
                lbzVar.setAccuracy(cursorO.getFloat(9));
                lbzVar.setSpeed(cursorO.getFloat(10));
                lbzVar.setBearing(cursorO.getFloat(11));
                cursorO.getString(12);
                arrayList.add(lbzVar);
            } while (cursorO.moveToNext());
        }
        if (!cursorO.isClosed()) {
            cursorO.close();
        }
        return arrayList;
    }

    public final void h(long j) {
        ((gv8) this.F.get()).a(j);
        this.D.c(j);
        muj mujVar = this.p;
        if (j > 0) {
            mujVar.a.e(MapboxServices.MAPS, "_id = ?", new String[]{String.valueOf(j)});
        } else {
            mujVar.getClass();
        }
    }

    public final void i(a8k a8kVar) {
        if (a8kVar.getLocation() != null) {
            this.k.j(a8kVar.getLocation().getLocalId());
        }
        pd00 trailPhoto = a8kVar.getTrailPhoto();
        if (trailPhoto != null) {
            sd00 sd00Var = this.A;
            sd00Var.getClass();
            if (trailPhoto.getLocation() != null) {
                ((v78) sd00Var.a).k.j(trailPhoto.getLocation().getLocalId());
            }
            khg.x0(sd00Var.b.Q().a, false, true, new f9s(trailPhoto.getLocalId(), (byte) 25));
        }
        this.l.j(a8kVar.getLocalId());
    }

    @Override // defpackage.lgz
    public final void insertAttributesForTrailCanonicalId(long j, mgz mgzVar) {
        HashSet hashSet = new HashSet();
        Iterator<ggz> it = mgzVar.getAllAttributes().iterator();
        while (it.hasNext()) {
            hashSet.add(igz.a(it.next()));
        }
        jgz jgzVar = this.g;
        if (j > 0) {
            jgzVar.a.e("trail_x_attributes", "trail_canonical_id = ?", new String[]{String.valueOf(j)});
        } else {
            jgzVar.getClass();
        }
        jgz jgzVar2 = this.g;
        jgzVar2.getClass();
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            long j2 = ((igz) it2.next()).a;
            if (j <= 0 || j2 <= 0) {
                k530.m("ERROR, can't save trail x attribute without trailCanonicalId and attributeId");
                return;
            }
            y0e y0eVarC = jgzVar2.a.c("insert or ignore into trail_x_attributes(attribute_id, trail_canonical_id) values (?, ?)");
            try {
                y0eVarC.p(1, j2);
                y0eVarC.p(2, j);
                try {
                    y0eVarC.b();
                } catch (Exception e) {
                    y.b("TrailAttributeDao", "trailCanonicalId=" + j + ", attributeId=" + j2, e);
                }
                try {
                    y0eVarC.close();
                } catch (IOException e2) {
                    y.b("TrailAttributeDao", "Error closing sqlite statement", e2);
                }
            } catch (Throwable th) {
                try {
                    y0eVarC.close();
                } catch (IOException e3) {
                    y.b("TrailAttributeDao", "Error closing sqlite statement", e3);
                }
                throw th;
            }
        }
    }

    public final void j(zq20 zq20Var) {
        rz1 rz1Var = this.u;
        long localId = zq20Var.getLocalId();
        if (localId > 0) {
            rz1Var.b.e("map_markers", "_id = ?", new String[]{String.valueOf(localId)});
        } else {
            rz1Var.getClass();
        }
    }

    public final b40 k(ekk ekkVar, boolean z) {
        nz1 nz1Var;
        onh onhVar;
        abz abzVar;
        lci lciVar;
        xwt xwtVar;
        bci bciVar;
        ej3 ej3VarM;
        k8j k8jVarD;
        String[] strArr = rz1.e;
        if (ekkVar == null) {
            return null;
        }
        b40 b40VarF = c88.f(ekkVar, this.B);
        long j = ekkVar.k;
        long j2 = 0;
        if (j > 0 && (k8jVarD = c88.d(this.k.o(j))) != null) {
            b40VarF.setLocation(k8jVarD);
        }
        long j3 = ekkVar.l;
        if (j3 > 0 && (ej3VarM = this.v.m(j3)) != null) {
            b40VarF.setBounds(ej3VarM);
        }
        long j4 = ekkVar.j;
        if (j4 > 0) {
            b40VarF.setUser(z(this.x.r(j4), true));
        }
        Long l = ekkVar.w;
        if (l != null) {
            b40VarF.setActivity(c88.q(this.g.c(l.longValue())));
        }
        int i = 0;
        List list = (List) khg.x0(this.d.D().a, true, false, new jc8(ekkVar.a, (byte) 21));
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ggz ggzVarQ = c88.q(this.g.c(((u5k) it.next()).getTrailAttributeId()));
            if (ggzVarQ != null) {
                arrayList.add(ggzVarQ);
            }
        }
        b40VarF.setObstacles(arrayList);
        if (!z) {
            return b40VarF;
        }
        rz1 rz1Var = this.q;
        long localId = b40VarF.getLocalId();
        rz1Var.getClass();
        osx osxVar = new osx("lines");
        osxVar.b = strArr;
        String[] strArr2 = {String.valueOf(localId), xwt.TYPE};
        osxVar.c = "map_id = ? AND type = ?";
        osxVar.d = strArr2;
        osxVar.e = "sequenceNum ASC, remote_id ASC";
        ArrayList<adi> arrayListD = rz1.d(rz1Var.b.o(osxVar.a()));
        ArrayList arrayList2 = new ArrayList(arrayListD.size());
        for (adi adiVar : arrayListD) {
            if (adiVar != null) {
                xwtVar = new xwt();
                xwtVar.setLocalId(adiVar.a);
                xwtVar.setRemoteId(adiVar.b);
                xwtVar.setName(adiVar.e);
                xwtVar.setDescription(adiVar.f);
                xwtVar.setSequenceNum(adiVar.m);
                xwtVar.setLinkedToNextSegment(adiVar.o);
                xwtVar.setTrailRemoteId(adiVar.l);
                if (!TextUtils.isEmpty(adiVar.n)) {
                    v9i v9iVar = new v9i();
                    v9iVar.setColor(adiVar.n);
                    xwtVar.setLineDisplayProperty(v9iVar);
                }
            } else {
                xwtVar = null;
            }
            long j5 = j2;
            xwtVar.setLineGeoStats(c88.o(this.r.n(adiVar.j)));
            int i2 = i;
            ArrayList arrayListX = this.s.x(xwtVar.getLocalId());
            Iterator it2 = arrayListX.iterator();
            ArrayList arrayList3 = new ArrayList(arrayListX.size());
            while (it2.hasNext()) {
                gci gciVar = (gci) it2.next();
                if (gciVar != null) {
                    bciVar = new bci();
                    bciVar.setLocalId(gciVar.a);
                    bciVar.setRemoteId(gciVar.b);
                    bciVar.setSequenceNum(gciVar.i);
                    bciVar.setIsFreeDrawSegment(gciVar.j);
                } else {
                    bciVar = null;
                }
                bciVar.setLineGeoStats(c88.o(this.r.n(gciVar.g)));
                bciVar.setPolyline(e9j.R(this.t.q(gciVar.h)));
                arrayList3.add(bciVar);
                i2 = i2;
                it2 = it2;
                b40VarF = b40VarF;
            }
            xwtVar.setLineSegments(arrayList3);
            arrayList2.add(xwtVar);
            i = i2;
            j2 = j5;
        }
        b40 b40Var = b40VarF;
        long j6 = j2;
        int i3 = i;
        b40Var.setRoutes(arrayList2);
        rz1 rz1Var2 = this.q;
        long localId2 = b40Var.getLocalId();
        rz1Var2.getClass();
        osx osxVar2 = new osx("lines");
        osxVar2.b = strArr;
        String[] strArr3 = {String.valueOf(localId2), "track"};
        osxVar2.c = "map_id = ? AND type = ?";
        osxVar2.d = strArr3;
        osxVar2.e = "sequenceNum ASC, _id ASC";
        ArrayList<adi> arrayListD2 = rz1.d(rz1Var2.b.o(osxVar2.a()));
        ArrayList arrayList4 = new ArrayList(arrayListD2.size());
        for (adi adiVar2 : arrayListD2) {
            if (adiVar2 != null) {
                abzVar = new abz();
                abzVar.setLocalId(adiVar2.a);
                abzVar.setRemoteId(adiVar2.b);
                abzVar.setName(adiVar2.e);
                abzVar.setDescription(adiVar2.f);
                abzVar.setRating(adiVar2.g);
                abzVar.setTrailId(adiVar2.l);
            } else {
                abzVar = null;
            }
            abzVar.setLineTimedGeoStats(c88.p(this.r.n(adiVar2.j)));
            abzVar.setActivity(c88.q(this.g.c(adiVar2.k)));
            ArrayList<gci> arrayListX2 = this.s.x(abzVar.getLocalId());
            ArrayList arrayList5 = new ArrayList(arrayListX2.size());
            for (gci gciVar2 : arrayListX2) {
                if (gciVar2 != null) {
                    lciVar = new lci();
                    lciVar.setLocalId(gciVar2.a);
                    lciVar.setRemoteId(gciVar2.b);
                    lciVar.setSequenceNum(gciVar2.i);
                } else {
                    lciVar = null;
                }
                lciVar.setLineTimedGeoStats(c88.p(this.r.n(gciVar2.g)));
                vtq vtqVarR = e9j.R(this.t.q(gciVar2.h));
                lciVar.setPolyline(vtqVarR);
                if (vtqVarR == null) {
                    long j7 = gciVar2.h;
                    if (j7 != j6) {
                        y.h("DataManager", String.format("expandMap - Expected a polyline with local id %d but none was loaded", Long.valueOf(j7)));
                    }
                    lciVar.setTrackPointLocationList(getTrackPointLocationsByTrackAndSegmentIds(abzVar.getLocalId(), lciVar.getLocalId()));
                }
                arrayList5.add(lciVar);
            }
            abzVar.setLineTimedSegments(arrayList5);
            arrayList4.add(abzVar);
        }
        b40Var.setTracks(arrayList4);
        ArrayList<n5k> arrayListT = this.u.t(b40Var.getLocalId(), zq20.MAP_MARKER_TYPE);
        ArrayList arrayList6 = new ArrayList();
        for (n5k n5kVar : arrayListT) {
            zq20 zq20VarR = c88.r(n5kVar);
            if (zq20VarR != null) {
                zq20VarR.setLocation(c88.d(this.k.o(n5kVar.f)));
                arrayList6.add(zq20VarR);
            }
        }
        b40Var.setWaypoints(arrayList6);
        ArrayList<n5k> arrayListT2 = this.u.t(b40Var.getLocalId(), onh.MAP_MARKER_TYPE);
        ArrayList arrayList7 = new ArrayList();
        for (n5k n5kVar2 : arrayListT2) {
            if (n5kVar2 != null) {
                onhVar = new onh();
                onhVar.setRemoteId(n5kVar2.b);
                onhVar.setLocalId(n5kVar2.a);
                onhVar.setName(n5kVar2.c);
                onhVar.setDescription(n5kVar2.d);
            } else {
                onhVar = null;
            }
            if (onhVar != null) {
                onhVar.setLocation(c88.d(this.k.o(n5kVar2.f)));
                arrayList7.add(onhVar);
            }
        }
        b40Var.setLabels(arrayList7);
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayListS = this.l.s(b40Var.getLocalId());
        if (!arrayListS.isEmpty()) {
            Iterator it3 = arrayListS.iterator();
            while (it3.hasNext()) {
                arrayList8.add(l((w8k) it3.next(), ekkVar.b));
            }
        }
        final long profilePhotoId = b40Var.getProfilePhotoId();
        if (profilePhotoId != j6) {
            Collections.sort(arrayList8, new Comparator() { // from class: t78
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    a8k a8kVar = (a8k) obj;
                    a8k a8kVar2 = (a8k) obj2;
                    pd00 trailPhoto = a8kVar.getTrailPhoto();
                    long j8 = profilePhotoId;
                    if (trailPhoto == null || a8kVar.getTrailPhoto().getRemoteId() != j8) {
                        return (a8kVar2.getTrailPhoto() == null || a8kVar2.getTrailPhoto().getRemoteId() != j8) ? 0 : 1;
                    }
                    return -1;
                }
            });
        }
        b40Var.setMapPhotos(arrayList8);
        rz1 rz1Var3 = this.y;
        long localId3 = b40Var.getLocalId();
        rz1Var3.getClass();
        String[] strArr4 = {String.valueOf(localId3), String.valueOf(i3)};
        osx osxVar3 = new osx("areas");
        osxVar3.b = rz1.c;
        osxVar3.c = "map_id=? AND type=?";
        osxVar3.d = strArr4;
        osxVar3.b("1");
        ArrayList<c42> arrayListB = rz1.b(rz1Var3.b.o(osxVar3.a()));
        ArrayList arrayList9 = new ArrayList();
        for (c42 c42Var : arrayListB) {
            if (c42Var != null) {
                nz1Var = new nz1();
                nz1Var.setLocalId(c42Var.a);
                nz1Var.setRemoteId(c42Var.b);
                nz1Var.setName(c42Var.c);
                nz1Var.setPolyline(new stq(c42Var.h));
                nz1Var.setGeoStats(new rtq(c42Var.i, c42Var.j));
            } else {
                nz1Var = null;
            }
            nz1Var.setLocation(c88.d(this.k.o(c42Var.f)));
            nz1Var.setBounds(this.v.m(c42Var.g));
            arrayList9.add(nz1Var);
        }
        b40Var.setAreas(arrayList9);
        List listD = this.D.d(b40Var.getLocalId());
        this.E.getClass();
        b40Var.setConditionReportResponses(l3t.d(l3t.b(listD)));
        return b40Var;
    }

    public final a8k l(w8k w8kVar, long j) {
        ca20 ca20VarR;
        a8k a8kVarG = c88.g(w8kVar);
        a8kVarG.setMapRemoteId(j);
        ubj ubjVarO = this.k.o(w8kVar.i);
        if (ubjVarO != null) {
            a8kVarG.setLocation(c88.d(ubjVarO));
        }
        if (a8kVarG.getTrailPhoto() != null && (ca20VarR = this.x.r(w8kVar.j)) != null) {
            a8kVarG.getTrailPhoto().setUser(z(ca20VarR, false));
        }
        return a8kVarG;
    }

    public final ArrayList m() {
        ArrayList<ggz> arrayListP = p();
        ArrayList arrayList = new ArrayList();
        for (ggz ggzVar : arrayListP) {
            if (ggzVar.isActivity() && ggzVar.isActive()) {
                arrayList.add(ggzVar);
            }
        }
        return arrayList;
    }

    @Override // com.alltrails.alltrails.db.MetadataUpdater$DataManager
    public final void migrateBadTrailAttributes() {
        try {
            this.e.g("UPDATE MapObstacle SET trailAttributeId = (SELECT _id FROM trail_attributes tan WHERE tan.uid = (SELECT uid from trail_attributes ta WHERE ta._id = trailAttributeId) AND tan.type=\"obstacle\" AND tan.active = 1) WHERE EXISTS ( SELECT 1 FROM trail_attributes ta WHERE ta._id = trailAttributeId AND ta.active <> 1)");
        } catch (Exception e) {
            y.b("DataManager", "Error migrating bad attributes", e);
        }
    }

    public final ArrayList n() {
        rz1 rz1Var = this.f;
        rz1Var.getClass();
        ArrayList arrayList = new ArrayList();
        osx osxVar = new osx("trails");
        osxVar.b = new String[]{"remote_id"};
        osxVar.e = "_id";
        Cursor cursorO = rz1Var.b.o(osxVar.a());
        try {
            if (cursorO.moveToFirst()) {
                do {
                    arrayList.add(Long.valueOf(cursorO.getLong(0)));
                } while (cursorO.moveToNext());
            }
            return arrayList;
        } finally {
            cursorO.getClass();
            if (!cursorO.isClosed()) {
                cursorO.close();
            }
        }
    }

    public final ArrayList o(long j, String str, boolean z) {
        System.currentTimeMillis();
        gvp gvpVar = new gvp("DataManager", "getAllMapsForUser");
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        lgj lgjVar = new lgj(new anc(new z(aaaVar), qfj.INFO), (byte) 0);
        lgjVar.f(gvpVar);
        muj mujVar = this.p;
        mujVar.getClass();
        String[] strArr = {str, String.valueOf(j)};
        osx osxVar = new osx(MapboxServices.MAPS);
        osxVar.b = muj.b;
        osxVar.c = "type=? AND user_id=? AND is_marked_for_deletion<>1";
        osxVar.d = strArr;
        osxVar.e = "created_at DESC";
        ArrayList arrayListD = muj.d(mujVar.a.o(osxVar.a()));
        ((ykg) lgjVar.o()).g(gvpVar, new ruw("Initial retrieval complete", gvpVar.asSpanRoot()), hvw.a("Initial retrieval complete"));
        ArrayList arrayListQ = q(arrayListD, z);
        String str2 = String.format("%d maps expanded", Integer.valueOf(arrayListQ.size()));
        if (StringsKt.T(str2)) {
            str2 = null;
        }
        if (str2 != null) {
            ((ykg) lgjVar.o()).g(gvpVar, new ruw(str2, gvpVar.asSpanRoot()), hvw.a(str2));
        }
        lgjVar.c(gvpVar);
        return arrayListQ;
    }

    public final ArrayList p() {
        ArrayList<igz> arrayListD = this.g.d();
        ArrayList arrayList = new ArrayList(arrayListD.size());
        for (igz igzVar : arrayListD) {
            if (igzVar.b.equals(ggz.ACTIVITY) && !igzVar.d.equalsIgnoreCase("default") && igzVar.e) {
                arrayList.add(c88.q(igzVar));
            }
        }
        return arrayList;
    }

    public final ArrayList q(ArrayList arrayList, boolean z) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i = 0; i < arrayList.size(); i++) {
            arrayList2.add(k((ekk) arrayList.get(i), z));
        }
        return arrayList2;
    }

    public final ArrayList r() {
        rz1 rz1Var = this.u;
        rz1Var.getClass();
        ArrayList<n5k> arrayList = new ArrayList();
        osx osxVar = new osx("map_markers");
        osxVar.b = rz1.i;
        String[] strArr = {zq20.MAP_MARKER_TYPE, String.valueOf(1)};
        osxVar.c = "type = ? AND is_global = ? AND isMarkedForDeletion = 0";
        osxVar.d = strArr;
        osxVar.e = "sort_order ASC, remote_id ASC, _id ASC";
        Cursor cursorO = rz1Var.b.o(osxVar.a());
        if (cursorO.moveToFirst()) {
            do {
                arrayList.add(rz1.f(cursorO));
            } while (cursorO.moveToNext());
        }
        if (!cursorO.isClosed()) {
            cursorO.close();
        }
        ArrayList arrayList2 = new ArrayList();
        for (n5k n5kVar : arrayList) {
            zq20 zq20VarR = c88.r(n5kVar);
            if (zq20VarR != null) {
                zq20VarR.setLocation(c88.d(this.k.o(n5kVar.f)));
                arrayList2.add(zq20VarR);
            }
        }
        return arrayList2;
    }

    public final b40 s(long j, boolean z) {
        return k(this.p.f(j), z);
    }

    public final b40 t(long j, boolean z) {
        return k(this.p.g(j), z);
    }

    public final a8k u(long j) {
        w8k w8kVarP = this.l.p(j);
        if (w8kVarP == null) {
            return null;
        }
        a8k a8kVarG = c88.g(w8kVarP);
        k8j k8jVarD = c88.d(this.k.o(w8kVarP.i));
        if (k8jVarD != null) {
            a8kVarG.setLocation(k8jVarD);
            if (a8kVarG.getTrailPhoto() != null) {
                a8kVarG.getTrailPhoto().setLocation(k8jVarD);
            }
        }
        wq10 wq10VarZ = z(this.x.r(w8kVarP.j), false);
        if (wq10VarZ != null && a8kVarG.getTrailPhoto() != null) {
            a8kVarG.getTrailPhoto().setUser(wq10VarZ);
        }
        return a8kVarG;
    }

    @Override // com.alltrails.alltrails.db.MetadataUpdater$DataManager
    public final void updateAttributeActive(ggz.b bVar, String str, boolean z) {
        jgz jgzVar = this.g;
        String strE = jgz.e(bVar);
        jgzVar.getClass();
        ContentValues contentValues = new ContentValues();
        contentValues.put("active", Integer.valueOf(z ? 1 : 0));
        jgzVar.a.y("trail_attributes", 4, contentValues, "uid = ? AND type = ?", new String[]{str, strE});
    }

    public final ArrayList v(List list, boolean z) {
        muj mujVar = this.p;
        mujVar.getClass();
        StringBuilder sb = new StringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Long l = (Long) it.next();
            if (sb.length() > 0) {
                sb.append(",");
            }
            sb.append(l.toString());
        }
        osx osxVar = new osx(MapboxServices.MAPS);
        osxVar.b = muj.b;
        osxVar.c = d6e.B("remote_id IN (", sb.toString(), ")");
        osxVar.d = new String[0];
        ArrayList arrayListD = muj.d(mujVar.a.o(osxVar.a()));
        ArrayList arrayList = new ArrayList();
        Iterator it2 = arrayListD.iterator();
        while (it2.hasNext()) {
            arrayList.add(k((ekk) it2.next(), z));
        }
        return arrayList;
    }

    public final HashMap w(String str) {
        ArrayList<igz> arrayListD = this.g.d();
        HashMap map = new HashMap();
        for (igz igzVar : arrayListD) {
            if (igzVar.b.equals(str) && igzVar.e) {
                ggz ggzVarQ = c88.q(igzVar);
                map.put(ggzVarQ.getUid(), ggzVarQ);
            }
        }
        return map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final nfz x(long j) {
        nfz nfzVar;
        qm00 qm00Var;
        w6u w6uVar;
        rz1 rz1Var = this.f;
        rz1Var.getClass();
        osx osxVar = new osx("trails");
        osxVar.b = rz1.p;
        String[] strArr = {String.valueOf(j)};
        osxVar.c = "remote_id=?";
        osxVar.d = strArr;
        osxVar.b("1");
        Cursor cursorO = rz1Var.b.o(osxVar.a());
        if (cursorO.moveToFirst()) {
            qm00Var = new qm00();
            nfzVar = null;
            qm00Var.a = cursorO.getLong(0);
            qm00Var.b = cursorO.getLong(1);
            qm00Var.c = cursorO.getString(2);
            qm00Var.d = cursorO.getString(3);
            qm00Var.f = cursorO.getString(4);
            qm00Var.g = cursorO.getString(5);
            qm00Var.h = cursorO.getString(6);
            qm00Var.i = cursorO.getDouble(7);
            qm00Var.j = cursorO.getLong(8);
            qm00Var.k = cursorO.getLong(9);
            qm00Var.l = cursorO.getLong(10);
            qm00Var.m = cursorO.getLong(11);
            qm00Var.n = cursorO.getLong(33);
            qm00Var.o = cursorO.getLong(12);
            qm00Var.p = cursorO.getString(13);
            qm00Var.q = Long.valueOf(cursorO.getLong(14));
            qm00Var.r = Long.valueOf(cursorO.getLong(15));
            qm00Var.s = Long.valueOf(cursorO.getLong(16));
            qm00Var.t = Long.valueOf(cursorO.getLong(17));
            qm00Var.u = cursorO.getString(18);
            qm00Var.v = cursorO.getString(19);
            qm00Var.w = cursorO.getString(20);
            qm00Var.x = Double.valueOf(cursorO.getDouble(21));
            qm00Var.y = Long.valueOf(cursorO.getLong(22));
            qm00Var.z = Long.valueOf(cursorO.getLong(23));
            qm00Var.A = Long.valueOf(cursorO.getLong(24));
            qm00Var.B = Long.valueOf(cursorO.getLong(25));
            qm00Var.C = Double.valueOf(cursorO.getDouble(26));
            qm00Var.D = Double.valueOf(cursorO.getDouble(27));
            qm00Var.E = cursorO.getString(28);
            qm00Var.F = cursorO.getString(29);
            qm00Var.I = cursorO.getInt(30);
            qm00Var.G = cursorO.getString(31);
            qm00Var.H = cursorO.getString(32);
            qm00Var.e = cursorO.getString(34);
            qm00Var.J = Boolean.valueOf(cursorO.getInt(35) != 0);
        } else {
            nfzVar = null;
            qm00Var = null;
        }
        if (!cursorO.isClosed()) {
            cursorO.close();
        }
        if (qm00Var == null) {
            return nfzVar;
        }
        nfz nfzVar2 = new nfz();
        nfzVar2.setLocalId(qm00Var.a);
        nfzVar2.setRemoteId(qm00Var.b);
        nfzVar2.getMetadata().setCreatedAt(qm00Var.c);
        nfzVar2.getMetadata().setUpdatedAt(qm00Var.d);
        nfzVar2.setName(qm00Var.f);
        nfzVar2.setOverview(qm00Var.g);
        nfzVar2.setSlug(qm00Var.h);
        nfzVar2.setPopularity(qm00Var.i);
        nfzVar2.setDefaultMapLocalId(qm00Var.m);
        nfzVar2.setDefaultMapRemoteId(qm00Var.n);
        nfzVar2.setDefaultPhotoLocalId(qm00Var.l);
        nfzVar2.setDetailLevel(qm00Var.I);
        nfzVar2.setRetrievedAt(qm00Var.e);
        nfzVar2.setHideSummary(qm00Var.J);
        if (qm00Var.t.longValue() > 0) {
            m6p m6pVar = new m6p(qm00Var.C, qm00Var.D);
            String str = qm00Var.u;
            if (str == null) {
                str = "";
            }
            nfzVar2.setParkArea(new l6p(qm00Var.p, m6pVar, qm00Var.q, qm00Var.r, qm00Var.s, qm00Var.t.longValue(), str, qm00Var.v, qm00Var.w, qm00Var.x, qm00Var.y, qm00Var.z, qm00Var.A, qm00Var.B));
        }
        boolean zIsEmpty = TextUtils.isEmpty(qm00Var.E);
        Gson gson = this.B;
        if (zIsEmpty) {
            nfzVar2.setTrailDetail(new dlz());
        } else {
            nfzVar2.setTrailDetail((dlz) gson.fromJson(qm00Var.E, dlz.class));
        }
        if (TextUtils.isEmpty(qm00Var.F)) {
            nfzVar2.setWeatherForecast(new iy20());
        } else {
            nfzVar2.setWeatherForecast((iy20) gson.fromJson(qm00Var.F, iy20.class));
        }
        if (TextUtils.isEmpty(qm00Var.G)) {
            nfzVar2.setTrailCounts(new ykz());
        } else {
            nfzVar2.setTrailCounts((ykz) gson.fromJson(qm00Var.G, ykz.class));
        }
        if (TextUtils.isEmpty(qm00Var.H)) {
            nfzVar2.setRatingsBreakdown(new oyr());
        } else {
            nfzVar2.setRatingsBreakdown((oyr) gson.fromJson(qm00Var.H, oyr.class));
        }
        nfzVar2.setAttributes(new mgz(this.b.a(nfzVar2.getRemoteId())));
        rz1 rz1Var2 = this.j;
        long j2 = qm00Var.j;
        rz1Var2.getClass();
        osx osxVar2 = new osx("route_types");
        osxVar2.b = rz1.l;
        String[] strArr2 = {String.valueOf(j2)};
        osxVar2.c = "_id= ?";
        osxVar2.d = strArr2;
        osxVar2.b("1");
        Cursor cursorO2 = rz1Var2.b.o(osxVar2.a());
        if (cursorO2.moveToFirst()) {
            w6u w6uVar2 = new w6u();
            w6uVar2.setLocalId(cursorO2.getLong(0));
            w6uVar2.setUid(cursorO2.getString(1));
            w6uVar2.setName(cursorO2.getString(2));
            w6uVar = w6uVar2;
        } else {
            w6uVar = nfzVar;
        }
        if (!cursorO2.isClosed()) {
            cursorO2.close();
        }
        if (w6uVar != 0) {
            nfzVar2.setRouteType(w6uVar);
        }
        k8j k8jVarD = c88.d(this.k.o(qm00Var.k));
        if (k8jVarD != null) {
            nfzVar2.setLocation(k8jVarD);
        }
        rz1 rz1Var3 = this.i;
        long j3 = qm00Var.a;
        rz1Var3.getClass();
        osx osxVar3 = new osx("trail_geo_stats");
        osxVar3.b = rz1.q;
        String[] strArr3 = {String.valueOf(j3)};
        osxVar3.c = "trail_id = ?";
        osxVar3.d = strArr3;
        osxVar3.b("1");
        Cursor cursorO3 = rz1Var3.b.o(osxVar3.a());
        d900 d900Var = cursorO3.moveToFirst() ? new d900(cursorO3.getDouble(2), cursorO3.getDouble(3), cursorO3.getDouble(4), cursorO3.getDouble(5), cursorO3.getDouble(6), cursorO3.getLong(0), cursorO3.getLong(1)) : nfzVar;
        if (!cursorO3.isClosed()) {
            cursorO3.close();
        }
        if (d900Var != 0) {
            c900 c900Var = new c900();
            c900Var.setElevationGain(d900Var.b());
            c900Var.setElevationMax(d900Var.c());
            c900Var.setElevationStart(d900Var.d());
            c900Var.setLength(d900Var.e());
            c900Var.setDurationMinutes(d900Var.a());
            nfzVar2.setGeoStats(c900Var);
        }
        long j4 = qm00Var.o;
        ufz ufzVar = new ufz();
        rz1 rz1Var4 = this.h;
        long j5 = qm00Var.a;
        rz1Var4.getClass();
        osx osxVar4 = new osx("trail_activity_stats");
        osxVar4.b = rz1.o;
        String[] strArr4 = {String.valueOf(j5), String.valueOf(j4)};
        osxVar4.c = "trail_id = ? AND attribute_id = ?";
        osxVar4.d = strArr4;
        osxVar4.b("1");
        Cursor cursorO4 = rz1Var4.b.o(osxVar4.a());
        vfz vfzVar = cursorO4.moveToFirst() ? new vfz(cursorO4.getLong(0), cursorO4.getLong(1), cursorO4.getLong(2), cursorO4.getDouble(3), cursorO4.getDouble(4), cursorO4.getInt(5), cursorO4.getInt(6), cursorO4.getInt(7), cursorO4.getInt(8)) : nfzVar;
        if (!cursorO4.isClosed()) {
            cursorO4.close();
        }
        if (vfzVar != 0) {
            ufzVar.setActivityId(j4);
            ufzVar.setTrailId(qm00Var.a);
            ufzVar.setDifficulty(vfzVar.a());
            ufzVar.setDuration(vfzVar.b());
            ufzVar.setRating(vfzVar.c());
            ufzVar.setVisitorUsage(vfzVar.f());
            ufzVar.setSeasonStart(vfzVar.e());
            ufzVar.setSeasonEnd(vfzVar.d());
        }
        nfzVar2.setDefaultActivityStats(ufzVar);
        ArrayList<af00> arrayList = new ArrayList();
        ((List) khg.x0(this.d.Q().a, true, false, new f9s(qm00Var.b, (byte) 28))).forEach(new u78(arrayList, (byte) 0));
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (af00 af00Var : arrayList) {
            pd00 pd00VarJ = c88.j(af00Var);
            long j6 = af00Var.i;
            if (j6 > 0) {
                ca20 ca20VarR = this.x.r(j6);
                pd00VarJ.setUser(ca20VarR == null ? nfzVar : z(ca20VarR, false));
            }
            arrayList2.add(pd00VarJ);
        }
        Collections.sort(arrayList2, new ms7((byte) 1));
        nfzVar2.setPhotos(new LinkedHashSet<>(arrayList2));
        nfzVar2.setDefaultMap(k(this.p.f(qm00Var.m), true));
        return nfzVar2;
    }

    public final LinkedList y(long j) {
        sd00 sd00Var = this.A;
        sd00Var.getClass();
        rd00 rd00Var = sd00Var.a;
        LinkedList linkedList = new LinkedList();
        ArrayList<af00> arrayList = new ArrayList();
        ((List) khg.x0(sd00Var.b.Q().a, true, false, new f9s(j, (byte) 27))).forEach(new u78(arrayList, (byte) 2));
        if (!arrayList.isEmpty()) {
            ca20 ca20VarR = ((v78) rd00Var).x.r(j);
            wq10 wq10VarZ = ca20VarR != null ? ((v78) rd00Var).z(ca20VarR, false) : null;
            for (af00 af00Var : arrayList) {
                pd00 pd00VarJ = c88.j(af00Var);
                pd00VarJ.getClass();
                sd00Var.d(pd00VarJ, af00Var);
                if (wq10VarZ != null) {
                    pd00VarJ.setUser(wq10VarZ);
                }
                linkedList.add(pd00VarJ);
            }
        }
        return linkedList;
    }

    public final wq10 z(ca20 ca20Var, boolean z) {
        this.C.getClass();
        wq10 wq10VarS = vlf.S(ca20Var, this.B);
        if (wq10VarS != null && z) {
            ubj ubjVarO = this.k.o(ca20Var.x);
            wq10VarS.setLocation(ubjVarO != null ? c88.d(ubjVarO) : null);
        }
        return wq10VarS;
    }
}
