package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class wx60 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[gq60.values().length];
        a = iArr;
        try {
            iArr[gq60.POLICY.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[gq60.GRANTED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[gq60.DENIED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            a[gq60.UNINITIALIZED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
