package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class nc00 {
    public static final nc00 BelowFoldRouteCard;
    public static final nc00 FloatingCtaFooter;
    public static final nc00 Inset;
    public static final nc00 Unknown;
    public static final /* synthetic */ nc00[] b;
    public static final /* synthetic */ yra c;

    static {
        nc00 nc00Var = new nc00("Unknown", 0);
        Unknown = nc00Var;
        nc00 nc00Var2 = new nc00("BelowFoldRouteCard", 1);
        BelowFoldRouteCard = nc00Var2;
        nc00 nc00Var3 = new nc00("FloatingCtaFooter", 2);
        FloatingCtaFooter = nc00Var3;
        nc00 nc00Var4 = new nc00("Inset", 3);
        Inset = nc00Var4;
        nc00[] nc00VarArr = {nc00Var, nc00Var2, nc00Var3, nc00Var4};
        b = nc00VarArr;
        c = new yra(nc00VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static nc00 valueOf(String str) {
        return (nc00) Enum.valueOf(nc00.class, str);
    }

    public static nc00[] values() {
        return (nc00[]) b.clone();
    }

    public final uw0 toAnalyticsEnum() {
        int i = mc00.a[ordinal()];
        if (i == 1) {
            return uw0.Unknown;
        }
        if (i == 2) {
            return uw0.BelowFoldRouteCard;
        }
        if (i == 3) {
            return uw0.FloatingCtaFooter;
        }
        if (i == 4) {
            return uw0.Inset;
        }
        k530.a();
        return null;
    }
}
