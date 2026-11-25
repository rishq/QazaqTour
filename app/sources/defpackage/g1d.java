package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class g1d {
    public static final g1d ACTIVITY;
    public static final g1d ALL;
    public static final g1d ATTRACTIONS;
    public static final g1d DIFFICULTY;
    public static final g1d DISTANCE_AWAY;
    public static final g1d ELEVATION_GAIN;
    public static final g1d HIGHEST_POINT;
    public static final g1d LENGTH;
    public static final g1d RATING;
    public static final g1d ROUTE_TYPE;
    public static final g1d SAVED_AND_COMPLETED;
    public static final g1d SUITABILITY;
    public static final g1d TRAIL_TRAFFIC;
    public static final /* synthetic */ g1d[] b;
    public static final /* synthetic */ yra c;

    static {
        g1d g1dVar = new g1d("ACTIVITY", 0);
        ACTIVITY = g1dVar;
        g1d g1dVar2 = new g1d("DIFFICULTY", 1);
        DIFFICULTY = g1dVar2;
        g1d g1dVar3 = new g1d("LENGTH", 2);
        LENGTH = g1dVar3;
        g1d g1dVar4 = new g1d("ELEVATION_GAIN", 3);
        ELEVATION_GAIN = g1dVar4;
        g1d g1dVar5 = new g1d("HIGHEST_POINT", 4);
        HIGHEST_POINT = g1dVar5;
        g1d g1dVar6 = new g1d("SUITABILITY", 5);
        SUITABILITY = g1dVar6;
        g1d g1dVar7 = new g1d("ATTRACTIONS", 6);
        ATTRACTIONS = g1dVar7;
        g1d g1dVar8 = new g1d("ROUTE_TYPE", 7);
        ROUTE_TYPE = g1dVar8;
        g1d g1dVar9 = new g1d("RATING", 8);
        RATING = g1dVar9;
        g1d g1dVar10 = new g1d("TRAIL_TRAFFIC", 9);
        TRAIL_TRAFFIC = g1dVar10;
        g1d g1dVar11 = new g1d("SAVED_AND_COMPLETED", 10);
        SAVED_AND_COMPLETED = g1dVar11;
        g1d g1dVar12 = new g1d("DISTANCE_AWAY", 11);
        DISTANCE_AWAY = g1dVar12;
        g1d g1dVar13 = new g1d("ALL", 12);
        ALL = g1dVar13;
        g1d[] g1dVarArr = {g1dVar, g1dVar2, g1dVar3, g1dVar4, g1dVar5, g1dVar6, g1dVar7, g1dVar8, g1dVar9, g1dVar10, g1dVar11, g1dVar12, g1dVar13};
        b = g1dVarArr;
        c = new yra(g1dVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static g1d valueOf(String str) {
        return (g1d) Enum.valueOf(g1d.class, str);
    }

    public static g1d[] values() {
        return (g1d[]) b.clone();
    }
}
