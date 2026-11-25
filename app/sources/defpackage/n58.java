package defpackage;

import android.widget.TextView;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class n58 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ long c;
    public final /* synthetic */ String d;

    public /* synthetic */ n58(String str, long j) {
        this.b = (byte) 2;
        this.d = str;
        this.c = j;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        byte b = this.b;
        long j = this.c;
        String str = this.d;
        switch (b) {
            case 0:
                ofu ofuVar = (ofu) obj;
                ofuVar.getClass();
                ufu ufuVarI1 = ofuVar.i1("\n        update MAP_LAYER_DOWNLOAD_METADATA\n        set lastViewedTimestamp = strftime('%s','now')\n        where mapLocalId = ? and styleUID = ?\n    ");
                try {
                    ufuVarI1.p(1, j);
                    ufuVarI1.I(2, str);
                    ufuVarI1.g1();
                    return Unit.a;
                } finally {
                    ufuVarI1.close();
                }
            case 1:
                ofu ofuVar2 = (ofu) obj;
                ofuVar2.getClass();
                ufu ufuVarI2 = ofuVar2.i1("SELECT * FROM MAP_LAYER_DOWNLOAD WHERE MAP_LOCAL_ID = ? AND LAYER_UID = ?");
                try {
                    ufuVarI2.p(1, j);
                    ufuVarI2.I(2, str);
                    int iG = syi.G(ufuVarI2, "_id");
                    int iG2 = syi.G(ufuVarI2, "MAP_LOCAL_ID");
                    int iG3 = syi.G(ufuVarI2, "LAYER_UID");
                    int iG4 = syi.G(ufuVarI2, "DOWNLOAD_STATUS");
                    int iG5 = syi.G(ufuVarI2, "STORE_TYPE");
                    int iG6 = syi.G(ufuVarI2, "TOP_LEFT_LATITUDE");
                    int iG7 = syi.G(ufuVarI2, "TOP_LEFT_LONGITUDE");
                    int iG8 = syi.G(ufuVarI2, "BOTTOM_RIGHT_LATITUDE");
                    int iG9 = syi.G(ufuVarI2, "BOTTOM_RIGHT_LONGITUDE");
                    int iG10 = syi.G(ufuVarI2, "analyticsDownloadId");
                    int iG11 = syi.G(ufuVarI2, "attempts");
                    int iG12 = syi.G(ufuVarI2, "mapRemoteId");
                    int iG13 = syi.G(ufuVarI2, "mapboxStyleId");
                    ArrayList arrayList = new ArrayList();
                    while (ufuVarI2.g1()) {
                        int i = iG2;
                        int i2 = iG3;
                        arrayList.add(new s0k(ufuVarI2.getLong(iG), ufuVarI2.getLong(iG2), ufuVarI2.Q0(iG3), (int) ufuVarI2.getLong(iG4), (int) ufuVarI2.getLong(iG5), ufuVarI2.getDouble(iG6), ufuVarI2.getDouble(iG7), ufuVarI2.getDouble(iG8), ufuVarI2.getDouble(iG9), ufuVarI2.Q0(iG10), (int) ufuVarI2.getLong(iG11), ufuVarI2.isNull(iG12) ? null : Long.valueOf(ufuVarI2.getLong(iG12)), ufuVarI2.isNull(iG13) ? null : ufuVarI2.Q0(iG13)));
                        iG2 = i;
                        iG3 = i2;
                        break;
                    }
                    return arrayList;
                } finally {
                    ufuVarI2.close();
                }
            case 2:
                TextView textView = (TextView) obj;
                textView.getClass();
                textView.setText(sm30.G(uq50.g0(j), str));
                return Unit.a;
            default:
                ya30 ya30Var = (ya30) obj;
                ya30Var.getClass();
                return new de5(new z5e(ya30Var, this.c, (Object) this.d, (byte) 9), (byte) 1);
        }
    }

    public /* synthetic */ n58(long j, String str, byte b) {
        this.b = b;
        this.c = j;
        this.d = str;
    }
}
