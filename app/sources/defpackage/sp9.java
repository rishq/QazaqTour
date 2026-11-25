package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class sp9 {
    public static final sp9 No;
    public static final sp9 NotInitialized;
    public static final sp9 Yes;
    public static final /* synthetic */ sp9[] b;
    public static final /* synthetic */ yra c;

    static {
        sp9 sp9Var = new sp9("Yes", 0);
        Yes = sp9Var;
        sp9 sp9Var2 = new sp9("No", 1);
        No = sp9Var2;
        sp9 sp9Var3 = new sp9("NotInitialized", 2);
        NotInitialized = sp9Var3;
        sp9[] sp9VarArr = {sp9Var, sp9Var2, sp9Var3};
        b = sp9VarArr;
        c = new yra(sp9VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static sp9 valueOf(String str) {
        return (sp9) Enum.valueOf(sp9.class, str);
    }

    public static sp9[] values() {
        return (sp9[]) b.clone();
    }
}
