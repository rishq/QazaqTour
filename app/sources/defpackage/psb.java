package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class psb {
    public static final psb BestMatch;
    public static final psb Closest;
    public static final psb MostPopular;
    public static final psb NewlyAdded;
    public static final psb Seasonal;
    public static final /* synthetic */ psb[] b;
    public static final /* synthetic */ yra c;

    static {
        psb psbVar = new psb("BestMatch", 0);
        BestMatch = psbVar;
        psb psbVar2 = new psb("Closest", 1);
        Closest = psbVar2;
        psb psbVar3 = new psb("MostPopular", 2);
        MostPopular = psbVar3;
        psb psbVar4 = new psb("NewlyAdded", 3);
        NewlyAdded = psbVar4;
        psb psbVar5 = new psb("Seasonal", 4);
        Seasonal = psbVar5;
        psb[] psbVarArr = {psbVar, psbVar2, psbVar3, psbVar4, psbVar5};
        b = psbVarArr;
        c = new yra(psbVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static psb valueOf(String str) {
        return (psb) Enum.valueOf(psb.class, str);
    }

    public static psb[] values() {
        return (psb[]) b.clone();
    }
}
