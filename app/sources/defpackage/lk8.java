package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class lk8 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[ltg.values().length];
        a = iArr;
        try {
            iArr[ltg.COUNTER.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[ltg.UP_DOWN_COUNTER.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[ltg.OBSERVABLE_COUNTER.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            a[ltg.OBSERVABLE_UP_DOWN_COUNTER.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            a[ltg.HISTOGRAM.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            a[ltg.OBSERVABLE_GAUGE.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            a[ltg.GAUGE.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
    }
}
