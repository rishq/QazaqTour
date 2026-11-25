package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class au00 {
    public static final au00 History;
    public static final au00 Input;
    public static final au00 Result;
    public static final /* synthetic */ au00[] b;
    public static final /* synthetic */ yra c;

    static {
        au00 au00Var = new au00("Input", 0);
        Input = au00Var;
        au00 au00Var2 = new au00("History", 1);
        History = au00Var2;
        au00 au00Var3 = new au00("Result", 2);
        Result = au00Var3;
        au00[] au00VarArr = {au00Var, au00Var2, au00Var3};
        b = au00VarArr;
        c = new yra(au00VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static au00 valueOf(String str) {
        return (au00) Enum.valueOf(au00.class, str);
    }

    public static au00[] values() {
        return (au00[]) b.clone();
    }

    public final boolean getShowsHistoryButton() {
        return this != History;
    }
}
