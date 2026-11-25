package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bhp {
    public static final bhp AlertBanner;
    public static final bhp Divider;
    public static final bhp Gallery;
    public static final bhp Guides;
    public static final bhp Highlight;
    public static final bhp Info;
    public static final bhp PlanYourVisit;
    public static final bhp PopularTrails;
    public static final bhp Title;
    public static final bhp TopSights;
    public static final bhp Unknown;
    public static final /* synthetic */ bhp[] b;
    public static final /* synthetic */ yra c;

    static {
        bhp bhpVar = new bhp("Gallery", 0);
        Gallery = bhpVar;
        bhp bhpVar2 = new bhp("Title", 1);
        Title = bhpVar2;
        bhp bhpVar3 = new bhp("AlertBanner", 2);
        AlertBanner = bhpVar3;
        bhp bhpVar4 = new bhp("Info", 3);
        Info = bhpVar4;
        bhp bhpVar5 = new bhp("PlanYourVisit", 4);
        PlanYourVisit = bhpVar5;
        bhp bhpVar6 = new bhp("Guides", 5);
        Guides = bhpVar6;
        bhp bhpVar7 = new bhp("PopularTrails", 6);
        PopularTrails = bhpVar7;
        bhp bhpVar8 = new bhp("TopSights", 7);
        TopSights = bhpVar8;
        bhp bhpVar9 = new bhp("Highlight", 8);
        Highlight = bhpVar9;
        bhp bhpVar10 = new bhp("Divider", 9);
        Divider = bhpVar10;
        bhp bhpVar11 = new bhp("Unknown", 10);
        Unknown = bhpVar11;
        bhp[] bhpVarArr = {bhpVar, bhpVar2, bhpVar3, bhpVar4, bhpVar5, bhpVar6, bhpVar7, bhpVar8, bhpVar9, bhpVar10, bhpVar11};
        b = bhpVarArr;
        c = new yra(bhpVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static bhp valueOf(String str) {
        return (bhp) Enum.valueOf(bhp.class, str);
    }

    public static bhp[] values() {
        return (bhp[]) b.clone();
    }
}
