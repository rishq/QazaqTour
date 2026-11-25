package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class yy6 {
    public static final yy6 BOTTOM;
    public static final yy6 BOTTOM_LEFT;
    public static final yy6 BOTTOM_RIGHT;
    public static final yy6 CENTER;
    public static final yy6 LEFT;
    public static final yy6 RIGHT;
    public static final yy6 TOP;
    public static final yy6 TOP_LEFT;
    public static final yy6 TOP_RIGHT;
    public static final /* synthetic */ yy6[] b;

    static {
        yy6 yy6Var = new yy6("TOP_LEFT", 0);
        TOP_LEFT = yy6Var;
        yy6 yy6Var2 = new yy6("TOP_RIGHT", 1);
        TOP_RIGHT = yy6Var2;
        yy6 yy6Var3 = new yy6("BOTTOM_LEFT", 2);
        BOTTOM_LEFT = yy6Var3;
        yy6 yy6Var4 = new yy6("BOTTOM_RIGHT", 3);
        BOTTOM_RIGHT = yy6Var4;
        yy6 yy6Var5 = new yy6("LEFT", 4);
        LEFT = yy6Var5;
        yy6 yy6Var6 = new yy6("TOP", 5);
        TOP = yy6Var6;
        yy6 yy6Var7 = new yy6("RIGHT", 6);
        RIGHT = yy6Var7;
        yy6 yy6Var8 = new yy6("BOTTOM", 7);
        BOTTOM = yy6Var8;
        yy6 yy6Var9 = new yy6("CENTER", 8);
        CENTER = yy6Var9;
        b = new yy6[]{yy6Var, yy6Var2, yy6Var3, yy6Var4, yy6Var5, yy6Var6, yy6Var7, yy6Var8, yy6Var9};
    }

    public static yy6 valueOf(String str) {
        return (yy6) Enum.valueOf(yy6.class, str);
    }

    public static yy6[] values() {
        return (yy6[]) b.clone();
    }
}
