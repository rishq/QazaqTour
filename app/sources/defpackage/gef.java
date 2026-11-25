package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.google.gson.annotations.SerializedName;
import io.ktor.http.LinkHeader;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\b\u0018\u00002\u00020\u0001:\u0002\u0004\tR$\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0004\u0010\u0006R$\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0005\u001a\u0004\b\t\u0010\u0006¨\u0006\u000b"}, d2 = {"Lgef;", "", "", "Lgef$a;", "a", "Ljava/util/List;", "()Ljava/util/List;", "featuredGuides", "Lgef$b;", "b", "locationsWithGuides", "AllTrails:guides-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class gef {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("featuredGuides")
    private final List<a> featuredGuides;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("locationsWithGuides")
    private final List<b> locationsWithGuides;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0003R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\t\u001a\u0004\b\u000e\u0010\u000bR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\t\u001a\u0004\b\u0003\u0010\u000bR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\r\u0010\u0014¨\u0006\u0016"}, d2 = {"Lgef$a;", "", "", "a", "Ljava/lang/Long;", "b", "()Ljava/lang/Long;", "id", "", "Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/String;", LinkHeader.Parameters.Title, "c", "getSlug", "slug", "basePhotoUrl", "Lgef$a$a;", "e", "Lgef$a$a;", "()Lgef$a$a;", "theme", "AllTrails:guides-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("ID")
        private final Long id;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName(LinkHeader.Parameters.Title)
        private final String title;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @SerializedName("slug")
        private final String slug;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @SerializedName("photoUrl")
        private final String basePhotoUrl;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @SerializedName("theme")
        private final C0048a theme;

        /* JADX INFO: renamed from: gef$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\u0007\u0010\u0005¨\u0006\t"}, d2 = {"Lgef$a$a;", "", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "backgroundHexColor", "b", "blockQuoteHexColor", "AllTrails:guides-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class C0048a {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @SerializedName("background")
            private final String backgroundHexColor;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            @SerializedName("blockquote")
            private final String blockQuoteHexColor;

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getBackgroundHexColor() {
                return this.backgroundHexColor;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final String getBlockQuoteHexColor() {
                return this.blockQuoteHexColor;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0048a)) {
                    return false;
                }
                C0048a c0048a = (C0048a) obj;
                return Intrinsics.f(this.backgroundHexColor, c0048a.backgroundHexColor) && Intrinsics.f(this.blockQuoteHexColor, c0048a.blockQuoteHexColor);
            }

            public final int hashCode() {
                return ((this.backgroundHexColor == null ? 0 : this.backgroundHexColor.hashCode()) * 31) + (this.blockQuoteHexColor != null ? this.blockQuoteHexColor.hashCode() : 0);
            }

            public final String toString() {
                return u.k("Theme(backgroundHexColor=", this.backgroundHexColor, ", blockQuoteHexColor=", this.blockQuoteHexColor, ")");
            }
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getBasePhotoUrl() {
            return this.basePhotoUrl;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Long getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final C0048a getTheme() {
            return this.theme;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.f(this.id, aVar.id) && Intrinsics.f(this.title, aVar.title) && Intrinsics.f(this.slug, aVar.slug) && Intrinsics.f(this.basePhotoUrl, aVar.basePhotoUrl) && Intrinsics.f(this.theme, aVar.theme);
        }

        public final int hashCode() {
            return ((((((((this.id == null ? 0 : this.id.hashCode()) * 31) + (this.title == null ? 0 : this.title.hashCode())) * 31) + (this.slug == null ? 0 : this.slug.hashCode())) * 31) + (this.basePhotoUrl == null ? 0 : this.basePhotoUrl.hashCode())) * 31) + (this.theme != null ? this.theme.hashCode() : 0);
        }

        public final String toString() {
            Long l = this.id;
            String str = this.title;
            String str2 = this.slug;
            String str3 = this.basePhotoUrl;
            C0048a c0048a = this.theme;
            StringBuilder sbG = hza.g("FeaturedGuide(id=", l, ", title=", str, ", slug=");
            rr4.B(sbG, str2, ", basePhotoUrl=", str3, ", theme=");
            sbG.append(c0048a);
            sbG.append(")");
            return sbG.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u000f\u001a\u0004\b\t\u0010\u0011R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0013\u0010\u0011R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0017\u001a\u0004\b\u0003\u0010\u0018R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010 \u001a\u0004\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001c\u001a\u0004\b\u001b\u0010\u001e¨\u0006!"}, d2 = {"Lgef$b;", "", "", "a", "Ljava/lang/Long;", "e", "()Ljava/lang/Long;", "mainCountryId", "", "b", "Ljava/util/List;", "c", "()Ljava/util/List;", "locationIds", "", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "name", DateTokenConverter.CONVERTER_KEY, "locationAttribute", "locationType", "", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "default", "", "g", "Ljava/lang/Integer;", "h", "()Ljava/lang/Integer;", "numResults", "numGuides", "AllTrails:guides-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("ID")
        private final Long mainCountryId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("queryIDs")
        private final List<Long> locationIds;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @SerializedName("name")
        private final String name;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @SerializedName("attribute")
        private final String locationAttribute;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @SerializedName(LinkHeader.Parameters.Type)
        private final String locationType;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @SerializedName("default")
        private final Boolean default;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        @SerializedName("numResults")
        private final Integer numResults;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        @SerializedName("numGuides")
        private final Integer numGuides;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Boolean getDefault() {
            return this.default;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLocationAttribute() {
            return this.locationAttribute;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final List getLocationIds() {
            return this.locationIds;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getLocationType() {
            return this.locationType;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final Long getMainCountryId() {
            return this.mainCountryId;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.f(this.mainCountryId, bVar.mainCountryId) && Intrinsics.f(this.locationIds, bVar.locationIds) && Intrinsics.f(this.name, bVar.name) && Intrinsics.f(this.locationAttribute, bVar.locationAttribute) && Intrinsics.f(this.locationType, bVar.locationType) && Intrinsics.f(this.default, bVar.default) && Intrinsics.f(this.numResults, bVar.numResults) && Intrinsics.f(this.numGuides, bVar.numGuides);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final Integer getNumGuides() {
            return this.numGuides;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final Integer getNumResults() {
            return this.numResults;
        }

        public final int hashCode() {
            return ((((((((((((((this.mainCountryId == null ? 0 : this.mainCountryId.hashCode()) * 31) + (this.locationIds == null ? 0 : this.locationIds.hashCode())) * 31) + (this.name == null ? 0 : this.name.hashCode())) * 31) + (this.locationAttribute == null ? 0 : this.locationAttribute.hashCode())) * 31) + (this.locationType == null ? 0 : this.locationType.hashCode())) * 31) + (this.default == null ? 0 : this.default.hashCode())) * 31) + (this.numResults == null ? 0 : this.numResults.hashCode())) * 31) + (this.numGuides != null ? this.numGuides.hashCode() : 0);
        }

        public final String toString() {
            Long l = this.mainCountryId;
            List<Long> list = this.locationIds;
            String str = this.name;
            String str2 = this.locationAttribute;
            String str3 = this.locationType;
            Boolean bool = this.default;
            Integer num = this.numResults;
            Integer num2 = this.numGuides;
            StringBuilder sb = new StringBuilder("LocationsWithGuides(mainCountryId=");
            sb.append(l);
            sb.append(", locationIds=");
            sb.append(list);
            sb.append(", name=");
            rr4.B(sb, str, ", locationAttribute=", str2, ", locationType=");
            sb.append(str3);
            sb.append(", default=");
            sb.append(bool);
            sb.append(", numResults=");
            sb.append(num);
            sb.append(", numGuides=");
            sb.append(num2);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getFeaturedGuides() {
        return this.featuredGuides;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getLocationsWithGuides() {
        return this.locationsWithGuides;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gef)) {
            return false;
        }
        gef gefVar = (gef) obj;
        return Intrinsics.f(this.featuredGuides, gefVar.featuredGuides) && Intrinsics.f(this.locationsWithGuides, gefVar.locationsWithGuides);
    }

    public final int hashCode() {
        return ((this.featuredGuides == null ? 0 : this.featuredGuides.hashCode()) * 31) + (this.locationsWithGuides != null ? this.locationsWithGuides.hashCode() : 0);
    }

    public final String toString() {
        return coi.i("GuidesLandingPageApiModel(featuredGuides=", ", locationsWithGuides=", ")", this.featuredGuides, this.locationsWithGuides);
    }
}
