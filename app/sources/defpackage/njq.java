package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class njq {
    public static final njq Before;
    public static final njq Destination;
    public static final njq Enrichment;
    public static final njq Observe;
    public static final njq Utility;
    public static final /* synthetic */ njq[] b;
    public static final /* synthetic */ yra c;

    static {
        njq njqVar = new njq("Before", 0);
        Before = njqVar;
        njq njqVar2 = new njq("Enrichment", 1);
        Enrichment = njqVar2;
        njq njqVar3 = new njq("Destination", 2);
        Destination = njqVar3;
        njq njqVar4 = new njq("Utility", 3);
        Utility = njqVar4;
        njq njqVar5 = new njq("Observe", 4);
        Observe = njqVar5;
        njq[] njqVarArr = {njqVar, njqVar2, njqVar3, njqVar4, njqVar5};
        b = njqVarArr;
        c = new yra(njqVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static njq valueOf(String str) {
        return (njq) Enum.valueOf(njq.class, str);
    }

    public static njq[] values() {
        return (njq[]) b.clone();
    }
}
