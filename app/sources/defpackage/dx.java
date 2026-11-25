package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class dx {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[ex.values().length];
        try {
            iArr[ex.Danger.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ex.Closure.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ex.Caution.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[ex.Info.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        a = iArr;
    }
}
