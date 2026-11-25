package defpackage;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0004R$\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0004\u0010\u0006¨\u0006\b"}, d2 = {"Ly2a;", "", "", "Ly2a$a;", "a", "Ljava/util/List;", "()Ljava/util/List;", "smoothedElevations", "AllTrails.infra:infra-map-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class y2a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("smoothedElevations")
    private final List<a> smoothedElevations;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\u0018\u00002\u00020\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005¨\u0006\u0007"}, d2 = {"Ly2a$a;", "", "", "a", "Ljava/lang/Double;", "()Ljava/lang/Double;", "elevationInMeters", "AllTrails.infra:infra-map-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("elevation")
        private final Double elevationInMeters;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Double getElevationInMeters() {
            return this.elevationInMeters;
        }
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getSmoothedElevations() {
        return this.smoothedElevations;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof y2a) && Intrinsics.f(this.smoothedElevations, ((y2a) obj).smoothedElevations);
    }

    public final int hashCode() {
        if (this.smoothedElevations == null) {
            return 0;
        }
        return this.smoothedElevations.hashCode();
    }

    public final String toString() {
        return yjx.j("ElevationProfileResponse(smoothedElevations=", ")", this.smoothedElevations);
    }
}
