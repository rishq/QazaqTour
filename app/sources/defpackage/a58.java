package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class a58 {
    public static final a58 Friday;
    public static final a58 Monday;
    public static final a58 Saturday;
    public static final a58 Sunday;
    public static final a58 Thursday;
    public static final a58 Tuesday;
    public static final a58 Wednesday;
    public static final /* synthetic */ a58[] b;
    public static final /* synthetic */ yra c;

    static {
        a58 a58Var = new a58("Monday", 0);
        Monday = a58Var;
        a58 a58Var2 = new a58("Tuesday", 1);
        Tuesday = a58Var2;
        a58 a58Var3 = new a58("Wednesday", 2);
        Wednesday = a58Var3;
        a58 a58Var4 = new a58("Thursday", 3);
        Thursday = a58Var4;
        a58 a58Var5 = new a58("Friday", 4);
        Friday = a58Var5;
        a58 a58Var6 = new a58("Saturday", 5);
        Saturday = a58Var6;
        a58 a58Var7 = new a58("Sunday", 6);
        Sunday = a58Var7;
        a58[] a58VarArr = {a58Var, a58Var2, a58Var3, a58Var4, a58Var5, a58Var6, a58Var7};
        b = a58VarArr;
        c = new yra(a58VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static a58 valueOf(String str) {
        return (a58) Enum.valueOf(a58.class, str);
    }

    public static a58[] values() {
        return (a58[]) b.clone();
    }
}
