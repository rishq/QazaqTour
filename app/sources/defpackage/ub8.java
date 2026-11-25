package defpackage;

import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ub8 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ long c;

    public /* synthetic */ ub8(long j, dc8 dc8Var) {
        this.b = (byte) 26;
        this.c = j;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00be A[Catch: all -> 0x00e5, TryCatch #0 {all -> 0x00e5, blocks: (B:3:0x0012, B:4:0x0050, B:6:0x0056, B:9:0x0072, B:14:0x0082, B:20:0x009b, B:22:0x00a3, B:31:0x00c7, B:30:0x00be, B:24:0x00a8, B:26:0x00b0, B:27:0x00b3, B:29:0x00bb, B:11:0x0077, B:13:0x007f, B:34:0x00e7, B:35:0x00f8), top: B:40:0x0012 }] */
    private final Object a(Object obj) throws Exception {
        gqa gqaVar;
        fqa fqaVar;
        long j = this.c;
        ofu ofuVar = (ofu) obj;
        ofuVar.getClass();
        ufu ufuVarI1 = ofuVar.i1("SELECT * FROM table_navigator_climb WHERE canonical_map_id = ?");
        try {
            ufuVarI1.p(1, j);
            int iG = syi.G(ufuVarI1, "_rowId");
            int iG2 = syi.G(ufuVarI1, "index");
            int iG3 = syi.G(ufuVarI1, "canonical_map_id");
            int iG4 = syi.G(ufuVarI1, LinkHeader.Parameters.Type);
            int iG5 = syi.G(ufuVarI1, "difficulty");
            int iG6 = syi.G(ufuVarI1, "total_distance_meters");
            int iG7 = syi.G(ufuVarI1, "total_gain_meters");
            int iG8 = syi.G(ufuVarI1, "start_percent");
            int iG9 = syi.G(ufuVarI1, "end_percent");
            ArrayList arrayList = new ArrayList();
            while (ufuVarI1.g1()) {
                long j2 = ufuVarI1.getLong(iG);
                String strQ0 = ufuVarI1.Q0(iG2);
                long j3 = ufuVarI1.getLong(iG3);
                String strQ1 = ufuVarI1.Q0(iG4);
                int i = iG;
                if (Intrinsics.f(strQ1, "Ascent")) {
                    gqaVar = gqa.Ascent;
                } else {
                    if (!Intrinsics.f(strQ1, "Descent")) {
                        throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + strQ1);
                    }
                    gqaVar = gqa.Descent;
                }
                gqa gqaVar2 = gqaVar;
                String strQ2 = ufuVarI1.Q0(iG5);
                int iHashCode = strQ2.hashCode();
                int i2 = iG2;
                if (iHashCode != -554213085) {
                    if (iHashCode != 80208303) {
                        if (iHashCode == 748463641 && strQ2.equals("VerySteep")) {
                            fqaVar = fqa.VerySteep;
                        } else {
                            k530.l("Can't convert value to enum, unknown value: ".concat(strQ2));
                            fqaVar = null;
                        }
                    } else if (strQ2.equals("Steep")) {
                        fqaVar = fqa.Steep;
                    } else {
                        k530.l("Can't convert value to enum, unknown value: ".concat(strQ2));
                        fqaVar = null;
                    }
                } else if (strQ2.equals("Moderate")) {
                    fqaVar = fqa.Moderate;
                } else {
                    k530.l("Can't convert value to enum, unknown value: ".concat(strQ2));
                    fqaVar = null;
                }
                arrayList.add(new hqa(j2, strQ0, j3, gqaVar2, fqaVar, ufuVarI1.getDouble(iG6), ufuVarI1.getDouble(iG7), ufuVarI1.getDouble(iG8), ufuVarI1.getDouble(iG9)));
                iG = i;
                iG2 = i2;
            }
            ufuVarI1.close();
            return arrayList;
        } catch (Throwable th) {
            ufuVarI1.close();
            throw th;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        uqa uqaVar;
        Long lValueOf;
        kra kraVar;
        mra mraVar;
        na8 na8Var;
        hc8 hc8Var;
        byte b = this.b;
        long j = this.c;
        switch (b) {
            case 0:
                ofu ofuVar = (ofu) obj;
                ofuVar.getClass();
                ufu ufuVarI1 = ofuVar.i1("\n                SELECT * FROM table_welcome_to_park_views\n                WHERE park_canonical_id = ?\n                ORDER BY viewed_on_millis DESC\n            ");
                try {
                    ufuVarI1.p(1, j);
                    int iG = syi.G(ufuVarI1, "local_id");
                    int iG2 = syi.G(ufuVarI1, "park_canonical_id");
                    int iG3 = syi.G(ufuVarI1, "viewed_on_millis");
                    int iG4 = syi.G(ufuVarI1, "name");
                    int iG5 = syi.G(ufuVarI1, "welcome_title");
                    int iG6 = syi.G(ufuVarI1, "welcome_sub_title");
                    int iG7 = syi.G(ufuVarI1, "asset_name");
                    ArrayList arrayList = new ArrayList();
                    while (ufuVarI1.g1()) {
                        arrayList.add(new ora(ufuVarI1.getLong(iG), ufuVarI1.getLong(iG2), ufuVarI1.getLong(iG3), ufuVarI1.Q0(iG4), ufuVarI1.Q0(iG5), ufuVarI1.Q0(iG6), ufuVarI1.isNull(iG7) ? null : ufuVarI1.Q0(iG7)));
                        break;
                    }
                    return arrayList;
                } finally {
                    ufuVarI1.close();
                }
            case 1:
                ofu ofuVar2 = (ofu) obj;
                ofuVar2.getClass();
                ufu ufuVarI2 = ofuVar2.i1("SELECT * FROM  table_park_top_sight_photos WHERE canonicalParkId = ?");
                try {
                    ufuVarI2.p(1, j);
                    int iG8 = syi.G(ufuVarI2, "_rowId");
                    int iG9 = syi.G(ufuVarI2, "canonicalParkId");
                    int iG10 = syi.G(ufuVarI2, "canonicalTopSightId");
                    int iG11 = syi.G(ufuVarI2, "topSightName");
                    int iG12 = syi.G(ufuVarI2, "canonicalPhotoId");
                    ArrayList arrayList2 = new ArrayList();
                    while (ufuVarI2.g1()) {
                        arrayList2.add(new ara(ufuVarI2.getLong(iG8), ufuVarI2.getLong(iG9), ufuVarI2.getLong(iG10), ufuVarI2.Q0(iG11), ufuVarI2.getLong(iG12)));
                    }
                    ufuVarI2.close();
                    return arrayList2;
                } catch (Throwable th) {
                    ufuVarI2.close();
                    throw th;
                }
            case 2:
                ofu ofuVar3 = (ofu) obj;
                ofuVar3.getClass();
                ufu ufuVarI3 = ofuVar3.i1("SELECT _canonicalTrailId FROM table_join_park_to_trail WHERE _canonicalParkId = ?");
                try {
                    ufuVarI3.p(1, j);
                    ArrayList arrayList3 = new ArrayList();
                    while (ufuVarI3.g1()) {
                        arrayList3.add(Long.valueOf(ufuVarI3.getLong(0)));
                    }
                    ufuVarI3.close();
                    return arrayList3;
                } catch (Throwable th2) {
                    ufuVarI3.close();
                    throw th2;
                }
            case 3:
                ofu ofuVar4 = (ofu) obj;
                ofuVar4.getClass();
                ufu ufuVarI4 = ofuVar4.i1("SELECT * FROM  table_park_gallery_photos WHERE canonicalParkId = ?");
                try {
                    ufuVarI4.p(1, j);
                    int iG13 = syi.G(ufuVarI4, "_rowId");
                    int iG14 = syi.G(ufuVarI4, "canonicalParkId");
                    int iG15 = syi.G(ufuVarI4, "canonicalPhotoId");
                    ArrayList arrayList4 = new ArrayList();
                    while (ufuVarI4.g1()) {
                        arrayList4.add(new xqa(ufuVarI4.getLong(iG13), ufuVarI4.getLong(iG14), ufuVarI4.getLong(iG15)));
                    }
                    ufuVarI4.close();
                    return arrayList4;
                } catch (Throwable th3) {
                    ufuVarI4.close();
                    throw th3;
                }
            case 4:
                ofu ofuVar5 = (ofu) obj;
                ofuVar5.getClass();
                ufu ufuVarI5 = ofuVar5.i1("SELECT * FROM table_park WHERE _canonicalParkId = ?");
                try {
                    ufuVarI5.p(1, j);
                    int iG16 = syi.G(ufuVarI5, "_rowId");
                    int iG17 = syi.G(ufuVarI5, "_canonicalParkId");
                    int iG18 = syi.G(ufuVarI5, "slug");
                    int iG19 = syi.G(ufuVarI5, "expirationId");
                    int iG20 = syi.G(ufuVarI5, "schemaVersion");
                    int iG21 = syi.G(ufuVarI5, "parkPageContentJsonString");
                    ArrayList arrayList5 = new ArrayList();
                    while (ufuVarI5.g1()) {
                        long j2 = ufuVarI5.getLong(iG16);
                        long j3 = ufuVarI5.getLong(iG17);
                        String strQ0 = ufuVarI5.isNull(iG18) ? null : ufuVarI5.Q0(iG18);
                        arrayList5.add(new uqa((int) ufuVarI5.getLong(iG20), j2, j3, ufuVarI5.isNull(iG19) ? null : Long.valueOf(ufuVarI5.getLong(iG19)), strQ0, ufuVarI5.isNull(iG21) ? null : ufuVarI5.Q0(iG21)));
                        break;
                    }
                    return arrayList5;
                } finally {
                    ufuVarI5.close();
                }
            case 5:
                ofu ofuVar6 = (ofu) obj;
                ofuVar6.getClass();
                ufu ufuVarI6 = ofuVar6.i1("SELECT EXISTS(SELECT * FROM table_park WHERE _canonicalParkId = ?)");
                try {
                    ufuVarI6.p(1, j);
                    return Boolean.valueOf(ufuVarI6.g1() && ((int) ufuVarI6.getLong(0)) != 0);
                } finally {
                    ufuVarI6.close();
                }
            case 6:
                ofu ofuVar7 = (ofu) obj;
                ofuVar7.getClass();
                ufu ufuVarI7 = ofuVar7.i1("SELECT _canonicalParkId FROM table_join_park_to_trail WHERE _canonicalTrailId = ?");
                try {
                    ufuVarI7.p(1, j);
                    ArrayList arrayList6 = new ArrayList();
                    while (ufuVarI7.g1()) {
                        arrayList6.add(Long.valueOf(ufuVarI7.getLong(0)));
                    }
                    ufuVarI7.close();
                    return arrayList6;
                } catch (Throwable th4) {
                    ufuVarI7.close();
                    throw th4;
                }
            case 7:
                ofu ofuVar8 = (ofu) obj;
                ofuVar8.getClass();
                ufu ufuVarI8 = ofuVar8.i1("SELECT * FROM table_trail_children WHERE canonicalTrailId = ? ORDER BY position ASC");
                try {
                    ufuVarI8.p(1, j);
                    int iG22 = syi.G(ufuVarI8, "canonicalTrailId");
                    int iG23 = syi.G(ufuVarI8, "childCanonicalTrailId");
                    int iG24 = syi.G(ufuVarI8, "slug");
                    int iG25 = syi.G(ufuVarI8, "verifiedMapId");
                    int iG26 = syi.G(ufuVarI8, "position");
                    ArrayList arrayList7 = new ArrayList();
                    while (ufuVarI8.g1()) {
                        arrayList7.add(new ua8((int) ufuVarI8.getLong(iG26), ufuVarI8.getLong(iG22), ufuVarI8.getLong(iG23), ufuVarI8.isNull(iG25) ? null : Long.valueOf(ufuVarI8.getLong(iG25)), ufuVarI8.Q0(iG24)));
                        break;
                    }
                    return arrayList7;
                } finally {
                    ufuVarI8.close();
                }
            case 8:
                ofu ofuVar9 = (ofu) obj;
                ofuVar9.getClass();
                ufu ufuVarI9 = ofuVar9.i1("SELECT * FROM table_area WHERE areaId = ?");
                try {
                    ufuVarI9.p(1, j);
                    return ufuVarI9.g1() ? new qpa(ufuVarI9.getLong(syi.G(ufuVarI9, "areaId")), ufuVarI9.Q0(syi.G(ufuVarI9, "name")), ufuVarI9.Q0(syi.G(ufuVarI9, "mapboxDownloadRegionKey")), ufuVarI9.Q0(syi.G(ufuVarI9, "areaBoundaryGeometry")), ufuVarI9.Q0(syi.G(ufuVarI9, "mapResolutionCategory")), ufuVarI9.Q0(syi.G(ufuVarI9, "layer"))) : null;
                } finally {
                    ufuVarI9.close();
                }
            case 9:
                ofu ofuVar10 = (ofu) obj;
                ofuVar10.getClass();
                ufu ufuVarI10 = ofuVar10.i1("DELETE FROM table_join_park_to_trail WHERE _canonicalParkId = ?");
                try {
                    ufuVarI10.p(1, j);
                    ufuVarI10.g1();
                    return Unit.a;
                } finally {
                    ufuVarI10.close();
                }
            case 10:
                ofu ofuVar11 = (ofu) obj;
                ofuVar11.getClass();
                ufu ufuVarI11 = ofuVar11.i1("DELETE FROM table_park_gallery_photos WHERE canonicalParkId = ?");
                try {
                    ufuVarI11.p(1, j);
                    ufuVarI11.g1();
                    return Unit.a;
                } finally {
                    ufuVarI11.close();
                }
            case 11:
                ofu ofuVar12 = (ofu) obj;
                ofuVar12.getClass();
                ufu ufuVarI12 = ofuVar12.i1("SELECT * FROM table_park WHERE _canonicalParkId = ?");
                try {
                    ufuVarI12.p(1, j);
                    int iG27 = syi.G(ufuVarI12, "_rowId");
                    int iG28 = syi.G(ufuVarI12, "_canonicalParkId");
                    int iG29 = syi.G(ufuVarI12, "slug");
                    int iG30 = syi.G(ufuVarI12, "expirationId");
                    int iG31 = syi.G(ufuVarI12, "schemaVersion");
                    int iG32 = syi.G(ufuVarI12, "parkPageContentJsonString");
                    if (ufuVarI12.g1()) {
                        long j4 = ufuVarI12.getLong(iG27);
                        long j5 = ufuVarI12.getLong(iG28);
                        String strQ1 = ufuVarI12.isNull(iG29) ? null : ufuVarI12.Q0(iG29);
                        uqaVar = new uqa((int) ufuVarI12.getLong(iG31), j4, j5, ufuVarI12.isNull(iG30) ? null : Long.valueOf(ufuVarI12.getLong(iG30)), strQ1, ufuVarI12.isNull(iG32) ? null : ufuVarI12.Q0(iG32));
                    } else {
                        uqaVar = null;
                    }
                    return uqaVar;
                } finally {
                    ufuVarI12.close();
                }
            case 12:
                ofu ofuVar13 = (ofu) obj;
                ofuVar13.getClass();
                ufu ufuVarI13 = ofuVar13.i1("\n                 DELETE FROM table_remote_key\n                 WHERE id =  ?\n             ");
                try {
                    ufuVarI13.p(1, j);
                    ufuVarI13.g1();
                    return Unit.a;
                } finally {
                    ufuVarI13.close();
                }
            case 13:
                ofu ofuVar14 = (ofu) obj;
                ofuVar14.getClass();
                ufu ufuVarI14 = ofuVar14.i1("SELECT expirationId FROM table_park WHERE _canonicalParkId = ?");
                try {
                    ufuVarI14.p(1, j);
                    if (ufuVarI14.g1() && !ufuVarI14.isNull(0)) {
                        lValueOf = Long.valueOf(ufuVarI14.getLong(0));
                        break;
                    } else {
                        lValueOf = null;
                    }
                    return lValueOf;
                } finally {
                    ufuVarI14.close();
                }
            case 14:
                ofu ofuVar15 = (ofu) obj;
                ofuVar15.getClass();
                ufu ufuVarI15 = ofuVar15.i1("SELECT COUNT(_canonicalTrailId) FROM table_join_park_to_trail WHERE _canonicalParkId = ?");
                try {
                    ufuVarI15.p(1, j);
                    int i = ufuVarI15.g1() ? (int) ufuVarI15.getLong(0) : 0;
                    ufuVarI15.close();
                    return Integer.valueOf(i);
                } catch (Throwable th5) {
                    ufuVarI15.close();
                    throw th5;
                }
            case 15:
                ofu ofuVar16 = (ofu) obj;
                ofuVar16.getClass();
                ufu ufuVarI16 = ofuVar16.i1("DELETE FROM table_expiration WHERE _expirationId = ?");
                try {
                    ufuVarI16.p(1, j);
                    ufuVarI16.g1();
                    return Unit.a;
                } finally {
                    ufuVarI16.close();
                }
            case 16:
                ofu ofuVar17 = (ofu) obj;
                ofuVar17.getClass();
                ufu ufuVarI17 = ofuVar17.i1("DELETE FROM table_park_alerts_page WHERE canonicalParkId = ?");
                try {
                    ufuVarI17.p(1, j);
                    ufuVarI17.g1();
                    return Unit.a;
                } finally {
                    ufuVarI17.close();
                }
            case 17:
                ofu ofuVar18 = (ofu) obj;
                ofuVar18.getClass();
                ufu ufuVarI18 = ofuVar18.i1("SELECT * FROM table_trail_permit WHERE trail_id = ? AND json_version = ?");
                try {
                    ufuVarI18.p(1, j);
                    ufuVarI18.p(2, 1L);
                    int iG33 = syi.G(ufuVarI18, "trail_id");
                    int iG34 = syi.G(ufuVarI18, "permit_json");
                    int iG35 = syi.G(ufuVarI18, "json_version");
                    int iG36 = syi.G(ufuVarI18, "reminders_user_id");
                    if (ufuVarI18.g1()) {
                        kraVar = new kra((int) ufuVarI18.getLong(iG35), ufuVarI18.getLong(iG33), ufuVarI18.getLong(iG36), ufuVarI18.Q0(iG34));
                    } else {
                        kraVar = null;
                    }
                    return kraVar;
                } finally {
                    ufuVarI18.close();
                }
            case 18:
                ofu ofuVar19 = (ofu) obj;
                ofuVar19.getClass();
                ufu ufuVarI19 = ofuVar19.i1("\n                SELECT * FROM table_trail_poi_display_hints\n                WHERE canonical_trail_id = ?\n            ");
                try {
                    ufuVarI19.p(1, j);
                    int iG37 = syi.G(ufuVarI19, "canonical_trail_id");
                    int iG38 = syi.G(ufuVarI19, "display_count");
                    int iG39 = syi.G(ufuVarI19, "pagination_message");
                    if (ufuVarI19.g1()) {
                        mraVar = new mra(ufuVarI19.getLong(iG37), new lra(ufuVarI19.isNull(iG38) ? null : Integer.valueOf((int) ufuVarI19.getLong(iG38)), ufuVarI19.isNull(iG39) ? null : ufuVarI19.Q0(iG39)));
                        break;
                    } else {
                        mraVar = null;
                    }
                    return mraVar;
                } finally {
                    ufuVarI19.close();
                }
            case 19:
                ofu ofuVar20 = (ofu) obj;
                ofuVar20.getClass();
                ufu ufuVarI20 = ofuVar20.i1("SELECT * FROM table_trail_parents WHERE canonicalTrailId = ? ORDER BY position ASC");
                try {
                    ufuVarI20.p(1, j);
                    int iG40 = syi.G(ufuVarI20, "canonicalTrailId");
                    int iG41 = syi.G(ufuVarI20, "parentCanonicalTrailId");
                    int iG42 = syi.G(ufuVarI20, "name");
                    int iG43 = syi.G(ufuVarI20, "slug");
                    int iG44 = syi.G(ufuVarI20, "position");
                    ArrayList arrayList8 = new ArrayList();
                    while (ufuVarI20.g1()) {
                        arrayList8.add(new xa8(ufuVarI20.Q0(iG42), ufuVarI20.getLong(iG40), ufuVarI20.getLong(iG41), ufuVarI20.Q0(iG43), (int) ufuVarI20.getLong(iG44)));
                    }
                    ufuVarI20.close();
                    return arrayList8;
                } catch (Throwable th6) {
                    ufuVarI20.close();
                    throw th6;
                }
            case 20:
                ofu ofuVar21 = (ofu) obj;
                ofuVar21.getClass();
                ufu ufuVarI21 = ofuVar21.i1("DELETE FROM table_area WHERE areaId = ?");
                try {
                    ufuVarI21.p(1, j);
                    ufuVarI21.g1();
                    return Unit.a;
                } finally {
                    ufuVarI21.close();
                }
            case 21:
                ofu ofuVar22 = (ofu) obj;
                ofuVar22.getClass();
                ufu ufuVarI22 = ofuVar22.i1("DELETE FROM table_join_area_to_trail WHERE areaId = ?");
                try {
                    ufuVarI22.p(1, j);
                    ufuVarI22.g1();
                    return Unit.a;
                } finally {
                    ufuVarI22.close();
                }
            case 22:
                ofu ofuVar23 = (ofu) obj;
                ofuVar23.getClass();
                ufu ufuVarI23 = ofuVar23.i1("DELETE FROM table_park_visitor_info_page WHERE canonicalParkId = ?");
                try {
                    ufuVarI23.p(1, j);
                    ufuVarI23.g1();
                    return Unit.a;
                } finally {
                    ufuVarI23.close();
                }
            case 23:
                ofu ofuVar24 = (ofu) obj;
                ofuVar24.getClass();
                ufu ufuVarI24 = ofuVar24.i1("SELECT * FROM table_expiration WHERE _expirationId = ?");
                try {
                    ufuVarI24.p(1, j);
                    int iG45 = syi.G(ufuVarI24, "_expirationId");
                    int iG46 = syi.G(ufuVarI24, "timeCreatedMsFromUnixEpoch");
                    int iG47 = syi.G(ufuVarI24, "timeUpdatedMsFromUnixEpoch");
                    int iG48 = syi.G(ufuVarI24, "expiryInSeconds");
                    if (ufuVarI24.g1()) {
                        na8Var = new na8(ufuVarI24.getLong(iG45), ufuVarI24.isNull(iG46) ? null : Long.valueOf(ufuVarI24.getLong(iG46)), ufuVarI24.isNull(iG47) ? null : Long.valueOf(ufuVarI24.getLong(iG47)), ufuVarI24.isNull(iG48) ? null : Long.valueOf(ufuVarI24.getLong(iG48)));
                    } else {
                        na8Var = null;
                    }
                    return na8Var;
                } finally {
                    ufuVarI24.close();
                }
            case 24:
                ofu ofuVar25 = (ofu) obj;
                ofuVar25.getClass();
                ufu ufuVarI25 = ofuVar25.i1("DELETE FROM table_park WHERE _canonicalParkId = ?");
                try {
                    ufuVarI25.p(1, j);
                    ufuVarI25.g1();
                    return Unit.a;
                } finally {
                    ufuVarI25.close();
                }
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ofu ofuVar26 = (ofu) obj;
                ofuVar26.getClass();
                ufu ufuVarI26 = ofuVar26.i1("DELETE FROM table_park_top_sight_photos WHERE canonicalParkId = ?");
                try {
                    ufuVarI26.p(1, j);
                    ufuVarI26.g1();
                    return Unit.a;
                } finally {
                    ufuVarI26.close();
                }
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return a(obj);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ofu ofuVar27 = (ofu) obj;
                ofuVar27.getClass();
                ufu ufuVarI27 = ofuVar27.i1("\n                SELECT * FROM table_smart_download WHERE canonicalTrailId = ?\n            ");
                try {
                    ufuVarI27.p(1, j);
                    int iG49 = syi.G(ufuVarI27, "canonicalTrailId");
                    int iG50 = syi.G(ufuVarI27, "lastAccessedTimestamp");
                    if (ufuVarI27.g1()) {
                        hc8Var = new hc8(ufuVarI27.getLong(iG49), ufuVarI27.getLong(iG50));
                        break;
                    } else {
                        hc8Var = null;
                    }
                    return hc8Var;
                } finally {
                    ufuVarI27.close();
                }
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ofu ofuVar28 = (ofu) obj;
                ofuVar28.getClass();
                ufu ufuVarI28 = ofuVar28.i1("\n            SELECT * FROM table_join_area_download_request_trails \n            WHERE areaDownloadRequestId = ?\n            ");
                try {
                    ufuVarI28.p(1, j);
                    int iG51 = syi.G(ufuVarI28, "_rowId");
                    int iG52 = syi.G(ufuVarI28, "canonicalTrailId");
                    int iG53 = syi.G(ufuVarI28, "areaDownloadRequestId");
                    ArrayList arrayList9 = new ArrayList();
                    while (ufuVarI28.g1()) {
                        arrayList9.add(new gc8(ufuVarI28.getLong(iG51), ufuVarI28.getLong(iG52), ufuVarI28.getLong(iG53)));
                    }
                    ufuVarI28.close();
                    return arrayList9;
                } catch (Throwable th7) {
                    ufuVarI28.close();
                    throw th7;
                }
            default:
                ofu ofuVar29 = (ofu) obj;
                ofuVar29.getClass();
                ufu ufuVarI29 = ofuVar29.i1("\n                DELETE FROM table_join_area_download_request_trails \n                WHERE areaDownloadRequestId = ?\n                ");
                try {
                    ufuVarI29.p(1, j);
                    ufuVarI29.g1();
                    return Unit.a;
                } finally {
                    ufuVarI29.close();
                }
        }
    }

    public /* synthetic */ ub8(long j, byte b) {
        this.b = b;
        this.c = j;
    }
}
