package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class nn00 {
    public static final nn00 DayClear;
    public static final nn00 DayRainy;
    public static final nn00 NightClear;
    public static final nn00 NightRainy;
    public static final /* synthetic */ nn00[] b;
    public static final /* synthetic */ yra c;

    static {
        nn00 nn00Var = new nn00("NightClear", 0);
        NightClear = nn00Var;
        nn00 nn00Var2 = new nn00("DayClear", 1);
        DayClear = nn00Var2;
        nn00 nn00Var3 = new nn00("DayRainy", 2);
        DayRainy = nn00Var3;
        nn00 nn00Var4 = new nn00("NightRainy", 3);
        NightRainy = nn00Var4;
        nn00[] nn00VarArr = {nn00Var, nn00Var2, nn00Var3, nn00Var4};
        b = nn00VarArr;
        c = new yra(nn00VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static nn00 valueOf(String str) {
        return (nn00) Enum.valueOf(nn00.class, str);
    }

    public static nn00[] values() {
        return (nn00[]) b.clone();
    }
}
