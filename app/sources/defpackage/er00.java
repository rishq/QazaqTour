package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class er00 {
    public static final er00 CancelTraversal;
    public static final er00 ContinueTraversal;
    public static final er00 SkipSubtreeAndContinueTraversal;
    public static final /* synthetic */ er00[] b;
    public static final /* synthetic */ yra c;

    static {
        er00 er00Var = new er00("ContinueTraversal", 0);
        ContinueTraversal = er00Var;
        er00 er00Var2 = new er00("SkipSubtreeAndContinueTraversal", 1);
        SkipSubtreeAndContinueTraversal = er00Var2;
        er00 er00Var3 = new er00("CancelTraversal", 2);
        CancelTraversal = er00Var3;
        er00[] er00VarArr = {er00Var, er00Var2, er00Var3};
        b = er00VarArr;
        c = new yra(er00VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static er00 valueOf(String str) {
        return (er00) Enum.valueOf(er00.class, str);
    }

    public static er00[] values() {
        return (er00[]) b.clone();
    }
}
