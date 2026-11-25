package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class w8z {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[p8z.values().length];
        try {
            iArr[p8z.Play.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[p8z.Resumed.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[p8z.Paused.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[p8z.Canceled.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        a = iArr;
    }
}
