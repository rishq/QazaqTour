package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\u000e\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0014\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u0016\u0010\u0013R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0011\u001a\u0004\b\u0019\u0010\u0013R\u001c\u0010 \u001a\u0004\u0018\u00010\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Llvi;", "", "", "Laui;", "a", "Ljava/util/List;", "getPolylines", "()Ljava/util/List;", "polylines", "", "b", "D", "getLastBattery", "()D", "lastBattery", "", "c", "Ljava/lang/String;", "getGpsDatum", "()Ljava/lang/String;", "gpsDatum", DateTokenConverter.CONVERTER_KEY, "getDistanceRemaining", "distanceRemaining", "e", "getNavigatorStatus", "navigatorStatus", "", "f", "Ljava/lang/Integer;", "getCellSignalStrength", "()Ljava/lang/Integer;", "cellSignalStrength", "navigator-liveshare-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class lvi {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("polylines")
    private final List<aui> polylines;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("last_battery")
    private final double lastBattery;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @SerializedName("gps_datum")
    private final String gpsDatum;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @SerializedName("distance_remaining")
    private final String distanceRemaining;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @SerializedName("navigator_status")
    private final String navigatorStatus;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @SerializedName("cell_signal_strength")
    private final Integer cellSignalStrength;

    public lvi(List list, double d, String str, String str2, Integer num) {
        list.getClass();
        this.polylines = list;
        this.lastBattery = d;
        this.gpsDatum = "WGS84";
        this.distanceRemaining = str;
        this.navigatorStatus = str2;
        this.cellSignalStrength = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lvi)) {
            return false;
        }
        lvi lviVar = (lvi) obj;
        return Intrinsics.f(this.polylines, lviVar.polylines) && Double.compare(this.lastBattery, lviVar.lastBattery) == 0 && Intrinsics.f(this.gpsDatum, lviVar.gpsDatum) && Intrinsics.f(this.distanceRemaining, lviVar.distanceRemaining) && Intrinsics.f(this.navigatorStatus, lviVar.navigatorStatus) && Intrinsics.f(this.cellSignalStrength, lviVar.cellSignalStrength);
    }

    public final int hashCode() {
        return ((((fbu.a(jg3.a(this.lastBattery, this.polylines.hashCode() * 31, 31), 31, this.gpsDatum) + (this.distanceRemaining == null ? 0 : this.distanceRemaining.hashCode())) * 31) + (this.navigatorStatus == null ? 0 : this.navigatorStatus.hashCode())) * 31) + (this.cellSignalStrength != null ? this.cellSignalStrength.hashCode() : 0);
    }

    public final String toString() {
        List<aui> list = this.polylines;
        double d = this.lastBattery;
        String str = this.gpsDatum;
        String str2 = this.distanceRemaining;
        String str3 = this.navigatorStatus;
        Integer num = this.cellSignalStrength;
        StringBuilder sb = new StringBuilder("LiveShareSessionData(polylines=");
        sb.append(list);
        sb.append(", lastBattery=");
        sb.append(d);
        rr4.B(sb, ", gpsDatum=", str, ", distanceRemaining=", str2);
        sb.append(", navigatorStatus=");
        sb.append(str3);
        sb.append(", cellSignalStrength=");
        sb.append(num);
        sb.append(")");
        return sb.toString();
    }
}
