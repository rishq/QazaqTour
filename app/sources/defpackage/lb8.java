package defpackage;

import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class lb8 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ lb8(long j, long j2, py10 py10Var) {
        this.b = (byte) 5;
        this.c = j;
        this.d = j2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z;
        boolean z2;
        r020 r020Var;
        byte b = this.b;
        long j = this.d;
        long j2 = this.c;
        switch (b) {
            case 0:
                ofu ofuVar = (ofu) obj;
                ofuVar.getClass();
                ufu ufuVarI1 = ofuVar.i1("\n                SELECT * FROM table_welcome_to_park_views\n                WHERE park_canonical_id = ? AND\n                viewed_on_millis > ?\n                                ORDER BY viewed_on_millis DESC\n            ");
                try {
                    ufuVarI1.p(1, j2);
                    ufuVarI1.p(2, j);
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
                dvh dvhVar = (dvh) obj;
                dvhVar.getClass();
                dvhVar.a();
                m74 m74Var = dvhVar.b;
                yr9.K(dvhVar, ofj.M(iz4.j(new vz4(j2), new vz4(j)), Float.intBitsToFloat((int) (m74Var.e() & 4294967295L)) - (Float.intBitsToFloat((int) (m74Var.e() & 4294967295L)) * 0.25f), Float.intBitsToFloat((int) (m74Var.e() & 4294967295L)), 8), 0L, 0L, 0.0f, null, 126);
                return Unit.a;
            case 2:
                yr9 yr9Var = (yr9) obj;
                yr9Var.getClass();
                yr9.J0(yr9Var, this.c, yr9Var.x0(10.0f), 0L, 0.0f, null, 124);
                yr9.J0(yr9Var, this.d, yr9Var.x0(8.0f), 0L, 0.0f, null, 124);
                return Unit.a;
            case 3:
                Throwable th = (Throwable) obj;
                th.getClass();
                String str = "Error retrieving list items user " + j2 + " list " + j;
                if (cn3.r0(th)) {
                    y.b("ListWorker", str, th);
                }
                return whn.b;
            case 4:
                ofu ofuVar2 = (ofu) obj;
                ofuVar2.getClass();
                ufu ufuVarI2 = ofuVar2.i1("\n        SELECT m._id AS localId, COALESCE(m.remote_id, 0) AS remoteId, m.name,\n            COALESCE(m.type = 'track', 0) AS isRecording,\n            m._id IN (SELECT map_id FROM lines WHERE type = 'route' AND map_id IS NOT NULL) AS hasRoutes,\n            TRIM(COALESCE(l.city || ' ', '') || COALESCE(l.region_name || ' ', '') ||\n                COALESCE(l.country_name, '')) AS location\n        FROM maps m\n        LEFT JOIN locations l ON l._id = m.location_id\n        WHERE COALESCE(m.is_marked_for_deletion, 0) = 0\n            AND m._id > 0\n            AND TRIM(m.name) <> ''\n            AND (\n                (m.user_id = ? AND m.type IN ('map', 'track'))\n                OR m.remote_id IN (\n                    SELECT item.itemRemoteId\n                    FROM UserListItem2 item\n                    JOIN userlists list ON list._id = item.listLocalId\n                    WHERE list.user_id = ?\n                        AND list.isMarkedForDeletion = 0\n                        AND item.markedForDeletion = 0\n                        AND item.type IN ('map', 'track')\n                        AND item.itemRemoteId > 0\n                )\n            )\n        ");
                try {
                    ufuVarI2.p(1, j2);
                    ufuVarI2.p(2, j);
                    int iE = rzi.E(ufuVarI2, "localId");
                    int iE2 = rzi.E(ufuVarI2, "remoteId");
                    int iE3 = rzi.E(ufuVarI2, "name");
                    int iE4 = rzi.E(ufuVarI2, "isRecording");
                    int iE5 = rzi.E(ufuVarI2, "hasRoutes");
                    int iE6 = rzi.E(ufuVarI2, "location");
                    ArrayList arrayList2 = new ArrayList();
                    while (ufuVarI2.g1()) {
                        long j3 = iE == -1 ? 0L : ufuVarI2.getLong(iE);
                        long j4 = iE2 != -1 ? ufuVarI2.getLong(iE2) : 0L;
                        if (iE3 == -1) {
                            throw new IllegalStateException("Missing column 'name' for a NON-NULL value, column not found in result.");
                        }
                        String strQ0 = ufuVarI2.Q0(iE3);
                        if (iE4 == -1) {
                            z = false;
                        } else {
                            z = ((int) ufuVarI2.getLong(iE4)) != 0;
                        }
                        if (iE5 == -1) {
                            z2 = false;
                        } else {
                            z2 = ((int) ufuVarI2.getLong(iE5)) != 0;
                        }
                        if (iE6 == -1) {
                            throw new IllegalStateException("Missing column 'location' for a NON-NULL value, column not found in result.");
                        }
                        arrayList2.add(new y9k(j3, j4, strQ0, z, z2, ufuVarI2.Q0(iE6)));
                    }
                    ufuVarI2.close();
                    return arrayList2;
                } catch (Throwable th2) {
                    ufuVarI2.close();
                    throw th2;
                }
            case 5:
                ofu ofuVar3 = (ofu) obj;
                ofuVar3.getClass();
                ufu ufuVarI3 = ofuVar3.i1("\n        SELECT ul.* FROM UserListItem2 uli\n        JOIN userlists ul ON uli.listLocalId = ul._id\n        WHERE uli.itemRemoteId = ? AND\n            ul.user_id = ? AND \n            uli.markedForDeletion = 0 \n    ");
                try {
                    ufuVarI3.p(1, j2);
                    ufuVarI3.p(2, j);
                    int iG8 = syi.G(ufuVarI3, "_id");
                    int iG9 = syi.G(ufuVarI3, "remote_id");
                    int iG10 = syi.G(ufuVarI3, "created_at");
                    int iG11 = syi.G(ufuVarI3, "updated_at");
                    int iG12 = syi.G(ufuVarI3, "user_id");
                    int iG13 = syi.G(ufuVarI3, "name");
                    int iG14 = syi.G(ufuVarI3, "description");
                    int iG15 = syi.G(ufuVarI3, LinkHeader.Parameters.Type);
                    int iG16 = syi.G(ufuVarI3, "needs_reorder");
                    int iG17 = syi.G(ufuVarI3, "sort_order");
                    int iG18 = syi.G(ufuVarI3, "privacy_level");
                    int iG19 = syi.G(ufuVarI3, "isCollaborative");
                    int iG20 = syi.G(ufuVarI3, "isMarkedForSync");
                    int iG21 = syi.G(ufuVarI3, "isMarkedForDeletion");
                    int iG22 = syi.G(ufuVarI3, "ownerId");
                    ArrayList arrayList3 = new ArrayList();
                    while (ufuVarI3.g1()) {
                        long j5 = ufuVarI3.getLong(iG8);
                        long j6 = ufuVarI3.getLong(iG9);
                        String strQ1 = ufuVarI3.isNull(iG10) ? null : ufuVarI3.Q0(iG10);
                        String strQ2 = ufuVarI3.isNull(iG11) ? null : ufuVarI3.Q0(iG11);
                        long j7 = ufuVarI3.getLong(iG12);
                        String strQ3 = ufuVarI3.Q0(iG13);
                        String strQ4 = ufuVarI3.isNull(iG14) ? null : ufuVarI3.Q0(iG14);
                        s320 s320VarF = s7x.f(ufuVarI3.Q0(iG15));
                        int i = iG15;
                        int i2 = iG9;
                        int i3 = iG22;
                        arrayList3.add(new m020(j5, j6, strQ1, strQ2, j7, strQ3, strQ4, s320VarF, ((int) ufuVarI3.getLong(iG16)) != 0, ufuVarI3.isNull(iG17) ? null : Integer.valueOf((int) ufuVarI3.getLong(iG17)), l7r.b(ufuVarI3.Q0(iG18)), ((int) ufuVarI3.getLong(iG19)) != 0, ((int) ufuVarI3.getLong(iG20)) != 0, ((int) ufuVarI3.getLong(iG21)) != 0, ufuVarI3.getLong(i3)));
                        iG9 = i2;
                        iG22 = i3;
                        iG15 = i;
                        break;
                    }
                    return arrayList3;
                } finally {
                    ufuVarI3.close();
                }
            default:
                ofu ofuVar4 = (ofu) obj;
                ofuVar4.getClass();
                ufu ufuVarI4 = ofuVar4.i1("SELECT * FROM UserListItem2 WHERE listLocalId = ? AND itemRemoteId = ?");
                try {
                    ufuVarI4.p(1, j2);
                    ufuVarI4.p(2, j);
                    int iG23 = syi.G(ufuVarI4, "id");
                    int iG24 = syi.G(ufuVarI4, "remoteId");
                    int iG25 = syi.G(ufuVarI4, r020.LIST_LOCAL_ID_COLUMN);
                    int iG26 = syi.G(ufuVarI4, LinkHeader.Parameters.Type);
                    int iG27 = syi.G(ufuVarI4, r020.ITEM_REMOTE_ID_COLUMN);
                    int iG28 = syi.G(ufuVarI4, "itemLocalId");
                    int iG29 = syi.G(ufuVarI4, "sortOrder");
                    int iG30 = syi.G(ufuVarI4, "markedForSync");
                    int iG31 = syi.G(ufuVarI4, r020.MARKED_FOR_DELETION_COLUMN);
                    int iG32 = syi.G(ufuVarI4, "createdAt");
                    int iG33 = syi.G(ufuVarI4, "updatedAt");
                    if (ufuVarI4.g1()) {
                        long j8 = ufuVarI4.getLong(iG23);
                        Long lValueOf = ufuVarI4.isNull(iG24) ? null : Long.valueOf(ufuVarI4.getLong(iG24));
                        long j9 = ufuVarI4.getLong(iG25);
                        String strQ5 = ufuVarI4.Q0(iG26);
                        c120.a aVar = c120.Companion;
                        r020Var = new r020(j8, lValueOf, j9, aVar.toListItemType(strQ5), ufuVarI4.isNull(iG27) ? null : Long.valueOf(ufuVarI4.getLong(iG27)), ufuVarI4.isNull(iG28) ? null : Long.valueOf(ufuVarI4.getLong(iG28)), ufuVarI4.getLong(iG29), ((int) ufuVarI4.getLong(iG30)) != 0, ((int) ufuVarI4.getLong(iG31)) != 0, aVar.instantFromIsoDateTimeString(ufuVarI4.isNull(iG32) ? null : ufuVarI4.Q0(iG32)), aVar.instantFromIsoDateTimeString(ufuVarI4.isNull(iG33) ? null : ufuVarI4.Q0(iG33)));
                    } else {
                        r020Var = null;
                    }
                    return r020Var;
                } finally {
                    ufuVarI4.close();
                }
        }
    }

    public /* synthetic */ lb8(byte b, long j, long j2) {
        this.b = b;
        this.c = j;
        this.d = j2;
    }
}
