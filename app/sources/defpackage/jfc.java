package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class jfc {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[smx.values().length];
        try {
            iArr[smx.Android.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[smx.Web.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[smx.IOS.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        a = iArr;
        int[] iArr2 = new int[ifc.values().length];
        try {
            iArr2[ifc.FeatureBenefits.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[ifc.Retention.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        b = iArr2;
    }
}
