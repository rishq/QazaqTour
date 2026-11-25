package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class sc00 {
    public static final sc00 Button;
    public static final sc00 StaticMap;
    public static final sc00 Unknown;
    public static final /* synthetic */ sc00[] b;
    public static final /* synthetic */ yra c;

    static {
        sc00 sc00Var = new sc00("Unknown", 0);
        Unknown = sc00Var;
        sc00 sc00Var2 = new sc00("Button", 1);
        Button = sc00Var2;
        sc00 sc00Var3 = new sc00("StaticMap", 2);
        StaticMap = sc00Var3;
        sc00[] sc00VarArr = {sc00Var, sc00Var2, sc00Var3};
        b = sc00VarArr;
        c = new yra(sc00VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static sc00 valueOf(String str) {
        return (sc00) Enum.valueOf(sc00.class, str);
    }

    public static sc00[] values() {
        return (sc00[]) b.clone();
    }

    public final yw0 toAnalyticsEnum() {
        int i = rc00.a[ordinal()];
        if (i == 1) {
            return yw0.Unknown;
        }
        if (i == 2) {
            return yw0.Button;
        }
        if (i == 3) {
            return yw0.StaticMap;
        }
        k530.a();
        return null;
    }
}
