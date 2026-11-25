package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xh00 {
    public static final xh00 RecentlyViewed;
    public static final xh00 Recommended;
    public static final xh00 Unknown;
    public static final /* synthetic */ xh00[] b;
    public static final /* synthetic */ yra c;

    static {
        xh00 xh00Var = new xh00("RecentlyViewed", 0);
        RecentlyViewed = xh00Var;
        xh00 xh00Var2 = new xh00("Recommended", 1);
        Recommended = xh00Var2;
        xh00 xh00Var3 = new xh00("Unknown", 2);
        Unknown = xh00Var3;
        xh00[] xh00VarArr = {xh00Var, xh00Var2, xh00Var3};
        b = xh00VarArr;
        c = new yra(xh00VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static xh00 valueOf(String str) {
        return (xh00) Enum.valueOf(xh00.class, str);
    }

    public static xh00[] values() {
        return (xh00[]) b.clone();
    }
}
