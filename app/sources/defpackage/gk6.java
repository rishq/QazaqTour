package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gk6 {
    public static final gk6 Final;
    public static final gk6 TrailingIconColumn;
    public static final gk6 TrailingTextColumn;
    public static final /* synthetic */ gk6[] b;
    public static final /* synthetic */ yra c;

    static {
        gk6 gk6Var = new gk6("TrailingTextColumn", 0);
        TrailingTextColumn = gk6Var;
        gk6 gk6Var2 = new gk6("TrailingIconColumn", 1);
        TrailingIconColumn = gk6Var2;
        gk6 gk6Var3 = new gk6("Final", 2);
        Final = gk6Var3;
        gk6[] gk6VarArr = {gk6Var, gk6Var2, gk6Var3};
        b = gk6VarArr;
        c = new yra(gk6VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static gk6 valueOf(String str) {
        return (gk6) Enum.valueOf(gk6.class, str);
    }

    public static gk6[] values() {
        return (gk6[]) b.clone();
    }
}
