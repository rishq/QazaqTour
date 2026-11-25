package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mx2 {
    public static final mx2 MULTI;
    public static final mx2 SINGLE;
    public static final /* synthetic */ mx2[] b;
    public static final /* synthetic */ yra c;

    static {
        mx2 mx2Var = new mx2("SINGLE", 0);
        SINGLE = mx2Var;
        mx2 mx2Var2 = new mx2("MULTI", 1);
        MULTI = mx2Var2;
        mx2[] mx2VarArr = {mx2Var, mx2Var2};
        b = mx2VarArr;
        c = new yra(mx2VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static mx2 valueOf(String str) {
        return (mx2) Enum.valueOf(mx2.class, str);
    }

    public static mx2[] values() {
        return (mx2[]) b.clone();
    }
}
