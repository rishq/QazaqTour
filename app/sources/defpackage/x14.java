package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class x14 {
    public static final x14 AUTO;
    public static final x14 CLOUDY_DAYLIGHT;
    public static final x14 DAYLIGHT;
    public static final x14 FLUORESCENT;
    public static final x14 INCANDESCENT;
    public static final x14 OFF;
    public static final x14 SHADE;
    public static final x14 TWILIGHT;
    public static final x14 UNKNOWN;
    public static final x14 WARM_FLUORESCENT;
    public static final /* synthetic */ x14[] b;

    static {
        x14 x14Var = new x14("UNKNOWN", 0);
        UNKNOWN = x14Var;
        x14 x14Var2 = new x14("OFF", 1);
        OFF = x14Var2;
        x14 x14Var3 = new x14("AUTO", 2);
        AUTO = x14Var3;
        x14 x14Var4 = new x14("INCANDESCENT", 3);
        INCANDESCENT = x14Var4;
        x14 x14Var5 = new x14("FLUORESCENT", 4);
        FLUORESCENT = x14Var5;
        x14 x14Var6 = new x14("WARM_FLUORESCENT", 5);
        WARM_FLUORESCENT = x14Var6;
        x14 x14Var7 = new x14("DAYLIGHT", 6);
        DAYLIGHT = x14Var7;
        x14 x14Var8 = new x14("CLOUDY_DAYLIGHT", 7);
        CLOUDY_DAYLIGHT = x14Var8;
        x14 x14Var9 = new x14("TWILIGHT", 8);
        TWILIGHT = x14Var9;
        x14 x14Var10 = new x14("SHADE", 9);
        SHADE = x14Var10;
        b = new x14[]{x14Var, x14Var2, x14Var3, x14Var4, x14Var5, x14Var6, x14Var7, x14Var8, x14Var9, x14Var10};
    }

    public static x14 valueOf(String str) {
        return (x14) Enum.valueOf(x14.class, str);
    }

    public static x14[] values() {
        return (x14[]) b.clone();
    }
}
