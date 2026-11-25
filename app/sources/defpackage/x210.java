package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class x210 {
    public static final x210 FLEXIBLE_LOWER;
    public static final x210 FLEXIBLE_UPPER;
    public static final x210 INFLEXIBLE;
    public static final /* synthetic */ x210[] b;

    static {
        x210 x210Var = new x210("FLEXIBLE_LOWER", 0);
        FLEXIBLE_LOWER = x210Var;
        x210 x210Var2 = new x210("FLEXIBLE_UPPER", 1);
        FLEXIBLE_UPPER = x210Var2;
        x210 x210Var3 = new x210("INFLEXIBLE", 2);
        INFLEXIBLE = x210Var3;
        b = new x210[]{x210Var, x210Var2, x210Var3};
    }

    public static x210 valueOf(String str) {
        return (x210) Enum.valueOf(x210.class, str);
    }

    public static x210[] values() {
        return (x210[]) b.clone();
    }
}
