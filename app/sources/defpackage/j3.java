package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class j3 {
    public static final j3 DONE;
    public static final j3 FAILED;
    public static final j3 NOT_READY;
    public static final j3 READY;
    public static final /* synthetic */ j3[] b;

    static {
        j3 j3Var = new j3("READY", 0);
        READY = j3Var;
        j3 j3Var2 = new j3("NOT_READY", 1);
        NOT_READY = j3Var2;
        j3 j3Var3 = new j3("DONE", 2);
        DONE = j3Var3;
        j3 j3Var4 = new j3("FAILED", 3);
        FAILED = j3Var4;
        b = new j3[]{j3Var, j3Var2, j3Var3, j3Var4};
    }

    public static j3 valueOf(String str) {
        return (j3) Enum.valueOf(j3.class, str);
    }

    public static j3[] values() {
        return (j3[]) b.clone();
    }
}
