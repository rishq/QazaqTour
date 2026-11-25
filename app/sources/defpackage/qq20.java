package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class qq20 {
    public static final qq20 CueSheet;
    public static final qq20 Map;
    public static final /* synthetic */ qq20[] b;
    public static final /* synthetic */ yra c;

    static {
        qq20 qq20Var = new qq20("CueSheet", 0);
        CueSheet = qq20Var;
        qq20 qq20Var2 = new qq20("Map", 1);
        Map = qq20Var2;
        qq20[] qq20VarArr = {qq20Var, qq20Var2};
        b = qq20VarArr;
        c = new yra(qq20VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static qq20 valueOf(String str) {
        return (qq20) Enum.valueOf(qq20.class, str);
    }

    public static qq20[] values() {
        return (qq20[]) b.clone();
    }
}
