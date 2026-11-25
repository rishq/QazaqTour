package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class u14 {
    public static final u14 CONVERGED;
    public static final u14 FLASH_REQUIRED;
    public static final u14 INACTIVE;
    public static final u14 LOCKED;
    public static final u14 SEARCHING;
    public static final u14 UNKNOWN;
    public static final /* synthetic */ u14[] b;

    static {
        u14 u14Var = new u14("UNKNOWN", 0);
        UNKNOWN = u14Var;
        u14 u14Var2 = new u14("INACTIVE", 1);
        INACTIVE = u14Var2;
        u14 u14Var3 = new u14("SEARCHING", 2);
        SEARCHING = u14Var3;
        u14 u14Var4 = new u14("FLASH_REQUIRED", 3);
        FLASH_REQUIRED = u14Var4;
        u14 u14Var5 = new u14("CONVERGED", 4);
        CONVERGED = u14Var5;
        u14 u14Var6 = new u14("LOCKED", 5);
        LOCKED = u14Var6;
        b = new u14[]{u14Var, u14Var2, u14Var3, u14Var4, u14Var5, u14Var6};
    }

    public static u14 valueOf(String str) {
        return (u14) Enum.valueOf(u14.class, str);
    }

    public static u14[] values() {
        return (u14[]) b.clone();
    }
}
