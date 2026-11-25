package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class tn00 {
    public static final tn00 DEFERRED;
    public static final tn00 EXCLUSIVE;
    public static final tn00 IMMEDIATE;
    public static final /* synthetic */ tn00[] b;
    public static final /* synthetic */ yra c;

    static {
        tn00 tn00Var = new tn00("DEFERRED", 0);
        DEFERRED = tn00Var;
        tn00 tn00Var2 = new tn00("IMMEDIATE", 1);
        IMMEDIATE = tn00Var2;
        tn00 tn00Var3 = new tn00("EXCLUSIVE", 2);
        EXCLUSIVE = tn00Var3;
        tn00[] tn00VarArr = {tn00Var, tn00Var2, tn00Var3};
        b = tn00VarArr;
        c = new yra(tn00VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static tn00 valueOf(String str) {
        return (tn00) Enum.valueOf(tn00.class, str);
    }

    public static tn00[] values() {
        return (tn00[]) b.clone();
    }
}
