package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class rq4 {
    public static final rq4 Completed;
    public static final rq4 Started;
    public static final /* synthetic */ rq4[] b;
    public static final /* synthetic */ yra c;

    static {
        rq4 rq4Var = new rq4("Started", 0);
        Started = rq4Var;
        rq4 rq4Var2 = new rq4("Completed", 1);
        Completed = rq4Var2;
        rq4[] rq4VarArr = {rq4Var, rq4Var2};
        b = rq4VarArr;
        c = new yra(rq4VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static rq4 valueOf(String str) {
        return (rq4) Enum.valueOf(rq4.class, str);
    }

    public static rq4[] values() {
        return (rq4[]) b.clone();
    }
}
