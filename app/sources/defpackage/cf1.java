package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class cf1 {
    public static final cf1 FUNCTION;
    public static final cf1 PROPERTY;
    public static final cf1 PROPERTY_GETTER;
    public static final cf1 PROPERTY_SETTER;
    public static final /* synthetic */ cf1[] b;

    static {
        cf1 cf1Var = new cf1("FUNCTION", 0);
        FUNCTION = cf1Var;
        cf1 cf1Var2 = new cf1("PROPERTY", 1);
        PROPERTY = cf1Var2;
        cf1 cf1Var3 = new cf1("PROPERTY_GETTER", 2);
        PROPERTY_GETTER = cf1Var3;
        cf1 cf1Var4 = new cf1("PROPERTY_SETTER", 3);
        PROPERTY_SETTER = cf1Var4;
        b = new cf1[]{cf1Var, cf1Var2, cf1Var3, cf1Var4};
    }

    public static cf1 valueOf(String str) {
        return (cf1) Enum.valueOf(cf1.class, str);
    }

    public static cf1[] values() {
        return (cf1[]) b.clone();
    }
}
