package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class i76 {
    public static final i76 BASELINE;
    public static final i76 BOTTOM;
    public static final i76 CENTER;
    public static final i76 CENTER_X;
    public static final i76 CENTER_Y;
    public static final i76 LEFT;
    public static final i76 NONE;
    public static final i76 RIGHT;
    public static final i76 TOP;
    public static final /* synthetic */ i76[] b;

    static {
        i76 i76Var = new i76("NONE", 0);
        NONE = i76Var;
        i76 i76Var2 = new i76("LEFT", 1);
        LEFT = i76Var2;
        i76 i76Var3 = new i76("TOP", 2);
        TOP = i76Var3;
        i76 i76Var4 = new i76("RIGHT", 3);
        RIGHT = i76Var4;
        i76 i76Var5 = new i76("BOTTOM", 4);
        BOTTOM = i76Var5;
        i76 i76Var6 = new i76("BASELINE", 5);
        BASELINE = i76Var6;
        i76 i76Var7 = new i76("CENTER", 6);
        CENTER = i76Var7;
        i76 i76Var8 = new i76("CENTER_X", 7);
        CENTER_X = i76Var8;
        i76 i76Var9 = new i76("CENTER_Y", 8);
        CENTER_Y = i76Var9;
        b = new i76[]{i76Var, i76Var2, i76Var3, i76Var4, i76Var5, i76Var6, i76Var7, i76Var8, i76Var9};
    }

    public static i76 valueOf(String str) {
        return (i76) Enum.valueOf(i76.class, str);
    }

    public static i76[] values() {
        return (i76[]) b.clone();
    }
}
