package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0001\u000bJB\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0003\u0010\b\u001a\u00020\u0007H§@¢\u0006\u0004\b\u000b\u0010\f¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lnea;", "", "", "id", "", "after", "units", "", "bundleChildMaps", "Llbt;", "Lnea$a;", "a", "(JLjava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "QazaqTour.infra:infra-network-service-parks"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface nea {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u0003\tR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0003\u0010\u000bR$\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\t\u0010\u0011R$\u0010\u0015\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011¨\u0006\u0016"}, d2 = {"Lnea$a;", "", "Lnea$a$a;", "a", "Lnea$a$a;", "getMeta", "()Lnea$a$a;", "meta", "Lnea$a$b;", "b", "Lnea$a$b;", "()Lnea$a$b;", "pageInfo", "", "", "c", "Ljava/util/List;", "()Ljava/util/List;", "trailIds", "Lec00;", DateTokenConverter.CONVERTER_KEY, "trails", "QazaqTour.infra:infra-network-service-parks"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("meta")
        private final C0073a meta;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("pageInfo")
        private final b pageInfo;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @SerializedName("trailIds")
        private final List<Integer> trailIds;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @SerializedName("trails")
        private final List<ec00> trails;

        /* JADX INFO: renamed from: nea$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000f\u0010\f¨\u0006\u0011"}, d2 = {"Lnea$a$a;", "", "", "a", "Ljava/lang/Integer;", "getItems", "()Ljava/lang/Integer;", "items", "", "b", "Ljava/lang/String;", "getStatus", "()Ljava/lang/String;", "status", "c", "getTimestamp", "timestamp", "QazaqTour.infra:infra-network-service-parks"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class C0073a {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @SerializedName("items")
            private final Integer items;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            @SerializedName("status")
            private final String status;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            @SerializedName("timestamp")
            private final String timestamp;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0073a)) {
                    return false;
                }
                C0073a c0073a = (C0073a) obj;
                return Intrinsics.f(this.items, c0073a.items) && Intrinsics.f(this.status, c0073a.status) && Intrinsics.f(this.timestamp, c0073a.timestamp);
            }

            public final int hashCode() {
                return ((((this.items == null ? 0 : this.items.hashCode()) * 31) + (this.status == null ? 0 : this.status.hashCode())) * 31) + (this.timestamp != null ? this.timestamp.hashCode() : 0);
            }

            public final String toString() {
                Integer num = this.items;
                String str = this.status;
                String str2 = this.timestamp;
                StringBuilder sb = new StringBuilder("Meta(items=");
                sb.append(num);
                sb.append(", status=");
                sb.append(str);
                sb.append(", timestamp=");
                return u.p(sb, str2, ")");
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000fR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\t\u001a\u0004\b\u0011\u0010\n¨\u0006\u0013"}, d2 = {"Lnea$a$b;", "", "", "a", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "hasNextPage", "", "b", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "itemCount", "", "c", "Ljava/lang/String;", "()Ljava/lang/String;", "nextCursor", DateTokenConverter.CONVERTER_KEY, "totalItemCount", "QazaqTour.infra:infra-network-service-parks"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @SerializedName("hasNextPage")
            private final Boolean hasNextPage;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            @SerializedName("itemCount")
            private final Integer itemCount;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            @SerializedName("nextCursor")
            private final String nextCursor;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            @SerializedName("totalItemCount")
            private final Integer totalItemCount;

            /* JADX INFO: renamed from: a, reason: from getter */
            public final Boolean getHasNextPage() {
                return this.hasNextPage;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final Integer getItemCount() {
                return this.itemCount;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final String getNextCursor() {
                return this.nextCursor;
            }

            /* JADX INFO: renamed from: d, reason: from getter */
            public final Integer getTotalItemCount() {
                return this.totalItemCount;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return Intrinsics.f(this.hasNextPage, bVar.hasNextPage) && Intrinsics.f(this.itemCount, bVar.itemCount) && Intrinsics.f(this.nextCursor, bVar.nextCursor) && Intrinsics.f(this.totalItemCount, bVar.totalItemCount);
            }

            public final int hashCode() {
                return ((((((this.hasNextPage == null ? 0 : this.hasNextPage.hashCode()) * 31) + (this.itemCount == null ? 0 : this.itemCount.hashCode())) * 31) + (this.nextCursor == null ? 0 : this.nextCursor.hashCode())) * 31) + (this.totalItemCount != null ? this.totalItemCount.hashCode() : 0);
            }

            public final String toString() {
                return "PageInfo(hasNextPage=" + this.hasNextPage + ", itemCount=" + this.itemCount + ", nextCursor=" + this.nextCursor + ", totalItemCount=" + this.totalItemCount + ")";
            }
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final b getPageInfo() {
            return this.pageInfo;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final List getTrailIds() {
            return this.trailIds;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final List getTrails() {
            return this.trails;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.f(this.meta, aVar.meta) && Intrinsics.f(this.pageInfo, aVar.pageInfo) && Intrinsics.f(this.trailIds, aVar.trailIds) && Intrinsics.f(this.trails, aVar.trails);
        }

        public final int hashCode() {
            return ((((((this.meta == null ? 0 : this.meta.hashCode()) * 31) + (this.pageInfo == null ? 0 : this.pageInfo.hashCode())) * 31) + (this.trailIds == null ? 0 : this.trailIds.hashCode())) * 31) + (this.trails != null ? this.trails.hashCode() : 0);
        }

        public final String toString() {
            return "Response(meta=" + this.meta + ", pageInfo=" + this.pageInfo + ", trailIds=" + this.trailIds + ", trails=" + this.trails + ")";
        }
    }

    @c6e("xxxxxxxxxxxxxxxv2/areas/{area_id}/download-trails")
    Object a(@pqp("area_id") long j, @itr("after") String str, @itr("u") String str2, @itr("bundle_child_maps_for_parent_trail") boolean z, Continuation<? super lbt<a>> continuation);
}
