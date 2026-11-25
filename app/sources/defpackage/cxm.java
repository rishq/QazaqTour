package defpackage;

import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public enum cxm {
    MOBILE(0),
    WIFI(1),
    MOBILE_MMS(2),
    MOBILE_SUPL(3),
    MOBILE_DUN(4),
    MOBILE_HIPRI(5),
    WIMAX(6),
    BLUETOOTH(7),
    DUMMY(8),
    ETHERNET(9),
    MOBILE_FOTA(10),
    MOBILE_IMS(11),
    MOBILE_CBS(12),
    WIFI_P2P(13),
    MOBILE_IA(14),
    MOBILE_EMERGENCY(15),
    PROXY(16),
    VPN(17),
    NONE(-1);

    public static final SparseArray c;
    public final int b;

    static {
        cxm cxmVar = MOBILE;
        cxm cxmVar2 = WIFI;
        cxm cxmVar3 = MOBILE_MMS;
        cxm cxmVar4 = MOBILE_SUPL;
        cxm cxmVar5 = MOBILE_DUN;
        cxm cxmVar6 = MOBILE_HIPRI;
        cxm cxmVar7 = WIMAX;
        cxm cxmVar8 = BLUETOOTH;
        cxm cxmVar9 = DUMMY;
        cxm cxmVar10 = ETHERNET;
        cxm cxmVar11 = MOBILE_FOTA;
        cxm cxmVar12 = MOBILE_IMS;
        cxm cxmVar13 = MOBILE_CBS;
        cxm cxmVar14 = WIFI_P2P;
        cxm cxmVar15 = MOBILE_IA;
        cxm cxmVar16 = MOBILE_EMERGENCY;
        cxm cxmVar17 = PROXY;
        cxm cxmVar18 = VPN;
        cxm cxmVar19 = NONE;
        SparseArray sparseArray = new SparseArray();
        c = sparseArray;
        sparseArray.put(0, cxmVar);
        sparseArray.put(1, cxmVar2);
        sparseArray.put(2, cxmVar3);
        sparseArray.put(3, cxmVar4);
        sparseArray.put(4, cxmVar5);
        sparseArray.put(5, cxmVar6);
        sparseArray.put(6, cxmVar7);
        sparseArray.put(7, cxmVar8);
        sparseArray.put(8, cxmVar9);
        sparseArray.put(9, cxmVar10);
        sparseArray.put(10, cxmVar11);
        sparseArray.put(11, cxmVar12);
        sparseArray.put(12, cxmVar13);
        sparseArray.put(13, cxmVar14);
        sparseArray.put(14, cxmVar15);
        sparseArray.put(15, cxmVar16);
        sparseArray.put(16, cxmVar17);
        sparseArray.put(17, cxmVar18);
        sparseArray.put(-1, cxmVar19);
    }

    cxm(int i) {
        this.b = i;
    }

    public static cxm forNumber(int i) {
        return (cxm) c.get(i);
    }

    public int getValue() {
        return this.b;
    }
}
