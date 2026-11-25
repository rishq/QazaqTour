package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class mcy {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[i9y.values().length];
        try {
            iArr[i9y.PickAnotherPoint.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[i9y.BuildCustomRoute.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[i9y.Dismissed.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        a = iArr;
    }
}
