package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class sgs {
    public static final sgs INTEGRATING;
    public static final sgs NOT_INTEGRATED;
    public static final sgs WAS_INTEGRATED;
    public static final /* synthetic */ sgs[] b;
    public static final /* synthetic */ yra c;

    static {
        sgs sgsVar = new sgs("NOT_INTEGRATED", 0);
        NOT_INTEGRATED = sgsVar;
        sgs sgsVar2 = new sgs("INTEGRATING", 1);
        INTEGRATING = sgsVar2;
        sgs sgsVar3 = new sgs("WAS_INTEGRATED", 2);
        WAS_INTEGRATED = sgsVar3;
        sgs[] sgsVarArr = {sgsVar, sgsVar2, sgsVar3};
        b = sgsVarArr;
        c = new yra(sgsVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static sgs valueOf(String str) {
        return (sgs) Enum.valueOf(sgs.class, str);
    }

    public static sgs[] values() {
        return (sgs[]) b.clone();
    }
}
