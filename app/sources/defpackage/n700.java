package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class n700 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[k600.values().length];
        try {
            iArr[k600.Easy.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[k600.Moderate.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[k600.Hard.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[k600.Strenuous.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        a = iArr;
    }
}
