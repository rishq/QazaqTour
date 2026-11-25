package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class z14 {
    public static final z14 FIRED;
    public static final z14 NONE;
    public static final z14 READY;
    public static final z14 UNKNOWN;
    public static final /* synthetic */ z14[] b;

    static {
        z14 z14Var = new z14("UNKNOWN", 0);
        UNKNOWN = z14Var;
        z14 z14Var2 = new z14("NONE", 1);
        NONE = z14Var2;
        z14 z14Var3 = new z14("READY", 2);
        READY = z14Var3;
        z14 z14Var4 = new z14("FIRED", 3);
        FIRED = z14Var4;
        b = new z14[]{z14Var, z14Var2, z14Var3, z14Var4};
    }

    public static z14 valueOf(String str) {
        return (z14) Enum.valueOf(z14.class, str);
    }

    public static z14[] values() {
        return (z14[]) b.clone();
    }

    public int toFlashState() {
        int iOrdinal = ordinal();
        if (iOrdinal == 1) {
            return 2;
        }
        if (iOrdinal != 2) {
            return iOrdinal != 3 ? 0 : 1;
        }
        return 3;
    }
}
