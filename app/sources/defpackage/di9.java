package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class di9 {
    public static final di9 Default;
    public static final di9 DismissedToEnd;
    public static final di9 DismissedToStart;
    public static final /* synthetic */ di9[] b;
    public static final /* synthetic */ yra c;

    static {
        di9 di9Var = new di9("Default", 0);
        Default = di9Var;
        di9 di9Var2 = new di9("DismissedToEnd", 1);
        DismissedToEnd = di9Var2;
        di9 di9Var3 = new di9("DismissedToStart", 2);
        DismissedToStart = di9Var3;
        di9[] di9VarArr = {di9Var, di9Var2, di9Var3};
        b = di9VarArr;
        c = new yra(di9VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static di9 valueOf(String str) {
        return (di9) Enum.valueOf(di9.class, str);
    }

    public static di9[] values() {
        return (di9[]) b.clone();
    }
}
