package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kvb {
    public static final kvb QazaqTourSort;
    public static final kvb Closest;
    public static final kvb MostPopular;
    public static final kvb NewlyAdded;
    public static final kvb Seasonal;
    public static final /* synthetic */ kvb[] b;
    public static final /* synthetic */ yra c;

    static {
        kvb kvbVar = new kvb("QazaqTourSort", 0);
        QazaqTourSort = kvbVar;
        kvb kvbVar2 = new kvb("MostPopular", 1);
        MostPopular = kvbVar2;
        kvb kvbVar3 = new kvb("Closest", 2);
        Closest = kvbVar3;
        kvb kvbVar4 = new kvb("NewlyAdded", 3);
        NewlyAdded = kvbVar4;
        kvb kvbVar5 = new kvb("Seasonal", 4);
        Seasonal = kvbVar5;
        kvb[] kvbVarArr = {kvbVar, kvbVar2, kvbVar3, kvbVar4, kvbVar5};
        b = kvbVarArr;
        c = new yra(kvbVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static kvb valueOf(String str) {
        return (kvb) Enum.valueOf(kvb.class, str);
    }

    public static kvb[] values() {
        return (kvb[]) b.clone();
    }
}
