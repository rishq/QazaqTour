package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class pg1 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[sg1.values().length];
        try {
            iArr[sg1.PolygonAnnotation.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[sg1.CircleAnnotation.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[sg1.PolylineAnnotation.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[sg1.PointAnnotation.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        a = iArr;
    }
}
