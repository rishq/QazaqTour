package defpackage;

import com.google.gson.annotations.SerializedName;
import io.ktor.http.LinkHeader;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\bJ \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lmea;", "", "", "areaId", "Llbt;", "Lmea$a;", "c", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "QazaqTour.infra:infra-network-service-parks"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface mea {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001R4\u0010\u0007\u001a\u001c\u0012\u0016\u0012\u0014\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002\u0018\u00010\u0002\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0004\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lmea$a;", "", "", "", "a", "Ljava/util/List;", "()Ljava/util/List;", "coordinates", "", "b", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", LinkHeader.Parameters.Type, "QazaqTour.infra:infra-network-service-parks"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("coordinates")
        private final List<List<List<Double>>> coordinates;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName(LinkHeader.Parameters.Type)
        private final String type;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final List getCoordinates() {
            return this.coordinates;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.f(this.coordinates, aVar.coordinates) && Intrinsics.f(this.type, aVar.type);
        }

        public final int hashCode() {
            return ((this.coordinates == null ? 0 : this.coordinates.hashCode()) * 31) + (this.type != null ? this.type.hashCode() : 0);
        }

        public final String toString() {
            return "Response(coordinates=" + this.coordinates + ", type=" + this.type + ")";
        }
    }

    @c6e("xxxxxxxxxxxxxxxareas/{area_id}/download-area")
    Object c(@pqp("area_id") long j, Continuation<? super lbt<a>> continuation);
}
