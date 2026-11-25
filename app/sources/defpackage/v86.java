package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class v86 {
    public static final v86 FIXED;
    public static final v86 MATCH_CONSTRAINT;
    public static final v86 MATCH_PARENT;
    public static final v86 WRAP_CONTENT;
    public static final /* synthetic */ v86[] b;

    static {
        v86 v86Var = new v86("FIXED", 0);
        FIXED = v86Var;
        v86 v86Var2 = new v86("WRAP_CONTENT", 1);
        WRAP_CONTENT = v86Var2;
        v86 v86Var3 = new v86("MATCH_CONSTRAINT", 2);
        MATCH_CONSTRAINT = v86Var3;
        v86 v86Var4 = new v86("MATCH_PARENT", 3);
        MATCH_PARENT = v86Var4;
        b = new v86[]{v86Var, v86Var2, v86Var3, v86Var4};
    }

    public static v86 valueOf(String str) {
        return (v86) Enum.valueOf(v86.class, str);
    }

    public static v86[] values() {
        return (v86[]) b.clone();
    }
}
