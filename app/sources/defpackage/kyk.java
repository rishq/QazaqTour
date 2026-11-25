package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class kyk {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[jyk.values().length];
        try {
            iArr[jyk.ActivityCard.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[jyk.ActivityDetailsRecap.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[jyk.PostActivityToast.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[jyk.PushNotification.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[jyk.MemoryShareRecap.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[jyk.ActivityDetailsShare.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        a = iArr;
    }
}
