package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class g14 {
    public static final g14 ANCHOR;
    public static final g14 BEARING;
    public static final g14 CENTER;
    public static final g14 PADDING;
    public static final g14 PITCH;
    public static final g14 ZOOM;
    public static final /* synthetic */ g14[] b;

    static {
        g14 g14Var = new g14("CENTER", 0);
        CENTER = g14Var;
        g14 g14Var2 = new g14("ZOOM", 1);
        ZOOM = g14Var2;
        g14 g14Var3 = new g14("BEARING", 2);
        BEARING = g14Var3;
        g14 g14Var4 = new g14("PITCH", 3);
        PITCH = g14Var4;
        g14 g14Var5 = new g14("ANCHOR", 4);
        ANCHOR = g14Var5;
        g14 g14Var6 = new g14("PADDING", 5);
        PADDING = g14Var6;
        b = new g14[]{g14Var, g14Var2, g14Var3, g14Var4, g14Var5, g14Var6};
    }

    public static g14 valueOf(String str) {
        return (g14) Enum.valueOf(g14.class, str);
    }

    public static g14[] values() {
        return (g14[]) b.clone();
    }
}
