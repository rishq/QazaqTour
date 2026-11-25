package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class sgm {
    public static final sgm ACTIVITY_MAP;
    public static final sgm CLEAR_ROUTE;
    public static final sgm CUSTOM_ROUTE;
    public static final sgm DEEPLINK;
    public static final sgm LIVE_SHARE;
    public static final sgm MAP_CARD;
    public static final sgm MAP_INSET;
    public static final sgm MAP_OVERFLOW_MENU;
    public static final sgm NAVIGATOR_MAP_INSET;
    public static final sgm NAVIGATOR_NEARBY_TRAILS_PIN;
    public static final sgm NAVIGATOR_ROUTE_PICKER;
    public static final sgm NAVIGATOR_SUGGESTED_TRAIL_PILL;
    public static final sgm NAVIGATOR_TAKE_ME_THERE;
    public static final sgm PREFERENCES_MANAGER_UNKNOWN;
    public static final sgm STATIC_MAP;
    public static final sgm TRAIL_DETAILS_PAGE;
    public static final sgm VIEW_STATE_EMPTY_DEFAULT;
    public static final sgm WEARABLE;
    public static final /* synthetic */ sgm[] b;
    public static final /* synthetic */ yra c;

    static {
        sgm sgmVar = new sgm("MAP_CARD", 0);
        MAP_CARD = sgmVar;
        sgm sgmVar2 = new sgm("MAP_INSET", 1);
        MAP_INSET = sgmVar2;
        sgm sgmVar3 = new sgm("MAP_OVERFLOW_MENU", 2);
        MAP_OVERFLOW_MENU = sgmVar3;
        sgm sgmVar4 = new sgm("STATIC_MAP", 3);
        STATIC_MAP = sgmVar4;
        sgm sgmVar5 = new sgm("NAVIGATOR_MAP_INSET", 4);
        NAVIGATOR_MAP_INSET = sgmVar5;
        sgm sgmVar6 = new sgm("NAVIGATOR_ROUTE_PICKER", 5);
        NAVIGATOR_ROUTE_PICKER = sgmVar6;
        sgm sgmVar7 = new sgm("NAVIGATOR_NEARBY_TRAILS_PIN", 6);
        NAVIGATOR_NEARBY_TRAILS_PIN = sgmVar7;
        sgm sgmVar8 = new sgm("NAVIGATOR_SUGGESTED_TRAIL_PILL", 7);
        NAVIGATOR_SUGGESTED_TRAIL_PILL = sgmVar8;
        sgm sgmVar9 = new sgm("NAVIGATOR_TAKE_ME_THERE", 8);
        NAVIGATOR_TAKE_ME_THERE = sgmVar9;
        sgm sgmVar10 = new sgm("TRAIL_DETAILS_PAGE", 9);
        TRAIL_DETAILS_PAGE = sgmVar10;
        sgm sgmVar11 = new sgm("LIVE_SHARE", 10);
        LIVE_SHARE = sgmVar11;
        sgm sgmVar12 = new sgm("DEEPLINK", 11);
        DEEPLINK = sgmVar12;
        sgm sgmVar13 = new sgm("WEARABLE", 12);
        WEARABLE = sgmVar13;
        sgm sgmVar14 = new sgm("CUSTOM_ROUTE", 13);
        CUSTOM_ROUTE = sgmVar14;
        sgm sgmVar15 = new sgm("CLEAR_ROUTE", 14);
        CLEAR_ROUTE = sgmVar15;
        sgm sgmVar16 = new sgm("ACTIVITY_MAP", 15);
        ACTIVITY_MAP = sgmVar16;
        sgm sgmVar17 = new sgm("PREFERENCES_MANAGER_UNKNOWN", 16);
        PREFERENCES_MANAGER_UNKNOWN = sgmVar17;
        sgm sgmVar18 = new sgm("VIEW_STATE_EMPTY_DEFAULT", 17);
        VIEW_STATE_EMPTY_DEFAULT = sgmVar18;
        sgm[] sgmVarArr = {sgmVar, sgmVar2, sgmVar3, sgmVar4, sgmVar5, sgmVar6, sgmVar7, sgmVar8, sgmVar9, sgmVar10, sgmVar11, sgmVar12, sgmVar13, sgmVar14, sgmVar15, sgmVar16, sgmVar17, sgmVar18};
        b = sgmVarArr;
        c = new yra(sgmVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static sgm valueOf(String str) {
        return (sgm) Enum.valueOf(sgm.class, str);
    }

    public static sgm[] values() {
        return (sgm[]) b.clone();
    }

    public final boolean isFromNavigator() {
        return this == NAVIGATOR_MAP_INSET || this == NAVIGATOR_ROUTE_PICKER || this == NAVIGATOR_NEARBY_TRAILS_PIN || this == NAVIGATOR_SUGGESTED_TRAIL_PILL || this == NAVIGATOR_TAKE_ME_THERE;
    }
}
