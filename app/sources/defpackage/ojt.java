package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class ojt {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[pjt.values().length];
        try {
            iArr[pjt.EditViaActivityDetails.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[pjt.EditViaDeepLinkTrailDetails.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[pjt.EditViaProfile.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[pjt.EditViaTrailDetails.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[pjt.NewViaPostNavigator.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[pjt.NewViaTrailDetailsCta.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[pjt.Unknown.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        a = iArr;
    }
}
