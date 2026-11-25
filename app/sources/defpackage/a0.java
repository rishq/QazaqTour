package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class a0 {
    public static final a0 AccuracyExcursion;
    public static final a0 DuplicateLocation;
    public static final a0 NoLocation;
    public static final a0 None;
    public static final a0 OldLocation;
    public static final a0 VendorFailed;
    public static final /* synthetic */ a0[] b;
    public static final /* synthetic */ yra c;

    static {
        a0 a0Var = new a0("None", 0);
        None = a0Var;
        a0 a0Var2 = new a0("NoLocation", 1);
        NoLocation = a0Var2;
        a0 a0Var3 = new a0("VendorFailed", 2);
        VendorFailed = a0Var3;
        a0 a0Var4 = new a0("OldLocation", 3);
        OldLocation = a0Var4;
        a0 a0Var5 = new a0("AccuracyExcursion", 4);
        AccuracyExcursion = a0Var5;
        a0 a0Var6 = new a0("DuplicateLocation", 5);
        DuplicateLocation = a0Var6;
        a0[] a0VarArr = {a0Var, a0Var2, a0Var3, a0Var4, a0Var5, a0Var6};
        b = a0VarArr;
        c = new yra(a0VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static a0 valueOf(String str) {
        return (a0) Enum.valueOf(a0.class, str);
    }

    public static a0[] values() {
        return (a0[]) b.clone();
    }
}
