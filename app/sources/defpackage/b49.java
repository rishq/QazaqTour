package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class b49 {
    public static final b49 ERROR;
    public static final b49 HIDDEN;
    public static final b49 WARNING;
    public static final /* synthetic */ b49[] b;
    public static final /* synthetic */ yra c;

    static {
        b49 b49Var = new b49("WARNING", 0);
        WARNING = b49Var;
        b49 b49Var2 = new b49("ERROR", 1);
        ERROR = b49Var2;
        b49 b49Var3 = new b49("HIDDEN", 2);
        HIDDEN = b49Var3;
        b49[] b49VarArr = {b49Var, b49Var2, b49Var3};
        b = b49VarArr;
        c = new yra(b49VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static b49 valueOf(String str) {
        return (b49) Enum.valueOf(b49.class, str);
    }

    public static b49[] values() {
        return (b49[]) b.clone();
    }
}
