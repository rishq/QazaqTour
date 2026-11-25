package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class an60 {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;
    public static final /* synthetic */ int[] c;

    static {
        int[] iArr = new int[gy50.values().length];
        c = iArr;
        try {
            iArr[gy50.DENIED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            c[gy50.GRANTED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        int[] iArr2 = new int[hy50.values().length];
        b = iArr2;
        try {
            iArr2[hy50.AD_STORAGE.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            b[hy50.ANALYTICS_STORAGE.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            b[hy50.AD_USER_DATA.ordinal()] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            b[hy50.AD_PERSONALIZATION.ordinal()] = 4;
        } catch (NoSuchFieldError unused6) {
        }
        int[] iArr3 = new int[i170.values().length];
        a = iArr3;
        try {
            iArr3[i170.zza.ordinal()] = 1;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            a[i170.zzb.ordinal()] = 2;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            a[i170.zze.ordinal()] = 3;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            a[i170.zzd.ordinal()] = 4;
        } catch (NoSuchFieldError unused10) {
        }
    }
}
