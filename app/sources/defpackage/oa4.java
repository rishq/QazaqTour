package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class oa4 {
    public static final oa4 Elevated;
    public static final oa4 Ghost;
    public static final oa4 Outline;
    public static final /* synthetic */ oa4[] b;
    public static final /* synthetic */ yra c;

    static {
        oa4 oa4Var = new oa4("Ghost", 0);
        Ghost = oa4Var;
        oa4 oa4Var2 = new oa4("Outline", 1);
        Outline = oa4Var2;
        oa4 oa4Var3 = new oa4("Elevated", 2);
        Elevated = oa4Var3;
        oa4[] oa4VarArr = {oa4Var, oa4Var2, oa4Var3};
        b = oa4VarArr;
        c = new yra(oa4VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static oa4 valueOf(String str) {
        return (oa4) Enum.valueOf(oa4.class, str);
    }

    public static oa4[] values() {
        return (oa4[]) b.clone();
    }
}
