package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fu6 {
    public static final fu6 Description;
    public static final fu6 ListName;
    public static final fu6 None;
    public static final /* synthetic */ fu6[] b;
    public static final /* synthetic */ yra c;

    static {
        fu6 fu6Var = new fu6("ListName", 0);
        ListName = fu6Var;
        fu6 fu6Var2 = new fu6("Description", 1);
        Description = fu6Var2;
        fu6 fu6Var3 = new fu6("None", 2);
        None = fu6Var3;
        fu6[] fu6VarArr = {fu6Var, fu6Var2, fu6Var3};
        b = fu6VarArr;
        c = new yra(fu6VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static fu6 valueOf(String str) {
        return (fu6) Enum.valueOf(fu6.class, str);
    }

    public static fu6[] values() {
        return (fu6[]) b.clone();
    }
}
