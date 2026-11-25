package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class afl {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[wbv.values().length];
        try {
            iArr[wbv.CustomRouteMap.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[wbv.CustomRouteMap1.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[wbv.CustomRouteMap2.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[wbv.CustomRouteMap3.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[wbv.CustomRouteMap4.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        a = iArr;
    }
}
