package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class o4r {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[s4r.values().length];
        a = iArr;
        try {
            iArr[s4r.FIT_CENTER.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[s4r.FILL_CENTER.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[s4r.FIT_END.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            a[s4r.FILL_END.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            a[s4r.FIT_START.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            a[s4r.FILL_START.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
    }
}
