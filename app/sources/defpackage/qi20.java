package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class qi20 {
    public static final qi20 OFF;
    public static final qi20 ON;
    public static final qi20 PREVIEW;
    public static final /* synthetic */ qi20[] b;
    public static final /* synthetic */ yra c;

    static {
        qi20 qi20Var = new qi20("OFF", 0);
        OFF = qi20Var;
        qi20 qi20Var2 = new qi20("ON", 1);
        ON = qi20Var2;
        qi20 qi20Var3 = new qi20("PREVIEW", 2);
        PREVIEW = qi20Var3;
        qi20[] qi20VarArr = {qi20Var, qi20Var2, qi20Var3};
        b = qi20VarArr;
        c = new yra(qi20VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static qi20 valueOf(String str) {
        return (qi20) Enum.valueOf(qi20.class, str);
    }

    public static qi20[] values() {
        return (qi20[]) b.clone();
    }
}
