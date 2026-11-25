package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class w5v {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[cpb.values().length];
        try {
            iArr[cpb.PEAK.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[cpb.WATERFALL.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[cpb.BAY.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[cpb.BEACH.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[cpb.BIRD_HIDE.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[cpb.CAMP_SITE.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[cpb.CAVE_ENTRANCE.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr[cpb.GARDEN.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr[cpb.HISTORIC_SITE.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr[cpb.MONUMENT.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr[cpb.RUINS.ordinal()] = 11;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr[cpb.HOT_SPRING.ordinal()] = 12;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr[cpb.LAKE.ordinal()] = 13;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            iArr[cpb.RIVER.ordinal()] = 14;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            iArr[cpb.VIEWPOINT.ordinal()] = 15;
        } catch (NoSuchFieldError unused15) {
        }
        try {
            iArr[cpb.WILDLIFE_HIDE.ordinal()] = 16;
        } catch (NoSuchFieldError unused16) {
        }
        try {
            iArr[cpb.ALPINE_HUT.ordinal()] = 17;
        } catch (NoSuchFieldError unused17) {
        }
        try {
            iArr[cpb.ARCHAEOLOGICAL_SITE.ordinal()] = 18;
        } catch (NoSuchFieldError unused18) {
        }
        try {
            iArr[cpb.ATTRACTION.ordinal()] = 19;
        } catch (NoSuchFieldError unused19) {
        }
        try {
            iArr[cpb.BEACH_HUT.ordinal()] = 20;
        } catch (NoSuchFieldError unused20) {
        }
        try {
            iArr[cpb.BUILDING.ordinal()] = 21;
        } catch (NoSuchFieldError unused21) {
        }
        try {
            iArr[cpb.CANAL.ordinal()] = 22;
        } catch (NoSuchFieldError unused22) {
        }
        try {
            iArr[cpb.CAPE.ordinal()] = 23;
        } catch (NoSuchFieldError unused23) {
        }
        try {
            iArr[cpb.CARAVAN_SITE.ordinal()] = 24;
        } catch (NoSuchFieldError unused24) {
        }
        try {
            iArr[cpb.CASTLE.ordinal()] = 25;
        } catch (NoSuchFieldError unused25) {
        }
        try {
            iArr[cpb.CHURCH.ordinal()] = 26;
        } catch (NoSuchFieldError unused26) {
        }
        try {
            iArr[cpb.CLIFF.ordinal()] = 27;
        } catch (NoSuchFieldError unused27) {
        }
        try {
            iArr[cpb.COASTLINE.ordinal()] = 28;
        } catch (NoSuchFieldError unused28) {
        }
        try {
            iArr[cpb.DAM.ordinal()] = 29;
        } catch (NoSuchFieldError unused29) {
        }
        try {
            iArr[cpb.DESERT.ordinal()] = 30;
        } catch (NoSuchFieldError unused30) {
        }
        try {
            iArr[cpb.DUNE.ordinal()] = 31;
        } catch (NoSuchFieldError unused31) {
        }
        try {
            iArr[cpb.FORT.ordinal()] = 32;
        } catch (NoSuchFieldError unused32) {
        }
        try {
            iArr[cpb.FOREST.ordinal()] = 33;
        } catch (NoSuchFieldError unused33) {
        }
        try {
            iArr[cpb.GEYSER.ordinal()] = 34;
        } catch (NoSuchFieldError unused34) {
        }
        try {
            iArr[cpb.GLACIER.ordinal()] = 35;
        } catch (NoSuchFieldError unused35) {
        }
        try {
            iArr[cpb.GORGE.ordinal()] = 36;
        } catch (NoSuchFieldError unused36) {
        }
        try {
            iArr[cpb.HUT.ordinal()] = 37;
        } catch (NoSuchFieldError unused37) {
        }
        try {
            iArr[cpb.LAGOON.ordinal()] = 38;
        } catch (NoSuchFieldError unused38) {
        }
        try {
            iArr[cpb.LOCK.ordinal()] = 39;
        } catch (NoSuchFieldError unused39) {
        }
        try {
            iArr[cpb.MANOR.ordinal()] = 40;
        } catch (NoSuchFieldError unused40) {
        }
        try {
            iArr[cpb.MONASTERY.ordinal()] = 41;
        } catch (NoSuchFieldError unused41) {
        }
        try {
            iArr[cpb.NATURE_RESERVE.ordinal()] = 42;
        } catch (NoSuchFieldError unused42) {
        }
        try {
            iArr[cpb.PARK.ordinal()] = 43;
        } catch (NoSuchFieldError unused43) {
        }
        try {
            iArr[cpb.PICNIC_SITE.ordinal()] = 44;
        } catch (NoSuchFieldError unused44) {
        }
        try {
            iArr[cpb.POND.ordinal()] = 45;
        } catch (NoSuchFieldError unused45) {
        }
        try {
            iArr[cpb.RAPIDS.ordinal()] = 46;
        } catch (NoSuchFieldError unused46) {
        }
        try {
            iArr[cpb.RESERVOIR.ordinal()] = 47;
        } catch (NoSuchFieldError unused47) {
        }
        try {
            iArr[cpb.ROCK_SHELTER.ordinal()] = 48;
        } catch (NoSuchFieldError unused48) {
        }
        try {
            iArr[cpb.SPRING.ordinal()] = 49;
        } catch (NoSuchFieldError unused49) {
        }
        try {
            iArr[cpb.STREAM.ordinal()] = 50;
        } catch (NoSuchFieldError unused50) {
        }
        try {
            iArr[cpb.SUN_SHELTER.ordinal()] = 51;
        } catch (NoSuchFieldError unused51) {
        }
        try {
            iArr[cpb.TOWER.ordinal()] = 52;
        } catch (NoSuchFieldError unused52) {
        }
        try {
            iArr[cpb.VALLEY.ordinal()] = 53;
        } catch (NoSuchFieldError unused53) {
        }
        try {
            iArr[cpb.VOLCANO.ordinal()] = 54;
        } catch (NoSuchFieldError unused54) {
        }
        try {
            iArr[cpb.WEATHER_SHELTER.ordinal()] = 55;
        } catch (NoSuchFieldError unused55) {
        }
        try {
            iArr[cpb.WILDERNESS_HUT.ordinal()] = 56;
        } catch (NoSuchFieldError unused56) {
        }
        try {
            iArr[cpb.GUIDES.ordinal()] = 57;
        } catch (NoSuchFieldError unused57) {
        }
        try {
            iArr[cpb.UNKNOWN.ordinal()] = 58;
        } catch (NoSuchFieldError unused58) {
        }
        a = iArr;
    }
}
