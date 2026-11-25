package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class t2g {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[kxy.values().length];
        a = iArr;
        try {
            iArr[kxy.Comment.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[kxy.Doctype.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[kxy.StartTag.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            a[kxy.EndTag.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            a[kxy.Character.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            a[kxy.EOF.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
    }
}
