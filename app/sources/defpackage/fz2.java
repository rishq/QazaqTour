package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class fz2 {
    public static final fz2 BUFFER;
    public static final fz2 DROP;
    public static final fz2 ERROR;
    public static final fz2 LATEST;
    public static final fz2 MISSING;
    public static final /* synthetic */ fz2[] b;

    static {
        fz2 fz2Var = new fz2("MISSING", 0);
        MISSING = fz2Var;
        fz2 fz2Var2 = new fz2("ERROR", 1);
        ERROR = fz2Var2;
        fz2 fz2Var3 = new fz2("BUFFER", 2);
        BUFFER = fz2Var3;
        fz2 fz2Var4 = new fz2("DROP", 3);
        DROP = fz2Var4;
        fz2 fz2Var5 = new fz2("LATEST", 4);
        LATEST = fz2Var5;
        b = new fz2[]{fz2Var, fz2Var2, fz2Var3, fz2Var4, fz2Var5};
    }

    public static fz2 valueOf(String str) {
        return (fz2) Enum.valueOf(fz2.class, str);
    }

    public static fz2[] values() {
        return (fz2[]) b.clone();
    }
}
