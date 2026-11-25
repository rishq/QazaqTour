package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class naa {
    public static final naa AZTEC_LAYERS;
    public static final naa CHARACTER_SET;
    public static final naa DATA_MATRIX_SHAPE;
    public static final naa ERROR_CORRECTION;
    public static final naa GS1_FORMAT;
    public static final naa MARGIN;

    @Deprecated
    public static final naa MAX_SIZE;

    @Deprecated
    public static final naa MIN_SIZE;
    public static final naa PDF417_COMPACT;
    public static final naa PDF417_COMPACTION;
    public static final naa PDF417_DIMENSIONS;
    public static final naa QR_VERSION;
    public static final /* synthetic */ naa[] b;

    static {
        naa naaVar = new naa("ERROR_CORRECTION", 0);
        ERROR_CORRECTION = naaVar;
        naa naaVar2 = new naa("CHARACTER_SET", 1);
        CHARACTER_SET = naaVar2;
        naa naaVar3 = new naa("DATA_MATRIX_SHAPE", 2);
        DATA_MATRIX_SHAPE = naaVar3;
        naa naaVar4 = new naa("MIN_SIZE", 3);
        MIN_SIZE = naaVar4;
        naa naaVar5 = new naa("MAX_SIZE", 4);
        MAX_SIZE = naaVar5;
        naa naaVar6 = new naa("MARGIN", 5);
        MARGIN = naaVar6;
        naa naaVar7 = new naa("PDF417_COMPACT", 6);
        PDF417_COMPACT = naaVar7;
        naa naaVar8 = new naa("PDF417_COMPACTION", 7);
        PDF417_COMPACTION = naaVar8;
        naa naaVar9 = new naa("PDF417_DIMENSIONS", 8);
        PDF417_DIMENSIONS = naaVar9;
        naa naaVar10 = new naa("AZTEC_LAYERS", 9);
        AZTEC_LAYERS = naaVar10;
        naa naaVar11 = new naa("QR_VERSION", 10);
        QR_VERSION = naaVar11;
        naa naaVar12 = new naa("GS1_FORMAT", 11);
        GS1_FORMAT = naaVar12;
        b = new naa[]{naaVar, naaVar2, naaVar3, naaVar4, naaVar5, naaVar6, naaVar7, naaVar8, naaVar9, naaVar10, naaVar11, naaVar12};
    }

    public static naa valueOf(String str) {
        return (naa) Enum.valueOf(naa.class, str);
    }

    public static naa[] values() {
        return (naa[]) b.clone();
    }
}
