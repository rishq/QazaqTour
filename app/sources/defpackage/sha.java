package defpackage;

import com.google.gson.annotations.SerializedName;
import io.ktor.http.ContentType;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0002\n\bJ*\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0004H§@¢\u0006\u0004\b\b\u0010\t¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lsha;", "", "", "areaCanonicalId", "Lsha$a;", "areaDownloadSize", "Llbt;", "Lsha$b;", "b", "(JLsha$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "QazaqTour.infra:infra-network-service-parks"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface sha {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001a\u0010\r\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006¨\u0006\u000e"}, d2 = {"Lsha$a;", "", "", "a", "J", "getMapTilesBytes", "()J", "mapTilesBytes", "b", "getImagesBytes", "imagesBytes", "c", "getJsonBytes", "jsonBytes", "QazaqTour.infra:infra-network-service-parks"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("map_tiles_bytes")
        private final long mapTilesBytes;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("images_bytes")
        private final long imagesBytes;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @SerializedName("json_bytes")
        private final long jsonBytes;

        public a(long j, long j2, long j3) {
            this.mapTilesBytes = j;
            this.imagesBytes = j2;
            this.jsonBytes = j3;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.mapTilesBytes == aVar.mapTilesBytes && this.imagesBytes == aVar.imagesBytes && this.jsonBytes == aVar.jsonBytes;
        }

        public final int hashCode() {
            return Long.hashCode(this.jsonBytes) + u.b(Long.hashCode(this.mapTilesBytes) * 31, 31, this.imagesBytes);
        }

        public final String toString() {
            long j = this.mapTilesBytes;
            long j2 = this.imagesBytes;
            long j3 = this.jsonBytes;
            StringBuilder sbP = fbu.p(j, "AreaDownloadSize(mapTilesBytes=", ", imagesBytes=");
            sbP.append(j2);
            return hza.c(j3, ", jsonBytes=", ")", sbP);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lsha$b;", "", "", "a", "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", ContentType.Message.TYPE, "QazaqTour.infra:infra-network-service-parks"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName(ContentType.Message.TYPE)
        private final String message;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Intrinsics.f(this.message, ((b) obj).message);
        }

        public final int hashCode() {
            return this.message.hashCode();
        }

        public final String toString() {
            return d6e.B("ResponseMessage(message=", this.message, ")");
        }
    }

    @lro("areas/{areaId}/download-size")
    Object b(@pqp("areaId") long j, @sf3 a aVar, Continuation<? super lbt<b>> continuation);
}
