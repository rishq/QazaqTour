package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wiz {
    public static final wiz Beaches;
    public static final wiz Caves;
    public static final wiz DogFriendly;
    public static final wiz FallColors;
    public static final wiz Forests;
    public static final wiz GreatViews;
    public static final wiz Historic;
    public static final wiz HotSprings;
    public static final wiz KidFriendly;
    public static final wiz LakeViews;
    public static final wiz RiverViews;
    public static final wiz Waterfalls;
    public static final wiz Wildflowers;
    public static final wiz Wildlife;
    public static final /* synthetic */ wiz[] b;
    public static final /* synthetic */ yra c;

    static {
        wiz wizVar = new wiz("Wildflowers", 0);
        Wildflowers = wizVar;
        wiz wizVar2 = new wiz("FallColors", 1);
        FallColors = wizVar2;
        wiz wizVar3 = new wiz("Waterfalls", 2);
        Waterfalls = wizVar3;
        wiz wizVar4 = new wiz("HotSprings", 3);
        HotSprings = wizVar4;
        wiz wizVar5 = new wiz("Beaches", 4);
        Beaches = wizVar5;
        wiz wizVar6 = new wiz("Caves", 5);
        Caves = wizVar6;
        wiz wizVar7 = new wiz("Historic", 6);
        Historic = wizVar7;
        wiz wizVar8 = new wiz("DogFriendly", 7);
        DogFriendly = wizVar8;
        wiz wizVar9 = new wiz("KidFriendly", 8);
        KidFriendly = wizVar9;
        wiz wizVar10 = new wiz("Wildlife", 9);
        Wildlife = wizVar10;
        wiz wizVar11 = new wiz("GreatViews", 10);
        GreatViews = wizVar11;
        wiz wizVar12 = new wiz("Forests", 11);
        Forests = wizVar12;
        wiz wizVar13 = new wiz("LakeViews", 12);
        LakeViews = wizVar13;
        wiz wizVar14 = new wiz("RiverViews", 13);
        RiverViews = wizVar14;
        wiz[] wizVarArr = {wizVar, wizVar2, wizVar3, wizVar4, wizVar5, wizVar6, wizVar7, wizVar8, wizVar9, wizVar10, wizVar11, wizVar12, wizVar13, wizVar14};
        b = wizVarArr;
        c = new yra(wizVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static wiz valueOf(String str) {
        return (wiz) Enum.valueOf(wiz.class, str);
    }

    public static wiz[] values() {
        return (wiz[]) b.clone();
    }
}
