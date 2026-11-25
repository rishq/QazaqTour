package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class prb {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;
    public static final /* synthetic */ int[] c;
    public static final /* synthetic */ int[] d;
    public static final /* synthetic */ int[] e;
    public static final /* synthetic */ int[] f;
    public static final /* synthetic */ int[] g;
    public static final /* synthetic */ int[] h;
    public static final /* synthetic */ int[] i;

    static {
        int[] iArr = new int[orb.c.g.values().length];
        try {
            iArr[orb.c.g.Trail.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[orb.c.g.Area.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[orb.c.g.Poi.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        a = iArr;
        int[] iArr2 = new int[orb.c.EnumC0087c.values().length];
        try {
            iArr2[orb.c.EnumC0087c.List.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[orb.c.EnumC0087c.Map.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        b = iArr2;
        int[] iArr3 = new int[enb.d.values().length];
        try {
            iArr3[enb.d.OutAndBack.ordinal()] = 1;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr3[enb.d.Loop.ordinal()] = 2;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr3[enb.d.PointToPoint.ordinal()] = 3;
        } catch (NoSuchFieldError unused8) {
        }
        c = iArr3;
        int[] iArr4 = new int[orb.c.a.values().length];
        try {
            iArr4[orb.c.a.National.ordinal()] = 1;
        } catch (NoSuchFieldError unused9) {
        }
        d = iArr4;
        int[] iArr5 = new int[cnb.values().length];
        try {
            iArr5[cnb.Easy.ordinal()] = 1;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr5[cnb.Moderate.ordinal()] = 2;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr5[cnb.Hard.ordinal()] = 3;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr5[cnb.Strenuous.ordinal()] = 4;
        } catch (NoSuchFieldError unused13) {
        }
        e = iArr5;
        int[] iArr6 = new int[anb.values().length];
        try {
            iArr6[anb.Birding.ordinal()] = 1;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            iArr6[anb.Camping.ordinal()] = 2;
        } catch (NoSuchFieldError unused15) {
        }
        try {
            iArr6[anb.CrossCountrySkiing.ordinal()] = 3;
        } catch (NoSuchFieldError unused16) {
        }
        try {
            iArr6[anb.Fishing.ordinal()] = 4;
        } catch (NoSuchFieldError unused17) {
        }
        try {
            iArr6[anb.Hiking.ordinal()] = 5;
        } catch (NoSuchFieldError unused18) {
        }
        try {
            iArr6[anb.MountainBiking.ordinal()] = 6;
        } catch (NoSuchFieldError unused19) {
        }
        try {
            iArr6[anb.OffRoadDriving.ordinal()] = 7;
        } catch (NoSuchFieldError unused20) {
        }
        try {
            iArr6[anb.RoadBiking.ordinal()] = 8;
        } catch (NoSuchFieldError unused21) {
        }
        try {
            iArr6[anb.RockClimbing.ordinal()] = 9;
        } catch (NoSuchFieldError unused22) {
        }
        try {
            iArr6[anb.ScenicDriving.ordinal()] = 10;
        } catch (NoSuchFieldError unused23) {
        }
        try {
            iArr6[anb.Skiing.ordinal()] = 11;
        } catch (NoSuchFieldError unused24) {
        }
        try {
            iArr6[anb.Snowshoeing.ordinal()] = 12;
        } catch (NoSuchFieldError unused25) {
        }
        try {
            iArr6[anb.TrailRunning.ordinal()] = 13;
        } catch (NoSuchFieldError unused26) {
        }
        try {
            iArr6[anb.Running.ordinal()] = 14;
        } catch (NoSuchFieldError unused27) {
        }
        try {
            iArr6[anb.Walking.ordinal()] = 15;
        } catch (NoSuchFieldError unused28) {
        }
        try {
            iArr6[anb.HorsebackRiding.ordinal()] = 16;
        } catch (NoSuchFieldError unused29) {
        }
        try {
            iArr6[anb.Backpacking.ordinal()] = 17;
        } catch (NoSuchFieldError unused30) {
        }
        try {
            iArr6[anb.PaddleSports.ordinal()] = 18;
        } catch (NoSuchFieldError unused31) {
        }
        try {
            iArr6[anb.BikeTouring.ordinal()] = 19;
        } catch (NoSuchFieldError unused32) {
        }
        try {
            iArr6[anb.ViaFerrata.ordinal()] = 20;
        } catch (NoSuchFieldError unused33) {
        }
        f = iArr6;
        int[] iArr7 = new int[dnb.values().length];
        try {
            iArr7[dnb.Ada.ordinal()] = 1;
        } catch (NoSuchFieldError unused34) {
        }
        try {
            iArr7[dnb.Beach.ordinal()] = 2;
        } catch (NoSuchFieldError unused35) {
        }
        try {
            iArr7[dnb.Cave.ordinal()] = 3;
        } catch (NoSuchFieldError unused36) {
        }
        try {
            iArr7[dnb.Dogs.ordinal()] = 4;
        } catch (NoSuchFieldError unused37) {
        }
        try {
            iArr7[dnb.DogsLeash.ordinal()] = 5;
        } catch (NoSuchFieldError unused38) {
        }
        try {
            iArr7[dnb.Forest.ordinal()] = 6;
        } catch (NoSuchFieldError unused39) {
        }
        try {
            iArr7[dnb.Lake.ordinal()] = 7;
        } catch (NoSuchFieldError unused40) {
        }
        try {
            iArr7[dnb.Kids.ordinal()] = 8;
        } catch (NoSuchFieldError unused41) {
        }
        try {
            iArr7[dnb.HotSprings.ordinal()] = 9;
        } catch (NoSuchFieldError unused42) {
        }
        try {
            iArr7[dnb.River.ordinal()] = 10;
        } catch (NoSuchFieldError unused43) {
        }
        try {
            iArr7[dnb.Views.ordinal()] = 11;
        } catch (NoSuchFieldError unused44) {
        }
        try {
            iArr7[dnb.Waterfall.ordinal()] = 12;
        } catch (NoSuchFieldError unused45) {
        }
        try {
            iArr7[dnb.WildFlowers.ordinal()] = 13;
        } catch (NoSuchFieldError unused46) {
        }
        try {
            iArr7[dnb.Wildlife.ordinal()] = 14;
        } catch (NoSuchFieldError unused47) {
        }
        try {
            iArr7[dnb.RailsTrails.ordinal()] = 15;
        } catch (NoSuchFieldError unused48) {
        }
        try {
            iArr7[dnb.DogsNo.ordinal()] = 16;
        } catch (NoSuchFieldError unused49) {
        }
        try {
            iArr7[dnb.CityWalk.ordinal()] = 17;
        } catch (NoSuchFieldError unused50) {
        }
        try {
            iArr7[dnb.HistoricSite.ordinal()] = 18;
        } catch (NoSuchFieldError unused51) {
        }
        try {
            iArr7[dnb.Paved.ordinal()] = 19;
        } catch (NoSuchFieldError unused52) {
        }
        try {
            iArr7[dnb.PartiallyPaved.ordinal()] = 20;
        } catch (NoSuchFieldError unused53) {
        }
        try {
            iArr7[dnb.Strollers.ordinal()] = 21;
        } catch (NoSuchFieldError unused54) {
        }
        try {
            iArr7[dnb.PubCrawl.ordinal()] = 22;
        } catch (NoSuchFieldError unused55) {
        }
        try {
            iArr7[dnb.Event.ordinal()] = 23;
        } catch (NoSuchFieldError unused56) {
        }
        g = iArr7;
        int[] iArr8 = new int[enb.e.values().length];
        try {
            iArr8[enb.e.Dogs.ordinal()] = 1;
        } catch (NoSuchFieldError unused57) {
        }
        try {
            iArr8[enb.e.Kids.ordinal()] = 2;
        } catch (NoSuchFieldError unused58) {
        }
        try {
            iArr8[enb.e.Ada.ordinal()] = 3;
        } catch (NoSuchFieldError unused59) {
        }
        try {
            iArr8[enb.e.Strollers.ordinal()] = 4;
        } catch (NoSuchFieldError unused60) {
        }
        try {
            iArr8[enb.e.Paved.ordinal()] = 5;
        } catch (NoSuchFieldError unused61) {
        }
        try {
            iArr8[enb.e.PartiallyPaved.ordinal()] = 6;
        } catch (NoSuchFieldError unused62) {
        }
        h = iArr8;
        int[] iArr9 = new int[enb.f.values().length];
        try {
            iArr9[enb.f.Light.ordinal()] = 1;
        } catch (NoSuchFieldError unused63) {
        }
        try {
            iArr9[enb.f.Moderate.ordinal()] = 2;
        } catch (NoSuchFieldError unused64) {
        }
        try {
            iArr9[enb.f.Heavy.ordinal()] = 3;
        } catch (NoSuchFieldError unused65) {
        }
        i = iArr9;
    }
}
