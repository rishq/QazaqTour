package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class zxp {
    public static final zxp Daily;
    public static final zxp DailyDayUse;
    public static final zxp DayUse;
    public static final zxp LotteryWindow;
    public static final zxp LotteryWindowDayUse;
    public static final zxp QuotaOnly;
    public static final zxp Seasonal;
    public static final zxp Ticket;
    public static final zxp Unknown;
    public static final /* synthetic */ zxp[] b;
    public static final /* synthetic */ yra c;

    static {
        zxp zxpVar = new zxp("Daily", 0);
        Daily = zxpVar;
        zxp zxpVar2 = new zxp("Seasonal", 1);
        Seasonal = zxpVar2;
        zxp zxpVar3 = new zxp("Ticket", 2);
        Ticket = zxpVar3;
        zxp zxpVar4 = new zxp("LotteryWindow", 3);
        LotteryWindow = zxpVar4;
        zxp zxpVar5 = new zxp("DayUse", 4);
        DayUse = zxpVar5;
        zxp zxpVar6 = new zxp("DailyDayUse", 5);
        DailyDayUse = zxpVar6;
        zxp zxpVar7 = new zxp("LotteryWindowDayUse", 6);
        LotteryWindowDayUse = zxpVar7;
        zxp zxpVar8 = new zxp("QuotaOnly", 7);
        QuotaOnly = zxpVar8;
        zxp zxpVar9 = new zxp("Unknown", 8);
        Unknown = zxpVar9;
        zxp[] zxpVarArr = {zxpVar, zxpVar2, zxpVar3, zxpVar4, zxpVar5, zxpVar6, zxpVar7, zxpVar8, zxpVar9};
        b = zxpVarArr;
        c = new yra(zxpVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static zxp valueOf(String str) {
        return (zxp) Enum.valueOf(zxp.class, str);
    }

    public static zxp[] values() {
        return (zxp[]) b.clone();
    }
}
