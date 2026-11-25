package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class cq00 {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[lbr.values().length];
        try {
            iArr[lbr.FOREGROUND.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        a = iArr;
        int[] iArr2 = new int[dq00.values().length];
        try {
            iArr2[dq00.END_MANUAL.ordinal()] = 1;
        } catch (NoSuchFieldError unused2) {
        }
        b = iArr2;
    }
}
