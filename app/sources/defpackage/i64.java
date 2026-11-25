package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class i64 {
    public static final i64 MissingRequiredTokens;
    public static final i64 WroteTokensSuccessfully;
    public static final /* synthetic */ i64[] b;
    public static final /* synthetic */ yra c;

    static {
        i64 i64Var = new i64("WroteTokensSuccessfully", 0);
        WroteTokensSuccessfully = i64Var;
        i64 i64Var2 = new i64("MissingRequiredTokens", 1);
        MissingRequiredTokens = i64Var2;
        i64[] i64VarArr = {i64Var, i64Var2};
        b = i64VarArr;
        c = new yra(i64VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static i64 valueOf(String str) {
        return (i64) Enum.valueOf(i64.class, str);
    }

    public static i64[] values() {
        return (i64[]) b.clone();
    }
}
