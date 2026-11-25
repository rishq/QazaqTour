package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class d1s {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;
    public static final /* synthetic */ int[] c;
    public static final /* synthetic */ int[] d;
    public static final /* synthetic */ int[] e;
    public static final /* synthetic */ int[] f;
    public static final /* synthetic */ int[] g;

    static {
        int[] iArr = new int[tmr.values().length];
        try {
            iArr[tmr.IN.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[tmr.OUT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[tmr.INV.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        a = iArr;
        int[] iArr2 = new int[mmr.values().length];
        try {
            iArr2[mmr.IN.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[mmr.OUT.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[mmr.INV.ordinal()] = 3;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[mmr.STAR.ordinal()] = 4;
        } catch (NoSuchFieldError unused7) {
        }
        b = iArr2;
        int[] iArr3 = new int[anr.values().length];
        try {
            iArr3[anr.LANGUAGE_VERSION.ordinal()] = 1;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr3[anr.COMPILER_VERSION.ordinal()] = 2;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr3[anr.API_VERSION.ordinal()] = 3;
        } catch (NoSuchFieldError unused10) {
        }
        c = iArr3;
        int[] iArr4 = new int[b49.values().length];
        try {
            iArr4[b49.WARNING.ordinal()] = 1;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr4[b49.ERROR.ordinal()] = 2;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr4[b49.HIDDEN.ordinal()] = 3;
        } catch (NoSuchFieldError unused13) {
        }
        d = iArr4;
        int[] iArr5 = new int[olr.values().length];
        try {
            iArr5[olr.RETURNS_CONSTANT.ordinal()] = 1;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            iArr5[olr.CALLS.ordinal()] = 2;
        } catch (NoSuchFieldError unused15) {
        }
        try {
            iArr5[olr.RETURNS_NOT_NULL.ordinal()] = 3;
        } catch (NoSuchFieldError unused16) {
        }
        try {
            iArr5[olr.RETURNS_RESULT_OF.ordinal()] = 4;
        } catch (NoSuchFieldError unused17) {
        }
        e = iArr5;
        int[] iArr6 = new int[plr.values().length];
        try {
            iArr6[plr.AT_MOST_ONCE.ordinal()] = 1;
        } catch (NoSuchFieldError unused18) {
        }
        try {
            iArr6[plr.EXACTLY_ONCE.ordinal()] = 2;
        } catch (NoSuchFieldError unused19) {
        }
        try {
            iArr6[plr.AT_LEAST_ONCE.ordinal()] = 3;
        } catch (NoSuchFieldError unused20) {
        }
        f = iArr6;
        int[] iArr7 = new int[ulr.values().length];
        try {
            iArr7[ulr.TRUE.ordinal()] = 1;
        } catch (NoSuchFieldError unused21) {
        }
        try {
            iArr7[ulr.FALSE.ordinal()] = 2;
        } catch (NoSuchFieldError unused22) {
        }
        try {
            iArr7[ulr.NULL.ordinal()] = 3;
        } catch (NoSuchFieldError unused23) {
        }
        g = iArr7;
    }
}
