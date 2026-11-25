package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class h3z {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[h8x.values().length];
        try {
            iArr[h8x.Complete.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[h8x.Incomplete.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[h8x.Empty.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        a = iArr;
    }
}
