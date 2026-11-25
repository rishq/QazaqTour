package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ux5 {
    public static final ux5 FINISHED;
    public static final ux5 LOADING;
    public static final /* synthetic */ ux5[] b;
    public static final /* synthetic */ yra c;

    static {
        ux5 ux5Var = new ux5("LOADING", 0);
        LOADING = ux5Var;
        ux5 ux5Var2 = new ux5("FINISHED", 1);
        FINISHED = ux5Var2;
        ux5[] ux5VarArr = {ux5Var, ux5Var2};
        b = ux5VarArr;
        c = new yra(ux5VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static ux5 valueOf(String str) {
        return (ux5) Enum.valueOf(ux5.class, str);
    }

    public static ux5[] values() {
        return (ux5[]) b.clone();
    }
}
