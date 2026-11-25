package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class ez2 {
    public static final ez2 DROP_LATEST;
    public static final ez2 DROP_OLDEST;
    public static final ez2 ERROR;
    public static final /* synthetic */ ez2[] b;

    static {
        ez2 ez2Var = new ez2("ERROR", 0);
        ERROR = ez2Var;
        ez2 ez2Var2 = new ez2("DROP_OLDEST", 1);
        DROP_OLDEST = ez2Var2;
        ez2 ez2Var3 = new ez2("DROP_LATEST", 2);
        DROP_LATEST = ez2Var3;
        b = new ez2[]{ez2Var, ez2Var2, ez2Var3};
    }

    public static ez2 valueOf(String str) {
        return (ez2) Enum.valueOf(ez2.class, str);
    }

    public static ez2[] values() {
        return (ez2[]) b.clone();
    }
}
