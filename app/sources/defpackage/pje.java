package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class pje {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[nje.b.a.values().length];
        try {
            iArr[nje.b.a.Polygon.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[nje.b.a.MultiPolygon.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        a = iArr;
    }
}
