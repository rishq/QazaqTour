package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jq5 {
    public static final jq5 ALWAYS_OVERRIDE;
    public static final jq5 HIGH_PRIORITY_REQUIRED;
    public static final jq5 OPTIONAL;
    public static final jq5 REQUIRED;
    public static final /* synthetic */ jq5[] b;

    static {
        jq5 jq5Var = new jq5("ALWAYS_OVERRIDE", 0);
        ALWAYS_OVERRIDE = jq5Var;
        jq5 jq5Var2 = new jq5("HIGH_PRIORITY_REQUIRED", 1);
        HIGH_PRIORITY_REQUIRED = jq5Var2;
        jq5 jq5Var3 = new jq5("REQUIRED", 2);
        REQUIRED = jq5Var3;
        jq5 jq5Var4 = new jq5("OPTIONAL", 3);
        OPTIONAL = jq5Var4;
        b = new jq5[]{jq5Var, jq5Var2, jq5Var3, jq5Var4};
    }

    public static jq5 valueOf(String str) {
        return (jq5) Enum.valueOf(jq5.class, str);
    }

    public static jq5[] values() {
        return (jq5[]) b.clone();
    }
}
