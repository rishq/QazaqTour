package defpackage;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0015\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, d2 = {"Lanb;", "", "Birding", "Camping", "CrossCountrySkiing", "Fishing", "Hiking", "MountainBiking", "OffRoadDriving", "RoadBiking", "RockClimbing", "ScenicDriving", "Skiing", "Snowshoeing", "TrailRunning", "Running", "Walking", "HorsebackRiding", "Backpacking", "PaddleSports", "BikeTouring", "ViaFerrata", "QazaqTour:explore-search-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class anb {

    @SerializedName("backpacking")
    public static final anb Backpacking;

    @SerializedName("bike-touring")
    public static final anb BikeTouring;

    @SerializedName("birding")
    public static final anb Birding;

    @SerializedName("camping")
    public static final anb Camping;

    @SerializedName("cross-country-skiing")
    public static final anb CrossCountrySkiing;

    @SerializedName("fishing")
    public static final anb Fishing;

    @SerializedName("hiking")
    public static final anb Hiking;

    @SerializedName("horseback-riding")
    public static final anb HorsebackRiding;

    @SerializedName("mountain-biking")
    public static final anb MountainBiking;

    @SerializedName("off-road-driving")
    public static final anb OffRoadDriving;

    @SerializedName("paddle-sports")
    public static final anb PaddleSports;

    @SerializedName("road-biking")
    public static final anb RoadBiking;

    @SerializedName("rock-climbing")
    public static final anb RockClimbing;

    @SerializedName("running")
    public static final anb Running;

    @SerializedName("scenic-driving")
    public static final anb ScenicDriving;

    @SerializedName("skiing")
    public static final anb Skiing;

    @SerializedName("snowshoeing")
    public static final anb Snowshoeing;

    @SerializedName("trail-running")
    public static final anb TrailRunning;

    @SerializedName("via-ferrata")
    public static final anb ViaFerrata;

    @SerializedName("walking")
    public static final anb Walking;
    public static final /* synthetic */ anb[] b;
    public static final /* synthetic */ yra c;

    static {
        anb anbVar = new anb("Birding", 0);
        Birding = anbVar;
        anb anbVar2 = new anb("Camping", 1);
        Camping = anbVar2;
        anb anbVar3 = new anb("CrossCountrySkiing", 2);
        CrossCountrySkiing = anbVar3;
        anb anbVar4 = new anb("Fishing", 3);
        Fishing = anbVar4;
        anb anbVar5 = new anb("Hiking", 4);
        Hiking = anbVar5;
        anb anbVar6 = new anb("MountainBiking", 5);
        MountainBiking = anbVar6;
        anb anbVar7 = new anb("OffRoadDriving", 6);
        OffRoadDriving = anbVar7;
        anb anbVar8 = new anb("RoadBiking", 7);
        RoadBiking = anbVar8;
        anb anbVar9 = new anb("RockClimbing", 8);
        RockClimbing = anbVar9;
        anb anbVar10 = new anb("ScenicDriving", 9);
        ScenicDriving = anbVar10;
        anb anbVar11 = new anb("Skiing", 10);
        Skiing = anbVar11;
        anb anbVar12 = new anb("Snowshoeing", 11);
        Snowshoeing = anbVar12;
        anb anbVar13 = new anb("TrailRunning", 12);
        TrailRunning = anbVar13;
        anb anbVar14 = new anb("Running", 13);
        Running = anbVar14;
        anb anbVar15 = new anb("Walking", 14);
        Walking = anbVar15;
        anb anbVar16 = new anb("HorsebackRiding", 15);
        HorsebackRiding = anbVar16;
        anb anbVar17 = new anb("Backpacking", 16);
        Backpacking = anbVar17;
        anb anbVar18 = new anb("PaddleSports", 17);
        PaddleSports = anbVar18;
        anb anbVar19 = new anb("BikeTouring", 18);
        BikeTouring = anbVar19;
        anb anbVar20 = new anb("ViaFerrata", 19);
        ViaFerrata = anbVar20;
        anb[] anbVarArr = {anbVar, anbVar2, anbVar3, anbVar4, anbVar5, anbVar6, anbVar7, anbVar8, anbVar9, anbVar10, anbVar11, anbVar12, anbVar13, anbVar14, anbVar15, anbVar16, anbVar17, anbVar18, anbVar19, anbVar20};
        b = anbVarArr;
        c = new yra(anbVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static anb valueOf(String str) {
        return (anb) Enum.valueOf(anb.class, str);
    }

    public static anb[] values() {
        return (anb[]) b.clone();
    }
}
