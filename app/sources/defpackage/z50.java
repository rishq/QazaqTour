package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class z50 {
    public static final z50 Complete;
    public static final z50 CompleteAdequate;
    public static final z50 CompleteInadequate;
    public static final z50 Pending;
    public static final /* synthetic */ z50[] b;
    public static final /* synthetic */ yra c;

    static {
        z50 z50Var = new z50("Pending", 0);
        Pending = z50Var;
        z50 z50Var2 = new z50("CompleteAdequate", 1);
        CompleteAdequate = z50Var2;
        z50 z50Var3 = new z50("Complete", 2);
        Complete = z50Var3;
        z50 z50Var4 = new z50("CompleteInadequate", 3);
        CompleteInadequate = z50Var4;
        z50[] z50VarArr = {z50Var, z50Var2, z50Var3, z50Var4};
        b = z50VarArr;
        c = new yra(z50VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static z50 valueOf(String str) {
        return (z50) Enum.valueOf(z50.class, str);
    }

    public static z50[] values() {
        return (z50[]) b.clone();
    }
}
