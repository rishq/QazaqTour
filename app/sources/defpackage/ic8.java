package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ic8 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ lc8 c;
    public final /* synthetic */ long d;

    public /* synthetic */ ic8(lc8 lc8Var, long j) {
        this.b = (byte) 1;
        this.c = lc8Var;
        this.d = j;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        a8h a8hVar;
        byte b = this.b;
        lc8 lc8Var = this.c;
        long j = this.d;
        byte b2 = 1;
        switch (b) {
            case 0:
                ofu ofuVar = (ofu) obj;
                ofuVar.getClass();
                ufu ufuVarI1 = ofuVar.i1("\n            SELECT t._rowId,\n            t.areaName,\n            t.areaBoundaryGeometry,\n            t.mapResolutionCategory,\n            t.workerId,\n            t.layer,\n            t.downloadStatus,\n            t.attempts,\n            t.expirationTimestamp, \n            tr._rowId as trailRow FROM table_area_download_request t \n            JOIN table_join_area_download_request_trails as tr\n            ON t._rowId = tr.areaDownloadRequestId\n            WHERE tr.canonicalTrailId = ?\n            ");
                try {
                    ufuVarI1.p(1, j);
                    qjj qjjVar = new qjj((Object) null);
                    while (ufuVarI1.g1()) {
                        long j2 = ufuVarI1.getLong(0);
                        if (!qjjVar.b(j2)) {
                            qjjVar.g(j2, new ArrayList());
                        }
                    }
                    ufuVarI1.reset();
                    lc8Var.a(ofuVar, qjjVar);
                    ArrayList arrayList = new ArrayList();
                    while (ufuVarI1.g1()) {
                        ArrayList arrayList2 = arrayList;
                        fc8 fc8Var = new fc8(ufuVarI1.getLong(0), ufuVarI1.Q0(b2), ufuVarI1.Q0(2), ufuVarI1.Q0(3), ufuVarI1.Q0(4), ufuVarI1.Q0(5), ufuVarI1.Q0(6), (int) ufuVarI1.getLong(7), ufuVarI1.getLong(8));
                        Object objC = qjjVar.c(ufuVarI1.getLong(0));
                        if (objC == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        arrayList2.add(new a8h(fc8Var, (List) objC));
                        arrayList = arrayList2;
                        b2 = 1;
                    }
                    ArrayList arrayList3 = arrayList;
                    ufuVarI1.close();
                    return arrayList3;
                } catch (Throwable th) {
                    ufuVarI1.close();
                    throw th;
                }
            case 1:
                ((ofu) obj).getClass();
                bvt bvtVar = lc8Var.a;
                khg.x0(bvtVar, false, true, new ub8(j, (byte) 29));
                khg.x0(bvtVar, false, true, new jc8(j, b2));
                return Unit.a;
            default:
                ofu ofuVar2 = (ofu) obj;
                ofuVar2.getClass();
                ufu ufuVarI2 = ofuVar2.i1("SELECT * FROM table_area_download_request where _rowId = ?");
                try {
                    ufuVarI2.p(1, j);
                    int iG = syi.G(ufuVarI2, "_rowId");
                    int iG2 = syi.G(ufuVarI2, "areaName");
                    int iG3 = syi.G(ufuVarI2, "areaBoundaryGeometry");
                    int iG4 = syi.G(ufuVarI2, "mapResolutionCategory");
                    int iG5 = syi.G(ufuVarI2, "workerId");
                    int iG6 = syi.G(ufuVarI2, "layer");
                    int iG7 = syi.G(ufuVarI2, "downloadStatus");
                    int iG8 = syi.G(ufuVarI2, "attempts");
                    int iG9 = syi.G(ufuVarI2, "expirationTimestamp");
                    qjj qjjVar2 = new qjj((Object) null);
                    while (ufuVarI2.g1()) {
                        lc8 lc8Var2 = lc8Var;
                        long j3 = ufuVarI2.getLong(iG);
                        if (!qjjVar2.b(j3)) {
                            qjjVar2.g(j3, new ArrayList());
                        }
                        lc8Var = lc8Var2;
                    }
                    ufuVarI2.reset();
                    lc8Var.a(ofuVar2, qjjVar2);
                    if (ufuVarI2.g1()) {
                        fc8 fc8Var2 = new fc8(ufuVarI2.getLong(iG), ufuVarI2.Q0(iG2), ufuVarI2.Q0(iG3), ufuVarI2.Q0(iG4), ufuVarI2.Q0(iG5), ufuVarI2.Q0(iG6), ufuVarI2.Q0(iG7), (int) ufuVarI2.getLong(iG8), ufuVarI2.getLong(iG9));
                        Object objC2 = qjjVar2.c(ufuVarI2.getLong(iG));
                        if (objC2 == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        a8hVar = new a8h(fc8Var2, (List) objC2);
                    } else {
                        a8hVar = null;
                    }
                    ufuVarI2.close();
                    return a8hVar;
                } catch (Throwable th2) {
                    ufuVarI2.close();
                    throw th2;
                }
        }
    }

    public /* synthetic */ ic8(long j, lc8 lc8Var, byte b) {
        this.b = b;
        this.d = j;
        this.c = lc8Var;
    }
}
