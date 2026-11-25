package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ji20 {
    public static final ji20 Guide;
    public static final ji20 Map;
    public static final ji20 Review;
    public static final /* synthetic */ ji20[] b;
    public static final /* synthetic */ yra c;

    static {
        ji20 ji20Var = new ji20("Guide", 0);
        Guide = ji20Var;
        ji20 ji20Var2 = new ji20("Map", 1);
        Map = ji20Var2;
        ji20 ji20Var3 = new ji20("Review", 2);
        Review = ji20Var3;
        ji20[] ji20VarArr = {ji20Var, ji20Var2, ji20Var3};
        b = ji20VarArr;
        c = new yra(ji20VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static ji20 valueOf(String str) {
        return (ji20) Enum.valueOf(ji20.class, str);
    }

    public static ji20[] values() {
        return (ji20[]) b.clone();
    }
}
