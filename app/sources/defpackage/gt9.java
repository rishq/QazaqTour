package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class gt9 {
    public static final gt9 Closed;
    public static final gt9 Open;
    public static final /* synthetic */ gt9[] b;
    public static final /* synthetic */ yra c;

    static {
        gt9 gt9Var = new gt9("Closed", 0);
        Closed = gt9Var;
        gt9 gt9Var2 = new gt9("Open", 1);
        Open = gt9Var2;
        gt9[] gt9VarArr = {gt9Var, gt9Var2};
        b = gt9VarArr;
        c = new yra(gt9VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static gt9 valueOf(String str) {
        return (gt9) Enum.valueOf(gt9.class, str);
    }

    public static gt9[] values() {
        return (gt9[]) b.clone();
    }
}
