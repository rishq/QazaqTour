package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class l48 {
    public static final l48 Friday;
    public static final l48 Monday;
    public static final l48 Saturday;
    public static final l48 Sunday;
    public static final l48 Thursday;
    public static final l48 Tuesday;
    public static final l48 Wednesday;
    public static final /* synthetic */ l48[] b;
    public static final /* synthetic */ yra c;

    static {
        l48 l48Var = new l48("Monday", 0);
        Monday = l48Var;
        l48 l48Var2 = new l48("Tuesday", 1);
        Tuesday = l48Var2;
        l48 l48Var3 = new l48("Wednesday", 2);
        Wednesday = l48Var3;
        l48 l48Var4 = new l48("Thursday", 3);
        Thursday = l48Var4;
        l48 l48Var5 = new l48("Friday", 4);
        Friday = l48Var5;
        l48 l48Var6 = new l48("Saturday", 5);
        Saturday = l48Var6;
        l48 l48Var7 = new l48("Sunday", 6);
        Sunday = l48Var7;
        l48[] l48VarArr = {l48Var, l48Var2, l48Var3, l48Var4, l48Var5, l48Var6, l48Var7};
        b = l48VarArr;
        c = new yra(l48VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static l48 valueOf(String str) {
        return (l48) Enum.valueOf(l48.class, str);
    }

    public static l48[] values() {
        return (l48[]) b.clone();
    }
}
