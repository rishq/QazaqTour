package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class v14 {
    public static final v14 OFF;
    public static final v14 ON_CONTINUOUS_AUTO;
    public static final v14 ON_MANUAL_AUTO;
    public static final v14 UNKNOWN;
    public static final /* synthetic */ v14[] b;

    static {
        v14 v14Var = new v14("UNKNOWN", 0);
        UNKNOWN = v14Var;
        v14 v14Var2 = new v14("OFF", 1);
        OFF = v14Var2;
        v14 v14Var3 = new v14("ON_MANUAL_AUTO", 2);
        ON_MANUAL_AUTO = v14Var3;
        v14 v14Var4 = new v14("ON_CONTINUOUS_AUTO", 3);
        ON_CONTINUOUS_AUTO = v14Var4;
        b = new v14[]{v14Var, v14Var2, v14Var3, v14Var4};
    }

    public static v14 valueOf(String str) {
        return (v14) Enum.valueOf(v14.class, str);
    }

    public static v14[] values() {
        return (v14[]) b.clone();
    }
}
