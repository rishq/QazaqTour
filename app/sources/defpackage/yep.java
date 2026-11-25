package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class yep {
    public static final yep ContactPhone;
    public static final yep External;
    public static final yep ParkAccessibility;
    public static final yep ParkAlerts;
    public static final yep ParkHoursContact;
    public static final yep ParkPassesFees;
    public static final /* synthetic */ yep[] b;
    public static final /* synthetic */ yra c;

    static {
        yep yepVar = new yep("ContactPhone", 0);
        ContactPhone = yepVar;
        yep yepVar2 = new yep("External", 1);
        External = yepVar2;
        yep yepVar3 = new yep("ParkAccessibility", 2);
        ParkAccessibility = yepVar3;
        yep yepVar4 = new yep("ParkAlerts", 3);
        ParkAlerts = yepVar4;
        yep yepVar5 = new yep("ParkHoursContact", 4);
        ParkHoursContact = yepVar5;
        yep yepVar6 = new yep("ParkPassesFees", 5);
        ParkPassesFees = yepVar6;
        yep[] yepVarArr = {yepVar, yepVar2, yepVar3, yepVar4, yepVar5, yepVar6};
        b = yepVarArr;
        c = new yra(yepVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static yep valueOf(String str) {
        return (yep) Enum.valueOf(yep.class, str);
    }

    public static yep[] values() {
        return (yep[]) b.clone();
    }
}
