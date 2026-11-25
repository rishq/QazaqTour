package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class y14 {
    public static final y14 CONVERGED;
    public static final y14 INACTIVE;
    public static final y14 LOCKED;
    public static final y14 METERING;
    public static final y14 UNKNOWN;
    public static final /* synthetic */ y14[] b;

    static {
        y14 y14Var = new y14("UNKNOWN", 0);
        UNKNOWN = y14Var;
        y14 y14Var2 = new y14("INACTIVE", 1);
        INACTIVE = y14Var2;
        y14 y14Var3 = new y14("METERING", 2);
        METERING = y14Var3;
        y14 y14Var4 = new y14("CONVERGED", 3);
        CONVERGED = y14Var4;
        y14 y14Var5 = new y14("LOCKED", 4);
        LOCKED = y14Var5;
        b = new y14[]{y14Var, y14Var2, y14Var3, y14Var4, y14Var5};
    }

    public static y14 valueOf(String str) {
        return (y14) Enum.valueOf(y14.class, str);
    }

    public static y14[] values() {
        return (y14[]) b.clone();
    }
}
