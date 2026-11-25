package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class pi3 {
    public static final oi3 Companion;
    public static final pi3 Expanded;
    public static final pi3 HalfExpanded;
    public static final pi3 Hidden;
    public static final /* synthetic */ pi3[] b;
    public static final /* synthetic */ yra c;

    static {
        pi3 pi3Var = new pi3("Hidden", 0);
        Hidden = pi3Var;
        pi3 pi3Var2 = new pi3("Expanded", 1);
        Expanded = pi3Var2;
        pi3 pi3Var3 = new pi3("HalfExpanded", 2);
        HalfExpanded = pi3Var3;
        pi3[] pi3VarArr = {pi3Var, pi3Var2, pi3Var3};
        b = pi3VarArr;
        c = new yra(pi3VarArr);
        Companion = new oi3();
    }

    public static wra getEntries() {
        return c;
    }

    public static pi3 valueOf(String str) {
        return (pi3) Enum.valueOf(pi3.class, str);
    }

    public static pi3[] values() {
        return (pi3[]) b.clone();
    }
}
