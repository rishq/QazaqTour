package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class wnw {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[y6e.values().length];
        try {
            iArr[y6e.outOfOrder.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[y6e.underMinimumDistanceThreshold.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[y6e.invalidAccuracy.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        a = iArr;
        int[] iArr2 = new int[bwv.values().length];
        try {
            iArr2[bwv.MALE.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[bwv.FEMALE.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[bwv.UNDEFINED.ordinal()] = 3;
        } catch (NoSuchFieldError unused6) {
        }
    }
}
