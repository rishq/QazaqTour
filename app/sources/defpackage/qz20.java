package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qz20 {
    public static final qz20 FirstQuarter;
    public static final qz20 FullMoon;
    public static final qz20 LastQuarter;
    public static final qz20 NewMoon;
    public static final qz20 WaningCrescent;
    public static final qz20 WaningGibbous;
    public static final qz20 WaxingCrescent;
    public static final qz20 WaxingGibbous;
    public static final /* synthetic */ qz20[] b;
    public static final /* synthetic */ yra c;

    static {
        qz20 qz20Var = new qz20("NewMoon", 0);
        NewMoon = qz20Var;
        qz20 qz20Var2 = new qz20("WaxingCrescent", 1);
        WaxingCrescent = qz20Var2;
        qz20 qz20Var3 = new qz20("FirstQuarter", 2);
        FirstQuarter = qz20Var3;
        qz20 qz20Var4 = new qz20("WaxingGibbous", 3);
        WaxingGibbous = qz20Var4;
        qz20 qz20Var5 = new qz20("FullMoon", 4);
        FullMoon = qz20Var5;
        qz20 qz20Var6 = new qz20("WaningGibbous", 5);
        WaningGibbous = qz20Var6;
        qz20 qz20Var7 = new qz20("LastQuarter", 6);
        LastQuarter = qz20Var7;
        qz20 qz20Var8 = new qz20("WaningCrescent", 7);
        WaningCrescent = qz20Var8;
        qz20[] qz20VarArr = {qz20Var, qz20Var2, qz20Var3, qz20Var4, qz20Var5, qz20Var6, qz20Var7, qz20Var8};
        b = qz20VarArr;
        c = new yra(qz20VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static qz20 valueOf(String str) {
        return (qz20) Enum.valueOf(qz20.class, str);
    }

    public static qz20[] values() {
        return (qz20[]) b.clone();
    }
}
