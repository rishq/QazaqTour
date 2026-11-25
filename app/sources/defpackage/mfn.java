package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class mfn {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[lfn.values().length];
        try {
            iArr[lfn.PreLaunch.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[lfn.PostLaunch.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        a = iArr;
    }
}
