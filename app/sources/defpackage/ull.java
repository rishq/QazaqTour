package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class ull {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[xgg.values().length];
        try {
            iArr[xgg.PaywallUpsell.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[xgg.NavigationUpsell.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[xgg.SmartDownloadsUpsell.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[xgg.PostAuthUpsell.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[xgg.FeatureIntro.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[xgg.OtherUpsell.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[xgg.None.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        a = iArr;
    }
}
