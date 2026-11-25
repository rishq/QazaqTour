package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class c9k {
    public static final c9k CustomRoutePin;
    public static final c9k GroundReportPin;
    public static final c9k NationalParkPin;
    public static final c9k PhotoPin;
    public static final c9k PoiPin;
    public static final c9k RegionalParkPin;
    public static final c9k TrailHeadPin;
    public static final c9k TrailRoutePin;
    public static final c9k WaypointPin;
    public static final /* synthetic */ c9k[] b;
    public static final /* synthetic */ yra c;

    static {
        c9k c9kVar = new c9k("TrailRoutePin", 0);
        TrailRoutePin = c9kVar;
        c9k c9kVar2 = new c9k("TrailHeadPin", 1);
        TrailHeadPin = c9kVar2;
        c9k c9kVar3 = new c9k("CustomRoutePin", 2);
        CustomRoutePin = c9kVar3;
        c9k c9kVar4 = new c9k("PoiPin", 3);
        PoiPin = c9kVar4;
        c9k c9kVar5 = new c9k("NationalParkPin", 4);
        NationalParkPin = c9kVar5;
        c9k c9kVar6 = new c9k("RegionalParkPin", 5);
        RegionalParkPin = c9kVar6;
        c9k c9kVar7 = new c9k("WaypointPin", 6);
        WaypointPin = c9kVar7;
        c9k c9kVar8 = new c9k("GroundReportPin", 7);
        GroundReportPin = c9kVar8;
        c9k c9kVar9 = new c9k("PhotoPin", 8);
        PhotoPin = c9kVar9;
        c9k[] c9kVarArr = {c9kVar, c9kVar2, c9kVar3, c9kVar4, c9kVar5, c9kVar6, c9kVar7, c9kVar8, c9kVar9};
        b = c9kVarArr;
        c = new yra(c9kVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static c9k valueOf(String str) {
        return (c9k) Enum.valueOf(c9k.class, str);
    }

    public static c9k[] values() {
        return (c9k[]) b.clone();
    }
}
