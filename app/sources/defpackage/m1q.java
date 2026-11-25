package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class m1q {
    public static final m1q AngelsLanding;
    public static final m1q BookingNotOpenYet;
    public static final m1q BookingOpen;
    public static final m1q Disabled;
    public static final m1q NoLotteryInfo;
    public static final m1q NoPermits;
    public static final m1q ReminderSet;
    public static final m1q RequestFailure;
    public static final /* synthetic */ m1q[] b;
    public static final /* synthetic */ yra c;

    static {
        m1q m1qVar = new m1q("Disabled", 0);
        Disabled = m1qVar;
        m1q m1qVar2 = new m1q("BookingOpen", 1);
        BookingOpen = m1qVar2;
        m1q m1qVar3 = new m1q("BookingNotOpenYet", 2);
        BookingNotOpenYet = m1qVar3;
        m1q m1qVar4 = new m1q("ReminderSet", 3);
        ReminderSet = m1qVar4;
        m1q m1qVar5 = new m1q("NoPermits", 4);
        NoPermits = m1qVar5;
        m1q m1qVar6 = new m1q("NoLotteryInfo", 5);
        NoLotteryInfo = m1qVar6;
        m1q m1qVar7 = new m1q("AngelsLanding", 6);
        AngelsLanding = m1qVar7;
        m1q m1qVar8 = new m1q("RequestFailure", 7);
        RequestFailure = m1qVar8;
        m1q[] m1qVarArr = {m1qVar, m1qVar2, m1qVar3, m1qVar4, m1qVar5, m1qVar6, m1qVar7, m1qVar8};
        b = m1qVarArr;
        c = new yra(m1qVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static m1q valueOf(String str) {
        return (m1q) Enum.valueOf(m1q.class, str);
    }

    public static m1q[] values() {
        return (m1q[]) b.clone();
    }
}
