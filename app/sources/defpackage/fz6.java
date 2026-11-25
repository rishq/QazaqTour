package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fz6 {
    public static final fz6 COLLAPSED;
    public static final fz6 CROSSED;
    public static final fz6 NOT_CROSSED;
    public static final /* synthetic */ fz6[] b;
    public static final /* synthetic */ yra c;

    static {
        fz6 fz6Var = new fz6("CROSSED", 0);
        CROSSED = fz6Var;
        fz6 fz6Var2 = new fz6("NOT_CROSSED", 1);
        NOT_CROSSED = fz6Var2;
        fz6 fz6Var3 = new fz6("COLLAPSED", 2);
        COLLAPSED = fz6Var3;
        fz6[] fz6VarArr = {fz6Var, fz6Var2, fz6Var3};
        b = fz6VarArr;
        c = new yra(fz6VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static fz6 valueOf(String str) {
        return (fz6) Enum.valueOf(fz6.class, str);
    }

    public static fz6[] values() {
        return (fz6[]) b.clone();
    }
}
