package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ddi {
    public static final ddi ContactPhone;
    public static final ddi External;
    public static final ddi ParkAccessibility;
    public static final ddi ParkAlerts;
    public static final ddi ParkHoursContact;
    public static final ddi ParkPassesFees;
    public static final /* synthetic */ ddi[] b;
    public static final /* synthetic */ yra c;

    static {
        ddi ddiVar = new ddi("ContactPhone", 0);
        ContactPhone = ddiVar;
        ddi ddiVar2 = new ddi("External", 1);
        External = ddiVar2;
        ddi ddiVar3 = new ddi("ParkAccessibility", 2);
        ParkAccessibility = ddiVar3;
        ddi ddiVar4 = new ddi("ParkAlerts", 3);
        ParkAlerts = ddiVar4;
        ddi ddiVar5 = new ddi("ParkHoursContact", 4);
        ParkHoursContact = ddiVar5;
        ddi ddiVar6 = new ddi("ParkPassesFees", 5);
        ParkPassesFees = ddiVar6;
        ddi[] ddiVarArr = {ddiVar, ddiVar2, ddiVar3, ddiVar4, ddiVar5, ddiVar6};
        b = ddiVarArr;
        c = new yra(ddiVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static ddi valueOf(String str) {
        return (ddi) Enum.valueOf(ddi.class, str);
    }

    public static ddi[] values() {
        return (ddi[]) b.clone();
    }
}
