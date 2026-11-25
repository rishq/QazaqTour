package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class l3d {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[nxy.values().length];
        b = iArr;
        try {
            iArr[nxy.OK.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            b[nxy.BAD_CONFIG.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            b[nxy.AUTH_ERROR.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        int[] iArr2 = new int[lsg.values().length];
        a = iArr2;
        try {
            iArr2[lsg.OK.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            a[lsg.BAD_CONFIG.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
    }
}
