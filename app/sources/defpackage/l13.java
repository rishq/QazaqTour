package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class l13 {
    public static final l13 AZTEC;
    public static final l13 CODABAR;
    public static final l13 CODE_128;
    public static final l13 CODE_39;
    public static final l13 CODE_93;
    public static final l13 DATA_MATRIX;
    public static final l13 EAN_13;
    public static final l13 EAN_8;
    public static final l13 ITF;
    public static final l13 MAXICODE;
    public static final l13 PDF_417;
    public static final l13 QR_CODE;
    public static final l13 RSS_14;
    public static final l13 RSS_EXPANDED;
    public static final l13 UPC_A;
    public static final l13 UPC_E;
    public static final l13 UPC_EAN_EXTENSION;
    public static final /* synthetic */ l13[] b;

    static {
        l13 l13Var = new l13("AZTEC", 0);
        AZTEC = l13Var;
        l13 l13Var2 = new l13("CODABAR", 1);
        CODABAR = l13Var2;
        l13 l13Var3 = new l13("CODE_39", 2);
        CODE_39 = l13Var3;
        l13 l13Var4 = new l13("CODE_93", 3);
        CODE_93 = l13Var4;
        l13 l13Var5 = new l13("CODE_128", 4);
        CODE_128 = l13Var5;
        l13 l13Var6 = new l13("DATA_MATRIX", 5);
        DATA_MATRIX = l13Var6;
        l13 l13Var7 = new l13("EAN_8", 6);
        EAN_8 = l13Var7;
        l13 l13Var8 = new l13("EAN_13", 7);
        EAN_13 = l13Var8;
        l13 l13Var9 = new l13("ITF", 8);
        ITF = l13Var9;
        l13 l13Var10 = new l13("MAXICODE", 9);
        MAXICODE = l13Var10;
        l13 l13Var11 = new l13("PDF_417", 10);
        PDF_417 = l13Var11;
        l13 l13Var12 = new l13("QR_CODE", 11);
        QR_CODE = l13Var12;
        l13 l13Var13 = new l13("RSS_14", 12);
        RSS_14 = l13Var13;
        l13 l13Var14 = new l13("RSS_EXPANDED", 13);
        RSS_EXPANDED = l13Var14;
        l13 l13Var15 = new l13("UPC_A", 14);
        UPC_A = l13Var15;
        l13 l13Var16 = new l13("UPC_E", 15);
        UPC_E = l13Var16;
        l13 l13Var17 = new l13("UPC_EAN_EXTENSION", 16);
        UPC_EAN_EXTENSION = l13Var17;
        b = new l13[]{l13Var, l13Var2, l13Var3, l13Var4, l13Var5, l13Var6, l13Var7, l13Var8, l13Var9, l13Var10, l13Var11, l13Var12, l13Var13, l13Var14, l13Var15, l13Var16, l13Var17};
    }

    public static l13 valueOf(String str) {
        return (l13) Enum.valueOf(l13.class, str);
    }

    public static l13[] values() {
        return (l13[]) b.clone();
    }
}
