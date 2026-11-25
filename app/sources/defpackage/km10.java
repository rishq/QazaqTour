package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class km10 {
    public static final km10 Compact;
    public static final km10 Standard;
    public static final /* synthetic */ km10[] b;
    public static final /* synthetic */ yra c;

    static {
        km10 km10Var = new km10("Compact", 0);
        Compact = km10Var;
        km10 km10Var2 = new km10("Standard", 1);
        Standard = km10Var2;
        km10[] km10VarArr = {km10Var, km10Var2};
        b = km10VarArr;
        c = new yra(km10VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static km10 valueOf(String str) {
        return (km10) Enum.valueOf(km10.class, str);
    }

    public static km10[] values() {
        return (km10[]) b.clone();
    }
}
