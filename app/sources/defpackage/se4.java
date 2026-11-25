package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class se4 {
    public static final se4 Active;
    public static final re4 Companion;
    public static final se4 Ended;
    public static final se4 Upcoming;
    public static final xvh b;
    public static final /* synthetic */ se4[] c;
    public static final /* synthetic */ yra d;

    static {
        se4 se4Var = new se4("Upcoming", 0);
        Upcoming = se4Var;
        se4 se4Var2 = new se4("Active", 1);
        Active = se4Var2;
        se4 se4Var3 = new se4("Ended", 2);
        Ended = se4Var3;
        se4[] se4VarArr = {se4Var, se4Var2, se4Var3};
        c = se4VarArr;
        d = new yra(se4VarArr);
        Companion = new re4();
        b = myh.a(f2i.PUBLICATION, new au1((byte) 29));
    }

    public static wra getEntries() {
        return d;
    }

    public static se4 valueOf(String str) {
        return (se4) Enum.valueOf(se4.class, str);
    }

    public static se4[] values() {
        return (se4[]) c.clone();
    }
}
