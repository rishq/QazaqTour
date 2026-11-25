package defpackage;

import com.qazaqtour.model.filter.Filter;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class myc {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;
    public static final /* synthetic */ int[] c;
    public static final /* synthetic */ int[] d;
    public static final /* synthetic */ int[] e;
    public static final /* synthetic */ int[] f;
    public static final /* synthetic */ int[] g;

    static {
        int[] iArr = new int[Filter.RouteType.values().length];
        try {
            iArr[Filter.RouteType.Loop.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[Filter.RouteType.OutAndBack.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[Filter.RouteType.PointToPoint.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        a = iArr;
        int[] iArr2 = new int[Filter.TrailCompletionTypes.values().length];
        try {
            iArr2[Filter.TrailCompletionTypes.Completed.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[Filter.TrailCompletionTypes.NotCompleted.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[Filter.TrailCompletionTypes.VerifiedCompleted.ordinal()] = 3;
        } catch (NoSuchFieldError unused6) {
        }
        b = iArr2;
        int[] iArr3 = new int[ovb.values().length];
        try {
            iArr3[ovb.BestMatch.ordinal()] = 1;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr3[ovb.Closest.ordinal()] = 2;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr3[ovb.MostPopular.ordinal()] = 3;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr3[ovb.NewlyAdded.ordinal()] = 4;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr3[ovb.Seasonal.ordinal()] = 5;
        } catch (NoSuchFieldError unused11) {
        }
        c = iArr3;
        int[] iArr4 = new int[ibb.values().length];
        try {
            iArr4[ibb.Full.ordinal()] = 1;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr4[ibb.Mini.ordinal()] = 2;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            iArr4[ibb.Unknown.ordinal()] = 3;
        } catch (NoSuchFieldError unused14) {
        }
        d = iArr4;
        int[] iArr5 = new int[aab.values().length];
        try {
            iArr5[aab.SwipeDown.ordinal()] = 1;
        } catch (NoSuchFieldError unused15) {
        }
        try {
            iArr5[aab.ButtonTap.ordinal()] = 2;
        } catch (NoSuchFieldError unused16) {
        }
        try {
            iArr5[aab.Unknown.ordinal()] = 3;
        } catch (NoSuchFieldError unused17) {
        }
        e = iArr5;
        int[] iArr6 = new int[Filter.Difficulty.values().length];
        try {
            iArr6[Filter.Difficulty.Easy.ordinal()] = 1;
        } catch (NoSuchFieldError unused18) {
        }
        try {
            iArr6[Filter.Difficulty.Moderate.ordinal()] = 2;
        } catch (NoSuchFieldError unused19) {
        }
        try {
            iArr6[Filter.Difficulty.Hard.ordinal()] = 3;
        } catch (NoSuchFieldError unused20) {
        }
        try {
            iArr6[Filter.Difficulty.Strenuous.ordinal()] = 4;
        } catch (NoSuchFieldError unused21) {
        }
        f = iArr6;
        int[] iArr7 = new int[Filter.Traffic.values().length];
        try {
            iArr7[Filter.Traffic.Light.ordinal()] = 1;
        } catch (NoSuchFieldError unused22) {
        }
        try {
            iArr7[Filter.Traffic.Moderate.ordinal()] = 2;
        } catch (NoSuchFieldError unused23) {
        }
        try {
            iArr7[Filter.Traffic.Heavy.ordinal()] = 3;
        } catch (NoSuchFieldError unused24) {
        }
        g = iArr7;
    }
}
