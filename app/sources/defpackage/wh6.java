package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wh6 {
    public static final uh6 Companion;
    public static final wh6 OTHER;
    public static final wh6 PRIVATE;
    public static final wh6 PUBLIC;
    public static final /* synthetic */ wh6[] b;
    public static final /* synthetic */ yra c;

    static {
        wh6 wh6Var = new wh6("PRIVATE", 0);
        PRIVATE = wh6Var;
        wh6 wh6Var2 = new wh6("PUBLIC", 1);
        PUBLIC = wh6Var2;
        wh6 wh6Var3 = new wh6("OTHER", 2);
        OTHER = wh6Var3;
        wh6[] wh6VarArr = {wh6Var, wh6Var2, wh6Var3};
        b = wh6VarArr;
        c = new yra(wh6VarArr);
        Companion = new uh6();
    }

    public static wra getEntries() {
        return c;
    }

    public static wh6 valueOf(String str) {
        return (wh6) Enum.valueOf(wh6.class, str);
    }

    public static wh6[] values() {
        return (wh6[]) b.clone();
    }
}
