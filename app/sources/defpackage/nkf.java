package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class nkf {
    public static final nkf ReviewSearchResults;
    public static final nkf ReviewsFilterScreen;
    public static final nkf TrailDetailsPage;
    public static final /* synthetic */ nkf[] b;
    public static final /* synthetic */ yra c;

    static {
        nkf nkfVar = new nkf("TrailDetailsPage", 0);
        TrailDetailsPage = nkfVar;
        nkf nkfVar2 = new nkf("ReviewsFilterScreen", 1);
        ReviewsFilterScreen = nkfVar2;
        nkf nkfVar3 = new nkf("ReviewSearchResults", 2);
        ReviewSearchResults = nkfVar3;
        nkf[] nkfVarArr = {nkfVar, nkfVar2, nkfVar3};
        b = nkfVarArr;
        c = new yra(nkfVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static nkf valueOf(String str) {
        return (nkf) Enum.valueOf(nkf.class, str);
    }

    public static nkf[] values() {
        return (nkf[]) b.clone();
    }
}
