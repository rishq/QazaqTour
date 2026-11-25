package defpackage;

import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public enum bxm {
    UNKNOWN_MOBILE_SUBTYPE(0),
    GPRS(1),
    EDGE(2),
    UMTS(3),
    CDMA(4),
    EVDO_0(5),
    EVDO_A(6),
    RTT(7),
    HSDPA(8),
    HSUPA(9),
    HSPA(10),
    IDEN(11),
    EVDO_B(12),
    LTE(13),
    EHRPD(14),
    HSPAP(15),
    GSM(16),
    TD_SCDMA(17),
    IWLAN(18),
    LTE_CA(19),
    COMBINED(100);

    public static final SparseArray c;
    public final byte b;

    static {
        bxm bxmVar = UNKNOWN_MOBILE_SUBTYPE;
        bxm bxmVar2 = GPRS;
        bxm bxmVar3 = EDGE;
        bxm bxmVar4 = UMTS;
        bxm bxmVar5 = CDMA;
        bxm bxmVar6 = EVDO_0;
        bxm bxmVar7 = EVDO_A;
        bxm bxmVar8 = RTT;
        bxm bxmVar9 = HSDPA;
        bxm bxmVar10 = HSUPA;
        bxm bxmVar11 = HSPA;
        bxm bxmVar12 = IDEN;
        bxm bxmVar13 = EVDO_B;
        bxm bxmVar14 = LTE;
        bxm bxmVar15 = EHRPD;
        bxm bxmVar16 = HSPAP;
        bxm bxmVar17 = GSM;
        bxm bxmVar18 = TD_SCDMA;
        bxm bxmVar19 = IWLAN;
        bxm bxmVar20 = LTE_CA;
        SparseArray sparseArray = new SparseArray();
        c = sparseArray;
        sparseArray.put(0, bxmVar);
        sparseArray.put(1, bxmVar2);
        sparseArray.put(2, bxmVar3);
        sparseArray.put(3, bxmVar4);
        sparseArray.put(4, bxmVar5);
        sparseArray.put(5, bxmVar6);
        sparseArray.put(6, bxmVar7);
        sparseArray.put(7, bxmVar8);
        sparseArray.put(8, bxmVar9);
        sparseArray.put(9, bxmVar10);
        sparseArray.put(10, bxmVar11);
        sparseArray.put(11, bxmVar12);
        sparseArray.put(12, bxmVar13);
        sparseArray.put(13, bxmVar14);
        sparseArray.put(14, bxmVar15);
        sparseArray.put(15, bxmVar16);
        sparseArray.put(16, bxmVar17);
        sparseArray.put(17, bxmVar18);
        sparseArray.put(18, bxmVar19);
        sparseArray.put(19, bxmVar20);
    }

    /* JADX WARN: Multi-variable type inference failed */
    bxm(int i) {
        this.b = i;
    }

    public static bxm forNumber(int i) {
        return (bxm) c.get(i);
    }

    public int getValue() {
        return this.b;
    }
}
