package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gi6 {
    public static final gi6 GridRow;
    public static final gi6 Header;
    public static final gi6 ListItem;
    public static final gi6 Loading;
    public static final gi6 Retry;
    public static final /* synthetic */ gi6[] b;
    public static final /* synthetic */ yra c;

    static {
        gi6 gi6Var = new gi6("Header", 0);
        Header = gi6Var;
        gi6 gi6Var2 = new gi6("ListItem", 1);
        ListItem = gi6Var2;
        gi6 gi6Var3 = new gi6("GridRow", 2);
        GridRow = gi6Var3;
        gi6 gi6Var4 = new gi6("Loading", 3);
        Loading = gi6Var4;
        gi6 gi6Var5 = new gi6("Retry", 4);
        Retry = gi6Var5;
        gi6[] gi6VarArr = {gi6Var, gi6Var2, gi6Var3, gi6Var4, gi6Var5};
        b = gi6VarArr;
        c = new yra(gi6VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static gi6 valueOf(String str) {
        return (gi6) Enum.valueOf(gi6.class, str);
    }

    public static gi6[] values() {
        return (gi6[]) b.clone();
    }
}
