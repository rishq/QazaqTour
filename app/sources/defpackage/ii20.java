package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ii20 {
    public static final ii20 All;
    public static final ii20 Off;
    public static final ii20 One;
    public static final /* synthetic */ ii20[] b;
    public static final /* synthetic */ yra c;

    static {
        ii20 ii20Var = new ii20("Off", 0);
        Off = ii20Var;
        ii20 ii20Var2 = new ii20("One", 1);
        One = ii20Var2;
        ii20 ii20Var3 = new ii20("All", 2);
        All = ii20Var3;
        ii20[] ii20VarArr = {ii20Var, ii20Var2, ii20Var3};
        b = ii20VarArr;
        c = new yra(ii20VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static ii20 valueOf(String str) {
        return (ii20) Enum.valueOf(ii20.class, str);
    }

    public static ii20[] values() {
        return (ii20[]) b.clone();
    }
}
