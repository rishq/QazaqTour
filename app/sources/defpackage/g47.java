package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class g47 {
    public static final g47 Error;
    public static final g47 Loading;
    public static final g47 Precipitation;
    public static final g47 SnowDepth;
    public static final g47 Temperature;
    public static final /* synthetic */ g47[] b;
    public static final /* synthetic */ yra c;

    static {
        g47 g47Var = new g47("Precipitation", 0);
        Precipitation = g47Var;
        g47 g47Var2 = new g47("Temperature", 1);
        Temperature = g47Var2;
        g47 g47Var3 = new g47("SnowDepth", 2);
        SnowDepth = g47Var3;
        g47 g47Var4 = new g47("Loading", 3);
        Loading = g47Var4;
        g47 g47Var5 = new g47("Error", 4);
        Error = g47Var5;
        g47[] g47VarArr = {g47Var, g47Var2, g47Var3, g47Var4, g47Var5};
        b = g47VarArr;
        c = new yra(g47VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static g47 valueOf(String str) {
        return (g47) Enum.valueOf(g47.class, str);
    }

    public static g47[] values() {
        return (g47[]) b.clone();
    }
}
