package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kob {
    public static final kob Loop;
    public static final kob OutAndBack;
    public static final kob PointToPoint;
    public static final /* synthetic */ kob[] b;
    public static final /* synthetic */ yra c;

    static {
        kob kobVar = new kob("OutAndBack", 0);
        OutAndBack = kobVar;
        kob kobVar2 = new kob("Loop", 1);
        Loop = kobVar2;
        kob kobVar3 = new kob("PointToPoint", 2);
        PointToPoint = kobVar3;
        kob[] kobVarArr = {kobVar, kobVar2, kobVar3};
        b = kobVarArr;
        c = new yra(kobVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static kob valueOf(String str) {
        return (kob) Enum.valueOf(kob.class, str);
    }

    public static kob[] values() {
        return (kob[]) b.clone();
    }
}
