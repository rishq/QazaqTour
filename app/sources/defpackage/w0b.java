package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class w0b {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[z14.values().length];
        a = iArr;
        try {
            iArr[z14.READY.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[z14.NONE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[z14.FIRED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
