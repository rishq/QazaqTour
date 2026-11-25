package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class jnr {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;
    public static final /* synthetic */ int[] c;
    public static final /* synthetic */ int[] d;

    static {
        int[] iArr = new int[zlr.values().length];
        try {
            iArr[zlr.FINAL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[zlr.OPEN.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[zlr.ABSTRACT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[zlr.SEALED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        a = iArr;
        int[] iArr2 = new int[i6l.values().length];
        try {
            iArr2[i6l.FINAL.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[i6l.OPEN.ordinal()] = 2;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[i6l.ABSTRACT.ordinal()] = 3;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[i6l.SEALED.ordinal()] = 4;
        } catch (NoSuchFieldError unused8) {
        }
        int[] iArr3 = new int[dnr.values().length];
        try {
            iArr3[dnr.INTERNAL.ordinal()] = 1;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr3[dnr.PRIVATE.ordinal()] = 2;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr3[dnr.PRIVATE_TO_THIS.ordinal()] = 3;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr3[dnr.PROTECTED.ordinal()] = 4;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr3[dnr.PUBLIC.ordinal()] = 5;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            iArr3[dnr.LOCAL.ordinal()] = 6;
        } catch (NoSuchFieldError unused14) {
        }
        int[] iArr4 = new int[jdt.values().length];
        try {
            iArr4[jdt.MustUse.ordinal()] = 1;
        } catch (NoSuchFieldError unused15) {
        }
        try {
            iArr4[jdt.ExplicitlyIgnorable.ordinal()] = 2;
        } catch (NoSuchFieldError unused16) {
        }
        try {
            iArr4[jdt.Unspecified.ordinal()] = 3;
        } catch (NoSuchFieldError unused17) {
        }
        int[] iArr5 = new int[jmr.values().length];
        try {
            iArr5[jmr.MUST_USE.ordinal()] = 1;
        } catch (NoSuchFieldError unused18) {
        }
        try {
            iArr5[jmr.EXPLICITLY_IGNORABLE.ordinal()] = 2;
        } catch (NoSuchFieldError unused19) {
        }
        try {
            iArr5[jmr.UNSPECIFIED.ordinal()] = 3;
        } catch (NoSuchFieldError unused20) {
        }
        int[] iArr6 = new int[elr.values().length];
        try {
            iArr6[elr.CLASS.ordinal()] = 1;
        } catch (NoSuchFieldError unused21) {
        }
        try {
            iArr6[elr.INTERFACE.ordinal()] = 2;
        } catch (NoSuchFieldError unused22) {
        }
        try {
            iArr6[elr.ENUM_CLASS.ordinal()] = 3;
        } catch (NoSuchFieldError unused23) {
        }
        try {
            iArr6[elr.ENUM_ENTRY.ordinal()] = 4;
        } catch (NoSuchFieldError unused24) {
        }
        try {
            iArr6[elr.ANNOTATION_CLASS.ordinal()] = 5;
        } catch (NoSuchFieldError unused25) {
        }
        try {
            iArr6[elr.OBJECT.ordinal()] = 6;
        } catch (NoSuchFieldError unused26) {
        }
        try {
            iArr6[elr.COMPANION_OBJECT.ordinal()] = 7;
        } catch (NoSuchFieldError unused27) {
        }
        b = iArr6;
        int[] iArr7 = new int[ln4.values().length];
        try {
            iArr7[ln4.CLASS.ordinal()] = 1;
        } catch (NoSuchFieldError unused28) {
        }
        try {
            iArr7[ln4.INTERFACE.ordinal()] = 2;
        } catch (NoSuchFieldError unused29) {
        }
        try {
            iArr7[ln4.ENUM_CLASS.ordinal()] = 3;
        } catch (NoSuchFieldError unused30) {
        }
        try {
            iArr7[ln4.ENUM_ENTRY.ordinal()] = 4;
        } catch (NoSuchFieldError unused31) {
        }
        try {
            iArr7[ln4.ANNOTATION_CLASS.ordinal()] = 5;
        } catch (NoSuchFieldError unused32) {
        }
        try {
            iArr7[ln4.OBJECT.ordinal()] = 6;
        } catch (NoSuchFieldError unused33) {
        }
        int[] iArr8 = new int[tmr.values().length];
        try {
            iArr8[tmr.IN.ordinal()] = 1;
        } catch (NoSuchFieldError unused34) {
        }
        try {
            iArr8[tmr.OUT.ordinal()] = 2;
        } catch (NoSuchFieldError unused35) {
        }
        try {
            iArr8[tmr.INV.ordinal()] = 3;
        } catch (NoSuchFieldError unused36) {
        }
        c = iArr8;
        int[] iArr9 = new int[mmr.values().length];
        try {
            iArr9[mmr.IN.ordinal()] = 1;
        } catch (NoSuchFieldError unused37) {
        }
        try {
            iArr9[mmr.OUT.ordinal()] = 2;
        } catch (NoSuchFieldError unused38) {
        }
        try {
            iArr9[mmr.INV.ordinal()] = 3;
        } catch (NoSuchFieldError unused39) {
        }
        try {
            iArr9[mmr.STAR.ordinal()] = 4;
        } catch (NoSuchFieldError unused40) {
        }
        d = iArr9;
        int[] iArr10 = new int[sc20.values().length];
        try {
            iArr10[sc20.IN_VARIANCE.ordinal()] = 1;
        } catch (NoSuchFieldError unused41) {
        }
        try {
            iArr10[sc20.OUT_VARIANCE.ordinal()] = 2;
        } catch (NoSuchFieldError unused42) {
        }
        try {
            iArr10[sc20.INVARIANT.ordinal()] = 3;
        } catch (NoSuchFieldError unused43) {
        }
    }
}
