package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class rk9 {
    public static final /* synthetic */ rk9[] b;
    public static final rk9 limitedQuirks;
    public static final rk9 noQuirks;
    public static final rk9 quirks;

    static {
        rk9 rk9Var = new rk9("noQuirks", 0);
        noQuirks = rk9Var;
        rk9 rk9Var2 = new rk9("quirks", 1);
        quirks = rk9Var2;
        rk9 rk9Var3 = new rk9("limitedQuirks", 2);
        limitedQuirks = rk9Var3;
        b = new rk9[]{rk9Var, rk9Var2, rk9Var3};
    }

    public static rk9 valueOf(String str) {
        return (rk9) Enum.valueOf(rk9.class, str);
    }

    public static rk9[] values() {
        return (rk9[]) b.clone();
    }
}
