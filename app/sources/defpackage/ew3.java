package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ew3 {
    public static final ew3 DECLARATION;
    public static final ew3 DELEGATION;
    public static final ew3 FAKE_OVERRIDE;
    public static final ew3 SYNTHESIZED;
    public static final /* synthetic */ ew3[] b;

    static {
        ew3 ew3Var = new ew3("DECLARATION", 0);
        DECLARATION = ew3Var;
        ew3 ew3Var2 = new ew3("FAKE_OVERRIDE", 1);
        FAKE_OVERRIDE = ew3Var2;
        ew3 ew3Var3 = new ew3("DELEGATION", 2);
        DELEGATION = ew3Var3;
        ew3 ew3Var4 = new ew3("SYNTHESIZED", 3);
        SYNTHESIZED = ew3Var4;
        b = new ew3[]{ew3Var, ew3Var2, ew3Var3, ew3Var4};
    }

    public static ew3 valueOf(String str) {
        return (ew3) Enum.valueOf(ew3.class, str);
    }

    public static ew3[] values() {
        return (ew3[]) b.clone();
    }

    public boolean isReal() {
        return this != FAKE_OVERRIDE;
    }
}
