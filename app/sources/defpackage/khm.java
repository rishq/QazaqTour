package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class khm {
    public static final khm NavFree;
    public static final khm SpottyService;
    public static final khm TrailConditions;
    public static final khm WrongTurn;
    public static final /* synthetic */ khm[] b;
    public static final /* synthetic */ yra c;

    static {
        khm khmVar = new khm("SpottyService", 0);
        SpottyService = khmVar;
        khm khmVar2 = new khm("WrongTurn", 1);
        WrongTurn = khmVar2;
        khm khmVar3 = new khm("TrailConditions", 2);
        TrailConditions = khmVar3;
        khm khmVar4 = new khm("NavFree", 3);
        NavFree = khmVar4;
        khm[] khmVarArr = {khmVar, khmVar2, khmVar3, khmVar4};
        b = khmVarArr;
        c = new yra(khmVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static khm valueOf(String str) {
        return (khm) Enum.valueOf(khm.class, str);
    }

    public static khm[] values() {
        return (khm[]) b.clone();
    }
}
