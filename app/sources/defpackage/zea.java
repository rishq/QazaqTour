package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\bJ \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lzea;", "", "", "mapId", "Llbt;", "Lzea$a;", "c", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "feature-tagalong-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface zea {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0003R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\u0003\u0010\u000b¨\u0006\r"}, d2 = {"Lzea$a;", "", "", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "viewerRelationshipToMap", "", "Lzea$a$a;", "Ljava/util/List;", "()Ljava/util/List;", "users", "feature-tagalong-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("viewer_relationship")
        private final String viewerRelationshipToMap;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("map_users")
        private final List<C0102a> users;

        /* JADX INFO: renamed from: zea$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0003R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n¨\u0006\f"}, d2 = {"Lzea$a$a;", "", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "relationshipToMap", "Lzea$a$a$a;", "b", "Lzea$a$a$a;", "()Lzea$a$a$a;", "user", "feature-tagalong-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class C0102a {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @SerializedName("relationship")
            private final String relationshipToMap;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            @SerializedName("user")
            private final C0103a user;

            /* JADX INFO: renamed from: zea$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
            @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u000f\u001a\u0004\b\u0003\u0010\u0011R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000f\u001a\u0004\b\u000e\u0010\u0011¨\u0006\u0015"}, d2 = {"Lzea$a$a$a;", "", "", "a", "Ljava/lang/Integer;", "b", "()Ljava/lang/Integer;", "id", "", "Ljava/lang/Boolean;", "e", "()Ljava/lang/Boolean;", "isPro", "", "c", "Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/String;", "slug", "firstName", "lastName", "feature-tagalong-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
            public static final /* data */ class C0103a {

                /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                @SerializedName("id")
                private final Integer id;

                /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                @SerializedName("pro")
                private final Boolean isPro;

                /* JADX INFO: renamed from: c, reason: from kotlin metadata */
                @SerializedName("slug")
                private final String slug;

                /* JADX INFO: renamed from: d, reason: from kotlin metadata */
                @SerializedName("firstName")
                private final String firstName;

                /* JADX INFO: renamed from: e, reason: from kotlin metadata */
                @SerializedName("lastName")
                private final String lastName;

                /* JADX INFO: renamed from: a, reason: from getter */
                public final String getFirstName() {
                    return this.firstName;
                }

                /* JADX INFO: renamed from: b, reason: from getter */
                public final Integer getId() {
                    return this.id;
                }

                /* JADX INFO: renamed from: c, reason: from getter */
                public final String getLastName() {
                    return this.lastName;
                }

                /* JADX INFO: renamed from: d, reason: from getter */
                public final String getSlug() {
                    return this.slug;
                }

                /* JADX INFO: renamed from: e, reason: from getter */
                public final Boolean getIsPro() {
                    return this.isPro;
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof C0103a)) {
                        return false;
                    }
                    C0103a c0103a = (C0103a) obj;
                    return Intrinsics.f(this.id, c0103a.id) && Intrinsics.f(this.isPro, c0103a.isPro) && Intrinsics.f(this.slug, c0103a.slug) && Intrinsics.f(this.firstName, c0103a.firstName) && Intrinsics.f(this.lastName, c0103a.lastName);
                }

                public final int hashCode() {
                    return ((((((((this.id == null ? 0 : this.id.hashCode()) * 31) + (this.isPro == null ? 0 : this.isPro.hashCode())) * 31) + (this.slug == null ? 0 : this.slug.hashCode())) * 31) + (this.firstName == null ? 0 : this.firstName.hashCode())) * 31) + (this.lastName != null ? this.lastName.hashCode() : 0);
                }

                public final String toString() {
                    Integer num = this.id;
                    Boolean bool = this.isPro;
                    String str = this.slug;
                    String str2 = this.firstName;
                    String str3 = this.lastName;
                    StringBuilder sb = new StringBuilder("User(id=");
                    sb.append(num);
                    sb.append(", isPro=");
                    sb.append(bool);
                    sb.append(", slug=");
                    rr4.B(sb, str, ", firstName=", str2, ", lastName=");
                    return u.p(sb, str3, ")");
                }
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getRelationshipToMap() {
                return this.relationshipToMap;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final C0103a getUser() {
                return this.user;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0102a)) {
                    return false;
                }
                C0102a c0102a = (C0102a) obj;
                return Intrinsics.f(this.relationshipToMap, c0102a.relationshipToMap) && Intrinsics.f(this.user, c0102a.user);
            }

            public final int hashCode() {
                return ((this.relationshipToMap == null ? 0 : this.relationshipToMap.hashCode()) * 31) + (this.user != null ? this.user.hashCode() : 0);
            }

            public final String toString() {
                return "TagalongUser(relationshipToMap=" + this.relationshipToMap + ", user=" + this.user + ")";
            }
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final List getUsers() {
            return this.users;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getViewerRelationshipToMap() {
            return this.viewerRelationshipToMap;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.f(this.viewerRelationshipToMap, aVar.viewerRelationshipToMap) && Intrinsics.f(this.users, aVar.users);
        }

        public final int hashCode() {
            return ((this.viewerRelationshipToMap == null ? 0 : this.viewerRelationshipToMap.hashCode()) * 31) + (this.users != null ? this.users.hashCode() : 0);
        }

        public final String toString() {
            return coi.h("TagalongApiModel(viewerRelationshipToMap=", this.viewerRelationshipToMap, ", users=", this.users, ")");
        }
    }

    @c6e("maps/{mapId}/tagged_users")
    Object c(@pqp("mapId") long j, Continuation<? super lbt<a>> continuation);
}
