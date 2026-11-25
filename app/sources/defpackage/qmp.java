package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class qmp {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[pmp.b.c.values().length];
        try {
            iArr[pmp.b.c.Header.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[pmp.b.c.Divider.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[pmp.b.c.TextBlock.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[pmp.b.c.TextBlockExpandable.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[pmp.b.c.HoursSummary.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[pmp.b.c.HoursWeekly.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[pmp.b.c.Contact.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr[pmp.b.c.PassFee.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        a = iArr;
        int[] iArr2 = new int[pmp.b.C0092b.a.values().length];
        try {
            iArr2[pmp.b.C0092b.a.ContactPhone.ordinal()] = 1;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr2[pmp.b.C0092b.a.External.ordinal()] = 2;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr2[pmp.b.C0092b.a.ParkAccessibility.ordinal()] = 3;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr2[pmp.b.C0092b.a.ParkAlerts.ordinal()] = 4;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr2[pmp.b.C0092b.a.ParkHoursContact.ordinal()] = 5;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            iArr2[pmp.b.C0092b.a.ParkPassesFees.ordinal()] = 6;
        } catch (NoSuchFieldError unused14) {
        }
        b = iArr2;
    }
}
