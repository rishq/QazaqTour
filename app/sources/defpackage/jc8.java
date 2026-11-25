package defpackage;

import android.content.Context;
import android.graphics.DashPathEffect;
import com.alltrails.alltrails.ui.sharing.MapShareFragment;
import com.alltrails.model.rpc.response.UserListCollectionResponse;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class jc8 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ long c;

    public /* synthetic */ jc8(long j, rd8 rd8Var) {
        this.b = (byte) 10;
        this.c = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        boolean z;
        boolean z2;
        byte b = this.b;
        long j = this.c;
        switch (b) {
            case 0:
                ofu ofuVar = (ofu) obj;
                ofuVar.getClass();
                ufu ufuVarI1 = ofuVar.i1("\n                DELETE FROM table_smart_download\n                WHERE canonicalTrailId = ?\n            ");
                try {
                    ufuVarI1.p(1, j);
                    ufuVarI1.g1();
                    return Integer.valueOf(swi.z(ofuVar));
                } finally {
                    ufuVarI1.close();
                }
            case 1:
                ofu ofuVar2 = (ofu) obj;
                ofuVar2.getClass();
                ufu ufuVarI2 = ofuVar2.i1("\n                DELETE FROM table_area_download_request \n                WHERE _rowId = ?\n                ");
                try {
                    ufuVarI2.p(1, j);
                    ufuVarI2.g1();
                    return Unit.a;
                } finally {
                    ufuVarI2.close();
                }
            case 2:
                ofu ofuVar3 = (ofu) obj;
                ofuVar3.getClass();
                ufu ufuVarI3 = ofuVar3.i1("\n                SELECT EXISTS (SELECT 1 FROM table_smart_download WHERE canonicalTrailId = ?)\n            ");
                try {
                    ufuVarI3.p(1, j);
                    if (ufuVarI3.g1()) {
                        z = false;
                        if (((int) ufuVarI3.getLong(0)) != 0) {
                            z2 = true;
                        }
                        ufuVarI3.close();
                        return Boolean.valueOf(z2);
                    }
                    z = false;
                    z2 = z;
                    ufuVarI3.close();
                    return Boolean.valueOf(z2);
                } catch (Throwable th) {
                    ufuVarI3.close();
                    throw th;
                }
            case 3:
                ofu ofuVar4 = (ofu) obj;
                ofuVar4.getClass();
                ufu ufuVarI4 = ofuVar4.i1("\n                SELECT EXISTS (SELECT 1 FROM table_smart_download WHERE canonicalTrailId = ?)\n            ");
                try {
                    ufuVarI4.p(1, j);
                    return Boolean.valueOf(ufuVarI4.g1() && ((int) ufuVarI4.getLong(0)) != 0);
                } finally {
                    ufuVarI4.close();
                }
            case 4:
                ofu ofuVar5 = (ofu) obj;
                ofuVar5.getClass();
                ufu ufuVarI5 = ofuVar5.i1("DELETE FROM table_log_span WHERE endTimeMs < ?");
                try {
                    ufuVarI5.p(1, j);
                    ufuVarI5.g1();
                    return Integer.valueOf(swi.z(ofuVar5));
                } finally {
                    ufuVarI5.close();
                }
            case 5:
                ofu ofuVar6 = (ofu) obj;
                ofuVar6.getClass();
                ufu ufuVarI6 = ofuVar6.i1("DELETE FROM table_log_location WHERE timestamp < ?");
                try {
                    ufuVarI6.p(1, j);
                    ufuVarI6.g1();
                    return Integer.valueOf(swi.z(ofuVar6));
                } finally {
                    ufuVarI6.close();
                }
            case 6:
                ofu ofuVar7 = (ofu) obj;
                ofuVar7.getClass();
                ufu ufuVarI7 = ofuVar7.i1("DELETE FROM table_log_event WHERE timestamp < ? ");
                try {
                    ufuVarI7.p(1, j);
                    ufuVarI7.g1();
                    return Integer.valueOf(swi.z(ofuVar7));
                } finally {
                    ufuVarI7.close();
                }
            case 7:
                ofu ofuVar8 = (ofu) obj;
                ofuVar8.getClass();
                ufu ufuVarI8 = ofuVar8.i1("DELETE FROM table_log_session WHERE endTimeMs < ? AND sessionId NOT IN (SELECT sessionId FROM table_log_span) AND sessionId NOT IN (SELECT sessionId FROM table_log_event) AND sessionId NOT IN (SELECT sessionId FROM table_log_location)");
                try {
                    ufuVarI8.p(1, j);
                    ufuVarI8.g1();
                    return Integer.valueOf(swi.z(ofuVar8));
                } finally {
                    ufuVarI8.close();
                }
            case 8:
                ofu ofuVar9 = (ofu) obj;
                ofuVar9.getClass();
                ufu ufuVarI9 = ofuVar9.i1("DELETE FROM table_condition_report WHERE expiresAtMillis < ? AND _rowId NOT IN (SELECT condition_report_row_id FROM table_join_map_to_condition_report)");
                try {
                    ufuVarI9.p(1, j);
                    ufuVarI9.g1();
                    return Integer.valueOf(swi.z(ofuVar9));
                } finally {
                    ufuVarI9.close();
                }
            case 9:
                ofu ofuVar10 = (ofu) obj;
                ofuVar10.getClass();
                ufu ufuVarI10 = ofuVar10.i1("\n            DELETE FROM table_condition_report\n            WHERE _rowId IN (\n                SELECT condition_report_row_id\n                FROM table_join_map_to_condition_report\n                WHERE map_local_id = ?\n            )\n            ");
                try {
                    ufuVarI10.p(1, j);
                    ufuVarI10.g1();
                    return Integer.valueOf(swi.z(ofuVar10));
                } finally {
                    ufuVarI10.close();
                }
            case 10:
                Long l = null;
                ofu ofuVar11 = (ofu) obj;
                ofuVar11.getClass();
                ufu ufuVarI11 = ofuVar11.i1("\n            SELECT * FROM table_condition_report\n            JOIN table_join_map_to_condition_report\n            ON _rowId = condition_report_row_id\n            WHERE map_local_id = ?\n            ");
                try {
                    ufuVarI11.p(1, j);
                    int iG = syi.G(ufuVarI11, "_rowId");
                    int iG2 = syi.G(ufuVarI11, "uid");
                    int iG3 = syi.G(ufuVarI11, "latitude");
                    int iG4 = syi.G(ufuVarI11, "longitude");
                    int iG5 = syi.G(ufuVarI11, "timestampMillis");
                    int iG6 = syi.G(ufuVarI11, "geoServiceId");
                    int iG7 = syi.G(ufuVarI11, "source");
                    int iG8 = syi.G(ufuVarI11, "sourceId");
                    int iG9 = syi.G(ufuVarI11, "userId");
                    int iG10 = syi.G(ufuVarI11, "mapRemoteId");
                    int iG11 = syi.G(ufuVarI11, "trailId");
                    int iG12 = syi.G(ufuVarI11, "expiresAtMillis");
                    int iG13 = syi.G(ufuVarI11, "reportedByType");
                    ArrayList arrayList = new ArrayList();
                    while (ufuVarI11.g1()) {
                        arrayList.add(new tpa(ufuVarI11.getLong(iG), ufuVarI11.Q0(iG2), ufuVarI11.getDouble(iG3), ufuVarI11.getDouble(iG4), ufuVarI11.isNull(iG5) ? l : Long.valueOf(ufuVarI11.getLong(iG5)), ufuVarI11.isNull(iG6) ? l : Long.valueOf(ufuVarI11.getLong(iG6)), ufuVarI11.isNull(iG7) ? l : rd8.b(ufuVarI11.Q0(iG7)), ufuVarI11.isNull(iG8) ? l : Long.valueOf(ufuVarI11.getLong(iG8)), ufuVarI11.isNull(iG9) ? l : Long.valueOf(ufuVarI11.getLong(iG9)), ufuVarI11.isNull(iG10) ? l : Long.valueOf(ufuVarI11.getLong(iG10)), ufuVarI11.isNull(iG11) ? l : Long.valueOf(ufuVarI11.getLong(iG11)), ufuVarI11.isNull(iG12) ? l : Long.valueOf(ufuVarI11.getLong(iG12)), ufuVarI11.isNull(iG13) ? l : rd8.a(ufuVarI11.Q0(iG13))));
                        l = null;
                        break;
                    }
                    return arrayList;
                } finally {
                    ufuVarI11.close();
                }
            case 11:
                ofu ofuVar12 = (ofu) obj;
                ofuVar12.getClass();
                ufu ufuVarI12 = ofuVar12.i1("\n            DELETE FROM table_join_map_to_condition_report\n            WHERE map_local_id = ?\n            ");
                try {
                    ufuVarI12.p(1, j);
                    ufuVarI12.g1();
                    return Integer.valueOf(swi.z(ofuVar12));
                } finally {
                    ufuVarI12.close();
                }
            case 12:
                ((j39) obj).getClass();
                return new mug(j);
            case 13:
                ((j39) obj).getClass();
                return new mug(j);
            case 14:
                ((j39) obj).getClass();
                return new mug(j);
            case 15:
                List list = (List) obj;
                list.getClass();
                List list2 = list;
                ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    gfw gfwVarF = ((qty) ((ya30) it.next())).f(j);
                    y9a y9aVar = y9a.b;
                    cn1.d0(y9aVar, "value is null");
                    arrayList2.add(new xe5(gfwVarF, null, y9aVar, (byte) 1));
                }
                return new zmk(arrayList2, new mqe(new m1e((byte) 20), (byte) 5), (byte) 6);
            case 16:
                Context context = (Context) obj;
                context.getClass();
                Long lValueOf = Long.valueOf(j);
                ydg ydgVar = obq.a;
                ri1.a.getClass();
                return obq.g(lValueOf, ydgVar, ri1.a(context), z7v.a("VSVyEmxVWhNSCAQKbj1aG3k0ZlRQJWEbbzV0EX85XAs="));
            case 17:
                Context context2 = (Context) obj;
                context2.getClass();
                ydg ydgVar2 = obq.a;
                zdg zdgVar = zdg.c;
                ri1.a.getClass();
                return obq.j(j, zdgVar, ri1.a(context2), z7v.a("VSVyEmxVWhNSCAQKbj1aG3k0ZlRQJWEbbzV0EX85XAs="));
            case 18:
                UserListCollectionResponse.NetworkUserList networkUserList = (UserListCollectionResponse.NetworkUserList) obj;
                networkUserList.getClass();
                networkUserList.setUserId(j);
                return networkUserList;
            case 19:
                ofu ofuVar13 = (ofu) obj;
                ofuVar13.getClass();
                ufu ufuVarI13 = ofuVar13.i1("SELECT * FROM lifelines WHERE remoteId= ?");
                try {
                    ufuVarI13.p(1, j);
                    int iG14 = syi.G(ufuVarI13, "id");
                    int iG15 = syi.G(ufuVarI13, "dataUid");
                    int iG16 = syi.G(ufuVarI13, "remoteId");
                    int iG17 = syi.G(ufuVarI13, "mapRemoteId");
                    int iG18 = syi.G(ufuVarI13, "startTime");
                    int iG19 = syi.G(ufuVarI13, "endTime");
                    int iG20 = syi.G(ufuVarI13, "timeMarkedSafe");
                    int iG21 = syi.G(ufuVarI13, "activityUid");
                    int iG22 = syi.G(ufuVarI13, "sessionUrl");
                    return ufuVarI13.g1() ? new uri(ufuVarI13.getLong(iG14), ufuVarI13.Q0(iG15), ufuVarI13.isNull(iG16) ? null : Long.valueOf(ufuVarI13.getLong(iG16)), ufuVarI13.isNull(iG17) ? null : Long.valueOf(ufuVarI13.getLong(iG17)), ufuVarI13.Q0(iG18), ufuVarI13.isNull(iG19) ? null : ufuVarI13.Q0(iG19), ufuVarI13.isNull(iG20) ? null : ufuVarI13.Q0(iG20), ufuVarI13.Q0(iG21), ufuVarI13.isNull(iG22) ? null : ufuVarI13.Q0(iG22)) : null;
                } finally {
                    ufuVarI13.close();
                }
            case 20:
                ofu ofuVar14 = (ofu) obj;
                ofuVar14.getClass();
                ufu ufuVarI14 = ofuVar14.i1("SELECT * FROM lifelines WHERE id= ?");
                try {
                    ufuVarI14.p(1, j);
                    int iG23 = syi.G(ufuVarI14, "id");
                    int iG24 = syi.G(ufuVarI14, "dataUid");
                    int iG25 = syi.G(ufuVarI14, "remoteId");
                    int iG26 = syi.G(ufuVarI14, "mapRemoteId");
                    int iG27 = syi.G(ufuVarI14, "startTime");
                    int iG28 = syi.G(ufuVarI14, "endTime");
                    int iG29 = syi.G(ufuVarI14, "timeMarkedSafe");
                    int iG30 = syi.G(ufuVarI14, "activityUid");
                    int iG31 = syi.G(ufuVarI14, "sessionUrl");
                    return ufuVarI14.g1() ? new uri(ufuVarI14.getLong(iG23), ufuVarI14.Q0(iG24), ufuVarI14.isNull(iG25) ? null : Long.valueOf(ufuVarI14.getLong(iG25)), ufuVarI14.isNull(iG26) ? null : Long.valueOf(ufuVarI14.getLong(iG26)), ufuVarI14.Q0(iG27), ufuVarI14.isNull(iG28) ? null : ufuVarI14.Q0(iG28), ufuVarI14.isNull(iG29) ? null : ufuVarI14.Q0(iG29), ufuVarI14.Q0(iG30), ufuVarI14.isNull(iG31) ? null : ufuVarI14.Q0(iG31)) : null;
                } finally {
                    ufuVarI14.close();
                }
            case 21:
                ofu ofuVar15 = (ofu) obj;
                ofuVar15.getClass();
                ufu ufuVarI15 = ofuVar15.i1("SELECT * FROM MapObstacle WHERE mapLocalId = ?");
                try {
                    ufuVarI15.p(1, j);
                    int iG32 = syi.G(ufuVarI15, "id");
                    int iG33 = syi.G(ufuVarI15, "mapLocalId");
                    int iG34 = syi.G(ufuVarI15, tx10.TRAIL_ATTRIBUTE_ID_INDEX);
                    ArrayList arrayList3 = new ArrayList();
                    while (ufuVarI15.g1()) {
                        arrayList3.add(new u5k(ufuVarI15.getLong(iG32), ufuVarI15.getLong(iG33), ufuVarI15.getLong(iG34)));
                    }
                    ufuVarI15.close();
                    return arrayList3;
                } catch (Throwable th2) {
                    ufuVarI15.close();
                    throw th2;
                }
            case 22:
                a8k a8kVar = (a8k) obj;
                int i = MapShareFragment.E;
                a8kVar.getClass();
                return Boolean.valueOf(a8kVar.getLocalId() == j);
            case 23:
                ((j39) obj).getClass();
                return new mug((((long) ((int) Float.intBitsToFloat((int) (j & 4294967295L)))) & 4294967295L) | (((long) ((int) Float.intBitsToFloat((int) (j >> 32)))) << 32));
            case 24:
                jt3 jt3Var = (jt3) obj;
                jt3Var.getClass();
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jt3Var.b.e() >> 32)) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jt3Var.b.e() & 4294967295L)))) & 4294967295L);
                float fIntBitsToFloat = Float.intBitsToFloat((int) (jt3Var.b.e() >> 32)) * 0.69f;
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jt3Var.b.e() & 4294967295L)) * 0.375f;
                Pair[] pairArr = new Pair[9];
                for (int i2 = 0; i2 < 9; i2++) {
                    float f = i2 / 8.0f;
                    pairArr[i2] = new Pair(Float.valueOf((0.6451613f * f) + 0.35483873f), new vz4(vz4.c(j, 1.0f - vx9.b.d(f))));
                }
                Pair[] pairArr2 = (Pair[]) Arrays.copyOf(pairArr, 9);
                float f2 = fIntBitsToFloat2 * 1.55f;
                ArrayList arrayList4 = new ArrayList(pairArr2.length);
                for (Pair pair : pairArr2) {
                    vz4 vz4Var = (vz4) pair.c;
                    long j2 = vz4Var.a;
                    arrayList4.add(vz4Var);
                }
                ArrayList arrayList5 = new ArrayList(pairArr2.length);
                for (Pair pair2 : pairArr2) {
                    arrayList5.add(Float.valueOf(((Number) pair2.b).floatValue()));
                }
                return jt3Var.a(new abc(fIntBitsToFloat, fIntBitsToFloat2, jFloatToRawIntBits, new nwr(arrayList4, arrayList5, jFloatToRawIntBits, f2)));
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                yr9 yr9Var = (yr9) obj;
                yr9Var.getClass();
                yr9.o0(yr9Var, this.c, 0L, 0L, 0.5f, null, null, 118);
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                f38 f38Var = (f38) obj;
                f38Var.getClass();
                return f38Var.a(j);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                f38 f38Var2 = (f38) obj;
                f38Var2.getClass();
                return f38Var2.a(j);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                yr9 yr9Var2 = (yr9) obj;
                yr9Var2.getClass();
                yr9.J0(yr9Var2, this.c, (bhw.d(yr9Var2.e()) / 2.0f) - yr9Var2.x0(0.5f), 0L, 0.0f, new tdx(yr9Var2.x0(2.0f), 0.0f, 0, 0, new w71(new DashPathEffect(new float[]{yr9Var2.x0(4.0f), yr9Var2.x0(4.0f)}, 0.0f)), 14), 108);
                return Unit.a;
            default:
                yr9 yr9Var3 = (yr9) obj;
                yr9Var3.getClass();
                yr9.J0(yr9Var3, this.c, 30.0f, 0L, 0.0f, null, 124);
                return Unit.a;
        }
    }

    public /* synthetic */ jc8(long j, byte b) {
        this.b = b;
        this.c = j;
    }
}
