package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nnb {
    public static final nnb Backpacking;
    public static final nnb BikeTouring;
    public static final nnb Birding;
    public static final nnb Camping;
    public static final nnb CrossCountrySkiing;
    public static final nnb Fishing;
    public static final nnb Hiking;
    public static final nnb HorsebackRiding;
    public static final nnb MountainBiking;
    public static final nnb OffRoadDriving;
    public static final nnb PaddleSports;
    public static final nnb RoadBiking;
    public static final nnb RockClimbing;
    public static final nnb Running;
    public static final nnb ScenicDriving;
    public static final nnb Skiing;
    public static final nnb Snowshoeing;
    public static final nnb TrailRunning;
    public static final nnb ViaFerrata;
    public static final nnb Walking;
    public static final /* synthetic */ nnb[] b;
    public static final /* synthetic */ yra c;

    static {
        nnb nnbVar = new nnb("Birding", 0);
        Birding = nnbVar;
        nnb nnbVar2 = new nnb("Camping", 1);
        Camping = nnbVar2;
        nnb nnbVar3 = new nnb("CrossCountrySkiing", 2);
        CrossCountrySkiing = nnbVar3;
        nnb nnbVar4 = new nnb("Fishing", 3);
        Fishing = nnbVar4;
        nnb nnbVar5 = new nnb("Hiking", 4);
        Hiking = nnbVar5;
        nnb nnbVar6 = new nnb("MountainBiking", 5);
        MountainBiking = nnbVar6;
        nnb nnbVar7 = new nnb("OffRoadDriving", 6);
        OffRoadDriving = nnbVar7;
        nnb nnbVar8 = new nnb("RoadBiking", 7);
        RoadBiking = nnbVar8;
        nnb nnbVar9 = new nnb("RockClimbing", 8);
        RockClimbing = nnbVar9;
        nnb nnbVar10 = new nnb("ScenicDriving", 9);
        ScenicDriving = nnbVar10;
        nnb nnbVar11 = new nnb("Skiing", 10);
        Skiing = nnbVar11;
        nnb nnbVar12 = new nnb("Snowshoeing", 11);
        Snowshoeing = nnbVar12;
        nnb nnbVar13 = new nnb("TrailRunning", 12);
        TrailRunning = nnbVar13;
        nnb nnbVar14 = new nnb("Running", 13);
        Running = nnbVar14;
        nnb nnbVar15 = new nnb("Walking", 14);
        Walking = nnbVar15;
        nnb nnbVar16 = new nnb("HorsebackRiding", 15);
        HorsebackRiding = nnbVar16;
        nnb nnbVar17 = new nnb("Backpacking", 16);
        Backpacking = nnbVar17;
        nnb nnbVar18 = new nnb("PaddleSports", 17);
        PaddleSports = nnbVar18;
        nnb nnbVar19 = new nnb("BikeTouring", 18);
        BikeTouring = nnbVar19;
        nnb nnbVar20 = new nnb("ViaFerrata", 19);
        ViaFerrata = nnbVar20;
        nnb[] nnbVarArr = {nnbVar, nnbVar2, nnbVar3, nnbVar4, nnbVar5, nnbVar6, nnbVar7, nnbVar8, nnbVar9, nnbVar10, nnbVar11, nnbVar12, nnbVar13, nnbVar14, nnbVar15, nnbVar16, nnbVar17, nnbVar18, nnbVar19, nnbVar20};
        b = nnbVarArr;
        c = new yra(nnbVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static nnb valueOf(String str) {
        return (nnb) Enum.valueOf(nnb.class, str);
    }

    public static nnb[] values() {
        return (nnb[]) b.clone();
    }
}
