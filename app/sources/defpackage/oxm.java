package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class oxm {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[iwc.values().length];
        a = iArr;
        try {
            iArr[iwc.ZIP.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[iwc.GZIP.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
