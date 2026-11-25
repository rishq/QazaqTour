package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class ps5 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[sr5.values().length];
        a = iArr;
        try {
            iArr[sr5.URL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[sr5.FILE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[sr5.CLASSPATH.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            a[sr5.HEURISTIC.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
