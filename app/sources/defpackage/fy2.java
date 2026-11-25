package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class fy2 {
    public static final fy2 FATAL_ERROR;
    public static final fy2 INVALID_PAYLOAD;
    public static final fy2 OK;
    public static final fy2 TRANSIENT_ERROR;
    public static final /* synthetic */ fy2[] b;

    static {
        fy2 fy2Var = new fy2("OK", 0);
        OK = fy2Var;
        fy2 fy2Var2 = new fy2("TRANSIENT_ERROR", 1);
        TRANSIENT_ERROR = fy2Var2;
        fy2 fy2Var3 = new fy2("FATAL_ERROR", 2);
        FATAL_ERROR = fy2Var3;
        fy2 fy2Var4 = new fy2("INVALID_PAYLOAD", 3);
        INVALID_PAYLOAD = fy2Var4;
        b = new fy2[]{fy2Var, fy2Var2, fy2Var3, fy2Var4};
    }

    public static fy2 valueOf(String str) {
        return (fy2) Enum.valueOf(fy2.class, str);
    }

    public static fy2[] values() {
        return (fy2[]) b.clone();
    }
}
