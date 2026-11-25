package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pbe {
    public static final pbe PAGEABLE;
    public static final pbe TOUR;
    public static final /* synthetic */ pbe[] b;
    public static final /* synthetic */ yra c;

    static {
        pbe pbeVar = new pbe("PAGEABLE", 0);
        PAGEABLE = pbeVar;
        pbe pbeVar2 = new pbe("TOUR", 1);
        TOUR = pbeVar2;
        pbe[] pbeVarArr = {pbeVar, pbeVar2};
        b = pbeVarArr;
        c = new yra(pbeVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static pbe valueOf(String str) {
        return (pbe) Enum.valueOf(pbe.class, str);
    }

    public static pbe[] values() {
        return (pbe[]) b.clone();
    }
}
