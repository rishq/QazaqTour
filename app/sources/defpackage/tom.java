package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'DrivingDirections' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class tom {
    public static final tom Activity;
    public static final tom AddRoute;
    public static final tom AddWaypoint;
    public static final tom ChangeRoute;
    public static final tom DeviceConnectionCoros;
    public static final tom DeviceConnectionGarmin;
    public static final tom DeviceConnectionNone;
    public static final tom DrivingDirections;
    public static final tom GPSDetails;
    public static final tom LiveShare;
    public static final tom MinimizeNavigation;
    public static final tom NavigationSettings;
    public static final tom OnTrailDirections;
    public static final tom PersistentFooterDrivingDirections;
    public static final tom RouteOverview;
    public static final tom Share;
    public static final tom TrailOverview;
    public static final tom WrongTurnAlerts;
    public static final /* synthetic */ tom[] c;
    public static final /* synthetic */ yra d;
    public final et9 b;

    static {
        tom tomVar = new tom("Activity", 0, et9.Activity);
        Activity = tomVar;
        tom tomVar2 = new tom("AddRoute", 1, et9.AddRoute);
        AddRoute = tomVar2;
        tom tomVar3 = new tom("AddWaypoint", 2, et9.AddWaypoint);
        AddWaypoint = tomVar3;
        tom tomVar4 = new tom("ChangeRoute", 3, et9.ChangeRoute);
        ChangeRoute = tomVar4;
        et9 et9Var = et9.DrivingDirections;
        tom tomVar5 = new tom("DrivingDirections", 4, et9Var);
        DrivingDirections = tomVar5;
        tom tomVar6 = new tom("PersistentFooterDrivingDirections", 5, et9Var);
        PersistentFooterDrivingDirections = tomVar6;
        tom tomVar7 = new tom("GPSDetails", 6, et9.GpsDetails);
        GPSDetails = tomVar7;
        tom tomVar8 = new tom("LiveShare", 7, et9.LiveShare);
        LiveShare = tomVar8;
        et9 et9Var2 = et9.TrailOverview;
        tom tomVar9 = new tom("RouteOverview", 8, et9Var2);
        RouteOverview = tomVar9;
        tom tomVar10 = new tom("Share", 9, et9.Share);
        Share = tomVar10;
        tom tomVar11 = new tom("TrailOverview", 10, et9Var2);
        TrailOverview = tomVar11;
        tom tomVar12 = new tom("WrongTurnAlerts", 11, et9.Alerts);
        WrongTurnAlerts = tomVar12;
        tom tomVar13 = new tom("MinimizeNavigation", 12, et9.MinimizeNavigation);
        MinimizeNavigation = tomVar13;
        tom tomVar14 = new tom("NavigationSettings", 13, et9.NavigationSettings);
        NavigationSettings = tomVar14;
        tom tomVar15 = new tom("OnTrailDirections", 14, et9.OnTrailDirections);
        OnTrailDirections = tomVar15;
        tom tomVar16 = new tom("DeviceConnectionCoros", 15, et9.DeviceConnectionCoros);
        DeviceConnectionCoros = tomVar16;
        tom tomVar17 = new tom("DeviceConnectionGarmin", 16, et9.DeviceConnectionGarmin);
        DeviceConnectionGarmin = tomVar17;
        tom tomVar18 = new tom("DeviceConnectionNone", 17, et9.DeviceConnections);
        DeviceConnectionNone = tomVar18;
        tom[] tomVarArr = {tomVar, tomVar2, tomVar3, tomVar4, tomVar5, tomVar6, tomVar7, tomVar8, tomVar9, tomVar10, tomVar11, tomVar12, tomVar13, tomVar14, tomVar15, tomVar16, tomVar17, tomVar18};
        c = tomVarArr;
        d = new yra(tomVarArr);
    }

    public tom(String str, int i, et9 et9Var) {
        super(str, i);
        this.b = et9Var;
    }

    public static wra getEntries() {
        return d;
    }

    public static tom valueOf(String str) {
        return (tom) Enum.valueOf(tom.class, str);
    }

    public static tom[] values() {
        return (tom[]) c.clone();
    }

    public final et9 getAnalyticsSection() {
        return this.b;
    }
}
