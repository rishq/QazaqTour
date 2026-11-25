package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xy3 {
    public static final xy3 CLOSING;
    public static final xy3 CONFIGURED;
    public static final xy3 INITIALIZED;
    public static final xy3 OPENED;
    public static final xy3 OPENING;
    public static final xy3 OPENING_WITH_ERROR;
    public static final xy3 PENDING_OPEN;
    public static final xy3 RELEASED;
    public static final xy3 RELEASING;
    public static final xy3 REOPENING;
    public static final xy3 REOPENING_QUIRK;
    public static final /* synthetic */ xy3[] b;

    static {
        xy3 xy3Var = new xy3("RELEASED", 0);
        RELEASED = xy3Var;
        xy3 xy3Var2 = new xy3("RELEASING", 1);
        RELEASING = xy3Var2;
        xy3 xy3Var3 = new xy3("INITIALIZED", 2);
        INITIALIZED = xy3Var3;
        xy3 xy3Var4 = new xy3("PENDING_OPEN", 3);
        PENDING_OPEN = xy3Var4;
        xy3 xy3Var5 = new xy3("OPENING_WITH_ERROR", 4);
        OPENING_WITH_ERROR = xy3Var5;
        xy3 xy3Var6 = new xy3("CLOSING", 5);
        CLOSING = xy3Var6;
        xy3 xy3Var7 = new xy3("REOPENING_QUIRK", 6);
        REOPENING_QUIRK = xy3Var7;
        xy3 xy3Var8 = new xy3("REOPENING", 7);
        REOPENING = xy3Var8;
        xy3 xy3Var9 = new xy3("OPENING", 8);
        OPENING = xy3Var9;
        xy3 xy3Var10 = new xy3("OPENED", 9);
        OPENED = xy3Var10;
        xy3 xy3Var11 = new xy3("CONFIGURED", 10);
        CONFIGURED = xy3Var11;
        b = new xy3[]{xy3Var, xy3Var2, xy3Var3, xy3Var4, xy3Var5, xy3Var6, xy3Var7, xy3Var8, xy3Var9, xy3Var10, xy3Var11};
    }

    public static xy3 valueOf(String str) {
        return (xy3) Enum.valueOf(xy3.class, str);
    }

    public static xy3[] values() {
        return (xy3[]) b.clone();
    }
}
