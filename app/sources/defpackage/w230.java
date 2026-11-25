package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class w230 {
    public static final w230 FirstQuarter;
    public static final w230 FullMoon;
    public static final w230 LastQuarter;
    public static final w230 NewMoon;
    public static final w230 WaningCrescent;
    public static final w230 WaningGibbous;
    public static final w230 WaxingCrescent;
    public static final w230 WaxingGibbous;
    public static final /* synthetic */ w230[] b;
    public static final /* synthetic */ yra c;

    static {
        w230 w230Var = new w230("NewMoon", 0);
        NewMoon = w230Var;
        w230 w230Var2 = new w230("WaxingCrescent", 1);
        WaxingCrescent = w230Var2;
        w230 w230Var3 = new w230("FirstQuarter", 2);
        FirstQuarter = w230Var3;
        w230 w230Var4 = new w230("WaxingGibbous", 3);
        WaxingGibbous = w230Var4;
        w230 w230Var5 = new w230("FullMoon", 4);
        FullMoon = w230Var5;
        w230 w230Var6 = new w230("WaningGibbous", 5);
        WaningGibbous = w230Var6;
        w230 w230Var7 = new w230("LastQuarter", 6);
        LastQuarter = w230Var7;
        w230 w230Var8 = new w230("WaningCrescent", 7);
        WaningCrescent = w230Var8;
        w230[] w230VarArr = {w230Var, w230Var2, w230Var3, w230Var4, w230Var5, w230Var6, w230Var7, w230Var8};
        b = w230VarArr;
        c = new yra(w230VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static w230 valueOf(String str) {
        return (w230) Enum.valueOf(w230.class, str);
    }

    public static w230[] values() {
        return (w230[]) b.clone();
    }
}
