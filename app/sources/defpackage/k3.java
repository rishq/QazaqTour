package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class k3 {
    public static final k3 DONE;
    public static final k3 FAILED;
    public static final k3 NOT_READY;
    public static final k3 READY;
    public static final /* synthetic */ k3[] b;

    static {
        k3 k3Var = new k3("READY", 0);
        READY = k3Var;
        k3 k3Var2 = new k3("NOT_READY", 1);
        NOT_READY = k3Var2;
        k3 k3Var3 = new k3("DONE", 2);
        DONE = k3Var3;
        k3 k3Var4 = new k3("FAILED", 3);
        FAILED = k3Var4;
        b = new k3[]{k3Var, k3Var2, k3Var3, k3Var4};
    }

    public static k3 valueOf(String str) {
        return (k3) Enum.valueOf(k3.class, str);
    }

    public static k3[] values() {
        return (k3[]) b.clone();
    }
}
