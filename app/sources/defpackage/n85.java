package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class n85 {
    public static final n85 Connections;
    public static final n85 NotificationInbox;
    public static final /* synthetic */ n85[] b;
    public static final /* synthetic */ yra c;

    static {
        n85 n85Var = new n85("Connections", 0);
        Connections = n85Var;
        n85 n85Var2 = new n85("NotificationInbox", 1);
        NotificationInbox = n85Var2;
        n85[] n85VarArr = {n85Var, n85Var2};
        b = n85VarArr;
        c = new yra(n85VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static n85 valueOf(String str) {
        return (n85) Enum.valueOf(n85.class, str);
    }

    public static n85[] values() {
        return (n85[]) b.clone();
    }
}
