package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class sr5 {
    public static final sr5 CLASSPATH;
    public static final sr5 FILE;
    public static final sr5 HEURISTIC;
    public static final sr5 URL;
    public static final /* synthetic */ sr5[] b;

    static {
        sr5 sr5Var = new sr5("URL", 0);
        URL = sr5Var;
        sr5 sr5Var2 = new sr5("FILE", 1);
        FILE = sr5Var2;
        sr5 sr5Var3 = new sr5("CLASSPATH", 2);
        CLASSPATH = sr5Var3;
        sr5 sr5Var4 = new sr5("HEURISTIC", 3);
        HEURISTIC = sr5Var4;
        b = new sr5[]{sr5Var, sr5Var2, sr5Var3, sr5Var4};
    }

    public static sr5 valueOf(String str) {
        return (sr5) Enum.valueOf(sr5.class, str);
    }

    public static sr5[] values() {
        return (sr5[]) b.clone();
    }
}
