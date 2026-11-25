package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'Unknown' uses external variables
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
public final class et9 {
    public static final et9 Activity;
    public static final et9 AddRoute;
    public static final et9 AddWaypoint;
    public static final et9 Alerts;
    public static final et9 AutoPause;
    public static final et9 ChangePrivacyLevel;
    public static final et9 ChangeRoute;
    public static final et9 ClimbList;
    public static final et9 DeviceConnectionCoros;
    public static final et9 DeviceConnectionGarmin;
    public static final et9 DeviceConnections;
    public static final et9 DrivingDirections;
    public static final et9 GpsDetails;
    public static final et9 LiveShare;
    public static final et9 MinimizeNavigation;
    public static final et9 NavigationSettings;
    public static final et9 OnTrailDirections;
    public static final et9 Share;
    public static final et9 TrailOverview;
    public static final et9 Unknown;
    public static final /* synthetic */ et9[] c;
    public static final /* synthetic */ yra d;
    public final km0 b;

    static {
        km0 km0Var = km0.Unknown;
        et9 et9Var = new et9("Unknown", 0, km0Var);
        Unknown = et9Var;
        et9 et9Var2 = new et9("Activity", 1, km0.Activity);
        Activity = et9Var2;
        et9 et9Var3 = new et9("AddRoute", 2, km0.AddRoute);
        AddRoute = et9Var3;
        et9 et9Var4 = new et9("AddWaypoint", 3, km0.AddWaypoint);
        AddWaypoint = et9Var4;
        et9 et9Var5 = new et9("Alerts", 4, km0.Alerts);
        Alerts = et9Var5;
        et9 et9Var6 = new et9("ChangePrivacyLevel", 5, km0.ChangePrivacyLevel);
        ChangePrivacyLevel = et9Var6;
        et9 et9Var7 = new et9("ChangeRoute", 6, km0.ChangeRoute);
        ChangeRoute = et9Var7;
        et9 et9Var8 = new et9("ClimbList", 7, km0.ClimbList);
        ClimbList = et9Var8;
        et9 et9Var9 = new et9("DrivingDirections", 8, km0.DrivingDirections);
        DrivingDirections = et9Var9;
        et9 et9Var10 = new et9("GpsDetails", 9, km0.GpsDetails);
        GpsDetails = et9Var10;
        et9 et9Var11 = new et9("LiveShare", 10, km0.LiveShare);
        LiveShare = et9Var11;
        et9 et9Var12 = new et9("Share", 11, km0.Share);
        Share = et9Var12;
        et9 et9Var13 = new et9("TrailOverview", 12, km0.TrailOverview);
        TrailOverview = et9Var13;
        et9 et9Var14 = new et9("AutoPause", 13, km0.AutoPause);
        AutoPause = et9Var14;
        et9 et9Var15 = new et9("MinimizeNavigation", 14, km0Var);
        MinimizeNavigation = et9Var15;
        et9 et9Var16 = new et9("OnTrailDirections", 15, km0.RouteDirections);
        OnTrailDirections = et9Var16;
        km0 km0Var2 = km0.ConnectWatch;
        et9 et9Var17 = new et9("DeviceConnections", 16, km0Var2);
        DeviceConnections = et9Var17;
        et9 et9Var18 = new et9("DeviceConnectionCoros", 17, km0Var2);
        DeviceConnectionCoros = et9Var18;
        et9 et9Var19 = new et9("DeviceConnectionGarmin", 18, km0Var2);
        DeviceConnectionGarmin = et9Var19;
        et9 et9Var20 = new et9("NavigationSettings", 19, km0.NavigationSettings);
        NavigationSettings = et9Var20;
        et9[] et9VarArr = {et9Var, et9Var2, et9Var3, et9Var4, et9Var5, et9Var6, et9Var7, et9Var8, et9Var9, et9Var10, et9Var11, et9Var12, et9Var13, et9Var14, et9Var15, et9Var16, et9Var17, et9Var18, et9Var19, et9Var20};
        c = et9VarArr;
        d = new yra(et9VarArr);
    }

    public et9(String str, int i, km0 km0Var) {
        super(str, i);
        this.b = km0Var;
    }

    public static wra getEntries() {
        return d;
    }

    public static et9 valueOf(String str) {
        return (et9) Enum.valueOf(et9.class, str);
    }

    public static et9[] values() {
        return (et9[]) c.clone();
    }

    public final km0 getAnalyticsValue$navigator_ui() {
        return this.b;
    }
}
