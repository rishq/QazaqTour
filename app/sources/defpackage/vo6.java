package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class vo6 {
    public static final vo6 COROUTINE_SUSPENDED;
    public static final vo6 RESUMED;
    public static final vo6 UNDECIDED;
    public static final /* synthetic */ vo6[] b;
    public static final /* synthetic */ yra c;

    static {
        vo6 vo6Var = new vo6("COROUTINE_SUSPENDED", 0);
        COROUTINE_SUSPENDED = vo6Var;
        vo6 vo6Var2 = new vo6("UNDECIDED", 1);
        UNDECIDED = vo6Var2;
        vo6 vo6Var3 = new vo6("RESUMED", 2);
        RESUMED = vo6Var3;
        vo6[] vo6VarArr = {vo6Var, vo6Var2, vo6Var3};
        b = vo6VarArr;
        c = new yra(vo6VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static vo6 valueOf(String str) {
        return (vo6) Enum.valueOf(vo6.class, str);
    }

    public static vo6[] values() {
        return (vo6[]) b.clone();
    }
}
