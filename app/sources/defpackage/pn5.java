package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class pn5 {
    public static final pn5 Reviews;
    public static final pn5 Weather;
    public static final /* synthetic */ pn5[] b;
    public static final /* synthetic */ yra c;

    static {
        pn5 pn5Var = new pn5("Reviews", 0);
        Reviews = pn5Var;
        pn5 pn5Var2 = new pn5("Weather", 1);
        Weather = pn5Var2;
        pn5[] pn5VarArr = {pn5Var, pn5Var2};
        b = pn5VarArr;
        c = new yra(pn5VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static pn5 valueOf(String str) {
        return (pn5) Enum.valueOf(pn5.class, str);
    }

    public static pn5[] values() {
        return (pn5[]) b.clone();
    }
}
