package defpackage;

import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wb8 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ double c;
    public final /* synthetic */ double d;
    public final /* synthetic */ double e;
    public final /* synthetic */ double f;

    public /* synthetic */ wb8(double d, double d2, double d3, double d4, byte b) {
        this.b = b;
        this.c = d;
        this.d = d2;
        this.e = d3;
        this.f = d4;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        nmq nmqVar;
        byte b = this.b;
        double d = this.f;
        double d2 = this.e;
        double d3 = this.d;
        double d4 = this.c;
        switch (b) {
            case 0:
                ofu ofuVar = (ofu) obj;
                ofuVar.getClass();
                ufu ufuVarI1 = ofuVar.i1("\n                SELECT * FROM table_poi\n                WHERE (latitude BETWEEN ? AND ?) AND \n                      (longitude BETWEEN ? AND ?)\n            ");
                try {
                    ufuVarI1.s(d4, 1);
                    ufuVarI1.s(d3, 2);
                    ufuVarI1.s(d2, 3);
                    ufuVarI1.s(d, 4);
                    int iG = syi.G(ufuVarI1, "_rowId");
                    int iG2 = syi.G(ufuVarI1, "canonical_poi_id");
                    int iG3 = syi.G(ufuVarI1, "name");
                    int iG4 = syi.G(ufuVarI1, "poiType");
                    int iG5 = syi.G(ufuVarI1, "poiTypeLabel");
                    int iG6 = syi.G(ufuVarI1, "popularity");
                    int iG7 = syi.G(ufuVarI1, "hasProfilePhoto");
                    int iG8 = syi.G(ufuVarI1, "category");
                    int iG9 = syi.G(ufuVarI1, "locationLabel");
                    int iG10 = syi.G(ufuVarI1, "descriptionText");
                    int iG11 = syi.G(ufuVarI1, "descriptionAttribution");
                    int iG12 = syi.G(ufuVarI1, "latitude");
                    int iG13 = syi.G(ufuVarI1, "longitude");
                    int iG14 = syi.G(ufuVarI1, "altitude");
                    ArrayList arrayList = new ArrayList();
                    while (ufuVarI1.g1()) {
                        long j = ufuVarI1.getLong(iG);
                        long j2 = ufuVarI1.getLong(iG2);
                        String strQ0 = ufuVarI1.Q0(iG3);
                        String strQ1 = ufuVarI1.Q0(iG4);
                        String strQ2 = ufuVarI1.isNull(iG5) ? null : ufuVarI1.Q0(iG5);
                        Double dValueOf = ufuVarI1.isNull(iG6) ? null : Double.valueOf(ufuVarI1.getDouble(iG6));
                        int i = iG;
                        int i2 = iG2;
                        boolean z = ((int) ufuVarI1.getLong(iG7)) != 0;
                        String strQ3 = ufuVarI1.isNull(iG8) ? null : ufuVarI1.Q0(iG8);
                        String strQ4 = ufuVarI1.isNull(iG9) ? null : ufuVarI1.Q0(iG9);
                        if (ufuVarI1.isNull(iG10) && ufuVarI1.isNull(iG11)) {
                            nmqVar = null;
                        } else {
                            nmqVar = new nmq(ufuVarI1.isNull(iG10) ? null : ufuVarI1.Q0(iG10), ufuVarI1.isNull(iG11) ? null : ufuVarI1.Q0(iG11));
                        }
                        arrayList.add(new dra(j, j2, strQ0, nmqVar, strQ1, strQ2, new smq(ufuVarI1.getDouble(iG12), ufuVarI1.getDouble(iG13), ufuVarI1.isNull(iG14) ? null : Double.valueOf(ufuVarI1.getDouble(iG14))), dValueOf, z, strQ3, strQ4));
                        iG = i;
                        iG2 = i2;
                        iG3 = iG3;
                        break;
                    }
                    return arrayList;
                } finally {
                    ufuVarI1.close();
                }
            case 1:
                ofu ofuVar2 = (ofu) obj;
                ofuVar2.getClass();
                ufu ufuVarI2 = ofuVar2.i1("\n                SELECT * FROM table_landmark_lens_poi\n                WHERE (latitude BETWEEN ? AND ?) AND \n                    (longitude BETWEEN ? AND ?)\n            ");
                try {
                    ufuVarI2.s(d4, 1);
                    ufuVarI2.s(d3, 2);
                    ufuVarI2.s(d2, 3);
                    ufuVarI2.s(d, 4);
                    int iG15 = syi.G(ufuVarI2, "_rowId");
                    int iG16 = syi.G(ufuVarI2, "canonical_landmark_lens_poi_id");
                    int iG17 = syi.G(ufuVarI2, "name");
                    int iG18 = syi.G(ufuVarI2, "subType");
                    int iG19 = syi.G(ufuVarI2, "typeLabel");
                    int iG20 = syi.G(ufuVarI2, "popularity");
                    int iG21 = syi.G(ufuVarI2, "hasProfilePhoto");
                    int iG22 = syi.G(ufuVarI2, "category");
                    int iG23 = syi.G(ufuVarI2, "locationLabel");
                    int iG24 = syi.G(ufuVarI2, "latitude");
                    int iG25 = syi.G(ufuVarI2, "longitude");
                    int iG26 = syi.G(ufuVarI2, "altitude");
                    ArrayList arrayList2 = new ArrayList();
                    while (ufuVarI2.g1()) {
                        arrayList2.add(new ypa(ufuVarI2.getLong(iG15), ufuVarI2.getLong(iG16), ufuVarI2.Q0(iG17), ufuVarI2.Q0(iG18), ufuVarI2.isNull(iG19) ? null : ufuVarI2.Q0(iG19), new qph(ufuVarI2.getDouble(iG24), ufuVarI2.getDouble(iG25), ufuVarI2.getDouble(iG26)), ufuVarI2.isNull(iG20) ? null : Double.valueOf(ufuVarI2.getDouble(iG20)), ((int) ufuVarI2.getLong(iG21)) != 0, ufuVarI2.isNull(iG22) ? null : ufuVarI2.Q0(iG22), ufuVarI2.isNull(iG23) ? null : ufuVarI2.Q0(iG23)));
                        break;
                    }
                    return arrayList2;
                } finally {
                    ufuVarI2.close();
                }
            default:
                ofu ofuVar3 = (ofu) obj;
                ofuVar3.getClass();
                ufu ufuVarI3 = ofuVar3.i1("DELETE FROM table_condition_report WHERE latitude BETWEEN ? AND ? AND longitude BETWEEN ? AND ? AND _rowId NOT IN (SELECT condition_report_row_id FROM table_join_map_to_condition_report)");
                try {
                    ufuVarI3.s(d4, 1);
                    ufuVarI3.s(d3, 2);
                    ufuVarI3.s(d2, 3);
                    ufuVarI3.s(d, 4);
                    ufuVarI3.g1();
                    return Integer.valueOf(swi.z(ofuVar3));
                } finally {
                    ufuVarI3.close();
                }
        }
    }
}
