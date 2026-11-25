package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class am00 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[em00.values().length];
        try {
            iArr[em00.Day.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[em00.Month.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        a = iArr;
    }
}
