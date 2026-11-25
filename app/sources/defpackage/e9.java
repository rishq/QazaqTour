package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class e9 {
    public static final e9 COMPLETED;
    public static final e9 REQUIRES_REFRESH;
    public static final e9 UNBLOCKED;
    public static final /* synthetic */ e9[] b;
    public static final /* synthetic */ yra c;

    static {
        e9 e9Var = new e9("UNBLOCKED", 0);
        UNBLOCKED = e9Var;
        e9 e9Var2 = new e9("COMPLETED", 1);
        COMPLETED = e9Var2;
        e9 e9Var3 = new e9("REQUIRES_REFRESH", 2);
        REQUIRES_REFRESH = e9Var3;
        e9[] e9VarArr = {e9Var, e9Var2, e9Var3};
        b = e9VarArr;
        c = new yra(e9VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static e9 valueOf(String str) {
        return (e9) Enum.valueOf(e9.class, str);
    }

    public static e9[] values() {
        return (e9[]) b.clone();
    }
}
