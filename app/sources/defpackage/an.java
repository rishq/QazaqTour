package defpackage;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public enum an {
    Hiking("hiking"),
    TrailRunning("trail-running"),
    Running("running"),
    MountainBiking("mountain-biking"),
    Backpacking("backpacking"),
    Walking("walking"),
    RoadBiking("road-biking"),
    OffRoadDriving("off-road-driving"),
    Birding("birding"),
    HorsebackRiding("horseback-riding"),
    Fishing("fishing"),
    Snowshoeing("snowshoeing"),
    ScenicDriving("scenic-driving"),
    RockClimbing("rock-climbing"),
    PaddleSports("paddle-sports"),
    Camping("camping"),
    CrossCountrySkiing("cross-country-skiing"),
    Skiing("skiing"),
    BikeTouring("bike-touring"),
    ViaFerrata("via-ferrata");

    private final String id;
    private static final /* synthetic */ wra $ENTRIES = ln1.O(values());
    public static final a Companion = new a(null);

    an(String str) {
        this.id = str;
    }

    public static wra getEntries() {
        return $ENTRIES;
    }

    public final String getId() {
        return this.id;
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final an valueById(String str) {
            for (an anVar : an.values()) {
                if (Intrinsics.f(anVar.getId(), str)) {
                    return anVar;
                }
            }
            return null;
        }

        private a() {
        }
    }
}
