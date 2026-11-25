package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class ac8 {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;
    public static final /* synthetic */ int[] c;
    public static final /* synthetic */ int[] d;
    public static final /* synthetic */ int[] e;
    public static final /* synthetic */ int[] f;

    static {
        int[] iArr = new int[gqa.values().length];
        try {
            iArr[gqa.Ascent.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[gqa.Descent.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        a = iArr;
        int[] iArr2 = new int[fqa.values().length];
        try {
            iArr2[fqa.Moderate.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[fqa.Steep.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[fqa.VerySteep.ordinal()] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        b = iArr2;
        int[] iArr3 = new int[bra.values().length];
        try {
            iArr3[bra.Accessibility.ordinal()] = 1;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr3[bra.HoursContact.ordinal()] = 2;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr3[bra.PassesFees.ordinal()] = 3;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr3[bra.Unknown.ordinal()] = 4;
        } catch (NoSuchFieldError unused9) {
        }
        c = iArr3;
        int[] iArr4 = new int[wpa.values().length];
        try {
            iArr4[wpa.Forward.ordinal()] = 1;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr4[wpa.Backward.ordinal()] = 2;
        } catch (NoSuchFieldError unused11) {
        }
        d = iArr4;
        int[] iArr5 = new int[eqa.values().length];
        try {
            iArr5[eqa.Start.ordinal()] = 1;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr5[eqa.End.ordinal()] = 2;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            iArr5[eqa.Continue.ordinal()] = 3;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            iArr5[eqa.SlightLeft.ordinal()] = 4;
        } catch (NoSuchFieldError unused15) {
        }
        try {
            iArr5[eqa.Left.ordinal()] = 5;
        } catch (NoSuchFieldError unused16) {
        }
        try {
            iArr5[eqa.SharpLeft.ordinal()] = 6;
        } catch (NoSuchFieldError unused17) {
        }
        try {
            iArr5[eqa.SlightRight.ordinal()] = 7;
        } catch (NoSuchFieldError unused18) {
        }
        try {
            iArr5[eqa.Right.ordinal()] = 8;
        } catch (NoSuchFieldError unused19) {
        }
        try {
            iArr5[eqa.SharpRight.ordinal()] = 9;
        } catch (NoSuchFieldError unused20) {
        }
        try {
            iArr5[eqa.UTurnLeft.ordinal()] = 10;
        } catch (NoSuchFieldError unused21) {
        }
        try {
            iArr5[eqa.UTurnRight.ordinal()] = 11;
        } catch (NoSuchFieldError unused22) {
        }
        try {
            iArr5[eqa.KeepLeft.ordinal()] = 12;
        } catch (NoSuchFieldError unused23) {
        }
        try {
            iArr5[eqa.KeepRight.ordinal()] = 13;
        } catch (NoSuchFieldError unused24) {
        }
        try {
            iArr5[eqa.RoundaboutLeft.ordinal()] = 14;
        } catch (NoSuchFieldError unused25) {
        }
        try {
            iArr5[eqa.RoundaboutRight.ordinal()] = 15;
        } catch (NoSuchFieldError unused26) {
        }
        try {
            iArr5[eqa.RoundaboutStraight.ordinal()] = 16;
        } catch (NoSuchFieldError unused27) {
        }
        e = iArr5;
        int[] iArr6 = new int[lqa.values().length];
        try {
            iArr6[lqa.ACTIVE.ordinal()] = 1;
        } catch (NoSuchFieldError unused28) {
        }
        try {
            iArr6[lqa.PENDING.ordinal()] = 2;
        } catch (NoSuchFieldError unused29) {
        }
        f = iArr6;
    }
}
