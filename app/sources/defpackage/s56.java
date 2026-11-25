package defpackage;

import com.google.gson.annotations.SerializedName;
import io.ktor.http.LinkHeader;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0017B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\b¨\u0006\u0018"}, d2 = {"Ls56;", "", "", "Ls56$a;", "users", "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Ls56;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getUsers", "a", "AllTrails.cmty:cmty-connections-service"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class s56 {

    @SerializedName("users")
    private final List<a> users;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b1\b\u0086\b\u0018\u00002\u00020\u0001:\u0002;<Bu\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0015J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u0015J\u0012\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b!\u0010\u0018J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u0015J\u0012\u0010#\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u0015J\u0094\u0001\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b&\u0010\u0015J\u0010\u0010'\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010*\u001a\u00020\n2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b*\u0010+R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010,\u001a\u0004\b-\u0010\u0015R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010,\u001a\u0004\b.\u0010\u0015R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010/\u001a\u0004\b0\u0010\u0018R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00101\u001a\u0004\b2\u0010\u001aR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010,\u001a\u0004\b3\u0010\u0015R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00104\u001a\u0004\b\u000b\u0010\u001dR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00105\u001a\u0004\b6\u0010\u001fR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010,\u001a\u0004\b7\u0010\u0015R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010/\u001a\u0004\b8\u0010\u0018R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010,\u001a\u0004\b9\u0010\u0015R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010,\u001a\u0004\b:\u0010\u0015¨\u0006="}, d2 = {"Ls56$a;", "", "", "cityName", "countryName", "", "exclude", "Ls56$a$a;", "geolocation", "id", "", "isPro", "Ls56$a$b;", "justification", "name", "popularity", "slug", "stateName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ls56$a$a;Ljava/lang/String;Ljava/lang/Boolean;Ls56$a$b;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/lang/Integer;", "component4", "()Ls56$a$a;", "component5", "component6", "()Ljava/lang/Boolean;", "component7", "()Ls56$a$b;", "component8", "component9", "component10", "component11", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ls56$a$a;Ljava/lang/String;Ljava/lang/Boolean;Ls56$a$b;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Ls56$a;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCityName", "getCountryName", "Ljava/lang/Integer;", "getExclude", "Ls56$a$a;", "getGeolocation", "getId", "Ljava/lang/Boolean;", "Ls56$a$b;", "getJustification", "getName", "getPopularity", "getSlug", "getStateName", "a", "b", "AllTrails.cmty:cmty-connections-service"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class a {

        @SerializedName("city_name")
        private final String cityName;

        @SerializedName("country_name")
        private final String countryName;

        @SerializedName("exclude")
        private final Integer exclude;

        @SerializedName("_geoloc")
        private final C0095a geolocation;

        @SerializedName("id")
        private final String id;

        @SerializedName("is_pro")
        private final Boolean isPro;

        @SerializedName("justification")
        private final b justification;

        @SerializedName("name")
        private final String name;

        @SerializedName("popularity")
        private final Integer popularity;

        @SerializedName("slug")
        private final String slug;

        @SerializedName("state_name")
        private final String stateName;

        /* JADX INFO: renamed from: s56$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ(\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\b¨\u0006\u0019"}, d2 = {"Ls56$a$a;", "", "", "latitude", "longitude", "<init>", "(Ljava/lang/Double;Ljava/lang/Double;)V", "component1", "()Ljava/lang/Double;", "component2", "copy", "(Ljava/lang/Double;Ljava/lang/Double;)Ls56$a$a;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Double;", "getLatitude", "getLongitude", "AllTrails.cmty:cmty-connections-service"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class C0095a {

            @SerializedName("latitude")
            private final Double latitude;

            @SerializedName("longitude")
            private final Double longitude;

            public C0095a(Double d, Double d2) {
                this.latitude = d;
                this.longitude = d2;
            }

            public static /* synthetic */ C0095a copy$default(C0095a c0095a, Double d, Double d2, int i, Object obj) {
                if ((i & 1) != 0) {
                    d = c0095a.latitude;
                }
                if ((i & 2) != 0) {
                    d2 = c0095a.longitude;
                }
                return c0095a.copy(d, d2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Double getLatitude() {
                return this.latitude;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final Double getLongitude() {
                return this.longitude;
            }

            public final C0095a copy(Double latitude, Double longitude) {
                return new C0095a(latitude, longitude);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof C0095a)) {
                    return false;
                }
                C0095a c0095a = (C0095a) other;
                return Intrinsics.f(this.latitude, c0095a.latitude) && Intrinsics.f(this.longitude, c0095a.longitude);
            }

            public final Double getLatitude() {
                return this.latitude;
            }

            public final Double getLongitude() {
                return this.longitude;
            }

            public int hashCode() {
                return ((this.latitude == null ? 0 : this.latitude.hashCode()) * 31) + (this.longitude != null ? this.longitude.hashCode() : 0);
            }

            public String toString() {
                return "Geolocation(latitude=" + this.latitude + ", longitude=" + this.longitude + ")";
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001cB!\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ.\u0010\f\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b¨\u0006\u001d"}, d2 = {"Ls56$a$b;", "", "", "Ls56$a$b$a;", "extraReasons", "primaryReason", "<init>", "(Ljava/util/List;Ls56$a$b$a;)V", "component1", "()Ljava/util/List;", "component2", "()Ls56$a$b$a;", "copy", "(Ljava/util/List;Ls56$a$b$a;)Ls56$a$b;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getExtraReasons", "Ls56$a$b$a;", "getPrimaryReason", "a", "AllTrails.cmty:cmty-connections-service"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class b {

            @SerializedName("extraReasons")
            private final List<C0096a> extraReasons;

            @SerializedName("primaryReason")
            private final C0096a primaryReason;

            /* JADX INFO: renamed from: s56$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
            @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ4\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001c\u0010\n¨\u0006\u001d"}, d2 = {"Ls56$a$b$a;", "", "", onh.MAP_MARKER_TYPE, "", "score", LinkHeader.Parameters.Type, "<init>", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Double;", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;)Ls56$a$b$a;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getLabel", "Ljava/lang/Double;", "getScore", "getType", "AllTrails.cmty:cmty-connections-service"}, k = 1, mv = {2, 4, 0}, xi = 48)
            public static final /* data */ class C0096a {

                @SerializedName(onh.MAP_MARKER_TYPE)
                private final String label;

                @SerializedName("score")
                private final Double score;

                @SerializedName(LinkHeader.Parameters.Type)
                private final String type;

                public C0096a(String str, Double d, String str2) {
                    this.label = str;
                    this.score = d;
                    this.type = str2;
                }

                public static /* synthetic */ C0096a copy$default(C0096a c0096a, String str, Double d, String str2, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = c0096a.label;
                    }
                    if ((i & 2) != 0) {
                        d = c0096a.score;
                    }
                    if ((i & 4) != 0) {
                        str2 = c0096a.type;
                    }
                    return c0096a.copy(str, d, str2);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getLabel() {
                    return this.label;
                }

                /* JADX INFO: renamed from: component2, reason: from getter */
                public final Double getScore() {
                    return this.score;
                }

                /* JADX INFO: renamed from: component3, reason: from getter */
                public final String getType() {
                    return this.type;
                }

                public final C0096a copy(String label, Double score, String type) {
                    return new C0096a(label, score, type);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof C0096a)) {
                        return false;
                    }
                    C0096a c0096a = (C0096a) other;
                    return Intrinsics.f(this.label, c0096a.label) && Intrinsics.f(this.score, c0096a.score) && Intrinsics.f(this.type, c0096a.type);
                }

                public final String getLabel() {
                    return this.label;
                }

                public final Double getScore() {
                    return this.score;
                }

                public final String getType() {
                    return this.type;
                }

                public int hashCode() {
                    return ((((this.label == null ? 0 : this.label.hashCode()) * 31) + (this.score == null ? 0 : this.score.hashCode())) * 31) + (this.type != null ? this.type.hashCode() : 0);
                }

                public String toString() {
                    String str = this.label;
                    Double d = this.score;
                    String str2 = this.type;
                    StringBuilder sb = new StringBuilder("Reason(label=");
                    sb.append(str);
                    sb.append(", score=");
                    sb.append(d);
                    sb.append(", type=");
                    return u.p(sb, str2, ")");
                }
            }

            public b(List<C0096a> list, C0096a c0096a) {
                this.extraReasons = list;
                this.primaryReason = c0096a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ b copy$default(b bVar, List list, C0096a c0096a, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = bVar.extraReasons;
                }
                if ((i & 2) != 0) {
                    c0096a = bVar.primaryReason;
                }
                return bVar.copy(list, c0096a);
            }

            public final List<C0096a> component1() {
                return this.extraReasons;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final C0096a getPrimaryReason() {
                return this.primaryReason;
            }

            public final b copy(List<C0096a> extraReasons, C0096a primaryReason) {
                return new b(extraReasons, primaryReason);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof b)) {
                    return false;
                }
                b bVar = (b) other;
                return Intrinsics.f(this.extraReasons, bVar.extraReasons) && Intrinsics.f(this.primaryReason, bVar.primaryReason);
            }

            public final List<C0096a> getExtraReasons() {
                return this.extraReasons;
            }

            public final C0096a getPrimaryReason() {
                return this.primaryReason;
            }

            public int hashCode() {
                return ((this.extraReasons == null ? 0 : this.extraReasons.hashCode()) * 31) + (this.primaryReason != null ? this.primaryReason.hashCode() : 0);
            }

            public String toString() {
                return "Justification(extraReasons=" + this.extraReasons + ", primaryReason=" + this.primaryReason + ")";
            }
        }

        public a(String str, String str2, Integer num, C0095a c0095a, String str3, Boolean bool, b bVar, String str4, Integer num2, String str5, String str6) {
            this.cityName = str;
            this.countryName = str2;
            this.exclude = num;
            this.geolocation = c0095a;
            this.id = str3;
            this.isPro = bool;
            this.justification = bVar;
            this.name = str4;
            this.popularity = num2;
            this.slug = str5;
            this.stateName = str6;
        }

        public static /* synthetic */ a copy$default(a aVar, String str, String str2, Integer num, C0095a c0095a, String str3, Boolean bool, b bVar, String str4, Integer num2, String str5, String str6, int i, Object obj) {
            if ((i & 1) != 0) {
                str = aVar.cityName;
            }
            if ((i & 2) != 0) {
                str2 = aVar.countryName;
            }
            if ((i & 4) != 0) {
                num = aVar.exclude;
            }
            if ((i & 8) != 0) {
                c0095a = aVar.geolocation;
            }
            if ((i & 16) != 0) {
                str3 = aVar.id;
            }
            if ((i & 32) != 0) {
                bool = aVar.isPro;
            }
            if ((i & 64) != 0) {
                bVar = aVar.justification;
            }
            if ((i & 128) != 0) {
                str4 = aVar.name;
            }
            if ((i & 256) != 0) {
                num2 = aVar.popularity;
            }
            if ((i & 512) != 0) {
                str5 = aVar.slug;
            }
            if ((i & 1024) != 0) {
                str6 = aVar.stateName;
            }
            String str7 = str5;
            String str8 = str6;
            String str9 = str4;
            Integer num3 = num2;
            Boolean bool2 = bool;
            b bVar2 = bVar;
            String str10 = str3;
            Integer num4 = num;
            return aVar.copy(str, str2, num4, c0095a, str10, bool2, bVar2, str9, num3, str7, str8);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCityName() {
            return this.cityName;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getSlug() {
            return this.slug;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getStateName() {
            return this.stateName;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCountryName() {
            return this.countryName;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Integer getExclude() {
            return this.exclude;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final C0095a getGeolocation() {
            return this.geolocation;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Boolean getIsPro() {
            return this.isPro;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final b getJustification() {
            return this.justification;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final Integer getPopularity() {
            return this.popularity;
        }

        public final a copy(String cityName, String countryName, Integer exclude, C0095a geolocation, String id, Boolean isPro, b justification, String name, Integer popularity, String slug, String stateName) {
            return new a(cityName, countryName, exclude, geolocation, id, isPro, justification, name, popularity, slug, stateName);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof a)) {
                return false;
            }
            a aVar = (a) other;
            return Intrinsics.f(this.cityName, aVar.cityName) && Intrinsics.f(this.countryName, aVar.countryName) && Intrinsics.f(this.exclude, aVar.exclude) && Intrinsics.f(this.geolocation, aVar.geolocation) && Intrinsics.f(this.id, aVar.id) && Intrinsics.f(this.isPro, aVar.isPro) && Intrinsics.f(this.justification, aVar.justification) && Intrinsics.f(this.name, aVar.name) && Intrinsics.f(this.popularity, aVar.popularity) && Intrinsics.f(this.slug, aVar.slug) && Intrinsics.f(this.stateName, aVar.stateName);
        }

        public final String getCityName() {
            return this.cityName;
        }

        public final String getCountryName() {
            return this.countryName;
        }

        public final Integer getExclude() {
            return this.exclude;
        }

        public final C0095a getGeolocation() {
            return this.geolocation;
        }

        public final String getId() {
            return this.id;
        }

        public final b getJustification() {
            return this.justification;
        }

        public final String getName() {
            return this.name;
        }

        public final Integer getPopularity() {
            return this.popularity;
        }

        public final String getSlug() {
            return this.slug;
        }

        public final String getStateName() {
            return this.stateName;
        }

        public int hashCode() {
            return ((((((((((((((((((((this.cityName == null ? 0 : this.cityName.hashCode()) * 31) + (this.countryName == null ? 0 : this.countryName.hashCode())) * 31) + (this.exclude == null ? 0 : this.exclude.hashCode())) * 31) + (this.geolocation == null ? 0 : this.geolocation.hashCode())) * 31) + (this.id == null ? 0 : this.id.hashCode())) * 31) + (this.isPro == null ? 0 : this.isPro.hashCode())) * 31) + (this.justification == null ? 0 : this.justification.hashCode())) * 31) + (this.name == null ? 0 : this.name.hashCode())) * 31) + (this.popularity == null ? 0 : this.popularity.hashCode())) * 31) + (this.slug == null ? 0 : this.slug.hashCode())) * 31) + (this.stateName != null ? this.stateName.hashCode() : 0);
        }

        public final Boolean isPro() {
            return this.isPro;
        }

        public String toString() {
            String str = this.cityName;
            String str2 = this.countryName;
            Integer num = this.exclude;
            C0095a c0095a = this.geolocation;
            String str3 = this.id;
            Boolean bool = this.isPro;
            b bVar = this.justification;
            String str4 = this.name;
            Integer num2 = this.popularity;
            String str5 = this.slug;
            String str6 = this.stateName;
            StringBuilder sbW = rr4.w("UserSearchResult(cityName=", str, ", countryName=", str2, ", exclude=");
            sbW.append(num);
            sbW.append(", geolocation=");
            sbW.append(c0095a);
            sbW.append(", id=");
            sbW.append(str3);
            sbW.append(", isPro=");
            sbW.append(bool);
            sbW.append(", justification=");
            sbW.append(bVar);
            sbW.append(", name=");
            sbW.append(str4);
            sbW.append(", popularity=");
            h18.r(sbW, num2, ", slug=", str5, ", stateName=");
            return u.p(sbW, str6, ")");
        }
    }

    public s56(List<a> list) {
        list.getClass();
        this.users = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ s56 copy$default(s56 s56Var, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = s56Var.users;
        }
        return s56Var.copy(list);
    }

    public final List<a> component1() {
        return this.users;
    }

    public final s56 copy(List<a> users) {
        users.getClass();
        return new s56(users);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof s56) && Intrinsics.f(this.users, ((s56) other).users);
    }

    public final List<a> getUsers() {
        return this.users;
    }

    public int hashCode() {
        return this.users.hashCode();
    }

    public String toString() {
        return yjx.j("ConnectionsUserSearchResult(users=", ")", this.users);
    }
}
