package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ww6 {
    public static final ww6 OVAL;
    public static final ww6 RECTANGLE;
    public static final ww6 RECTANGLE_HORIZONTAL_ONLY;
    public static final ww6 RECTANGLE_VERTICAL_ONLY;
    public static final /* synthetic */ ww6[] b;

    static {
        ww6 ww6Var = new ww6("RECTANGLE", 0);
        RECTANGLE = ww6Var;
        ww6 ww6Var2 = new ww6("OVAL", 1);
        OVAL = ww6Var2;
        ww6 ww6Var3 = new ww6("RECTANGLE_VERTICAL_ONLY", 2);
        RECTANGLE_VERTICAL_ONLY = ww6Var3;
        ww6 ww6Var4 = new ww6("RECTANGLE_HORIZONTAL_ONLY", 3);
        RECTANGLE_HORIZONTAL_ONLY = ww6Var4;
        b = new ww6[]{ww6Var, ww6Var2, ww6Var3, ww6Var4};
    }

    public static ww6 valueOf(String str) {
        return (ww6) Enum.valueOf(ww6.class, str);
    }

    public static ww6[] values() {
        return (ww6[]) b.clone();
    }
}
