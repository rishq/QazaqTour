package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xom {
    public static final xom Default;
    public static final xom Poi;
    public static final xom RouteDirectionsCueSheet;
    public static final xom WaypointCategorySelection;
    public static final xom WaypointEdit;
    public static final xom WaypointPage;
    public static final /* synthetic */ xom[] b;
    public static final /* synthetic */ yra c;

    static {
        xom xomVar = new xom("Default", 0);
        Default = xomVar;
        xom xomVar2 = new xom("Poi", 1);
        Poi = xomVar2;
        xom xomVar3 = new xom("WaypointPage", 2);
        WaypointPage = xomVar3;
        xom xomVar4 = new xom("WaypointEdit", 3);
        WaypointEdit = xomVar4;
        xom xomVar5 = new xom("WaypointCategorySelection", 4);
        WaypointCategorySelection = xomVar5;
        xom xomVar6 = new xom("RouteDirectionsCueSheet", 5);
        RouteDirectionsCueSheet = xomVar6;
        xom[] xomVarArr = {xomVar, xomVar2, xomVar3, xomVar4, xomVar5, xomVar6};
        b = xomVarArr;
        c = new yra(xomVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static xom valueOf(String str) {
        return (xom) Enum.valueOf(xom.class, str);
    }

    public static xom[] values() {
        return (xom[]) b.clone();
    }

    public final boolean isEditingWaypoint() {
        return this == WaypointEdit || this == WaypointCategorySelection;
    }
}
