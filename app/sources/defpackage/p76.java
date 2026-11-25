package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class p76 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[v86.values().length];
        a = iArr;
        try {
            iArr[v86.FIXED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[v86.WRAP_CONTENT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[v86.MATCH_PARENT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            a[v86.MATCH_CONSTRAINT.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
