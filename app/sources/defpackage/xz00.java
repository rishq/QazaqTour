package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class xz00 {
    public static final xz00 ALREADY_SELECTED;
    public static final xz00 CANCELLED;
    public static final xz00 REREGISTER;
    public static final xz00 SUCCESSFUL;
    public static final /* synthetic */ xz00[] b;
    public static final /* synthetic */ yra c;

    static {
        xz00 xz00Var = new xz00("SUCCESSFUL", 0);
        SUCCESSFUL = xz00Var;
        xz00 xz00Var2 = new xz00("REREGISTER", 1);
        REREGISTER = xz00Var2;
        xz00 xz00Var3 = new xz00("CANCELLED", 2);
        CANCELLED = xz00Var3;
        xz00 xz00Var4 = new xz00("ALREADY_SELECTED", 3);
        ALREADY_SELECTED = xz00Var4;
        xz00[] xz00VarArr = {xz00Var, xz00Var2, xz00Var3, xz00Var4};
        b = xz00VarArr;
        c = new yra(xz00VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static xz00 valueOf(String str) {
        return (xz00) Enum.valueOf(xz00.class, str);
    }

    public static xz00[] values() {
        return (xz00[]) b.clone();
    }
}
