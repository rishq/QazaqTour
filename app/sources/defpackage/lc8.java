package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lc8 {
    public final bvt a;
    public final zb8 b = new zb8(22);
    public final zb8 c = new zb8(23);
    public final zb8 d = new zb8(24);
    public final tb60 e = new tb60(new zb8(25), new za5(HttpConstants.CR), false, 29);

    public lc8(bvt bvtVar) {
        this.a = bvtVar;
    }

    public final void a(ofu ofuVar, qjj qjjVar) throws Exception {
        if (qjjVar.e()) {
            return;
        }
        if (qjjVar.i() > 999) {
            pgj.N(qjjVar, true, new yb8((Object) this, (Object) ofuVar, (byte) 9));
            return;
        }
        ufu ufuVarC = yjx.c(qjjVar, coi.n("SELECT `_rowId`,`canonicalTrailId`,`areaDownloadRequestId` FROM `table_join_area_download_request_trails` WHERE `areaDownloadRequestId` IN ("), ")", ofuVar);
        int i = qjjVar.i();
        int iB = 1;
        for (int i2 = 0; i2 < i; i2++) {
            iB = yjx.b(qjjVar, i2, ufuVarC, iB, iB, 1);
        }
        try {
            int iF = syi.F(ufuVarC, "areaDownloadRequestId");
            if (iF == -1) {
                ufuVarC.close();
                return;
            }
            while (ufuVarC.g1()) {
                List list = (List) qjjVar.c(ufuVarC.getLong(iF));
                if (list != null) {
                    list.add(new gc8(ufuVarC.getLong(0), ufuVarC.getLong(1), ufuVarC.getLong(2)));
                }
            }
            ufuVarC.close();
        } catch (Throwable th) {
            ufuVarC.close();
            throw th;
        }
    }

    public final a8h b(long j) {
        return (a8h) khg.x0(this.a, true, true, new ic8(j, this, (byte) 2));
    }

    public final long c(fc8 fc8Var) {
        return ((Number) khg.x0(this.a, false, true, new yb8((Object) this, (Object) fc8Var, (byte) 8))).longValue();
    }
}
