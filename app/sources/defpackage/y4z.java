package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class y4z {
    public static final y4z Activity;
    public static final y4z CustomRouteList;
    public static final y4z ExploreList;
    public static final y4z ExploreMap;
    public static final y4z ForYou;
    public static final y4z Navigator;
    public static final y4z ObservationsCamera;
    public static final y4z RecordingDetail;
    public static final y4z Saved;
    public static final y4z TrailDetail;
    public static final /* synthetic */ y4z[] b;
    public static final /* synthetic */ yra c;

    static {
        y4z y4zVar = new y4z("ExploreMap", 0);
        ExploreMap = y4zVar;
        y4z y4zVar2 = new y4z("ExploreList", 1);
        ExploreList = y4zVar2;
        y4z y4zVar3 = new y4z("TrailDetail", 2);
        TrailDetail = y4zVar3;
        y4z y4zVar4 = new y4z("Navigator", 3);
        Navigator = y4zVar4;
        y4z y4zVar5 = new y4z("ObservationsCamera", 4);
        ObservationsCamera = y4zVar5;
        y4z y4zVar6 = new y4z("CustomRouteList", 5);
        CustomRouteList = y4zVar6;
        y4z y4zVar7 = new y4z("RecordingDetail", 6);
        RecordingDetail = y4zVar7;
        y4z y4zVar8 = new y4z("Saved", 7);
        Saved = y4zVar8;
        y4z y4zVar9 = new y4z("Activity", 8);
        Activity = y4zVar9;
        y4z y4zVar10 = new y4z("ForYou", 9);
        ForYou = y4zVar10;
        y4z[] y4zVarArr = {y4zVar, y4zVar2, y4zVar3, y4zVar4, y4zVar5, y4zVar6, y4zVar7, y4zVar8, y4zVar9, y4zVar10};
        b = y4zVarArr;
        c = new yra(y4zVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static y4z valueOf(String str) {
        return (y4z) Enum.valueOf(y4z.class, str);
    }

    public static y4z[] values() {
        return (y4z[]) b.clone();
    }
}
