package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dt4 {
    public static final dt4 Cancel;
    public static final dt4 Primary;
    public static final /* synthetic */ dt4[] b;
    public static final /* synthetic */ yra c;

    static {
        dt4 dt4Var = new dt4("Primary", 0);
        Primary = dt4Var;
        dt4 dt4Var2 = new dt4("Cancel", 1);
        Cancel = dt4Var2;
        dt4[] dt4VarArr = {dt4Var, dt4Var2};
        b = dt4VarArr;
        c = new yra(dt4VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static dt4 valueOf(String str) {
        return (dt4) Enum.valueOf(dt4.class, str);
    }

    public static dt4[] values() {
        return (dt4[]) b.clone();
    }
}
