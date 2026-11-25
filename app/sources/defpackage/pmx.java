package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class pmx {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[smx.values().length];
        try {
            iArr[smx.IOS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[smx.Web.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[smx.Android.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        a = iArr;
    }
}
