package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class em00 {
    public static final em00 Day;
    public static final em00 Month;
    public static final /* synthetic */ em00[] b;
    public static final /* synthetic */ yra c;

    static {
        em00 em00Var = new em00("Day", 0);
        Day = em00Var;
        em00 em00Var2 = new em00("Month", 1);
        Month = em00Var2;
        em00[] em00VarArr = {em00Var, em00Var2};
        b = em00VarArr;
        c = new yra(em00VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static em00 valueOf(String str) {
        return (em00) Enum.valueOf(em00.class, str);
    }

    public static em00[] values() {
        return (em00[]) b.clone();
    }
}
