package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class q03 {
    public static final q03 FadeIn;
    public static final q03 RevealBottomToTop;
    public static final /* synthetic */ q03[] b;
    public static final /* synthetic */ yra c;

    static {
        q03 q03Var = new q03("RevealBottomToTop", 0);
        RevealBottomToTop = q03Var;
        q03 q03Var2 = new q03("FadeIn", 1);
        FadeIn = q03Var2;
        q03[] q03VarArr = {q03Var, q03Var2};
        b = q03VarArr;
        c = new yra(q03VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static q03 valueOf(String str) {
        return (q03) Enum.valueOf(q03.class, str);
    }

    public static q03[] values() {
        return (q03[]) b.clone();
    }
}
