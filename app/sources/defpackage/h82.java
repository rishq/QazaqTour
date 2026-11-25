package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class h82 {
    public static final h82 AUTOMATIC;
    public static final h82 DISABLED;
    public static final h82 ENABLED;
    public static final /* synthetic */ h82[] b;

    static {
        h82 h82Var = new h82("AUTOMATIC", 0);
        AUTOMATIC = h82Var;
        h82 h82Var2 = new h82("ENABLED", 1);
        ENABLED = h82Var2;
        h82 h82Var3 = new h82("DISABLED", 2);
        DISABLED = h82Var3;
        b = new h82[]{h82Var, h82Var2, h82Var3};
    }

    public static h82 valueOf(String str) {
        return (h82) Enum.valueOf(h82.class, str);
    }

    public static h82[] values() {
        return (h82[]) b.clone();
    }
}
