package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class uzc {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[rzc.values().length];
        try {
            iArr[rzc.Poi.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[rzc.NationalPark.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[rzc.RegionalPark.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[rzc.CollapsedTrail.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[rzc.Trail.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[rzc.Unknown.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        a = iArr;
    }
}
