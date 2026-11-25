package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class r20 {
    public static final r20 Discount;
    public static final r20 FreeTrial;
    public static final r20 Standard;
    public static final /* synthetic */ r20[] b;
    public static final /* synthetic */ yra c;

    static {
        r20 r20Var = new r20("Standard", 0);
        Standard = r20Var;
        r20 r20Var2 = new r20("FreeTrial", 1);
        FreeTrial = r20Var2;
        r20 r20Var3 = new r20("Discount", 2);
        Discount = r20Var3;
        r20[] r20VarArr = {r20Var, r20Var2, r20Var3};
        b = r20VarArr;
        c = new yra(r20VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static r20 valueOf(String str) {
        return (r20) Enum.valueOf(r20.class, str);
    }

    public static r20[] values() {
        return (r20[]) b.clone();
    }
}
