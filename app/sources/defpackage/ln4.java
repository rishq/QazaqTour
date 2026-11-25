package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ln4 {
    public static final ln4 ANNOTATION_CLASS;
    public static final ln4 CLASS;
    public static final ln4 ENUM_CLASS;
    public static final ln4 ENUM_ENTRY;
    public static final ln4 INTERFACE;
    public static final ln4 OBJECT;
    public static final /* synthetic */ ln4[] b;

    static {
        ln4 ln4Var = new ln4("CLASS", 0);
        CLASS = ln4Var;
        ln4 ln4Var2 = new ln4("INTERFACE", 1);
        INTERFACE = ln4Var2;
        ln4 ln4Var3 = new ln4("ENUM_CLASS", 2);
        ENUM_CLASS = ln4Var3;
        ln4 ln4Var4 = new ln4("ENUM_ENTRY", 3);
        ENUM_ENTRY = ln4Var4;
        ln4 ln4Var5 = new ln4("ANNOTATION_CLASS", 4);
        ANNOTATION_CLASS = ln4Var5;
        ln4 ln4Var6 = new ln4("OBJECT", 5);
        OBJECT = ln4Var6;
        b = new ln4[]{ln4Var, ln4Var2, ln4Var3, ln4Var4, ln4Var5, ln4Var6};
    }

    public static ln4 valueOf(String str) {
        return (ln4) Enum.valueOf(ln4.class, str);
    }

    public static ln4[] values() {
        return (ln4[]) b.clone();
    }

    public final boolean isSingleton() {
        return this == OBJECT || this == ENUM_ENTRY;
    }
}
