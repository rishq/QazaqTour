package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class u44 {
    public static final u44 CLOSED;
    public static final u44 CLOSING;
    public static final u44 OPEN;
    public static final u44 OPENING;
    public static final u44 PENDING_OPEN;
    public static final /* synthetic */ u44[] b;

    static {
        u44 u44Var = new u44("PENDING_OPEN", 0);
        PENDING_OPEN = u44Var;
        u44 u44Var2 = new u44("OPENING", 1);
        OPENING = u44Var2;
        u44 u44Var3 = new u44("OPEN", 2);
        OPEN = u44Var3;
        u44 u44Var4 = new u44("CLOSING", 3);
        CLOSING = u44Var4;
        u44 u44Var5 = new u44("CLOSED", 4);
        CLOSED = u44Var5;
        b = new u44[]{u44Var, u44Var2, u44Var3, u44Var4, u44Var5};
    }

    public static u44 valueOf(String str) {
        return (u44) Enum.valueOf(u44.class, str);
    }

    public static u44[] values() {
        return (u44[]) b.clone();
    }
}
