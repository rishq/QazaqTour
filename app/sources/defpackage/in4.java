package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class in4 {
    public static final in4 ALL_JSON_OBJECTS;
    public static final in4 NONE;
    public static final in4 POLYMORPHIC;
    public static final /* synthetic */ in4[] b;
    public static final /* synthetic */ yra c;

    static {
        in4 in4Var = new in4("NONE", 0);
        NONE = in4Var;
        in4 in4Var2 = new in4("ALL_JSON_OBJECTS", 1);
        ALL_JSON_OBJECTS = in4Var2;
        in4 in4Var3 = new in4("POLYMORPHIC", 2);
        POLYMORPHIC = in4Var3;
        in4[] in4VarArr = {in4Var, in4Var2, in4Var3};
        b = in4VarArr;
        c = new yra(in4VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static in4 valueOf(String str) {
        return (in4) Enum.valueOf(in4.class, str);
    }

    public static in4[] values() {
        return (in4[]) b.clone();
    }
}
