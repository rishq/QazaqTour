package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class q1v {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[ugu.values().length];
        a = iArr;
        try {
            iArr[ugu.DROP.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[ugu.RECORD_ONLY.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[ugu.RECORD_AND_SAMPLE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
