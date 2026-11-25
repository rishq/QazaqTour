package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class ry20 {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;
    public static final /* synthetic */ int[] c;

    static {
        int[] iArr = new int[kn00.values().length];
        try {
            iArr[kn00.Monday.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[kn00.Tuesday.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[kn00.Wednesday.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[kn00.Thursday.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[kn00.Friday.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[kn00.Saturday.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[kn00.Sunday.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        a = iArr;
        int[] iArr2 = new int[nn00.values().length];
        try {
            iArr2[nn00.NightClear.ordinal()] = 1;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr2[nn00.DayClear.ordinal()] = 2;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr2[nn00.DayRainy.ordinal()] = 3;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr2[nn00.NightRainy.ordinal()] = 4;
        } catch (NoSuchFieldError unused11) {
        }
        b = iArr2;
        int[] iArr3 = new int[en00.values().length];
        try {
            iArr3[en00.MosquitoModerate.ordinal()] = 1;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr3[en00.MosquitoHigh.ordinal()] = 2;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            iArr3[en00.MosquitoVeryHigh.ordinal()] = 3;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            iArr3[en00.AirQualityPoor.ordinal()] = 4;
        } catch (NoSuchFieldError unused15) {
        }
        try {
            iArr3[en00.AirQualityVeryPoor.ordinal()] = 5;
        } catch (NoSuchFieldError unused16) {
        }
        try {
            iArr3[en00.AirQualityExtremelyPoor.ordinal()] = 6;
        } catch (NoSuchFieldError unused17) {
        }
        try {
            iArr3[en00.HeatExcessiveWarning.ordinal()] = 7;
        } catch (NoSuchFieldError unused18) {
        }
        try {
            iArr3[en00.HeatExcessiveWatch.ordinal()] = 8;
        } catch (NoSuchFieldError unused19) {
        }
        try {
            iArr3[en00.HeatAdvisory.ordinal()] = 9;
        } catch (NoSuchFieldError unused20) {
        }
        try {
            iArr3[en00.RainSevere.ordinal()] = 10;
        } catch (NoSuchFieldError unused21) {
        }
        try {
            iArr3[en00.RainExtreme.ordinal()] = 11;
        } catch (NoSuchFieldError unused22) {
        }
        try {
            iArr3[en00.SnowExtreme.ordinal()] = 12;
        } catch (NoSuchFieldError unused23) {
        }
        try {
            iArr3[en00.WindHigh.ordinal()] = 13;
        } catch (NoSuchFieldError unused24) {
        }
        try {
            iArr3[en00.WindSevere.ordinal()] = 14;
        } catch (NoSuchFieldError unused25) {
        }
        try {
            iArr3[en00.WindExtreme.ordinal()] = 15;
        } catch (NoSuchFieldError unused26) {
        }
        try {
            iArr3[en00.ThunderstormsSevere.ordinal()] = 16;
        } catch (NoSuchFieldError unused27) {
        }
        c = iArr3;
    }
}
