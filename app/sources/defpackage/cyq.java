package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class cyq {
    public static final cyq AUTOMATIC;
    public static final cyq EXACT;
    public static final cyq INEXACT;
    public static final /* synthetic */ cyq[] b;
    public static final /* synthetic */ yra c;

    static {
        cyq cyqVar = new cyq("EXACT", 0);
        EXACT = cyqVar;
        cyq cyqVar2 = new cyq("INEXACT", 1);
        INEXACT = cyqVar2;
        cyq cyqVar3 = new cyq("AUTOMATIC", 2);
        AUTOMATIC = cyqVar3;
        cyq[] cyqVarArr = {cyqVar, cyqVar2, cyqVar3};
        b = cyqVarArr;
        c = new yra(cyqVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static cyq valueOf(String str) {
        return (cyq) Enum.valueOf(cyq.class, str);
    }

    public static cyq[] values() {
        return (cyq[]) b.clone();
    }
}
