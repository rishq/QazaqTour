package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class j0t {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[y0t.values().length];
        try {
            iArr[y0t.Offline.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[y0t.Error.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        a = iArr;
    }
}
