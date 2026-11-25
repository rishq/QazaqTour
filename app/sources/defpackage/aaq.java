package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u0006\u0004R$\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\f\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\n\u001a\u0004\b\u0004\u0010\u000b¨\u0006\r"}, d2 = {"Laaq;", "", "", "Laaq$b;", "a", "Ljava/util/List;", "b", "()Ljava/util/List;", "photos", "Laaq$a;", "Laaq$a;", "()Laaq$a;", "pageInfo", "gallery-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class aaq {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("photos")
    private final List<b> photos;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("pageInfo")
    private final a pageInfo;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u0003\u0010\u000eR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\f\u0010\u0013R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\b\u0010\u0013¨\u0006\u0017"}, d2 = {"Laaq$a;", "", "", "a", "Ljava/lang/Boolean;", "getHasPrevPage", "()Ljava/lang/Boolean;", "hasPrevPage", "b", "getHasNextPage", "hasNextPage", "", "c", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "itemCount", "", DateTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "()Ljava/lang/String;", "prevCursor", "e", "nextCursor", "gallery-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("hasPrevPage")
        private final Boolean hasPrevPage;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("hasNextPage")
        private final Boolean hasNextPage;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @SerializedName("itemCount")
        private final Integer itemCount;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @SerializedName("prevCursor")
        private final String prevCursor;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @SerializedName("nextCursor")
        private final String nextCursor;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Integer getItemCount() {
            return this.itemCount;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getNextCursor() {
            return this.nextCursor;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getPrevCursor() {
            return this.prevCursor;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.f(this.hasPrevPage, aVar.hasPrevPage) && Intrinsics.f(this.hasNextPage, aVar.hasNextPage) && Intrinsics.f(this.itemCount, aVar.itemCount) && Intrinsics.f(this.prevCursor, aVar.prevCursor) && Intrinsics.f(this.nextCursor, aVar.nextCursor);
        }

        public final int hashCode() {
            return ((((((((this.hasPrevPage == null ? 0 : this.hasPrevPage.hashCode()) * 31) + (this.hasNextPage == null ? 0 : this.hasNextPage.hashCode())) * 31) + (this.itemCount == null ? 0 : this.itemCount.hashCode())) * 31) + (this.prevCursor == null ? 0 : this.prevCursor.hashCode())) * 31) + (this.nextCursor != null ? this.nextCursor.hashCode() : 0);
        }

        public final String toString() {
            Boolean bool = this.hasPrevPage;
            Boolean bool2 = this.hasNextPage;
            Integer num = this.itemCount;
            String str = this.prevCursor;
            String str2 = this.nextCursor;
            StringBuilder sb = new StringBuilder("PageInfo(hasPrevPage=");
            sb.append(bool);
            sb.append(", hasNextPage=");
            sb.append(bool2);
            sb.append(", itemCount=");
            h18.r(sb, num, ", prevCursor=", str, ", nextCursor=");
            return u.p(sb, str2, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\b\u0003R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\b\u0010\rR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u000b\u0010\u0017¨\u0006\u0019"}, d2 = {"Laaq$b;", "", "", "a", "Ljava/lang/String;", "getGroupUid", "()Ljava/lang/String;", "groupUid", "b", "groupName", "Lx9q;", "c", "Lx9q;", "()Lx9q;", a8k.MAP_MARKER_TYPE, "Laaq$b$b;", DateTokenConverter.CONVERTER_KEY, "Laaq$b$b;", "()Laaq$b$b;", "trail", "Laaq$b$a;", "e", "Laaq$b$a;", "()Laaq$b$a;", "topSight", "gallery-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("groupUid")
        private final String groupUid;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("groupName")
        private final String groupName;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @SerializedName(a8k.MAP_MARKER_TYPE)
        private final x9q photo;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @SerializedName("trail")
        private final C0001b trail;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @SerializedName("topSight")
        private final a topSight;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n¨\u0006\f"}, d2 = {"Laaq$b$a;", "", "", "a", "Ljava/lang/Long;", "()Ljava/lang/Long;", "id", "", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "name", "gallery-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class a {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @SerializedName("id")
            private final Long id;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            @SerializedName("name")
            private final String name;

            /* JADX INFO: renamed from: a, reason: from getter */
            public final Long getId() {
                return this.id;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final String getName() {
                return this.name;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return Intrinsics.f(this.id, aVar.id) && Intrinsics.f(this.name, aVar.name);
            }

            public final int hashCode() {
                return ((this.id == null ? 0 : this.id.hashCode()) * 31) + (this.name != null ? this.name.hashCode() : 0);
            }

            public final String toString() {
                return "TopSightResponse(id=" + this.id + ", name=" + this.name + ")";
            }
        }

        /* JADX INFO: renamed from: aaq$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\t\u001a\u0004\b\r\u0010\u000bR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0010\u001a\u0004\b\b\u0010\u0011¨\u0006\u0013"}, d2 = {"Laaq$b$b;", "", "", "a", "Ljava/lang/Long;", "()Ljava/lang/Long;", "id", "", "b", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "name", DateTokenConverter.CONVERTER_KEY, "slug", "", "Ljava/lang/Float;", "()Ljava/lang/Float;", "lengthInMeters", "gallery-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class C0001b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @SerializedName("id")
            private final Long id;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            @SerializedName("name")
            private final String name;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            @SerializedName("slug")
            private final String slug;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            @SerializedName("length")
            private final Float lengthInMeters;

            /* JADX INFO: renamed from: a, reason: from getter */
            public final Long getId() {
                return this.id;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final Float getLengthInMeters() {
                return this.lengthInMeters;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final String getName() {
                return this.name;
            }

            /* JADX INFO: renamed from: d, reason: from getter */
            public final String getSlug() {
                return this.slug;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0001b)) {
                    return false;
                }
                C0001b c0001b = (C0001b) obj;
                return Intrinsics.f(this.id, c0001b.id) && Intrinsics.f(this.name, c0001b.name) && Intrinsics.f(this.slug, c0001b.slug) && Intrinsics.f(this.lengthInMeters, c0001b.lengthInMeters);
            }

            public final int hashCode() {
                return ((((((this.id == null ? 0 : this.id.hashCode()) * 31) + (this.name == null ? 0 : this.name.hashCode())) * 31) + (this.slug == null ? 0 : this.slug.hashCode())) * 31) + (this.lengthInMeters != null ? this.lengthInMeters.hashCode() : 0);
            }

            public final String toString() {
                Long l = this.id;
                String str = this.name;
                String str2 = this.slug;
                Float f = this.lengthInMeters;
                StringBuilder sbG = hza.g("TrailResponse(id=", l, ", name=", str, ", slug=");
                sbG.append(str2);
                sbG.append(", lengthInMeters=");
                sbG.append(f);
                sbG.append(")");
                return sbG.toString();
            }
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getGroupName() {
            return this.groupName;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final x9q getPhoto() {
            return this.photo;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final a getTopSight() {
            return this.topSight;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final C0001b getTrail() {
            return this.trail;
        }
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final a getPageInfo() {
        return this.pageInfo;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getPhotos() {
        return this.photos;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aaq)) {
            return false;
        }
        aaq aaqVar = (aaq) obj;
        return Intrinsics.f(this.photos, aaqVar.photos) && Intrinsics.f(this.pageInfo, aaqVar.pageInfo);
    }

    public final int hashCode() {
        return ((this.photos == null ? 0 : this.photos.hashCode()) * 31) + (this.pageInfo != null ? this.pageInfo.hashCode() : 0);
    }

    public final String toString() {
        return "PhotoSectionResponse(photos=" + this.photos + ", pageInfo=" + this.pageInfo + ")";
    }
}
