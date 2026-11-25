package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class bkz {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[cy20.values().length];
        try {
            iArr[cy20.SnowyIcy.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[cy20.Snowy.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[cy20.MuddyIcy.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[cy20.Icy.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        a = iArr;
    }
}
