package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class w7m {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[iy5.values().length];
        try {
            iArr[iy5.Garmin.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[iy5.Coros.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        a = iArr;
        int[] iArr2 = new int[c9k.values().length];
        try {
            iArr2[c9k.PoiPin.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[c9k.TrailHeadPin.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[c9k.TrailRoutePin.ordinal()] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[c9k.CustomRoutePin.ordinal()] = 4;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[c9k.NationalParkPin.ordinal()] = 5;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[c9k.RegionalParkPin.ordinal()] = 6;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr2[c9k.WaypointPin.ordinal()] = 7;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr2[c9k.GroundReportPin.ordinal()] = 8;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr2[c9k.PhotoPin.ordinal()] = 9;
        } catch (NoSuchFieldError unused11) {
        }
        b = iArr2;
    }
}
