package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class gnp {
    public static final gnp Contact;
    public static final gnp Divider;
    public static final gnp Header;
    public static final gnp HoursSummary;
    public static final gnp HoursWeekly;
    public static final gnp PassFee;
    public static final gnp TextBlock;
    public static final gnp TextBlockExpandable;
    public static final /* synthetic */ gnp[] b;
    public static final /* synthetic */ yra c;

    static {
        gnp gnpVar = new gnp("Header", 0);
        Header = gnpVar;
        gnp gnpVar2 = new gnp("Divider", 1);
        Divider = gnpVar2;
        gnp gnpVar3 = new gnp("TextBlock", 2);
        TextBlock = gnpVar3;
        gnp gnpVar4 = new gnp("TextBlockExpandable", 3);
        TextBlockExpandable = gnpVar4;
        gnp gnpVar5 = new gnp("HoursSummary", 4);
        HoursSummary = gnpVar5;
        gnp gnpVar6 = new gnp("HoursWeekly", 5);
        HoursWeekly = gnpVar6;
        gnp gnpVar7 = new gnp("Contact", 6);
        Contact = gnpVar7;
        gnp gnpVar8 = new gnp("PassFee", 7);
        PassFee = gnpVar8;
        gnp[] gnpVarArr = {gnpVar, gnpVar2, gnpVar3, gnpVar4, gnpVar5, gnpVar6, gnpVar7, gnpVar8};
        b = gnpVarArr;
        c = new yra(gnpVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static gnp valueOf(String str) {
        return (gnp) Enum.valueOf(gnp.class, str);
    }

    public static gnp[] values() {
        return (gnp[]) b.clone();
    }
}
