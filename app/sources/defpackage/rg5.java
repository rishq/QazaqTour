package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rg5 {
    public static final rg5 AREA;
    public static final rg5 PARK;
    public static final /* synthetic */ rg5[] b;
    public static final /* synthetic */ yra c;

    static {
        rg5 rg5Var = new rg5("PARK", 0);
        PARK = rg5Var;
        rg5 rg5Var2 = new rg5("AREA", 1);
        AREA = rg5Var2;
        rg5[] rg5VarArr = {rg5Var, rg5Var2};
        b = rg5VarArr;
        c = new yra(rg5VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static rg5 valueOf(String str) {
        return (rg5) Enum.valueOf(rg5.class, str);
    }

    public static rg5[] values() {
        return (rg5[]) b.clone();
    }
}
