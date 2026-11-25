package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class peq {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[qeq.values().length];
        try {
            iArr[qeq.ParkAccessibility.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[qeq.ParkHoursContact.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[qeq.ParkPassesFees.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[qeq.ContactPhone.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[qeq.External.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[qeq.ParkAlerts.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        a = iArr;
    }
}
