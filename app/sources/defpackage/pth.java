package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class pth {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[prh.values().length];
        a = iArr;
        try {
            iArr[prh.LUMA.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[prh.LUMA_INVERTED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
