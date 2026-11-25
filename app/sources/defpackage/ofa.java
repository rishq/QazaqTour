package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.google.gson.annotations.SerializedName;
import com.mapbox.maps.MapboxMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\fJ4\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u0006H§@¢\u0006\u0004\b\n\u0010\u000b¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lofa;", "", "", "areaId", "", "section", "", MapboxMap.QFE_LIMIT, "Llbt;", "Lofa$a;", "c", "(JLjava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "AllTrails.infra:infra-network-service-parks"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface ofa {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\t\u0004R$\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0004\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lofa$a;", "", "", "Lofa$a$b;", "a", "Ljava/util/List;", "()Ljava/util/List;", "photos", "Lofa$a$a;", "b", "Lofa$a$a;", "getPageInfo", "()Lofa$a$a;", "pageInfo", "AllTrails.infra:infra-network-service-parks"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("photos")
        private final List<b> photos;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("pageInfo")
        private final C0082a pageInfo;

        /* JADX INFO: renamed from: ofa$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015¨\u0006\u001a"}, d2 = {"Lofa$a$a;", "", "", "a", "Ljava/lang/Boolean;", "getHasPrevPage", "()Ljava/lang/Boolean;", "hasPrevPage", "b", "getHasNextPage", "hasNextPage", "", "c", "Ljava/lang/Integer;", "getItemCount", "()Ljava/lang/Integer;", "itemCount", "", DateTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "getPrevCursor", "()Ljava/lang/String;", "prevCursor", "e", "getNextCursor", "nextCursor", "AllTrails.infra:infra-network-service-parks"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class C0082a {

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

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0082a)) {
                    return false;
                }
                C0082a c0082a = (C0082a) obj;
                return Intrinsics.f(this.hasPrevPage, c0082a.hasPrevPage) && Intrinsics.f(this.hasNextPage, c0082a.hasNextPage) && Intrinsics.f(this.itemCount, c0082a.itemCount) && Intrinsics.f(this.prevCursor, c0082a.prevCursor) && Intrinsics.f(this.nextCursor, c0082a.nextCursor);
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
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0003\u0003\f\bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u0003\u0010\u000eR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\b\u0010\u0019¨\u0006\u001b"}, d2 = {"Lofa$a$b;", "", "", "a", "Ljava/lang/String;", "getGroupUid", "()Ljava/lang/String;", "groupUid", "b", "getGroupName", "groupName", "Lofa$a$b$a;", "c", "Lofa$a$b$a;", "()Lofa$a$b$a;", a8k.MAP_MARKER_TYPE, "Lofa$a$b$c;", DateTokenConverter.CONVERTER_KEY, "Lofa$a$b$c;", "getTrail", "()Lofa$a$b$c;", "trail", "Lofa$a$b$b;", "e", "Lofa$a$b$b;", "()Lofa$a$b$b;", "topSight", "AllTrails.infra:infra-network-service-parks"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final class b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @SerializedName("groupUid")
            private final String groupUid;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            @SerializedName("groupName")
            private final String groupName;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            @SerializedName(a8k.MAP_MARKER_TYPE)
            private final C0083a photo;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            @SerializedName("trail")
            private final c trail;

            /* JADX INFO: renamed from: e, reason: from kotlin metadata */
            @SerializedName("topSight")
            private final C0086b topSight;

            /* JADX INFO: renamed from: ofa$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
            @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\b\u0003R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\b\u0010\u0010¨\u0006\u0012"}, d2 = {"Lofa$a$b$a;", "", "", "a", "Ljava/lang/Long;", "()Ljava/lang/Long;", "id", "Lofa$a$b$a$b;", "b", "Lofa$a$b$a$b;", "getUser", "()Lofa$a$b$a$b;", "user", "Lofa$a$b$a$a;", "c", "Lofa$a$b$a$a;", "()Lofa$a$b$a$a;", "metadata", "AllTrails.infra:infra-network-service-parks"}, k = 1, mv = {2, 4, 0}, xi = 48)
            public static final /* data */ class C0083a {

                /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                @SerializedName("id")
                private final Long id;

                /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                @SerializedName("user")
                private final C0085b user;

                /* JADX INFO: renamed from: c, reason: from kotlin metadata */
                @SerializedName("metadata")
                private final C0084a metadata;

                /* JADX INFO: renamed from: ofa$a$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
                @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0005¨\u0006\n"}, d2 = {"Lofa$a$b$a$a;", "", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "cursor", "b", "getCreated", "created", "AllTrails.infra:infra-network-service-parks"}, k = 1, mv = {2, 4, 0}, xi = 48)
                public static final /* data */ class C0084a {

                    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                    @SerializedName("cursor")
                    private final String cursor;

                    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                    @SerializedName("created")
                    private final String created;

                    /* JADX INFO: renamed from: a, reason: from getter */
                    public final String getCursor() {
                        return this.cursor;
                    }

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (!(obj instanceof C0084a)) {
                            return false;
                        }
                        C0084a c0084a = (C0084a) obj;
                        return Intrinsics.f(this.cursor, c0084a.cursor) && Intrinsics.f(this.created, c0084a.created);
                    }

                    public final int hashCode() {
                        return ((this.cursor == null ? 0 : this.cursor.hashCode()) * 31) + (this.created != null ? this.created.hashCode() : 0);
                    }

                    public final String toString() {
                        return u.k("Metadata(cursor=", this.cursor, ", created=", this.created, ")");
                    }
                }

                /* JADX INFO: renamed from: ofa$a$b$a$b, reason: collision with other inner class name */
                /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
                @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000f\u0010\fR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\n\u001a\u0004\b\u0012\u0010\f¨\u0006\u0014"}, d2 = {"Lofa$a$b$a$b;", "", "", "a", "Ljava/lang/Long;", "getId", "()Ljava/lang/Long;", "id", "", "b", "Ljava/lang/String;", "getFirstName", "()Ljava/lang/String;", "firstName", "c", "getLastName", "lastName", DateTokenConverter.CONVERTER_KEY, "getUuid", "uuid", "AllTrails.infra:infra-network-service-parks"}, k = 1, mv = {2, 4, 0}, xi = 48)
                public static final /* data */ class C0085b {

                    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                    @SerializedName("id")
                    private final Long id;

                    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                    @SerializedName("firstName")
                    private final String firstName;

                    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
                    @SerializedName("lastName")
                    private final String lastName;

                    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
                    @SerializedName("uuid")
                    private final String uuid;

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (!(obj instanceof C0085b)) {
                            return false;
                        }
                        C0085b c0085b = (C0085b) obj;
                        return Intrinsics.f(this.id, c0085b.id) && Intrinsics.f(this.firstName, c0085b.firstName) && Intrinsics.f(this.lastName, c0085b.lastName) && Intrinsics.f(this.uuid, c0085b.uuid);
                    }

                    public final int hashCode() {
                        return ((((((this.id == null ? 0 : this.id.hashCode()) * 31) + (this.firstName == null ? 0 : this.firstName.hashCode())) * 31) + (this.lastName == null ? 0 : this.lastName.hashCode())) * 31) + (this.uuid != null ? this.uuid.hashCode() : 0);
                    }

                    public final String toString() {
                        Long l = this.id;
                        String str = this.firstName;
                        return rr4.r(hza.g("User(id=", l, ", firstName=", str, ", lastName="), this.lastName, ", uuid=", this.uuid, ")");
                    }
                }

                /* JADX INFO: renamed from: a, reason: from getter */
                public final Long getId() {
                    return this.id;
                }

                /* JADX INFO: renamed from: b, reason: from getter */
                public final C0084a getMetadata() {
                    return this.metadata;
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof C0083a)) {
                        return false;
                    }
                    C0083a c0083a = (C0083a) obj;
                    return Intrinsics.f(this.id, c0083a.id) && Intrinsics.f(this.user, c0083a.user) && Intrinsics.f(this.metadata, c0083a.metadata);
                }

                public final int hashCode() {
                    return ((((this.id == null ? 0 : this.id.hashCode()) * 31) + (this.user == null ? 0 : this.user.hashCode())) * 31) + (this.metadata != null ? this.metadata.hashCode() : 0);
                }

                public final String toString() {
                    return "PhotoResponse(id=" + this.id + ", user=" + this.user + ", metadata=" + this.metadata + ")";
                }
            }

            /* JADX INFO: renamed from: ofa$a$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n¨\u0006\f"}, d2 = {"Lofa$a$b$b;", "", "", "a", "Ljava/lang/Long;", "()Ljava/lang/Long;", "id", "", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "name", "AllTrails.infra:infra-network-service-parks"}, k = 1, mv = {2, 4, 0}, xi = 48)
            public static final /* data */ class C0086b {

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
                    if (!(obj instanceof C0086b)) {
                        return false;
                    }
                    C0086b c0086b = (C0086b) obj;
                    return Intrinsics.f(this.id, c0086b.id) && Intrinsics.f(this.name, c0086b.name);
                }

                public final int hashCode() {
                    return ((this.id == null ? 0 : this.id.hashCode()) * 31) + (this.name != null ? this.name.hashCode() : 0);
                }

                public final String toString() {
                    return "TopSightResponse(id=" + this.id + ", name=" + this.name + ")";
                }
            }

            /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
            @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000f\u0010\fR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lofa$a$b$c;", "", "", "a", "Ljava/lang/Long;", "getId", "()Ljava/lang/Long;", "id", "", "b", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "name", "c", "getSlug", "slug", "", DateTokenConverter.CONVERTER_KEY, "Ljava/lang/Float;", "getLengthInMeters", "()Ljava/lang/Float;", "lengthInMeters", "AllTrails.infra:infra-network-service-parks"}, k = 1, mv = {2, 4, 0}, xi = 48)
            public static final /* data */ class c {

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

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof c)) {
                        return false;
                    }
                    c cVar = (c) obj;
                    return Intrinsics.f(this.id, cVar.id) && Intrinsics.f(this.name, cVar.name) && Intrinsics.f(this.slug, cVar.slug) && Intrinsics.f(this.lengthInMeters, cVar.lengthInMeters);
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
            public final C0083a getPhoto() {
                return this.photo;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final C0086b getTopSight() {
                return this.topSight;
            }
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final List getPhotos() {
            return this.photos;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.f(this.photos, aVar.photos) && Intrinsics.f(this.pageInfo, aVar.pageInfo);
        }

        public final int hashCode() {
            return ((this.photos == null ? 0 : this.photos.hashCode()) * 31) + (this.pageInfo != null ? this.pageInfo.hashCode() : 0);
        }

        public final String toString() {
            return "PhotoSectionResponse(photos=" + this.photos + ", pageInfo=" + this.pageInfo + ")";
        }
    }

    @c6e("parks/{areaId}/photos/highlights")
    Object c(@pqp("areaId") long j, @itr("section") String str, @itr(MapboxMap.QFE_LIMIT) int i, Continuation<? super lbt<a>> continuation);
}
