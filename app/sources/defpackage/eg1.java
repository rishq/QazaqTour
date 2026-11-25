package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class eg1 {
    public static final eg1 JAVA;
    public static final eg1 KOTLIN;
    public static final /* synthetic */ eg1[] b;

    static {
        eg1 eg1Var = new eg1("JAVA", 0);
        JAVA = eg1Var;
        eg1 eg1Var2 = new eg1("KOTLIN", 1);
        KOTLIN = eg1Var2;
        b = new eg1[]{eg1Var, eg1Var2};
    }

    public static eg1 valueOf(String str) {
        return (eg1) Enum.valueOf(eg1.class, str);
    }

    public static eg1[] values() {
        return (eg1[]) b.clone();
    }
}
