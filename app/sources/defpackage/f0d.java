package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class f0d {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[c9k.values().length];
        try {
            iArr[c9k.TrailHeadPin.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[c9k.TrailRoutePin.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[c9k.CustomRoutePin.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        a = iArr;
    }
}
