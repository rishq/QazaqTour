package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class bwy {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[bsb.values().length];
        try {
            iArr[bsb.Easy.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[bsb.Moderate.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[bsb.Hard.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[bsb.Strenuous.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        a = iArr;
    }
}
