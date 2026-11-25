package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class k76 {
    public static final k76 BOOLEAN_TYPE;
    public static final k76 COLOR_DRAWABLE_TYPE;
    public static final k76 COLOR_TYPE;
    public static final k76 DIMENSION_TYPE;
    public static final k76 FLOAT_TYPE;
    public static final k76 INT_TYPE;
    public static final k76 REFERENCE_TYPE;
    public static final k76 STRING_TYPE;
    public static final /* synthetic */ k76[] b;

    static {
        k76 k76Var = new k76("INT_TYPE", 0);
        INT_TYPE = k76Var;
        k76 k76Var2 = new k76("FLOAT_TYPE", 1);
        FLOAT_TYPE = k76Var2;
        k76 k76Var3 = new k76("COLOR_TYPE", 2);
        COLOR_TYPE = k76Var3;
        k76 k76Var4 = new k76("COLOR_DRAWABLE_TYPE", 3);
        COLOR_DRAWABLE_TYPE = k76Var4;
        k76 k76Var5 = new k76("STRING_TYPE", 4);
        STRING_TYPE = k76Var5;
        k76 k76Var6 = new k76("BOOLEAN_TYPE", 5);
        BOOLEAN_TYPE = k76Var6;
        k76 k76Var7 = new k76("DIMENSION_TYPE", 6);
        DIMENSION_TYPE = k76Var7;
        k76 k76Var8 = new k76("REFERENCE_TYPE", 7);
        REFERENCE_TYPE = k76Var8;
        b = new k76[]{k76Var, k76Var2, k76Var3, k76Var4, k76Var5, k76Var6, k76Var7, k76Var8};
    }

    public static k76 valueOf(String str) {
        return (k76) Enum.valueOf(k76.class, str);
    }

    public static k76[] values() {
        return (k76[]) b.clone();
    }
}
