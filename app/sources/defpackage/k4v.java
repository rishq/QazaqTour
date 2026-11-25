package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class k4v {
    public static final k4v CustomRouteEditor;
    public static final k4v ExploreListView;
    public static final k4v ExploreMapView;
    public static final k4v GlobalNav;
    public static final k4v Homepage;
    public static final k4v LocationFeed;
    public static final k4v LocationPage;
    public static final k4v ParksPage;
    public static final k4v TrailPage;
    public static final k4v Unknown;
    public static final /* synthetic */ k4v[] b;
    public static final /* synthetic */ yra c;

    static {
        k4v k4vVar = new k4v("CustomRouteEditor", 0);
        CustomRouteEditor = k4vVar;
        k4v k4vVar2 = new k4v("ExploreListView", 1);
        ExploreListView = k4vVar2;
        k4v k4vVar3 = new k4v("ExploreMapView", 2);
        ExploreMapView = k4vVar3;
        k4v k4vVar4 = new k4v("GlobalNav", 3);
        GlobalNav = k4vVar4;
        k4v k4vVar5 = new k4v("Homepage", 4);
        Homepage = k4vVar5;
        k4v k4vVar6 = new k4v("LocationFeed", 5);
        LocationFeed = k4vVar6;
        k4v k4vVar7 = new k4v("LocationPage", 6);
        LocationPage = k4vVar7;
        k4v k4vVar8 = new k4v("ParksPage", 7);
        ParksPage = k4vVar8;
        k4v k4vVar9 = new k4v("TrailPage", 8);
        TrailPage = k4vVar9;
        k4v k4vVar10 = new k4v("Unknown", 9);
        Unknown = k4vVar10;
        k4v[] k4vVarArr = {k4vVar, k4vVar2, k4vVar3, k4vVar4, k4vVar5, k4vVar6, k4vVar7, k4vVar8, k4vVar9, k4vVar10};
        b = k4vVarArr;
        c = new yra(k4vVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static k4v valueOf(String str) {
        return (k4v) Enum.valueOf(k4v.class, str);
    }

    public static k4v[] values() {
        return (k4v[]) b.clone();
    }
}
