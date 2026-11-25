package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class da10 {
    public static final da10 High;
    public static final da10 Low;
    public static final da10 Medium;
    public static final /* synthetic */ da10[] b;
    public static final /* synthetic */ yra c;

    static {
        da10 da10Var = new da10("Low", 0);
        Low = da10Var;
        da10 da10Var2 = new da10("Medium", 1);
        Medium = da10Var2;
        da10 da10Var3 = new da10("High", 2);
        High = da10Var3;
        da10[] da10VarArr = {da10Var, da10Var2, da10Var3};
        b = da10VarArr;
        c = new yra(da10VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static da10 valueOf(String str) {
        return (da10) Enum.valueOf(da10.class, str);
    }

    public static da10[] values() {
        return (da10[]) b.clone();
    }
}
