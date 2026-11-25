package defpackage;

import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ul3 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ long c;

    public /* synthetic */ ul3(long j, byte b) {
        this.b = b;
        this.c = j;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        d74 d74Var;
        Object fctVar;
        byte b = this.b;
        long j = this.c;
        switch (b) {
            case 0:
                vl3 vl3Var = (vl3) obj;
                Function1 function1 = vl3Var.b;
                if (function1 != null && (d74Var = vl3Var.a) != null) {
                    try {
                        ect ectVar = gct.c;
                        fctVar = function1.invoke(Long.valueOf(j));
                    } catch (Throwable th) {
                        ect ectVar2 = gct.c;
                        fctVar = new fct(th);
                    }
                    d74Var.resumeWith(fctVar);
                    break;
                }
                return Unit.a;
            case 1:
                return Long.valueOf(j);
            case 2:
                uyx uyxVar = (uyx) obj;
                uyxVar.getClass();
                return Boolean.valueOf(uyxVar.b > j);
            case 3:
                ofu ofuVar = (ofu) obj;
                ofuVar.getClass();
                ufu ufuVarI1 = ofuVar.i1("SELECT * FROM UserFavoriteActivity WHERE userLocalId = ?");
                try {
                    ufuVarI1.p(1, j);
                    int iT = iyi.t(ufuVarI1, "id");
                    int iT2 = iyi.t(ufuVarI1, tx10.USER_LOCAL_ID_INDEX);
                    int iT3 = iyi.t(ufuVarI1, tx10.TRAIL_ATTRIBUTE_ID_INDEX);
                    ArrayList arrayList = new ArrayList();
                    while (ufuVarI1.g1()) {
                        arrayList.add(new tx10(ufuVarI1.getLong(iT), ufuVarI1.getLong(iT2), ufuVarI1.getLong(iT3)));
                    }
                    ufuVarI1.close();
                    return arrayList;
                } catch (Throwable th2) {
                    ufuVarI1.close();
                    throw th2;
                }
            default:
                ofu ofuVar2 = (ofu) obj;
                ofuVar2.getClass();
                ufu ufuVarI2 = ofuVar2.i1("SELECT * FROM UserListItem2 WHERE listLocalId=? AND markedForDeletion = 0");
                try {
                    ufuVarI2.p(1, j);
                    int iT4 = iyi.t(ufuVarI2, "id");
                    int iT5 = iyi.t(ufuVarI2, "remoteId");
                    int iT6 = iyi.t(ufuVarI2, r020.LIST_LOCAL_ID_COLUMN);
                    int iT7 = iyi.t(ufuVarI2, LinkHeader.Parameters.Type);
                    int iT8 = iyi.t(ufuVarI2, r020.ITEM_REMOTE_ID_COLUMN);
                    int iT9 = iyi.t(ufuVarI2, "itemLocalId");
                    int iT10 = iyi.t(ufuVarI2, "sortOrder");
                    int iT11 = iyi.t(ufuVarI2, "markedForSync");
                    int iT12 = iyi.t(ufuVarI2, r020.MARKED_FOR_DELETION_COLUMN);
                    int iT13 = iyi.t(ufuVarI2, "createdAt");
                    int iT14 = iyi.t(ufuVarI2, "updatedAt");
                    ArrayList arrayList2 = new ArrayList();
                    while (ufuVarI2.g1()) {
                        long j2 = ufuVarI2.getLong(iT4);
                        Long lValueOf = ufuVarI2.isNull(iT5) ? null : Long.valueOf(ufuVarI2.getLong(iT5));
                        long j3 = ufuVarI2.getLong(iT6);
                        String strQ0 = ufuVarI2.Q0(iT7);
                        c120.a aVar = c120.Companion;
                        int i = iT6;
                        arrayList2.add(new r020(j2, lValueOf, j3, aVar.toListItemType(strQ0), ufuVarI2.isNull(iT8) ? null : Long.valueOf(ufuVarI2.getLong(iT8)), ufuVarI2.isNull(iT9) ? null : Long.valueOf(ufuVarI2.getLong(iT9)), ufuVarI2.getLong(iT10), ((int) ufuVarI2.getLong(iT11)) != 0, ((int) ufuVarI2.getLong(iT12)) != 0, aVar.instantFromIsoDateTimeString(ufuVarI2.isNull(iT13) ? null : ufuVarI2.Q0(iT13)), aVar.instantFromIsoDateTimeString(ufuVarI2.isNull(iT14) ? null : ufuVarI2.Q0(iT14))));
                        iT6 = i;
                        break;
                    }
                    return arrayList2;
                } finally {
                    ufuVarI2.close();
                }
        }
    }
}
