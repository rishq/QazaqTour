package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class slo {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[qlo.values().length];
        try {
            iArr[qlo.ActiveWildfireOverlay.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[qlo.FallFoliageOverlay.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[qlo.LandBoundariesOverlay.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[qlo.PrivateLandsOverlay.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[qlo.SlopeAngleOverlay.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[qlo.HillshadeOverlay.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        a = iArr;
    }
}
