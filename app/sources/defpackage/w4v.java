package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class w4v {
    public static final w4v ExploreCollection;
    public static final w4v Filter;
    public static final w4v Guide;
    public static final w4v NlsQuery;
    public static final w4v Page;
    public static final w4v Park;
    public static final w4v Place;
    public static final w4v Poi;
    public static final w4v SponsoredList;
    public static final w4v Trail;
    public static final /* synthetic */ w4v[] b;
    public static final /* synthetic */ yra c;

    static {
        w4v w4vVar = new w4v("Filter", 0);
        Filter = w4vVar;
        w4v w4vVar2 = new w4v("Guide", 1);
        Guide = w4vVar2;
        w4v w4vVar3 = new w4v("SponsoredList", 2);
        SponsoredList = w4vVar3;
        w4v w4vVar4 = new w4v("ExploreCollection", 3);
        ExploreCollection = w4vVar4;
        w4v w4vVar5 = new w4v("Page", 4);
        Page = w4vVar5;
        w4v w4vVar6 = new w4v("Park", 5);
        Park = w4vVar6;
        w4v w4vVar7 = new w4v("Place", 6);
        Place = w4vVar7;
        w4v w4vVar8 = new w4v("Poi", 7);
        Poi = w4vVar8;
        w4v w4vVar9 = new w4v("Trail", 8);
        Trail = w4vVar9;
        w4v w4vVar10 = new w4v("NlsQuery", 9);
        NlsQuery = w4vVar10;
        w4v[] w4vVarArr = {w4vVar, w4vVar2, w4vVar3, w4vVar4, w4vVar5, w4vVar6, w4vVar7, w4vVar8, w4vVar9, w4vVar10};
        b = w4vVarArr;
        c = new yra(w4vVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static w4v valueOf(String str) {
        return (w4v) Enum.valueOf(w4v.class, str);
    }

    public static w4v[] values() {
        return (w4v[]) b.clone();
    }
}
