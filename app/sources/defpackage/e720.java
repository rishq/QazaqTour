package defpackage;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u001c\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Le720;", "", "<init>", "()V", "Lv620;", "bestDistance", "Lv620;", "getBestDistance", "()Lv620;", "bestElevationGain", "getBestElevationGain", "bestTimeMoving", "getBestTimeMoving", "bestCalories", "getBestCalories", "Lw620;", "bestRecordingsPerMonth", "Lw620;", "getBestRecordingsPerMonth", "()Lw620;", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
@v39
public final class e720 {

    @SerializedName("calories")
    private final v620 bestCalories;

    @SerializedName("distance")
    private final v620 bestDistance;

    @SerializedName("elevation_gain")
    private final v620 bestElevationGain;

    @SerializedName("recordings_per_month")
    private final w620 bestRecordingsPerMonth;

    @SerializedName("time_moving")
    private final v620 bestTimeMoving;

    public final v620 getBestCalories() {
        return this.bestCalories;
    }

    public final v620 getBestDistance() {
        return this.bestDistance;
    }

    public final v620 getBestElevationGain() {
        return this.bestElevationGain;
    }

    public final w620 getBestRecordingsPerMonth() {
        return this.bestRecordingsPerMonth;
    }

    public final v620 getBestTimeMoving() {
        return this.bestTimeMoving;
    }
}
