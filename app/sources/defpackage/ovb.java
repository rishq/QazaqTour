package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ovb {
    public static final ovb BestMatch;
    public static final ovb Closest;
    public static final ovb MostPopular;
    public static final ovb NewlyAdded;
    public static final ovb Seasonal;
    public static final /* synthetic */ ovb[] b;
    public static final /* synthetic */ yra c;

    static {
        ovb ovbVar = new ovb("BestMatch", 0);
        BestMatch = ovbVar;
        ovb ovbVar2 = new ovb("Closest", 1);
        Closest = ovbVar2;
        ovb ovbVar3 = new ovb("MostPopular", 2);
        MostPopular = ovbVar3;
        ovb ovbVar4 = new ovb("NewlyAdded", 3);
        NewlyAdded = ovbVar4;
        ovb ovbVar5 = new ovb("Seasonal", 4);
        Seasonal = ovbVar5;
        ovb[] ovbVarArr = {ovbVar, ovbVar2, ovbVar3, ovbVar4, ovbVar5};
        b = ovbVarArr;
        c = new yra(ovbVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static ovb valueOf(String str) {
        return (ovb) Enum.valueOf(ovb.class, str);
    }

    public static ovb[] values() {
        return (ovb[]) b.clone();
    }
}
