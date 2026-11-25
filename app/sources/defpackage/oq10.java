package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class oq10 {
    public static final oq10 IMAGE_ANALYSIS;
    public static final oq10 IMAGE_CAPTURE;
    public static final oq10 METERING_REPEATING;
    public static final oq10 PREVIEW;
    public static final oq10 STREAM_SHARING;
    public static final oq10 VIDEO_CAPTURE;
    public static final /* synthetic */ oq10[] b;

    static {
        oq10 oq10Var = new oq10("IMAGE_CAPTURE", 0);
        IMAGE_CAPTURE = oq10Var;
        oq10 oq10Var2 = new oq10("PREVIEW", 1);
        PREVIEW = oq10Var2;
        oq10 oq10Var3 = new oq10("IMAGE_ANALYSIS", 2);
        IMAGE_ANALYSIS = oq10Var3;
        oq10 oq10Var4 = new oq10("VIDEO_CAPTURE", 3);
        VIDEO_CAPTURE = oq10Var4;
        oq10 oq10Var5 = new oq10("STREAM_SHARING", 4);
        STREAM_SHARING = oq10Var5;
        oq10 oq10Var6 = new oq10("METERING_REPEATING", 5);
        METERING_REPEATING = oq10Var6;
        b = new oq10[]{oq10Var, oq10Var2, oq10Var3, oq10Var4, oq10Var5, oq10Var6};
    }

    public static oq10 valueOf(String str) {
        return (oq10) Enum.valueOf(oq10.class, str);
    }

    public static oq10[] values() {
        return (oq10[]) b.clone();
    }
}
