package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class egz {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;
    public static final /* synthetic */ int[] c;
    public static final /* synthetic */ int[] d;
    public static final /* synthetic */ int[] e;
    public static final /* synthetic */ int[] f;

    static {
        int[] iArr = new int[pn5.values().length];
        try {
            iArr[pn5.Reviews.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[pn5.Weather.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        a = iArr;
        int[] iArr2 = new int[cy20.values().length];
        try {
            iArr2[cy20.Dry.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[cy20.Muddy.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[cy20.MuddyIcy.ordinal()] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[cy20.DryDusty.ordinal()] = 4;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[cy20.Snowy.ordinal()] = 5;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[cy20.SnowyIcy.ordinal()] = 6;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr2[cy20.Icy.ordinal()] = 7;
        } catch (NoSuchFieldError unused9) {
        }
        b = iArr2;
        int[] iArr3 = new int[vx20.values().length];
        try {
            iArr3[vx20.MosquitoModerate.ordinal()] = 1;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr3[vx20.MosquitoHigh.ordinal()] = 2;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr3[vx20.MosquitoVeryHigh.ordinal()] = 3;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr3[vx20.AirQualityPoor.ordinal()] = 4;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            iArr3[vx20.AirQualityVeryPoor.ordinal()] = 5;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            iArr3[vx20.AirQualityExtremelyPoor.ordinal()] = 6;
        } catch (NoSuchFieldError unused15) {
        }
        try {
            iArr3[vx20.HeatExcessiveWarning.ordinal()] = 7;
        } catch (NoSuchFieldError unused16) {
        }
        try {
            iArr3[vx20.HeatExcessiveWatch.ordinal()] = 8;
        } catch (NoSuchFieldError unused17) {
        }
        try {
            iArr3[vx20.HeatAdvisory.ordinal()] = 9;
        } catch (NoSuchFieldError unused18) {
        }
        try {
            iArr3[vx20.RainSevere.ordinal()] = 10;
        } catch (NoSuchFieldError unused19) {
        }
        try {
            iArr3[vx20.RainExtreme.ordinal()] = 11;
        } catch (NoSuchFieldError unused20) {
        }
        try {
            iArr3[vx20.SnowExtreme.ordinal()] = 12;
        } catch (NoSuchFieldError unused21) {
        }
        try {
            iArr3[vx20.WindHigh.ordinal()] = 13;
        } catch (NoSuchFieldError unused22) {
        }
        try {
            iArr3[vx20.WindSevere.ordinal()] = 14;
        } catch (NoSuchFieldError unused23) {
        }
        try {
            iArr3[vx20.WindExtreme.ordinal()] = 15;
        } catch (NoSuchFieldError unused24) {
        }
        try {
            iArr3[vx20.ThunderstormsSevere.ordinal()] = 16;
        } catch (NoSuchFieldError unused25) {
        }
        c = iArr3;
        int[] iArr4 = new int[mjz.values().length];
        try {
            iArr4[mjz.CtaTapped.ordinal()] = 1;
        } catch (NoSuchFieldError unused26) {
        }
        try {
            iArr4[mjz.CardTapped.ordinal()] = 2;
        } catch (NoSuchFieldError unused27) {
        }
        try {
            iArr4[mjz.Unknown.ordinal()] = 3;
        } catch (NoSuchFieldError unused28) {
        }
        d = iArr4;
        int[] iArr5 = new int[qlo.values().length];
        try {
            iArr5[qlo.TemperatureOverlay.ordinal()] = 1;
        } catch (NoSuchFieldError unused29) {
        }
        try {
            iArr5[qlo.PrecipitationOverlay.ordinal()] = 2;
        } catch (NoSuchFieldError unused30) {
        }
        try {
            iArr5[qlo.SnowDepthOverlay.ordinal()] = 3;
        } catch (NoSuchFieldError unused31) {
        }
        try {
            iArr5[qlo.GroundConditionsOverlay.ordinal()] = 4;
        } catch (NoSuchFieldError unused32) {
        }
        e = iArr5;
        int[] iArr6 = new int[gdt.values().length];
        try {
            iArr6[gdt.Default.ordinal()] = 1;
        } catch (NoSuchFieldError unused33) {
        }
        try {
            iArr6[gdt.Offline.ordinal()] = 2;
        } catch (NoSuchFieldError unused34) {
        }
        f = iArr6;
    }
}
