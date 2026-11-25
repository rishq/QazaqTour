package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class c49 {
    public static final c49 ERROR;
    public static final c49 HIDDEN;
    public static final c49 WARNING;
    public static final /* synthetic */ c49[] b;

    static {
        c49 c49Var = new c49("WARNING", 0);
        WARNING = c49Var;
        c49 c49Var2 = new c49("ERROR", 1);
        ERROR = c49Var2;
        c49 c49Var3 = new c49("HIDDEN", 2);
        HIDDEN = c49Var3;
        b = new c49[]{c49Var, c49Var2, c49Var3};
    }

    public static c49 valueOf(String str) {
        return (c49) Enum.valueOf(c49.class, str);
    }

    public static c49[] values() {
        return (c49[]) b.clone();
    }
}
