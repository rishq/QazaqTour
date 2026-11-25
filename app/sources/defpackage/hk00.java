package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class hk00 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[lk00.values().length];
        try {
            iArr[lk00.Saved.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[lk00.Copied.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[lk00.AssetCopied.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[lk00.ShareError.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        a = iArr;
    }
}
