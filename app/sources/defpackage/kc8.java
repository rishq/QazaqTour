package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class kc8 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ lc8 c;

    public /* synthetic */ kc8(lc8 lc8Var, byte b) {
        this.b = b;
        this.c = lc8Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        byte b = this.b;
        String str = "Required value was null.";
        lc8 lc8Var = this.c;
        switch (b) {
            case 0:
                String str2 = "Required value was null.";
                ofu ofuVar = (ofu) obj;
                ofuVar.getClass();
                ufu ufuVarI1 = ofuVar.i1("SELECT * FROM table_area_download_request");
                try {
                    int iG = syi.G(ufuVarI1, "_rowId");
                    int iG2 = syi.G(ufuVarI1, "areaName");
                    int iG3 = syi.G(ufuVarI1, "areaBoundaryGeometry");
                    int iG4 = syi.G(ufuVarI1, "mapResolutionCategory");
                    int iG5 = syi.G(ufuVarI1, "workerId");
                    int iG6 = syi.G(ufuVarI1, "layer");
                    int iG7 = syi.G(ufuVarI1, "downloadStatus");
                    int iG8 = syi.G(ufuVarI1, "attempts");
                    int iG9 = syi.G(ufuVarI1, "expirationTimestamp");
                    qjj qjjVar = new qjj((Object) null);
                    while (ufuVarI1.g1()) {
                        String str3 = str2;
                        long j = ufuVarI1.getLong(iG);
                        if (!qjjVar.b(j)) {
                            qjjVar.g(j, new ArrayList());
                        }
                        str2 = str3;
                    }
                    String str4 = str2;
                    ufuVarI1.reset();
                    lc8Var.a(ofuVar, qjjVar);
                    ArrayList arrayList = new ArrayList();
                    while (ufuVarI1.g1()) {
                        int i = iG7;
                        int i2 = iG6;
                        fc8 fc8Var = new fc8(ufuVarI1.getLong(iG), ufuVarI1.Q0(iG2), ufuVarI1.Q0(iG3), ufuVarI1.Q0(iG4), ufuVarI1.Q0(iG5), ufuVarI1.Q0(iG6), ufuVarI1.Q0(iG7), (int) ufuVarI1.getLong(iG8), ufuVarI1.getLong(iG9));
                        Object objC = qjjVar.c(ufuVarI1.getLong(iG));
                        if (objC == null) {
                            throw new IllegalStateException(str4);
                        }
                        arrayList.add(new a8h(fc8Var, (List) objC));
                        iG6 = i2;
                        iG7 = i;
                    }
                    ufuVarI1.close();
                    return arrayList;
                } catch (Throwable th) {
                    ufuVarI1.close();
                    throw th;
                }
            default:
                ofu ofuVar2 = (ofu) obj;
                ofuVar2.getClass();
                ufu ufuVarI2 = ofuVar2.i1("SELECT * FROM table_area_download_request");
                try {
                    int iG10 = syi.G(ufuVarI2, "_rowId");
                    int iG11 = syi.G(ufuVarI2, "areaName");
                    int iG12 = syi.G(ufuVarI2, "areaBoundaryGeometry");
                    int iG13 = syi.G(ufuVarI2, "mapResolutionCategory");
                    int iG14 = syi.G(ufuVarI2, "workerId");
                    int iG15 = syi.G(ufuVarI2, "layer");
                    int iG16 = syi.G(ufuVarI2, "downloadStatus");
                    int iG17 = syi.G(ufuVarI2, "attempts");
                    int iG18 = syi.G(ufuVarI2, "expirationTimestamp");
                    qjj qjjVar2 = new qjj((Object) null);
                    while (ufuVarI2.g1()) {
                        String str5 = str;
                        long j2 = ufuVarI2.getLong(iG10);
                        if (qjjVar2.b(j2)) {
                            str = str5;
                        } else {
                            qjjVar2.g(j2, new ArrayList());
                            str = str5;
                        }
                    }
                    String str6 = str;
                    ufuVarI2.reset();
                    lc8Var.a(ofuVar2, qjjVar2);
                    ArrayList arrayList2 = new ArrayList();
                    while (ufuVarI2.g1()) {
                        fc8 fc8Var2 = new fc8(ufuVarI2.getLong(iG10), ufuVarI2.Q0(iG11), ufuVarI2.Q0(iG12), ufuVarI2.Q0(iG13), ufuVarI2.Q0(iG14), ufuVarI2.Q0(iG15), ufuVarI2.Q0(iG16), (int) ufuVarI2.getLong(iG17), ufuVarI2.getLong(iG18));
                        Object objC2 = qjjVar2.c(ufuVarI2.getLong(iG10));
                        if (objC2 == null) {
                            throw new IllegalStateException(str6);
                        }
                        arrayList2.add(new a8h(fc8Var2, (List) objC2));
                    }
                    ufuVarI2.close();
                    return arrayList2;
                } catch (Throwable th2) {
                    ufuVarI2.close();
                    throw th2;
                }
        }
    }
}
