package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mx10 {
    public static final mx10 Backward;
    public static final mx10 Forward;
    public static final /* synthetic */ mx10[] b;
    public static final /* synthetic */ yra c;

    static {
        mx10 mx10Var = new mx10("Forward", 0);
        Forward = mx10Var;
        mx10 mx10Var2 = new mx10("Backward", 1);
        Backward = mx10Var2;
        mx10[] mx10VarArr = {mx10Var, mx10Var2};
        b = mx10VarArr;
        c = new yra(mx10VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static mx10 valueOf(String str) {
        return (mx10) Enum.valueOf(mx10.class, str);
    }

    public static mx10[] values() {
        return (mx10[]) b.clone();
    }
}
