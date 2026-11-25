package defpackage;

import io.ktor.http.ContentDisposition;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class tt7 implements Function1 {
    public final /* synthetic */ byte b;

    public /* synthetic */ tt7(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        oqa oqaVar;
        byte b = this.b;
        kj8 kj8Var = kj8.a;
        gj8 gj8Var = gj8.a;
        switch (b) {
            case 0:
                ((aj8) obj).getClass();
                List listX = w52.X(new mj8[]{new cj8("screen"), new cj8("explore"), new cj8("custom-routes")});
                listX.getClass();
                return new vi8(listX);
            case 1:
                ((aj8) obj).getClass();
                List listX2 = w52.X(new mj8[]{new cj8("explore"), new cj8("custom-routes")});
                listX2.getClass();
                return new wi8(listX2);
            case 2:
                ((aj8) obj).getClass();
                List listX3 = w52.X(new mj8[]{gj8Var, new cj8("explore"), new cj8("custom-routes")});
                listX3.getClass();
                return new wi8(listX3);
            case 3:
                ((aj8) obj).getClass();
                List listX4 = w52.X(new mj8[]{new cj8("screen"), new cj8("explore"), new cj8("custom-routes"), new cj8("trail"), new ej8("GTM_SHORT_TRAIL_SLUG")});
                listX4.getClass();
                return new vi8(listX4);
            case 4:
                ((aj8) obj).getClass();
                List listX5 = w52.X(new mj8[]{new cj8("explore"), new cj8("custom-routes"), new cj8("trail"), new ej8("GTM_SHORT_TRAIL_SLUG")});
                listX5.getClass();
                return new wi8(listX5);
            case 5:
                ((aj8) obj).getClass();
                List listX6 = w52.X(new mj8[]{gj8Var, new cj8("explore"), new cj8("custom-routes"), new cj8("trail"), new ej8("GTM_SHORT_TRAIL_SLUG")});
                listX6.getClass();
                return new wi8(listX6);
            case 6:
                ((aj8) obj).getClass();
                List listX7 = w52.X(new mj8[]{new cj8("screen"), new cj8("explore"), new cj8("custom-routes"), new cj8("trail"), kj8Var});
                listX7.getClass();
                return new vi8(listX7);
            case 7:
                ((aj8) obj).getClass();
                List listX8 = w52.X(new mj8[]{new cj8("screen"), new cj8("explore"), new cj8("custom-routes"), new cj8("new")});
                listX8.getClass();
                return new vi8(listX8);
            case 8:
                ((aj8) obj).getClass();
                List listX9 = w52.X(new mj8[]{new cj8("explore"), new cj8("custom-routes"), new cj8("trail"), kj8Var});
                listX9.getClass();
                return new wi8(listX9);
            case 9:
                ((aj8) obj).getClass();
                List listX10 = w52.X(new mj8[]{gj8Var, new cj8("explore"), new cj8("custom-routes"), new cj8("trail"), kj8Var});
                listX10.getClass();
                return new wi8(listX10);
            case 10:
                ((aj8) obj).getClass();
                cj8 cj8Var = new cj8("explore");
                List listJ = iz4.j(b40.PRESENTATION_TYPE_MAP, "legacy-map");
                listJ.getClass();
                List listX11 = w52.X(new mj8[]{cj8Var, new hj8("_MAP_KEY", listJ), new ej8("CUSTOM_ROUTE_SLUG")});
                listX11.getClass();
                return new wi8(listX11);
            case 11:
                ((aj8) obj).getClass();
                cj8 cj8Var2 = new cj8("explore");
                List listJ2 = iz4.j(b40.PRESENTATION_TYPE_MAP, "legacy-map");
                listJ2.getClass();
                List listX12 = w52.X(new mj8[]{gj8Var, cj8Var2, new hj8("_MAP_KEY", listJ2), new ej8("CUSTOM_ROUTE_SLUG")});
                listX12.getClass();
                return new wi8(listX12);
            case 12:
                ((aj8) obj).getClass();
                List listX13 = w52.X(new mj8[]{new cj8("explore"), new cj8("custom-routes"), new ej8("CUSTOM_ROUTE_SLUG")});
                listX13.getClass();
                return new wi8(listX13);
            case 13:
                ((aj8) obj).getClass();
                List listX14 = w52.X(new mj8[]{gj8Var, new cj8("explore"), new cj8("custom-routes"), new ej8("CUSTOM_ROUTE_SLUG")});
                listX14.getClass();
                return new wi8(listX14);
            case 14:
                ((aj8) obj).getClass();
                List listX15 = w52.X(new mj8[]{new cj8("screen"), new cj8("explore"), new cj8("custom-routes"), new ej8("CUSTOM_ROUTE_SLUG")});
                listX15.getClass();
                return new vi8(listX15);
            case 15:
                ((aj8) obj).getClass();
                List listX16 = w52.X(new mj8[]{new cj8("explore"), new cj8("custom-routes"), new cj8("new")});
                listX16.getClass();
                return new wi8(listX16);
            case 16:
                ofu ofuVar = (ofu) obj;
                ofuVar.getClass();
                ufu ufuVarI1 = ofuVar.i1("SELECT * FROM MAP_LAYER_DOWNLOAD_BUNDLE");
                try {
                    int iG = syi.G(ufuVarI1, "_id");
                    int iG2 = syi.G(ufuVarI1, "mapLayerDownloadId");
                    int iG3 = syi.G(ufuVarI1, "mapBundleKey");
                    int iG4 = syi.G(ufuVarI1, "status");
                    int iG5 = syi.G(ufuVarI1, "completionFraction");
                    int iG6 = syi.G(ufuVarI1, ContentDisposition.Parameters.Size);
                    ArrayList arrayList = new ArrayList();
                    while (ufuVarI1.g1()) {
                        arrayList.add(new u0k(ufuVarI1.getLong(iG), ufuVarI1.getLong(iG2), ufuVarI1.Q0(iG3), vo5.j(ufuVarI1.Q0(iG4)), (float) ufuVarI1.getDouble(iG5), ufuVarI1.isNull(iG6) ? null : Long.valueOf(ufuVarI1.getLong(iG6))));
                        break;
                    }
                    return arrayList;
                } finally {
                    ufuVarI1.close();
                }
            case 17:
                ofu ofuVar2 = (ofu) obj;
                ofuVar2.getClass();
                ufu ufuVarI2 = ofuVar2.i1("SELECT * FROM MAP_LAYER_DOWNLOAD_BUNDLE");
                try {
                    int iG7 = syi.G(ufuVarI2, "_id");
                    int iG8 = syi.G(ufuVarI2, "mapLayerDownloadId");
                    int iG9 = syi.G(ufuVarI2, "mapBundleKey");
                    int iG10 = syi.G(ufuVarI2, "status");
                    int iG11 = syi.G(ufuVarI2, "completionFraction");
                    int iG12 = syi.G(ufuVarI2, ContentDisposition.Parameters.Size);
                    ArrayList arrayList2 = new ArrayList();
                    while (ufuVarI2.g1()) {
                        arrayList2.add(new u0k(ufuVarI2.getLong(iG7), ufuVarI2.getLong(iG8), ufuVarI2.Q0(iG9), vo5.j(ufuVarI2.Q0(iG10)), (float) ufuVarI2.getDouble(iG11), ufuVarI2.isNull(iG12) ? null : Long.valueOf(ufuVarI2.getLong(iG12))));
                        break;
                    }
                    return arrayList2;
                } finally {
                    ufuVarI2.close();
                }
            case 18:
                ofu ofuVar3 = (ofu) obj;
                ofuVar3.getClass();
                ufu ufuVarI3 = ofuVar3.i1("SELECT MAP_LAYER_DOWNLOAD._id, SUM(COALESCE(LENGTH(STORE_TILE.IMAGE_DATA), 0)) 'SIZE'\nFROM MAP_LAYER_DOWNLOAD\nINNER JOIN MAP_LAYER_DOWNLOAD_TILE\n\tON MAP_LAYER_DOWNLOAD_TILE.MAP_LAYER_DOWNLOAD_LOCAL_ID = MAP_LAYER_DOWNLOAD._id\nINNER JOIN STORE_TILE\n\tON STORE_TILE._id = MAP_LAYER_DOWNLOAD_TILE.TILE_LOCAL_ID\nGROUP BY MAP_LAYER_DOWNLOAD._id");
                try {
                    ArrayList arrayList3 = new ArrayList();
                    while (ufuVarI3.g1()) {
                        arrayList3.add(new j58(ufuVarI3.getLong(0), ufuVarI3.getLong(1)));
                    }
                    ufuVarI3.close();
                    return arrayList3;
                } catch (Throwable th) {
                    ufuVarI3.close();
                    throw th;
                }
            case 19:
                ofu ofuVar4 = (ofu) obj;
                ofuVar4.getClass();
                ufu ufuVarI4 = ofuVar4.i1("SELECT DISTINCT MAP_LOCAL_ID FROM MAP_LAYER_DOWNLOAD ORDER BY _id DESC");
                try {
                    ArrayList arrayList4 = new ArrayList();
                    while (ufuVarI4.g1()) {
                        arrayList4.add(Long.valueOf(ufuVarI4.getLong(0)));
                    }
                    ufuVarI4.close();
                    return arrayList4;
                } catch (Throwable th2) {
                    ufuVarI4.close();
                    throw th2;
                }
            case 20:
                ofu ofuVar5 = (ofu) obj;
                ofuVar5.getClass();
                ufu ufuVarI5 = ofuVar5.i1("SELECT * FROM MAP_LAYER_DOWNLOAD");
                try {
                    int iG13 = syi.G(ufuVarI5, "_id");
                    int iG14 = syi.G(ufuVarI5, "MAP_LOCAL_ID");
                    int iG15 = syi.G(ufuVarI5, "LAYER_UID");
                    int iG16 = syi.G(ufuVarI5, "DOWNLOAD_STATUS");
                    int iG17 = syi.G(ufuVarI5, "STORE_TYPE");
                    int iG18 = syi.G(ufuVarI5, "TOP_LEFT_LATITUDE");
                    int iG19 = syi.G(ufuVarI5, "TOP_LEFT_LONGITUDE");
                    int iG20 = syi.G(ufuVarI5, "BOTTOM_RIGHT_LATITUDE");
                    int iG21 = syi.G(ufuVarI5, "BOTTOM_RIGHT_LONGITUDE");
                    int iG22 = syi.G(ufuVarI5, "analyticsDownloadId");
                    int iG23 = syi.G(ufuVarI5, "attempts");
                    int iG24 = syi.G(ufuVarI5, "mapRemoteId");
                    int iG25 = syi.G(ufuVarI5, "mapboxStyleId");
                    ArrayList arrayList5 = new ArrayList();
                    while (ufuVarI5.g1()) {
                        int i = iG14;
                        int i2 = iG15;
                        arrayList5.add(new s0k(ufuVarI5.getLong(iG13), ufuVarI5.getLong(iG14), ufuVarI5.Q0(iG15), (int) ufuVarI5.getLong(iG16), (int) ufuVarI5.getLong(iG17), ufuVarI5.getDouble(iG18), ufuVarI5.getDouble(iG19), ufuVarI5.getDouble(iG20), ufuVarI5.getDouble(iG21), ufuVarI5.Q0(iG22), (int) ufuVarI5.getLong(iG23), ufuVarI5.isNull(iG24) ? null : Long.valueOf(ufuVarI5.getLong(iG24)), ufuVarI5.isNull(iG25) ? null : ufuVarI5.Q0(iG25)));
                        iG14 = i;
                        iG15 = i2;
                        break;
                    }
                    return arrayList5;
                } finally {
                    ufuVarI5.close();
                }
            case 21:
                ofu ofuVar6 = (ofu) obj;
                ofuVar6.getClass();
                ufu ufuVarI6 = ofuVar6.i1("SELECT _canonicalParkId, _canonicalTrailId FROM table_join_park_to_trail");
                try {
                    ArrayList arrayList6 = new ArrayList();
                    while (ufuVarI6.g1()) {
                        arrayList6.add(new pa8(ufuVarI6.getLong(0), ufuVarI6.getLong(1)));
                    }
                    ufuVarI6.close();
                    return arrayList6;
                } catch (Throwable th3) {
                    ufuVarI6.close();
                    throw th3;
                }
            case 22:
                ofu ofuVar7 = (ofu) obj;
                ofuVar7.getClass();
                ufu ufuVarI7 = ofuVar7.i1("DELETE FROM table_welcome_to_park_views");
                try {
                    ufuVarI7.g1();
                    return Unit.a;
                } finally {
                    ufuVarI7.close();
                }
            case 23:
                ofu ofuVar8 = (ofu) obj;
                ofuVar8.getClass();
                ufu ufuVarI8 = ofuVar8.i1("SELECT * FROM table_area");
                try {
                    int iG26 = syi.G(ufuVarI8, "areaId");
                    int iG27 = syi.G(ufuVarI8, "name");
                    int iG28 = syi.G(ufuVarI8, "mapboxDownloadRegionKey");
                    int iG29 = syi.G(ufuVarI8, "areaBoundaryGeometry");
                    int iG30 = syi.G(ufuVarI8, "mapResolutionCategory");
                    int iG31 = syi.G(ufuVarI8, "layer");
                    ArrayList arrayList7 = new ArrayList();
                    while (ufuVarI8.g1()) {
                        arrayList7.add(new qpa(ufuVarI8.getLong(iG26), ufuVarI8.Q0(iG27), ufuVarI8.Q0(iG28), ufuVarI8.Q0(iG29), ufuVarI8.Q0(iG30), ufuVarI8.Q0(iG31)));
                    }
                    ufuVarI8.close();
                    return arrayList7;
                } catch (Throwable th4) {
                    ufuVarI8.close();
                    throw th4;
                }
            case 24:
                ofu ofuVar9 = (ofu) obj;
                ofuVar9.getClass();
                ufu ufuVarI9 = ofuVar9.i1("SELECT * FROM table_park");
                try {
                    int iG32 = syi.G(ufuVarI9, "_rowId");
                    int iG33 = syi.G(ufuVarI9, "_canonicalParkId");
                    int iG34 = syi.G(ufuVarI9, "slug");
                    int iG35 = syi.G(ufuVarI9, "expirationId");
                    int iG36 = syi.G(ufuVarI9, "schemaVersion");
                    int iG37 = syi.G(ufuVarI9, "parkPageContentJsonString");
                    ArrayList arrayList8 = new ArrayList();
                    while (ufuVarI9.g1()) {
                        arrayList8.add(new uqa((int) ufuVarI9.getLong(iG36), ufuVarI9.getLong(iG32), ufuVarI9.getLong(iG33), ufuVarI9.isNull(iG35) ? null : Long.valueOf(ufuVarI9.getLong(iG35)), ufuVarI9.isNull(iG34) ? null : ufuVarI9.Q0(iG34), ufuVarI9.isNull(iG37) ? null : ufuVarI9.Q0(iG37)));
                        break;
                    }
                    return arrayList8;
                } finally {
                    ufuVarI9.close();
                }
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ofu ofuVar10 = (ofu) obj;
                ofuVar10.getClass();
                ufu ufuVarI10 = ofuVar10.i1("SELECT * FROM table_park");
                try {
                    int iG38 = syi.G(ufuVarI10, "_rowId");
                    int iG39 = syi.G(ufuVarI10, "_canonicalParkId");
                    int iG40 = syi.G(ufuVarI10, "slug");
                    int iG41 = syi.G(ufuVarI10, "expirationId");
                    int iG42 = syi.G(ufuVarI10, "schemaVersion");
                    int iG43 = syi.G(ufuVarI10, "parkPageContentJsonString");
                    ArrayList arrayList9 = new ArrayList();
                    while (ufuVarI10.g1()) {
                        arrayList9.add(new uqa((int) ufuVarI10.getLong(iG42), ufuVarI10.getLong(iG38), ufuVarI10.getLong(iG39), ufuVarI10.isNull(iG41) ? null : Long.valueOf(ufuVarI10.getLong(iG41)), ufuVarI10.isNull(iG40) ? null : ufuVarI10.Q0(iG40), ufuVarI10.isNull(iG43) ? null : ufuVarI10.Q0(iG43)));
                        break;
                    }
                    return arrayList9;
                } finally {
                    ufuVarI10.close();
                }
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ofu ofuVar11 = (ofu) obj;
                ofuVar11.getClass();
                ufu ufuVarI11 = ofuVar11.i1("\n                SELECT * FROM table_observation_stats\n            ");
                try {
                    int iG44 = syi.G(ufuVarI11, "id");
                    int iG45 = syi.G(ufuVarI11, "sightings");
                    int iG46 = syi.G(ufuVarI11, "species");
                    if (ufuVarI11.g1()) {
                        oqaVar = new oqa((int) ufuVarI11.getLong(iG44), (int) ufuVarI11.getLong(iG45), (int) ufuVarI11.getLong(iG46));
                        break;
                    } else {
                        oqaVar = null;
                    }
                    return oqaVar;
                } finally {
                    ufuVarI11.close();
                }
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ofu ofuVar12 = (ofu) obj;
                ofuVar12.getClass();
                ufu ufuVarI12 = ofuVar12.i1("\n                SELECT COUNT(*) FROM table_observation\n                WHERE canonical_id IS NULL\n                ORDER BY datetime_millis DESC\n            ");
                try {
                    return Integer.valueOf(ufuVarI12.g1() ? (int) ufuVarI12.getLong(0) : 0);
                } finally {
                    ufuVarI12.close();
                }
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ofu ofuVar13 = (ofu) obj;
                ofuVar13.getClass();
                ufu ufuVarI13 = ofuVar13.i1("\n                SELECT COUNT(*) FROM table_observation\n                WHERE (canonical_id IS NOT NULL AND\n                    status IS NULL) OR\n                        (canonical_id IS NOT NULL AND\n                            status == 'ACTIVE')\n                ORDER BY datetime_millis DESC\n            ");
                try {
                    return Integer.valueOf(ufuVarI13.g1() ? (int) ufuVarI13.getLong(0) : 0);
                } finally {
                    ufuVarI13.close();
                }
            default:
                ofu ofuVar14 = (ofu) obj;
                ofuVar14.getClass();
                ufu ufuVarI14 = ofuVar14.i1("\n                SELECT COUNT(*) FROM table_observation\n                WHERE canonical_id IS NOT NULL AND\n                status == 'PENDING'\n                ORDER BY datetime_millis DESC\n            ");
                try {
                    return Integer.valueOf(ufuVarI14.g1() ? (int) ufuVarI14.getLong(0) : 0);
                } finally {
                    ufuVarI14.close();
                }
        }
    }

    public /* synthetic */ tt7(l58 l58Var, byte b) {
        this.b = b;
    }
}
