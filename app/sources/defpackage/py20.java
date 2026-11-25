package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class py20 {
    public static final py20 DayClear;
    public static final py20 DayRainy;
    public static final py20 NightClear;
    public static final py20 NightRainy;
    public static final /* synthetic */ py20[] b;
    public static final /* synthetic */ yra c;

    static {
        py20 py20Var = new py20("NightClear", 0);
        NightClear = py20Var;
        py20 py20Var2 = new py20("DayClear", 1);
        DayClear = py20Var2;
        py20 py20Var3 = new py20("DayRainy", 2);
        DayRainy = py20Var3;
        py20 py20Var4 = new py20("NightRainy", 3);
        NightRainy = py20Var4;
        py20[] py20VarArr = {py20Var, py20Var2, py20Var3, py20Var4};
        b = py20VarArr;
        c = new yra(py20VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static py20 valueOf(String str) {
        return (py20) Enum.valueOf(py20.class, str);
    }

    public static py20[] values() {
        return (py20[]) b.clone();
    }
}
