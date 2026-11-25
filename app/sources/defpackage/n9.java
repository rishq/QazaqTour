package defpackage;

import io.ktor.http.ContentDisposition;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class n9 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ long c;

    public /* synthetic */ n9(long j, l58 l58Var) {
        this.b = (byte) 9;
        this.c = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object a(Object obj) throws Exception {
        long j = this.c;
        ofu ofuVar = (ofu) obj;
        ofuVar.getClass();
        ufu ufuVarI1 = ofuVar.i1("SELECT * FROM table_park WHERE _canonicalParkId = ?");
        try {
            ufuVarI1.p(1, j);
            int iG = syi.G(ufuVarI1, "_rowId");
            int iG2 = syi.G(ufuVarI1, "_canonicalParkId");
            int iG3 = syi.G(ufuVarI1, "slug");
            int iG4 = syi.G(ufuVarI1, "expirationId");
            int iG5 = syi.G(ufuVarI1, "schemaVersion");
            int iG6 = syi.G(ufuVarI1, "parkPageContentJsonString");
            Object uqaVar = null;
            if (ufuVarI1.g1()) {
                long j2 = ufuVarI1.getLong(iG);
                long j3 = ufuVarI1.getLong(iG2);
                String strQ0 = ufuVarI1.isNull(iG3) ? null : ufuVarI1.Q0(iG3);
                uqaVar = new uqa((int) ufuVarI1.getLong(iG5), j2, j3, ufuVarI1.isNull(iG4) ? null : Long.valueOf(ufuVarI1.getLong(iG4)), strQ0, ufuVarI1.isNull(iG6) ? null : ufuVarI1.Q0(iG6));
            }
            return uqaVar;
        } finally {
            ufuVarI1.close();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object b(Object obj) throws Exception {
        long j = this.c;
        ofu ofuVar = (ofu) obj;
        ofuVar.getClass();
        ufu ufuVarI1 = ofuVar.i1("SELECT * FROM table_park_alerts_page WHERE canonicalParkId = (?)");
        try {
            ufuVarI1.p(1, j);
            int iG = syi.G(ufuVarI1, "_rowId");
            int iG2 = syi.G(ufuVarI1, "canonicalParkId");
            int iG3 = syi.G(ufuVarI1, "expirationId");
            int iG4 = syi.G(ufuVarI1, "schemaVersion");
            int iG5 = syi.G(ufuVarI1, "parkAlertsPageContentJsonString");
            Object vqaVar = null;
            if (ufuVarI1.g1()) {
                vqaVar = new vqa((int) ufuVarI1.getLong(iG4), ufuVarI1.getLong(iG), ufuVarI1.getLong(iG2), ufuVarI1.isNull(iG3) ? null : Long.valueOf(ufuVarI1.getLong(iG3)), ufuVarI1.isNull(iG5) ? null : ufuVarI1.Q0(iG5));
            }
            return vqaVar;
        } finally {
            ufuVarI1.close();
        }
    }

    private final Object c(Object obj) throws Exception {
        long j = this.c;
        ofu ofuVar = (ofu) obj;
        ofuVar.getClass();
        ufu ufuVarI1 = ofuVar.i1("DELETE FROM table_trail_parents WHERE canonicalTrailId = ?");
        try {
            ufuVarI1.p(1, j);
            ufuVarI1.g1();
            return Unit.a;
        } finally {
            ufuVarI1.close();
        }
    }

    private final Object e(Object obj) throws Exception {
        long j = this.c;
        ofu ofuVar = (ofu) obj;
        ofuVar.getClass();
        ufu ufuVarI1 = ofuVar.i1("DELETE FROM table_trail_children WHERE canonicalTrailId = ?");
        try {
            ufuVarI1.p(1, j);
            ufuVarI1.g1();
            return Unit.a;
        } finally {
            ufuVarI1.close();
        }
    }

    private final Object f(Object obj) throws Exception {
        long j = this.c;
        ofu ofuVar = (ofu) obj;
        ofuVar.getClass();
        ufu ufuVarI1 = ofuVar.i1("DELETE FROM table_trail_alerts WHERE canonicalTrailId = ?");
        try {
            ufuVarI1.p(1, j);
            ufuVarI1.g1();
            return Unit.a;
        } finally {
            ufuVarI1.close();
        }
    }

    private final Object g(Object obj) throws Exception {
        long j = this.c;
        ofu ofuVar = (ofu) obj;
        ofuVar.getClass();
        ufu ufuVarI1 = ofuVar.i1("SELECT tokenId FROM table_join_trail_visitations_to_busy_labels_token WHERE canonicalTrailId = ? LIMIT 1");
        try {
            ufuVarI1.p(1, j);
            Long lValueOf = null;
            if (ufuVarI1.g1() && !ufuVarI1.isNull(0)) {
                lValueOf = Long.valueOf(ufuVarI1.getLong(0));
            }
            return lValueOf;
        } finally {
            ufuVarI1.close();
        }
    }

    private final Object h(Object obj) throws Exception {
        long j = this.c;
        ofu ofuVar = (ofu) obj;
        ofuVar.getClass();
        ufu ufuVarI1 = ofuVar.i1("DELETE FROM table_trail_visitations_busy_labels_token WHERE _tokenId = ? AND NOT EXISTS (SELECT 1 FROM table_join_trail_visitations_to_busy_labels_token WHERE tokenId = ?)");
        try {
            ufuVarI1.p(1, j);
            ufuVarI1.p(2, j);
            ufuVarI1.g1();
            return Unit.a;
        } finally {
            ufuVarI1.close();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        List list;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        byte b = this.b;
        Object db5Var = null;
        long j = this.c;
        switch (b) {
            case 0:
                yr9 yr9Var = (yr9) obj;
                yr9Var.getClass();
                yr9.O0(yr9Var, this.c, (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L) | (((long) Float.floatToRawIntBits(0.0f)) << 32), (4294967295L & ((long) Float.floatToRawIntBits(0.0f))) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (yr9Var.e() >> 32)))) << 32), yr9Var.x0(1.0f), 0, null, 496);
                return Unit.a;
            case 1:
                ofu ofuVar = (ofu) obj;
                ofuVar.getClass();
                ufu ufuVarI1 = ofuVar.i1("\n        SELECT DISTINCT substr(created_at, 1, 7) AS activity_month\n        FROM maps\n        WHERE type = \"track\"\n            AND user_id = ?\n            AND is_marked_for_deletion <> 1\n            AND created_at IS NOT NULL\n            AND length(created_at) >= 7\n        ORDER BY activity_month DESC\n        ");
                try {
                    ufuVarI1.p(1, j);
                    ArrayList arrayList = new ArrayList();
                    while (ufuVarI1.g1()) {
                        arrayList.add(ufuVarI1.Q0(0));
                    }
                    ufuVarI1.close();
                    return arrayList;
                } catch (Throwable th) {
                    ufuVarI1.close();
                    throw th;
                }
            case 2:
                jt3 jt3Var = (jt3) obj;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (jt3Var.b.e() >> 32)) / 2.0f;
                return jt3Var.c(new f51(fIntBitsToFloat, (Object) coj.y(jt3Var, fIntBitsToFloat), (Object) new ee3(j, 5), (byte) 0));
            case 3:
                ofu ofuVar2 = (ofu) obj;
                ofuVar2.getClass();
                ufu ufuVarI2 = ofuVar2.i1("DELETE FROM blocked_user_table WHERE user_remote_id = ?");
                try {
                    ufuVarI2.p(1, j);
                    ufuVarI2.g1();
                    return Integer.valueOf(swi.z(ofuVar2));
                } finally {
                    ufuVarI2.close();
                }
            case 4:
                ((j39) obj).getClass();
                return new mug(szr.P(j));
            case 5:
                yr9 yr9Var2 = (yr9) obj;
                yr9Var2.getClass();
                yr9.J0(yr9Var2, this.c, 0.0f, 0L, 0.0f, null, 126);
                return Unit.a;
            case 6:
                ofu ofuVar3 = (ofu) obj;
                ofuVar3.getClass();
                ufu ufuVarI3 = ofuVar3.i1("SELECT COUNT(*) FROM table_reviews WHERE canonical_trail_id = ?");
                try {
                    ufuVarI3.p(1, j);
                    int i6 = ufuVarI3.g1() ? (int) ufuVarI3.getLong(0) : 0;
                    ufuVarI3.close();
                    return Integer.valueOf(i6);
                } catch (Throwable th2) {
                    ufuVarI3.close();
                    throw th2;
                }
            case 7:
                ofu ofuVar4 = (ofu) obj;
                ofuVar4.getClass();
                ufu ufuVarI4 = ofuVar4.i1("SELECT * FROM table_community_ratings WHERE canonical_trail_id = ? LIMIT 1");
                try {
                    ufuVarI4.p(1, j);
                    int iG = syi.G(ufuVarI4, "local_id");
                    int iG2 = syi.G(ufuVarI4, "canonical_trail_id");
                    int iG3 = syi.G(ufuVarI4, "created_at");
                    int iG4 = syi.G(ufuVarI4, "updated_at");
                    int iG5 = syi.G(ufuVarI4, "displayDifficulty");
                    int iG6 = syi.G(ufuVarI4, "averageDifficultyPercentage");
                    int iG7 = syi.G(ufuVarI4, "easy_count");
                    int iG8 = syi.G(ufuVarI4, "easy_percentage");
                    int iG9 = syi.G(ufuVarI4, "moderate_count");
                    int iG10 = syi.G(ufuVarI4, "moderate_percentage");
                    int iG11 = syi.G(ufuVarI4, "hard_count");
                    int iG12 = syi.G(ufuVarI4, "hard_percentage");
                    int iG13 = syi.G(ufuVarI4, "strenuous_count");
                    int iG14 = syi.G(ufuVarI4, "strenuous_percentage");
                    if (ufuVarI4.g1()) {
                        db5Var = new db5(ufuVarI4.getLong(iG), ufuVarI4.getLong(iG2), ufuVarI4.Q0(iG3), ufuVarI4.isNull(iG4) ? null : ufuVarI4.Q0(iG4), ufuVarI4.Q0(iG5), ufuVarI4.getDouble(iG6), new cb5(new bb5(ufuVarI4.getDouble(iG8), (int) ufuVarI4.getLong(iG7)), new bb5(ufuVarI4.getDouble(iG10), (int) ufuVarI4.getLong(iG9)), new bb5(ufuVarI4.getDouble(iG12), (int) ufuVarI4.getLong(iG11)), new bb5(ufuVarI4.getDouble(iG14), (int) ufuVarI4.getLong(iG13))));
                    }
                    return db5Var;
                } finally {
                    ufuVarI4.close();
                }
            case 8:
                ((miv) obj).d(egv.a, new dgv(ehf.Cursor, this.c, cgv.Middle, true));
                return Unit.a;
            case 9:
                ofu ofuVar5 = (ofu) obj;
                ofuVar5.getClass();
                ufu ufuVarI5 = ofuVar5.i1("SELECT * FROM MAP_LAYER_DOWNLOAD_BUNDLE WHERE mapLayerDownloadId = ?");
                try {
                    ufuVarI5.p(1, j);
                    int iG15 = syi.G(ufuVarI5, "_id");
                    int iG16 = syi.G(ufuVarI5, "mapLayerDownloadId");
                    int iG17 = syi.G(ufuVarI5, "mapBundleKey");
                    int iG18 = syi.G(ufuVarI5, "status");
                    int iG19 = syi.G(ufuVarI5, "completionFraction");
                    int iG20 = syi.G(ufuVarI5, ContentDisposition.Parameters.Size);
                    ArrayList arrayList2 = new ArrayList();
                    while (ufuVarI5.g1()) {
                        arrayList2.add(new u0k(ufuVarI5.getLong(iG15), ufuVarI5.getLong(iG16), ufuVarI5.Q0(iG17), vo5.j(ufuVarI5.Q0(iG18)), (float) ufuVarI5.getDouble(iG19), ufuVarI5.isNull(iG20) ? null : Long.valueOf(ufuVarI5.getLong(iG20))));
                        break;
                    }
                    return arrayList2;
                } finally {
                    ufuVarI5.close();
                }
            case 10:
                ofu ofuVar6 = (ofu) obj;
                ofuVar6.getClass();
                ufu ufuVarI6 = ofuVar6.i1("DELETE FROM MAP_LAYER_DOWNLOAD_BUNDLE WHERE mapLayerDownloadId = ?");
                try {
                    ufuVarI6.p(1, j);
                    ufuVarI6.g1();
                    return Unit.a;
                } finally {
                    ufuVarI6.close();
                }
            case 11:
                ofu ofuVar7 = (ofu) obj;
                ofuVar7.getClass();
                ufu ufuVarI7 = ofuVar7.i1("\n        SELECT MAP_LAYER_DOWNLOAD_METADATA.*, MAP_LAYER_DOWNLOAD.* FROM MAP_LAYER_DOWNLOAD_METADATA\n        JOIN MAP_LAYER_DOWNLOAD ON MAP_LAYER_DOWNLOAD_METADATA.mapLocalId = MAP_LAYER_DOWNLOAD.MAP_LOCAL_ID\n        WHERE MAP_LAYER_DOWNLOAD_METADATA.mapLocalId = ?\n        ");
                try {
                    ufuVarI7.p(1, j);
                    int iG21 = syi.G(ufuVarI7, "_id");
                    int iG22 = syi.G(ufuVarI7, "MAP_LOCAL_ID");
                    int iG23 = syi.G(ufuVarI7, "LAYER_UID");
                    int iG24 = syi.G(ufuVarI7, "DOWNLOAD_STATUS");
                    int iG25 = syi.G(ufuVarI7, "STORE_TYPE");
                    int iG26 = syi.G(ufuVarI7, "TOP_LEFT_LATITUDE");
                    int iG27 = syi.G(ufuVarI7, "TOP_LEFT_LONGITUDE");
                    int iG28 = syi.G(ufuVarI7, "BOTTOM_RIGHT_LATITUDE");
                    int iG29 = syi.G(ufuVarI7, "BOTTOM_RIGHT_LONGITUDE");
                    int iG30 = syi.G(ufuVarI7, "analyticsDownloadId");
                    int iG31 = syi.G(ufuVarI7, "attempts");
                    int iG32 = syi.G(ufuVarI7, "mapRemoteId");
                    int iG33 = syi.G(ufuVarI7, "mapboxStyleId");
                    int iG34 = syi.G(ufuVarI7, "mapLocalId");
                    int iG35 = syi.G(ufuVarI7, "mapDownloadedTimestamp");
                    int iG36 = syi.G(ufuVarI7, "lastViewedTimestamp");
                    int iG37 = syi.G(ufuVarI7, "styleUID");
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    while (ufuVarI7.g1()) {
                        iG22 = iG22;
                        int i7 = iG23;
                        s0k s0kVar = new s0k(ufuVarI7.getLong(iG21), ufuVarI7.getLong(iG22), ufuVarI7.Q0(iG23), (int) ufuVarI7.getLong(iG24), (int) ufuVarI7.getLong(iG25), ufuVarI7.getDouble(iG26), ufuVarI7.getDouble(iG27), ufuVarI7.getDouble(iG28), ufuVarI7.getDouble(iG29), ufuVarI7.Q0(iG30), (int) ufuVarI7.getLong(iG31), ufuVarI7.isNull(iG32) ? null : Long.valueOf(ufuVarI7.getLong(iG32)), ufuVarI7.isNull(iG33) ? null : ufuVarI7.Q0(iG33));
                        if (linkedHashMap.containsKey(s0kVar)) {
                            list = (List) sjk.c(s0kVar, linkedHashMap);
                        } else {
                            ArrayList arrayList3 = new ArrayList();
                            linkedHashMap.put(s0kVar, arrayList3);
                            list = arrayList3;
                        }
                        if (ufuVarI7.isNull(iG34)) {
                            i = iG35;
                            if (ufuVarI7.isNull(i)) {
                                i2 = iG21;
                                i3 = iG36;
                                if (ufuVarI7.isNull(i3)) {
                                    i4 = iG24;
                                    i5 = iG37;
                                    if (ufuVarI7.isNull(i5)) {
                                        iG37 = i5;
                                        iG24 = i4;
                                        iG36 = i3;
                                        iG21 = i2;
                                        iG35 = i;
                                    }
                                    iG23 = i7;
                                }
                                int i8 = i3;
                                list.add(new c1k(ufuVarI7.getLong(iG34), ufuVarI7.getLong(i), ufuVarI7.getLong(i3), ufuVarI7.Q0(i5)));
                                int i9 = i5;
                                iG24 = i4;
                                iG36 = i8;
                                iG37 = i9;
                                iG21 = i2;
                                iG35 = i;
                                iG23 = i7;
                            }
                            i4 = iG24;
                            i5 = iG37;
                            int i10 = i3;
                            list.add(new c1k(ufuVarI7.getLong(iG34), ufuVarI7.getLong(i), ufuVarI7.getLong(i3), ufuVarI7.Q0(i5)));
                            int i11 = i5;
                            iG24 = i4;
                            iG36 = i10;
                            iG37 = i11;
                            iG21 = i2;
                            iG35 = i;
                            iG23 = i7;
                        } else {
                            i = iG35;
                        }
                        i2 = iG21;
                        i3 = iG36;
                        i4 = iG24;
                        i5 = iG37;
                        int i12 = i3;
                        list.add(new c1k(ufuVarI7.getLong(iG34), ufuVarI7.getLong(i), ufuVarI7.getLong(i3), ufuVarI7.Q0(i5)));
                        int i13 = i5;
                        iG24 = i4;
                        iG36 = i12;
                        iG37 = i13;
                        iG21 = i2;
                        iG35 = i;
                        iG23 = i7;
                        break;
                    }
                    return linkedHashMap;
                } finally {
                    ufuVarI7.close();
                }
            case 12:
                ofu ofuVar8 = (ofu) obj;
                ofuVar8.getClass();
                ufu ufuVarI8 = ofuVar8.i1("DELETE FROM MAP_LAYER_DOWNLOAD_TILE WHERE MAP_LAYER_DOWNLOAD_LOCAL_ID = ?");
                try {
                    ufuVarI8.p(1, j);
                    ufuVarI8.g1();
                    return Unit.a;
                } finally {
                    ufuVarI8.close();
                }
            case 13:
                ofu ofuVar9 = (ofu) obj;
                ofuVar9.getClass();
                ufu ufuVarI9 = ofuVar9.i1("SELECT * FROM MAP_LAYER_DOWNLOAD WHERE _id = ?");
                try {
                    ufuVarI9.p(1, j);
                    int iG38 = syi.G(ufuVarI9, "_id");
                    int iG39 = syi.G(ufuVarI9, "MAP_LOCAL_ID");
                    int iG40 = syi.G(ufuVarI9, "LAYER_UID");
                    int iG41 = syi.G(ufuVarI9, "DOWNLOAD_STATUS");
                    int iG42 = syi.G(ufuVarI9, "STORE_TYPE");
                    int iG43 = syi.G(ufuVarI9, "TOP_LEFT_LATITUDE");
                    int iG44 = syi.G(ufuVarI9, "TOP_LEFT_LONGITUDE");
                    int iG45 = syi.G(ufuVarI9, "BOTTOM_RIGHT_LATITUDE");
                    int iG46 = syi.G(ufuVarI9, "BOTTOM_RIGHT_LONGITUDE");
                    int iG47 = syi.G(ufuVarI9, "analyticsDownloadId");
                    int iG48 = syi.G(ufuVarI9, "attempts");
                    int iG49 = syi.G(ufuVarI9, "mapRemoteId");
                    int iG50 = syi.G(ufuVarI9, "mapboxStyleId");
                    if (ufuVarI9.g1()) {
                        db5Var = new s0k(ufuVarI9.getLong(iG38), ufuVarI9.getLong(iG39), ufuVarI9.Q0(iG40), (int) ufuVarI9.getLong(iG41), (int) ufuVarI9.getLong(iG42), ufuVarI9.getDouble(iG43), ufuVarI9.getDouble(iG44), ufuVarI9.getDouble(iG45), ufuVarI9.getDouble(iG46), ufuVarI9.Q0(iG47), (int) ufuVarI9.getLong(iG48), ufuVarI9.isNull(iG49) ? null : Long.valueOf(ufuVarI9.getLong(iG49)), ufuVarI9.isNull(iG50) ? null : ufuVarI9.Q0(iG50));
                    }
                    return db5Var;
                } finally {
                    ufuVarI9.close();
                }
            case 14:
                ofu ofuVar10 = (ofu) obj;
                ofuVar10.getClass();
                ufu ufuVarI10 = ofuVar10.i1("SELECT MAP_LAYER_DOWNLOAD._id AS id, MAP_LAYER_DOWNLOAD.DOWNLOAD_STATUS AS downloadStatus, MAP_LAYER_DOWNLOAD.MAP_LOCAL_ID AS mapLocalId, MAP_LAYER_DOWNLOAD.LAYER_UID AS layerUid, (SUM(MAP_LAYER_DOWNLOAD_BUNDLE.size) / SUM(MAP_LAYER_DOWNLOAD_BUNDLE.size / MAP_LAYER_DOWNLOAD_BUNDLE.completionFraction)) as fraction FROM MAP_LAYER_DOWNLOAD JOIN MAP_LAYER_DOWNLOAD_BUNDLE ON MAP_LAYER_DOWNLOAD._id = MAP_LAYER_DOWNLOAD_BUNDLE.mapLayerDownloadId WHERE MAP_LAYER_DOWNLOAD._id = ?");
                try {
                    ufuVarI10.p(1, j);
                    ArrayList arrayList4 = new ArrayList();
                    while (ufuVarI10.g1()) {
                        arrayList4.add(new i58(ufuVarI10.getLong(0), (int) ufuVarI10.getLong(1), ufuVarI10.getLong(2), ufuVarI10.Q0(3), (float) ufuVarI10.getDouble(4)));
                    }
                    ufuVarI10.close();
                    return arrayList4;
                } catch (Throwable th3) {
                    ufuVarI10.close();
                    throw th3;
                }
            case 15:
                ofu ofuVar11 = (ofu) obj;
                ofuVar11.getClass();
                ufu ufuVarI11 = ofuVar11.i1("UPDATE MAP_LAYER_DOWNLOAD SET DOWNLOAD_STATUS = (SELECT CASE WHEN errors > 0 THEN 3 WHEN fraction > 0.99 THEN 2 WHEN fraction > 0.97 THEN 1 ELSE 0 END FROM (SELECT (SUM(size) / SUM(size / completionFraction)) as fraction, SUM(CASE status WHEN \"Error\" THEN 1 ELSE 0 END) AS errors FROM MAP_LAYER_DOWNLOAD_BUNDLE WHERE mapLayerDownloadId = ? GROUP BY mapLayerDownloadId ) ) WHERE _id = ?");
                try {
                    ufuVarI11.p(1, j);
                    ufuVarI11.p(2, j);
                    ufuVarI11.g1();
                    return Unit.a;
                } finally {
                    ufuVarI11.close();
                }
            case 16:
                ofu ofuVar12 = (ofu) obj;
                ofuVar12.getClass();
                ufu ufuVarI12 = ofuVar12.i1("SELECT * FROM MAP_LAYER_DOWNLOAD WHERE mapRemoteId = ?");
                try {
                    ufuVarI12.p(1, j);
                    int iG51 = syi.G(ufuVarI12, "_id");
                    int iG52 = syi.G(ufuVarI12, "MAP_LOCAL_ID");
                    int iG53 = syi.G(ufuVarI12, "LAYER_UID");
                    int iG54 = syi.G(ufuVarI12, "DOWNLOAD_STATUS");
                    int iG55 = syi.G(ufuVarI12, "STORE_TYPE");
                    int iG56 = syi.G(ufuVarI12, "TOP_LEFT_LATITUDE");
                    int iG57 = syi.G(ufuVarI12, "TOP_LEFT_LONGITUDE");
                    int iG58 = syi.G(ufuVarI12, "BOTTOM_RIGHT_LATITUDE");
                    int iG59 = syi.G(ufuVarI12, "BOTTOM_RIGHT_LONGITUDE");
                    int iG60 = syi.G(ufuVarI12, "analyticsDownloadId");
                    int iG61 = syi.G(ufuVarI12, "attempts");
                    int iG62 = syi.G(ufuVarI12, "mapRemoteId");
                    int iG63 = syi.G(ufuVarI12, "mapboxStyleId");
                    ArrayList arrayList5 = new ArrayList();
                    while (ufuVarI12.g1()) {
                        int i14 = iG52;
                        int i15 = iG53;
                        arrayList5.add(new s0k(ufuVarI12.getLong(iG51), ufuVarI12.getLong(iG52), ufuVarI12.Q0(iG53), (int) ufuVarI12.getLong(iG54), (int) ufuVarI12.getLong(iG55), ufuVarI12.getDouble(iG56), ufuVarI12.getDouble(iG57), ufuVarI12.getDouble(iG58), ufuVarI12.getDouble(iG59), ufuVarI12.Q0(iG60), (int) ufuVarI12.getLong(iG61), ufuVarI12.isNull(iG62) ? null : Long.valueOf(ufuVarI12.getLong(iG62)), ufuVarI12.isNull(iG63) ? null : ufuVarI12.Q0(iG63)));
                        iG52 = i14;
                        iG53 = i15;
                        break;
                    }
                    return arrayList5;
                } finally {
                    ufuVarI12.close();
                }
            case 17:
                ofu ofuVar13 = (ofu) obj;
                ofuVar13.getClass();
                ufu ufuVarI13 = ofuVar13.i1("SELECT * FROM MAP_LAYER_DOWNLOAD WHERE MAP_LOCAL_ID = ?");
                try {
                    ufuVarI13.p(1, j);
                    int iG64 = syi.G(ufuVarI13, "_id");
                    int iG65 = syi.G(ufuVarI13, "MAP_LOCAL_ID");
                    int iG66 = syi.G(ufuVarI13, "LAYER_UID");
                    int iG67 = syi.G(ufuVarI13, "DOWNLOAD_STATUS");
                    int iG68 = syi.G(ufuVarI13, "STORE_TYPE");
                    int iG69 = syi.G(ufuVarI13, "TOP_LEFT_LATITUDE");
                    int iG70 = syi.G(ufuVarI13, "TOP_LEFT_LONGITUDE");
                    int iG71 = syi.G(ufuVarI13, "BOTTOM_RIGHT_LATITUDE");
                    int iG72 = syi.G(ufuVarI13, "BOTTOM_RIGHT_LONGITUDE");
                    int iG73 = syi.G(ufuVarI13, "analyticsDownloadId");
                    int iG74 = syi.G(ufuVarI13, "attempts");
                    int iG75 = syi.G(ufuVarI13, "mapRemoteId");
                    int iG76 = syi.G(ufuVarI13, "mapboxStyleId");
                    ArrayList arrayList6 = new ArrayList();
                    while (ufuVarI13.g1()) {
                        int i16 = iG65;
                        int i17 = iG66;
                        arrayList6.add(new s0k(ufuVarI13.getLong(iG64), ufuVarI13.getLong(iG65), ufuVarI13.Q0(iG66), (int) ufuVarI13.getLong(iG67), (int) ufuVarI13.getLong(iG68), ufuVarI13.getDouble(iG69), ufuVarI13.getDouble(iG70), ufuVarI13.getDouble(iG71), ufuVarI13.getDouble(iG72), ufuVarI13.Q0(iG73), (int) ufuVarI13.getLong(iG74), ufuVarI13.isNull(iG75) ? null : Long.valueOf(ufuVarI13.getLong(iG75)), ufuVarI13.isNull(iG76) ? null : ufuVarI13.Q0(iG76)));
                        iG65 = i16;
                        iG66 = i17;
                        break;
                    }
                    return arrayList6;
                } finally {
                    ufuVarI13.close();
                }
            case 18:
                ofu ofuVar14 = (ofu) obj;
                ofuVar14.getClass();
                ufu ufuVarI14 = ofuVar14.i1("DELETE FROM table_trail_permit WHERE trail_id = ?");
                try {
                    ufuVarI14.p(1, j);
                    ufuVarI14.g1();
                    return Unit.a;
                } finally {
                    ufuVarI14.close();
                }
            case 19:
                ofu ofuVar15 = (ofu) obj;
                ofuVar15.getClass();
                ufu ufuVarI15 = ofuVar15.i1("SELECT _canonicalTrailId FROM table_join_area_to_trail WHERE areaId = ?");
                try {
                    ufuVarI15.p(1, j);
                    ArrayList arrayList7 = new ArrayList();
                    while (ufuVarI15.g1()) {
                        arrayList7.add(Long.valueOf(ufuVarI15.getLong(0)));
                    }
                    ufuVarI15.close();
                    return arrayList7;
                } catch (Throwable th4) {
                    ufuVarI15.close();
                    throw th4;
                }
            case 20:
                ofu ofuVar16 = (ofu) obj;
                ofuVar16.getClass();
                ufu ufuVarI16 = ofuVar16.i1("\n                DELETE FROM table_observation\n                WHERE local_id = ?     \n            ");
                try {
                    ufuVarI16.p(1, j);
                    ufuVarI16.g1();
                    return Integer.valueOf(swi.z(ofuVar16));
                } finally {
                    ufuVarI16.close();
                }
            case 21:
                return a(obj);
            case 22:
                ofu ofuVar17 = (ofu) obj;
                ofuVar17.getClass();
                ufu ufuVarI17 = ofuVar17.i1("\n                 SELECT * FROM table_remote_key\n                 WHERE id = ?\n             ");
                try {
                    ufuVarI17.p(1, j);
                    int iG77 = syi.G(ufuVarI17, "id");
                    int iG78 = syi.G(ufuVarI17, "next_page");
                    int iG79 = syi.G(ufuVarI17, "last_updated_millis");
                    if (ufuVarI17.g1()) {
                        db5Var = new gra(ufuVarI17.getLong(iG77), ufuVarI17.getLong(iG79), ufuVarI17.Q0(iG78));
                    }
                    return db5Var;
                } finally {
                    ufuVarI17.close();
                }
            case 23:
                return b(obj);
            case 24:
                return c(obj);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return e(obj);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return f(obj);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return g(obj);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return h(obj);
            default:
                ofu ofuVar18 = (ofu) obj;
                ofuVar18.getClass();
                ufu ufuVarI18 = ofuVar18.i1("SELECT areaId FROM table_join_area_to_trail WHERE _canonicalTrailId = ?");
                try {
                    ufuVarI18.p(1, j);
                    ArrayList arrayList8 = new ArrayList();
                    while (ufuVarI18.g1()) {
                        arrayList8.add(Long.valueOf(ufuVarI18.getLong(0)));
                    }
                    ufuVarI18.close();
                    return arrayList8;
                } catch (Throwable th5) {
                    ufuVarI18.close();
                    throw th5;
                }
        }
    }

    public /* synthetic */ n9(long j, byte b) {
        this.b = b;
        this.c = j;
    }
}
