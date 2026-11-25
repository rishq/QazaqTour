package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class vpx {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[ltg.values().length];
        b = iArr;
        try {
            iArr[ltg.COUNTER.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            b[ltg.OBSERVABLE_COUNTER.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            b[ltg.UP_DOWN_COUNTER.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            b[ltg.OBSERVABLE_UP_DOWN_COUNTER.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            b[ltg.HISTOGRAM.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        int[] iArr2 = new int[mtg.values().length];
        a = iArr2;
        try {
            iArr2[mtg.LONG.ordinal()] = 1;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            a[mtg.DOUBLE.ordinal()] = 2;
        } catch (NoSuchFieldError unused7) {
        }
    }
}
