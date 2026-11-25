package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class d39 {
    public static final d39 ERROR;
    public static final d39 INFO;
    public static final /* synthetic */ d39[] b;
    public static final /* synthetic */ yra c;

    static {
        d39 d39Var = new d39("INFO", 0);
        INFO = d39Var;
        d39 d39Var2 = new d39("ERROR", 1);
        ERROR = d39Var2;
        d39[] d39VarArr = {d39Var, d39Var2};
        b = d39VarArr;
        c = new yra(d39VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static d39 valueOf(String str) {
        return (d39) Enum.valueOf(d39.class, str);
    }

    public static d39[] values() {
        return (d39[]) b.clone();
    }
}
