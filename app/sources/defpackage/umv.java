package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class umv {
    public static final umv END_MARKER;
    public static final umv ORIGIN_COMMENTS;
    public static final umv ORIGIN_DESCRIPTION;
    public static final umv ORIGIN_END_LINE_NUMBER;
    public static final umv ORIGIN_LINE_NUMBER;
    public static final umv ORIGIN_NULL_COMMENTS;
    public static final umv ORIGIN_NULL_RESOURCE;
    public static final umv ORIGIN_NULL_URL;
    public static final umv ORIGIN_RESOURCE;
    public static final umv ORIGIN_TYPE;
    public static final umv ORIGIN_URL;
    public static final umv ROOT_VALUE;
    public static final umv ROOT_WAS_CONFIG;
    public static final umv UNKNOWN;
    public static final umv VALUE_DATA;
    public static final umv VALUE_ORIGIN;
    public static final /* synthetic */ umv[] b;

    static {
        umv umvVar = new umv("UNKNOWN", 0);
        UNKNOWN = umvVar;
        umv umvVar2 = new umv("END_MARKER", 1);
        END_MARKER = umvVar2;
        umv umvVar3 = new umv("ROOT_VALUE", 2);
        ROOT_VALUE = umvVar3;
        umv umvVar4 = new umv("ROOT_WAS_CONFIG", 3);
        ROOT_WAS_CONFIG = umvVar4;
        umv umvVar5 = new umv("VALUE_DATA", 4);
        VALUE_DATA = umvVar5;
        umv umvVar6 = new umv("VALUE_ORIGIN", 5);
        VALUE_ORIGIN = umvVar6;
        umv umvVar7 = new umv("ORIGIN_DESCRIPTION", 6);
        ORIGIN_DESCRIPTION = umvVar7;
        umv umvVar8 = new umv("ORIGIN_LINE_NUMBER", 7);
        ORIGIN_LINE_NUMBER = umvVar8;
        umv umvVar9 = new umv("ORIGIN_END_LINE_NUMBER", 8);
        ORIGIN_END_LINE_NUMBER = umvVar9;
        umv umvVar10 = new umv("ORIGIN_TYPE", 9);
        ORIGIN_TYPE = umvVar10;
        umv umvVar11 = new umv("ORIGIN_URL", 10);
        ORIGIN_URL = umvVar11;
        umv umvVar12 = new umv("ORIGIN_COMMENTS", 11);
        ORIGIN_COMMENTS = umvVar12;
        umv umvVar13 = new umv("ORIGIN_NULL_URL", 12);
        ORIGIN_NULL_URL = umvVar13;
        umv umvVar14 = new umv("ORIGIN_NULL_COMMENTS", 13);
        ORIGIN_NULL_COMMENTS = umvVar14;
        umv umvVar15 = new umv("ORIGIN_RESOURCE", 14);
        ORIGIN_RESOURCE = umvVar15;
        umv umvVar16 = new umv("ORIGIN_NULL_RESOURCE", 15);
        ORIGIN_NULL_RESOURCE = umvVar16;
        b = new umv[]{umvVar, umvVar2, umvVar3, umvVar4, umvVar5, umvVar6, umvVar7, umvVar8, umvVar9, umvVar10, umvVar11, umvVar12, umvVar13, umvVar14, umvVar15, umvVar16};
    }

    public static umv valueOf(String str) {
        return (umv) Enum.valueOf(umv.class, str);
    }

    public static umv[] values() {
        return (umv[]) b.clone();
    }
}
