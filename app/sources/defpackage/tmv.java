package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class tmv {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[vmv.values().length];
        b = iArr;
        try {
            iArr[vmv.BOOLEAN.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            b[vmv.NULL.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            b[vmv.INT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            b[vmv.LONG.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            b[vmv.DOUBLE.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            b[vmv.STRING.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            b[vmv.LIST.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            b[vmv.OBJECT.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        int[] iArr2 = new int[umv.values().length];
        a = iArr2;
        try {
            iArr2[umv.ORIGIN_DESCRIPTION.ordinal()] = 1;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            a[umv.ORIGIN_LINE_NUMBER.ordinal()] = 2;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            a[umv.ORIGIN_END_LINE_NUMBER.ordinal()] = 3;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            a[umv.ORIGIN_TYPE.ordinal()] = 4;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            a[umv.ORIGIN_URL.ordinal()] = 5;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            a[umv.ORIGIN_RESOURCE.ordinal()] = 6;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            a[umv.ORIGIN_COMMENTS.ordinal()] = 7;
        } catch (NoSuchFieldError unused15) {
        }
        try {
            a[umv.ORIGIN_NULL_URL.ordinal()] = 8;
        } catch (NoSuchFieldError unused16) {
        }
        try {
            a[umv.ORIGIN_NULL_RESOURCE.ordinal()] = 9;
        } catch (NoSuchFieldError unused17) {
        }
        try {
            a[umv.ORIGIN_NULL_COMMENTS.ordinal()] = 10;
        } catch (NoSuchFieldError unused18) {
        }
        try {
            a[umv.END_MARKER.ordinal()] = 11;
        } catch (NoSuchFieldError unused19) {
        }
        try {
            a[umv.ROOT_VALUE.ordinal()] = 12;
        } catch (NoSuchFieldError unused20) {
        }
        try {
            a[umv.ROOT_WAS_CONFIG.ordinal()] = 13;
        } catch (NoSuchFieldError unused21) {
        }
        try {
            a[umv.VALUE_DATA.ordinal()] = 14;
        } catch (NoSuchFieldError unused22) {
        }
        try {
            a[umv.VALUE_ORIGIN.ordinal()] = 15;
        } catch (NoSuchFieldError unused23) {
        }
        try {
            a[umv.UNKNOWN.ordinal()] = 16;
        } catch (NoSuchFieldError unused24) {
        }
    }
}
