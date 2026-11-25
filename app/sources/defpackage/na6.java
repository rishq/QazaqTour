package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class na6 {
    public static final na6 VIEW_APPEAR;
    public static final na6 VIEW_DISAPPEAR;
    public static final /* synthetic */ na6[] b;
    public static final /* synthetic */ yra c;

    static {
        na6 na6Var = new na6("VIEW_APPEAR", 0);
        VIEW_APPEAR = na6Var;
        na6 na6Var2 = new na6("VIEW_DISAPPEAR", 1);
        VIEW_DISAPPEAR = na6Var2;
        na6[] na6VarArr = {na6Var, na6Var2};
        b = na6VarArr;
        c = new yra(na6VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static na6 valueOf(String str) {
        return (na6) Enum.valueOf(na6.class, str);
    }

    public static na6[] values() {
        return (na6[]) b.clone();
    }
}
