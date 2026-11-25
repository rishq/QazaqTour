package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class s310 {
    public static final s310 FLEXIBLE;
    public static final s310 NOT_NULL;
    public static final s310 NULLABLE;
    public static final /* synthetic */ s310[] b;

    static {
        s310 s310Var = new s310("NOT_NULL", 0);
        NOT_NULL = s310Var;
        s310 s310Var2 = new s310("NULLABLE", 1);
        NULLABLE = s310Var2;
        s310 s310Var3 = new s310("FLEXIBLE", 2);
        FLEXIBLE = s310Var3;
        b = new s310[]{s310Var, s310Var2, s310Var3};
    }

    public static s310 valueOf(String str) {
        return (s310) Enum.valueOf(s310.class, str);
    }

    public static s310[] values() {
        return (s310[]) b.clone();
    }
}
