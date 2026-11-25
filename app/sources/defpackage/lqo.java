package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class lqo {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[fqo.values().length];
        try {
            iArr[fqo.Temperature.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[fqo.PrecipitationIntensity.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[fqo.SnowDepth.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[fqo.Heatmap.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[fqo.SurfaceType.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        a = iArr;
    }
}
