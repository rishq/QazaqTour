package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class u50 {
    public static final u50 OnlyUS;
    public static final u50 Unspecified;
    public static final /* synthetic */ u50[] b;
    public static final /* synthetic */ yra c;

    static {
        u50 u50Var = new u50("OnlyUS", 0);
        OnlyUS = u50Var;
        u50 u50Var2 = new u50("Unspecified", 1);
        Unspecified = u50Var2;
        u50[] u50VarArr = {u50Var, u50Var2};
        b = u50VarArr;
        c = new yra(u50VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static u50 valueOf(String str) {
        return (u50) Enum.valueOf(u50.class, str);
    }

    public static u50[] values() {
        return (u50[]) b.clone();
    }
}
