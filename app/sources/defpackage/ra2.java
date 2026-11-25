package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ra2 {
    public static final ra2 BOOLEAN;
    public static final ra2 BOOLEAN_ARRAY;
    public static final ra2 DOUBLE;
    public static final ra2 DOUBLE_ARRAY;
    public static final ra2 LONG;
    public static final ra2 LONG_ARRAY;
    public static final ra2 STRING;
    public static final ra2 STRING_ARRAY;
    public static final ra2 VALUE;
    public static final /* synthetic */ ra2[] b;

    static {
        ra2 ra2Var = new ra2("STRING", 0);
        STRING = ra2Var;
        ra2 ra2Var2 = new ra2("BOOLEAN", 1);
        BOOLEAN = ra2Var2;
        ra2 ra2Var3 = new ra2("LONG", 2);
        LONG = ra2Var3;
        ra2 ra2Var4 = new ra2("DOUBLE", 3);
        DOUBLE = ra2Var4;
        ra2 ra2Var5 = new ra2("STRING_ARRAY", 4);
        STRING_ARRAY = ra2Var5;
        ra2 ra2Var6 = new ra2("BOOLEAN_ARRAY", 5);
        BOOLEAN_ARRAY = ra2Var6;
        ra2 ra2Var7 = new ra2("LONG_ARRAY", 6);
        LONG_ARRAY = ra2Var7;
        ra2 ra2Var8 = new ra2("DOUBLE_ARRAY", 7);
        DOUBLE_ARRAY = ra2Var8;
        ra2 ra2Var9 = new ra2("VALUE", 8);
        VALUE = ra2Var9;
        b = new ra2[]{ra2Var, ra2Var2, ra2Var3, ra2Var4, ra2Var5, ra2Var6, ra2Var7, ra2Var8, ra2Var9};
    }

    public static ra2 valueOf(String str) {
        return (ra2) Enum.valueOf(ra2.class, str);
    }

    public static ra2[] values() {
        return (ra2[]) b.clone();
    }
}
