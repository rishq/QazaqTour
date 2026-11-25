package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class t39 {
    public static final t39 BASELINE;
    public static final t39 BOTTOM;
    public static final t39 HORIZONTAL_DIMENSION;
    public static final t39 LEFT;
    public static final t39 RIGHT;
    public static final t39 TOP;
    public static final t39 UNKNOWN;
    public static final t39 VERTICAL_DIMENSION;
    public static final /* synthetic */ t39[] b;

    static {
        t39 t39Var = new t39("UNKNOWN", 0);
        UNKNOWN = t39Var;
        t39 t39Var2 = new t39("HORIZONTAL_DIMENSION", 1);
        HORIZONTAL_DIMENSION = t39Var2;
        t39 t39Var3 = new t39("VERTICAL_DIMENSION", 2);
        VERTICAL_DIMENSION = t39Var3;
        t39 t39Var4 = new t39("LEFT", 3);
        LEFT = t39Var4;
        t39 t39Var5 = new t39("RIGHT", 4);
        RIGHT = t39Var5;
        t39 t39Var6 = new t39("TOP", 5);
        TOP = t39Var6;
        t39 t39Var7 = new t39("BOTTOM", 6);
        BOTTOM = t39Var7;
        t39 t39Var8 = new t39("BASELINE", 7);
        BASELINE = t39Var8;
        b = new t39[]{t39Var, t39Var2, t39Var3, t39Var4, t39Var5, t39Var6, t39Var7, t39Var8};
    }

    public static t39 valueOf(String str) {
        return (t39) Enum.valueOf(t39.class, str);
    }

    public static t39[] values() {
        return (t39[]) b.clone();
    }
}
