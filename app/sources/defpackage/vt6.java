package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class vt6 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[ut6.values().length];
        try {
            iArr[ut6.ListDeleted.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ut6.ListLeft.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ut6.RequiresOwnershipTransfer.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        a = iArr;
    }
}
