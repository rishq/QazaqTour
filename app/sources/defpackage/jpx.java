package defpackage;

import com.google.gson.annotations.SerializedName;
import io.ktor.http.LinkHeader;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001cB\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ*\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b¨\u0006\u001d"}, d2 = {"Ljpx;", "", "Ljpx$a;", "primaryReason", "", "extraReasons", "<init>", "(Ljpx$a;Ljava/util/List;)V", "component1", "()Ljpx$a;", "component2", "()Ljava/util/List;", "copy", "(Ljpx$a;Ljava/util/List;)Ljpx;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljpx$a;", "getPrimaryReason", "Ljava/util/List;", "getExtraReasons", "a", "AllTrails.cmty:cmty-connections-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class jpx {

    @SerializedName("extraReasons")
    private final List<a> extraReasons;

    @SerializedName("primaryReason")
    private final a primaryReason;

    public jpx(a aVar, List<a> list) {
        aVar.getClass();
        list.getClass();
        this.primaryReason = aVar;
        this.extraReasons = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ jpx copy$default(jpx jpxVar, a aVar, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            aVar = jpxVar.primaryReason;
        }
        if ((i & 2) != 0) {
            list = jpxVar.extraReasons;
        }
        return jpxVar.copy(aVar, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final a getPrimaryReason() {
        return this.primaryReason;
    }

    public final List<a> component2() {
        return this.extraReasons;
    }

    public final jpx copy(a primaryReason, List<a> extraReasons) {
        primaryReason.getClass();
        extraReasons.getClass();
        return new jpx(primaryReason, extraReasons);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof jpx)) {
            return false;
        }
        jpx jpxVar = (jpx) other;
        return Intrinsics.f(this.primaryReason, jpxVar.primaryReason) && Intrinsics.f(this.extraReasons, jpxVar.extraReasons);
    }

    public final List<a> getExtraReasons() {
        return this.extraReasons;
    }

    public final a getPrimaryReason() {
        return this.primaryReason;
    }

    public int hashCode() {
        return this.extraReasons.hashCode() + (this.primaryReason.hashCode() * 31);
    }

    public String toString() {
        return "SuggestionContext(primaryReason=" + this.primaryReason + ", extraReasons=" + this.extraReasons + ")";
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ:\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001c\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001d\u0010\u000bR\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010\u000f¨\u0006 "}, d2 = {"Ljpx$a;", "", "", onh.MAP_MARKER_TYPE, "shortLabel", LinkHeader.Parameters.Type, "", "score", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;D)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()D", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;D)Ljpx$a;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getLabel", "getShortLabel", "getType", "D", "getScore", "AllTrails.cmty:cmty-connections-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class a {

        @SerializedName(onh.MAP_MARKER_TYPE)
        private final String label;

        @SerializedName("score")
        private final double score;

        @SerializedName("shortLabel")
        private final String shortLabel;

        @SerializedName(LinkHeader.Parameters.Type)
        private final String type;

        public a(String str, String str2, String str3, double d) {
            str.getClass();
            str3.getClass();
            this.label = str;
            this.shortLabel = str2;
            this.type = str3;
            this.score = d;
        }

        public static /* synthetic */ a copy$default(a aVar, String str, String str2, String str3, double d, int i, Object obj) {
            if ((i & 1) != 0) {
                str = aVar.label;
            }
            if ((i & 2) != 0) {
                str2 = aVar.shortLabel;
            }
            if ((i & 4) != 0) {
                str3 = aVar.type;
            }
            if ((i & 8) != 0) {
                d = aVar.score;
            }
            String str4 = str3;
            return aVar.copy(str, str2, str4, d);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getShortLabel() {
            return this.shortLabel;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final double getScore() {
            return this.score;
        }

        public final a copy(String label, String shortLabel, String type, double score) {
            label.getClass();
            type.getClass();
            return new a(label, shortLabel, type, score);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof a)) {
                return false;
            }
            a aVar = (a) other;
            return Intrinsics.f(this.label, aVar.label) && Intrinsics.f(this.shortLabel, aVar.shortLabel) && Intrinsics.f(this.type, aVar.type) && Double.compare(this.score, aVar.score) == 0;
        }

        public final String getLabel() {
            return this.label;
        }

        public final double getScore() {
            return this.score;
        }

        public final String getShortLabel() {
            return this.shortLabel;
        }

        public final String getType() {
            return this.type;
        }

        public int hashCode() {
            return Double.hashCode(this.score) + fbu.a(((this.label.hashCode() * 31) + (this.shortLabel == null ? 0 : this.shortLabel.hashCode())) * 31, 31, this.type);
        }

        public String toString() {
            String str = this.label;
            String str2 = this.shortLabel;
            String str3 = this.type;
            double d = this.score;
            StringBuilder sbW = rr4.w("BelayReason(label=", str, ", shortLabel=", str2, ", type=");
            sbW.append(str3);
            sbW.append(", score=");
            sbW.append(d);
            sbW.append(")");
            return sbW.toString();
        }

        public /* synthetic */ a(String str, String str2, String str3, double d, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : str2, str3, d);
        }
    }
}
