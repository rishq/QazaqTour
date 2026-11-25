package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class zm00 {
    public static final ym00 Companion;
    public static final zm00 REVIEWS;
    public static final zm00 WEATHER;
    public static final xvh b;
    public static final /* synthetic */ zm00[] c;
    public static final /* synthetic */ yra d;

    static {
        zm00 zm00Var = new zm00("REVIEWS", 0);
        REVIEWS = zm00Var;
        zm00 zm00Var2 = new zm00("WEATHER", 1);
        WEATHER = zm00Var2;
        zm00[] zm00VarArr = {zm00Var, zm00Var2};
        c = zm00VarArr;
        d = new yra(zm00VarArr);
        Companion = new ym00();
        b = myh.a(f2i.PUBLICATION, new wi00((byte) 5));
    }

    public static wra getEntries() {
        return d;
    }

    public static zm00 valueOf(String str) {
        return (zm00) Enum.valueOf(zm00.class, str);
    }

    public static zm00[] values() {
        return (zm00[]) c.clone();
    }
}
