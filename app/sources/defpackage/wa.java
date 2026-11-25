package defpackage;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lwa;", "", "FurthestDistance", "LongestMonthStreak", "MostTimeOutside", "HighestPoint", "MostElevationGain", "WantMore", "stats-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class wa {

    @SerializedName("furthest_distance")
    public static final wa FurthestDistance;

    @SerializedName("highest_point")
    public static final wa HighestPoint;

    @SerializedName("longest_month_streak")
    public static final wa LongestMonthStreak;

    @SerializedName("most_elevation_gain")
    public static final wa MostElevationGain;

    @SerializedName("most_time_outside")
    public static final wa MostTimeOutside;

    @SerializedName("want_more")
    public static final wa WantMore;
    public static final /* synthetic */ wa[] b;
    public static final /* synthetic */ yra c;

    static {
        wa waVar = new wa("FurthestDistance", 0);
        FurthestDistance = waVar;
        wa waVar2 = new wa("LongestMonthStreak", 1);
        LongestMonthStreak = waVar2;
        wa waVar3 = new wa("MostTimeOutside", 2);
        MostTimeOutside = waVar3;
        wa waVar4 = new wa("HighestPoint", 3);
        HighestPoint = waVar4;
        wa waVar5 = new wa("MostElevationGain", 4);
        MostElevationGain = waVar5;
        wa waVar6 = new wa("WantMore", 5);
        WantMore = waVar6;
        wa[] waVarArr = {waVar, waVar2, waVar3, waVar4, waVar5, waVar6};
        b = waVarArr;
        c = new yra(waVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static wa valueOf(String str) {
        return (wa) Enum.valueOf(wa.class, str);
    }

    public static wa[] values() {
        return (wa[]) b.clone();
    }
}
