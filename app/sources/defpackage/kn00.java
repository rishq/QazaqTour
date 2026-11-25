package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class kn00 {
    public static final kn00 Friday;
    public static final kn00 Monday;
    public static final kn00 Saturday;
    public static final kn00 Sunday;
    public static final kn00 Thursday;
    public static final kn00 Tuesday;
    public static final kn00 Wednesday;
    public static final /* synthetic */ kn00[] b;
    public static final /* synthetic */ yra c;

    static {
        kn00 kn00Var = new kn00("Monday", 0);
        Monday = kn00Var;
        kn00 kn00Var2 = new kn00("Tuesday", 1);
        Tuesday = kn00Var2;
        kn00 kn00Var3 = new kn00("Wednesday", 2);
        Wednesday = kn00Var3;
        kn00 kn00Var4 = new kn00("Thursday", 3);
        Thursday = kn00Var4;
        kn00 kn00Var5 = new kn00("Friday", 4);
        Friday = kn00Var5;
        kn00 kn00Var6 = new kn00("Saturday", 5);
        Saturday = kn00Var6;
        kn00 kn00Var7 = new kn00("Sunday", 6);
        Sunday = kn00Var7;
        kn00[] kn00VarArr = {kn00Var, kn00Var2, kn00Var3, kn00Var4, kn00Var5, kn00Var6, kn00Var7};
        b = kn00VarArr;
        c = new yra(kn00VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static kn00 valueOf(String str) {
        return (kn00) Enum.valueOf(kn00.class, str);
    }

    public static kn00[] values() {
        return (kn00[]) b.clone();
    }
}
