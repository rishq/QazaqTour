package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class rop {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[et5.values().length];
        a = iArr;
        try {
            iArr[et5.JSON.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[et5.CONF.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[et5.PROPERTIES.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
