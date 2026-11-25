package defpackage;

import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class sb8 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ String c;
    public final /* synthetic */ long[] d;

    public /* synthetic */ sb8(String str, long[] jArr, byte b) {
        this.b = b;
        this.c = str;
        this.d = jArr;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        int i;
        String strQ0;
        byte b = this.b;
        int i2 = 0;
        int i3 = 1;
        long[] jArr = this.d;
        String str = this.c;
        switch (b) {
            case 0:
                ofu ofuVar = (ofu) obj;
                ofuVar.getClass();
                ufu ufuVarI1 = ofuVar.i1(str);
                try {
                    int length = jArr.length;
                    while (i2 < length) {
                        ufuVarI1.p(i3, jArr[i2]);
                        i3++;
                        i2++;
                    }
                    int iG = syi.G(ufuVarI1, "_rowId");
                    int iG2 = syi.G(ufuVarI1, "_canonicalTrailId");
                    int iG3 = syi.G(ufuVarI1, "expirationId");
                    int iG4 = syi.G(ufuVarI1, "coordinateId");
                    int iG5 = syi.G(ufuVarI1, "profilePhotoId");
                    int iG6 = syi.G(ufuVarI1, "mapId");
                    int iG7 = syi.G(ufuVarI1, "algoliaObjectId");
                    int iG8 = syi.G(ufuVarI1, "algoliaQueryId");
                    int iG9 = syi.G(ufuVarI1, "name");
                    int iG10 = syi.G(ufuVarI1, "nameWithoutTags");
                    int iG11 = syi.G(ufuVarI1, "overview");
                    int iG12 = syi.G(ufuVarI1, "description");
                    int iG13 = syi.G(ufuVarI1, "descriptionHtml");
                    int iG14 = syi.G(ufuVarI1, "rating");
                    int iG15 = syi.G(ufuVarI1, "difficulty");
                    int iG16 = syi.G(ufuVarI1, "length");
                    int iG17 = syi.G(ufuVarI1, "slug");
                    int iG18 = syi.G(ufuVarI1, "routeTypeIdentifier");
                    ArrayList arrayList = new ArrayList();
                    while (ufuVarI1.g1()) {
                        long j = ufuVarI1.getLong(iG);
                        long j2 = ufuVarI1.getLong(iG2);
                        Long lValueOf = ufuVarI1.isNull(iG3) ? null : Long.valueOf(ufuVarI1.getLong(iG3));
                        long j3 = ufuVarI1.getLong(iG4);
                        Long lValueOf2 = ufuVarI1.isNull(iG5) ? null : Long.valueOf(ufuVarI1.getLong(iG5));
                        Long lValueOf3 = ufuVarI1.isNull(iG6) ? null : Long.valueOf(ufuVarI1.getLong(iG6));
                        String strQ1 = ufuVarI1.isNull(iG7) ? null : ufuVarI1.Q0(iG7);
                        String strQ2 = ufuVarI1.isNull(iG8) ? null : ufuVarI1.Q0(iG8);
                        String strQ3 = ufuVarI1.isNull(iG9) ? null : ufuVarI1.Q0(iG9);
                        String strQ4 = ufuVarI1.isNull(iG10) ? null : ufuVarI1.Q0(iG10);
                        String strQ5 = ufuVarI1.isNull(iG11) ? null : ufuVarI1.Q0(iG11);
                        String strQ6 = ufuVarI1.isNull(iG12) ? null : ufuVarI1.Q0(iG12);
                        String strQ7 = ufuVarI1.isNull(iG13) ? null : ufuVarI1.Q0(iG13);
                        if (ufuVarI1.isNull(iG14)) {
                            i = iG;
                            strQ0 = null;
                        } else {
                            i = iG;
                            strQ0 = ufuVarI1.Q0(iG14);
                        }
                        String strQ8 = ufuVarI1.isNull(iG15) ? null : ufuVarI1.Q0(iG15);
                        int i4 = iG15;
                        int i5 = iG16;
                        String strQ9 = ufuVarI1.isNull(i5) ? null : ufuVarI1.Q0(i5);
                        iG16 = i5;
                        int i6 = iG17;
                        String strQ10 = ufuVarI1.isNull(i6) ? null : ufuVarI1.Q0(i6);
                        iG17 = i6;
                        int i7 = iG18;
                        iG18 = i7;
                        arrayList.add(new qa8(j, j2, lValueOf, j3, lValueOf2, lValueOf3, strQ1, strQ2, strQ3, strQ4, strQ5, strQ6, strQ7, strQ0, strQ8, strQ9, strQ10, ufuVarI1.isNull(i7) ? null : ufuVarI1.Q0(i7)));
                        iG = i;
                        iG15 = i4;
                        break;
                    }
                    return arrayList;
                } finally {
                    ufuVarI1.close();
                }
            case 1:
                ofu ofuVar2 = (ofu) obj;
                ofuVar2.getClass();
                ufu ufuVarI2 = ofuVar2.i1(str);
                try {
                    int length2 = jArr.length;
                    while (i2 < length2) {
                        ufuVarI2.p(i3, jArr[i2]);
                        i3++;
                        i2++;
                    }
                    int iG19 = syi.G(ufuVarI2, "_addressId");
                    int iG20 = syi.G(ufuVarI2, "coordinateId");
                    int iG21 = syi.G(ufuVarI2, "cityId");
                    int iG22 = syi.G(ufuVarI2, "cityName");
                    int iG23 = syi.G(ufuVarI2, "countryId");
                    int iG24 = syi.G(ufuVarI2, "countryName");
                    int iG25 = syi.G(ufuVarI2, "regionId");
                    int iG26 = syi.G(ufuVarI2, "regionName");
                    int iG27 = syi.G(ufuVarI2, "postalCode");
                    int iG28 = syi.G(ufuVarI2, "addr1");
                    int iG29 = syi.G(ufuVarI2, "addr2");
                    ArrayList arrayList2 = new ArrayList();
                    while (ufuVarI2.g1()) {
                        arrayList2.add(new la8(ufuVarI2.getLong(iG19), ufuVarI2.getLong(iG20), ufuVarI2.isNull(iG21) ? null : Long.valueOf(ufuVarI2.getLong(iG21)), ufuVarI2.isNull(iG22) ? null : ufuVarI2.Q0(iG22), ufuVarI2.isNull(iG23) ? null : ufuVarI2.Q0(iG23), ufuVarI2.isNull(iG24) ? null : ufuVarI2.Q0(iG24), ufuVarI2.isNull(iG25) ? null : ufuVarI2.Q0(iG25), ufuVarI2.isNull(iG26) ? null : ufuVarI2.Q0(iG26), ufuVarI2.isNull(iG27) ? null : ufuVarI2.Q0(iG27), ufuVarI2.isNull(iG28) ? null : ufuVarI2.Q0(iG28), ufuVarI2.isNull(iG29) ? null : ufuVarI2.Q0(iG29)));
                        break;
                    }
                    return arrayList2;
                } finally {
                    ufuVarI2.close();
                }
            case 2:
                ofu ofuVar3 = (ofu) obj;
                ofuVar3.getClass();
                ufu ufuVarI3 = ofuVar3.i1(str);
                try {
                    int length3 = jArr.length;
                    while (i2 < length3) {
                        ufuVarI3.p(i3, jArr[i2]);
                        i3++;
                        i2++;
                    }
                    int iG30 = syi.G(ufuVarI3, "_coordinateId");
                    int iG31 = syi.G(ufuVarI3, "latitude");
                    int iG32 = syi.G(ufuVarI3, "longitude");
                    ArrayList arrayList3 = new ArrayList();
                    while (ufuVarI3.g1()) {
                        arrayList3.add(new ma8(ufuVarI3.getLong(iG30), ufuVarI3.getDouble(iG31), ufuVarI3.getDouble(iG32)));
                        break;
                    }
                    return arrayList3;
                } finally {
                    ufuVarI3.close();
                }
            default:
                ofu ofuVar4 = (ofu) obj;
                ofuVar4.getClass();
                ufu ufuVarI4 = ofuVar4.i1(str);
                try {
                    int length4 = jArr.length;
                    while (i2 < length4) {
                        ufuVarI4.p(i3, jArr[i2]);
                        i3++;
                        i2++;
                    }
                    int iG33 = syi.G(ufuVarI4, "_rowId");
                    int iG34 = syi.G(ufuVarI4, "canonical_trail_id");
                    int iG35 = syi.G(ufuVarI4, "lastFetchedTime");
                    ArrayList arrayList4 = new ArrayList();
                    while (ufuVarI4.g1()) {
                        arrayList4.add(new nra(ufuVarI4.getLong(iG33), ufuVarI4.getLong(iG34), ufuVarI4.getLong(iG35)));
                        break;
                    }
                    return arrayList4;
                } finally {
                    ufuVarI4.close();
                }
        }
    }
}
