package defpackage;

import com.appsflyer.AdRevenueScheme;
import com.google.gson.annotations.SerializedName;
import io.ktor.http.LinkHeader;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\b\n\u0002\b\u001c\b\u0086\b\u0018\u00002\u00020\u0001:\u0002OPB»\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001cJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u001cJ\u0012\u0010!\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b!\u0010\u001eJ\u0012\u0010\"\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b$\u0010\u001cJ\u0012\u0010%\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b%\u0010\u001cJ\u0012\u0010&\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b&\u0010\u001eJ\u0012\u0010'\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b'\u0010(J\u0012\u0010)\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b)\u0010\u001eJ\u0012\u0010*\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b*\u0010\u001cJ\u0012\u0010+\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b+\u0010\u001cJ\u0012\u0010,\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b,\u0010\u001cJ\u0012\u0010-\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b-\u0010.J\u0012\u0010/\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b/\u0010\u001eJ\u0012\u00100\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b0\u0010\u001eJ\u0012\u00101\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b1\u0010\u001eJè\u0001\u00102\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b2\u00103J\u0010\u00104\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b4\u0010\u001eJ\u0010\u00106\u001a\u000205HÖ\u0001¢\u0006\u0004\b6\u00107J\u001a\u00109\u001a\u00020\u00022\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b9\u0010:R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010;\u001a\u0004\b<\u0010\u001cR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010=\u001a\u0004\b>\u0010\u001eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010;\u001a\u0004\b?\u0010\u001cR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010;\u001a\u0004\b@\u0010\u001cR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010=\u001a\u0004\bA\u0010\u001eR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010B\u001a\u0004\bC\u0010#R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010;\u001a\u0004\b\u000b\u0010\u001cR\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010;\u001a\u0004\b\f\u0010\u001cR\u001c\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010=\u001a\u0004\bD\u0010\u001eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010E\u001a\u0004\bF\u0010(R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010=\u001a\u0004\bG\u0010\u001eR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010;\u001a\u0004\bH\u0010\u001cR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010;\u001a\u0004\b\u0012\u0010\u001cR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010;\u001a\u0004\bI\u0010\u001cR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010J\u001a\u0004\bK\u0010.R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010=\u001a\u0004\bL\u0010\u001eR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010=\u001a\u0004\bM\u0010\u001eR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010=\u001a\u0004\bN\u0010\u001e¨\u0006Q"}, d2 = {"Lt620;", "", "", "admin", "", "created", "displaySpeed", "emailNone", "firstName", "", "id", "isGarminConnected", "isPromoEligible", "lastName", "Lt620$a;", "location", "marketingLangPreference", "metric", "isPrivate", "pro", "Lt620$b;", "profilePhoto", "slug", "username", "uuid", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Lt620$a;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Lt620$b;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/Boolean;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "()Ljava/lang/Long;", "component7", "component8", "component9", "component10", "()Lt620$a;", "component11", "component12", "component13", "component14", "component15", "()Lt620$b;", "component16", "component17", "component18", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Lt620$a;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Lt620$b;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lt620;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Boolean;", "getAdmin", "Ljava/lang/String;", "getCreated", "getDisplaySpeed", "getEmailNone", "getFirstName", "Ljava/lang/Long;", "getId", "getLastName", "Lt620$a;", "getLocation", "getMarketingLangPreference", "getMetric", "getPro", "Lt620$b;", "getProfilePhoto", "getSlug", "getUsername", "getUuid", "a", "b", "AllTrails.infra:infra-network-model"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class t620 {

    @SerializedName("admin")
    private final Boolean admin;

    @SerializedName("created")
    private final String created;

    @SerializedName("displaySpeed")
    private final Boolean displaySpeed;

    @SerializedName("email_none")
    private final Boolean emailNone;

    @SerializedName("firstName")
    private final String firstName;

    @SerializedName("id")
    private final Long id;

    @SerializedName("garminConnected")
    private final Boolean isGarminConnected;

    @SerializedName("private")
    private final Boolean isPrivate;

    @SerializedName("isPromoEligible")
    private final Boolean isPromoEligible;

    @SerializedName("lastName")
    private final String lastName;

    @SerializedName("location")
    private final a location;

    @SerializedName("marketingLangPreference")
    private final String marketingLangPreference;

    @SerializedName("metric")
    private final Boolean metric;

    @SerializedName("pro")
    private final Boolean pro;

    @SerializedName("profilePhoto")
    private final b profilePhoto;

    @SerializedName("slug")
    private final String slug;

    @SerializedName("username")
    private final String username;

    @SerializedName("uuid")
    private final String uuid;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ@\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001c\u0010\n¨\u0006\u001d"}, d2 = {"Lt620$a;", "", "", "city", AdRevenueScheme.COUNTRY, "countryName", "regionName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lt620$a;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCity", "getCountry", "getCountryName", "getRegionName", "AllTrails.infra:infra-network-model"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class a {

        @SerializedName("city")
        private final String city;

        @SerializedName(AdRevenueScheme.COUNTRY)
        private final String country;

        @SerializedName("countryName")
        private final String countryName;

        @SerializedName("regionName")
        private final String regionName;

        public a(String str, String str2, String str3, String str4) {
            this.city = str;
            this.country = str2;
            this.countryName = str3;
            this.regionName = str4;
        }

        public static /* synthetic */ a copy$default(a aVar, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = aVar.city;
            }
            if ((i & 2) != 0) {
                str2 = aVar.country;
            }
            if ((i & 4) != 0) {
                str3 = aVar.countryName;
            }
            if ((i & 8) != 0) {
                str4 = aVar.regionName;
            }
            return aVar.copy(str, str2, str3, str4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCity() {
            return this.city;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCountry() {
            return this.country;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getCountryName() {
            return this.countryName;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getRegionName() {
            return this.regionName;
        }

        public final a copy(String city, String country, String countryName, String regionName) {
            return new a(city, country, countryName, regionName);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof a)) {
                return false;
            }
            a aVar = (a) other;
            return Intrinsics.f(this.city, aVar.city) && Intrinsics.f(this.country, aVar.country) && Intrinsics.f(this.countryName, aVar.countryName) && Intrinsics.f(this.regionName, aVar.regionName);
        }

        public final String getCity() {
            return this.city;
        }

        public final String getCountry() {
            return this.country;
        }

        public final String getCountryName() {
            return this.countryName;
        }

        public final String getRegionName() {
            return this.regionName;
        }

        public int hashCode() {
            return ((((((this.city == null ? 0 : this.city.hashCode()) * 31) + (this.country == null ? 0 : this.country.hashCode())) * 31) + (this.countryName == null ? 0 : this.countryName.hashCode())) * 31) + (this.regionName != null ? this.regionName.hashCode() : 0);
        }

        public String toString() {
            String str = this.city;
            String str2 = this.country;
            return rr4.r(rr4.w("Location(city=", str, ", country=", str2, ", countryName="), this.countryName, ", regionName=", this.regionName, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001:\u0002/0BM\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0012J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0010J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019Jd\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0012J\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0010R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b'\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010&\u001a\u0004\b(\u0010\u0012R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010&\u001a\u0004\b)\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010$\u001a\u0004\b*\u0010\u0010R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010+\u001a\u0004\b,\u0010\u0017R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010-\u001a\u0004\b.\u0010\u0019¨\u00061"}, d2 = {"Lt620$b;", "", "", "canonicalId", "", LinkHeader.Parameters.Title, "description", "photoHash", "canonicalTrailId", "Lt620$b$a;", "location", "Lt620$b$b;", "metadata", "<init>", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Lt620$b$a;Lt620$b$b;)V", "component1", "()Ljava/lang/Long;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "()Lt620$b$a;", "component7", "()Lt620$b$b;", "copy", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Lt620$b$a;Lt620$b$b;)Lt620$b;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Long;", "getCanonicalId", "Ljava/lang/String;", "getTitle", "getDescription", "getPhotoHash", "getCanonicalTrailId", "Lt620$b$a;", "getLocation", "Lt620$b$b;", "getMetadata", "a", "b", "AllTrails.infra:infra-network-model"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class b {

        @SerializedName("id")
        private final Long canonicalId;

        @SerializedName("trailId")
        private final Long canonicalTrailId;

        @SerializedName("description")
        private final String description;

        @SerializedName("location")
        private final a location;

        @SerializedName("metadata")
        private final C0097b metadata;

        @SerializedName("photoHash")
        private final String photoHash;

        @SerializedName(LinkHeader.Parameters.Title)
        private final String title;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ(\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\b¨\u0006\u0019"}, d2 = {"Lt620$b$a;", "", "", "latitude", "longitude", "<init>", "(Ljava/lang/Double;Ljava/lang/Double;)V", "component1", "()Ljava/lang/Double;", "component2", "copy", "(Ljava/lang/Double;Ljava/lang/Double;)Lt620$b$a;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Double;", "getLatitude", "getLongitude", "AllTrails.infra:infra-network-model"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class a {

            @SerializedName("latitude")
            private final Double latitude;

            @SerializedName("longitude")
            private final Double longitude;

            public a(Double d, Double d2) {
                this.latitude = d;
                this.longitude = d2;
            }

            public static /* synthetic */ a copy$default(a aVar, Double d, Double d2, int i, Object obj) {
                if ((i & 1) != 0) {
                    d = aVar.latitude;
                }
                if ((i & 2) != 0) {
                    d2 = aVar.longitude;
                }
                return aVar.copy(d, d2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Double getLatitude() {
                return this.latitude;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final Double getLongitude() {
                return this.longitude;
            }

            public final a copy(Double latitude, Double longitude) {
                return new a(latitude, longitude);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof a)) {
                    return false;
                }
                a aVar = (a) other;
                return Intrinsics.f(this.latitude, aVar.latitude) && Intrinsics.f(this.longitude, aVar.longitude);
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
                return "Location(latitude=" + this.latitude + ", longitude=" + this.longitude + ")";
            }
        }

        /* JADX INFO: renamed from: t620$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ4\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\t¨\u0006\u001a"}, d2 = {"Lt620$b$b;", "", "", "created", "updated", "status", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lt620$b$b;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCreated", "getUpdated", "getStatus", "AllTrails.infra:infra-network-model"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class C0097b {

            @SerializedName("created")
            private final String created;

            @SerializedName("status")
            private final String status;

            @SerializedName("updated")
            private final String updated;

            public C0097b(String str, String str2, String str3) {
                this.created = str;
                this.updated = str2;
                this.status = str3;
            }

            public static /* synthetic */ C0097b copy$default(C0097b c0097b, String str, String str2, String str3, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = c0097b.created;
                }
                if ((i & 2) != 0) {
                    str2 = c0097b.updated;
                }
                if ((i & 4) != 0) {
                    str3 = c0097b.status;
                }
                return c0097b.copy(str, str2, str3);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getCreated() {
                return this.created;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getUpdated() {
                return this.updated;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getStatus() {
                return this.status;
            }

            public final C0097b copy(String created, String updated, String status) {
                return new C0097b(created, updated, status);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof C0097b)) {
                    return false;
                }
                C0097b c0097b = (C0097b) other;
                return Intrinsics.f(this.created, c0097b.created) && Intrinsics.f(this.updated, c0097b.updated) && Intrinsics.f(this.status, c0097b.status);
            }

            public final String getCreated() {
                return this.created;
            }

            public final String getStatus() {
                return this.status;
            }

            public final String getUpdated() {
                return this.updated;
            }

            public int hashCode() {
                return ((((this.created == null ? 0 : this.created.hashCode()) * 31) + (this.updated == null ? 0 : this.updated.hashCode())) * 31) + (this.status != null ? this.status.hashCode() : 0);
            }

            public String toString() {
                String str = this.created;
                String str2 = this.updated;
                return u.p(rr4.w("Metadata(created=", str, ", updated=", str2, ", status="), this.status, ")");
            }
        }

        public b(Long l, String str, String str2, String str3, Long l2, a aVar, C0097b c0097b) {
            this.canonicalId = l;
            this.title = str;
            this.description = str2;
            this.photoHash = str3;
            this.canonicalTrailId = l2;
            this.location = aVar;
            this.metadata = c0097b;
        }

        public static /* synthetic */ b copy$default(b bVar, Long l, String str, String str2, String str3, Long l2, a aVar, C0097b c0097b, int i, Object obj) {
            if ((i & 1) != 0) {
                l = bVar.canonicalId;
            }
            if ((i & 2) != 0) {
                str = bVar.title;
            }
            if ((i & 4) != 0) {
                str2 = bVar.description;
            }
            if ((i & 8) != 0) {
                str3 = bVar.photoHash;
            }
            if ((i & 16) != 0) {
                l2 = bVar.canonicalTrailId;
            }
            if ((i & 32) != 0) {
                aVar = bVar.location;
            }
            if ((i & 64) != 0) {
                c0097b = bVar.metadata;
            }
            a aVar2 = aVar;
            C0097b c0097b2 = c0097b;
            Long l3 = l2;
            String str4 = str2;
            return bVar.copy(l, str, str4, str3, l3, aVar2, c0097b2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Long getCanonicalId() {
            return this.canonicalId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getPhotoHash() {
            return this.photoHash;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Long getCanonicalTrailId() {
            return this.canonicalTrailId;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final a getLocation() {
            return this.location;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final C0097b getMetadata() {
            return this.metadata;
        }

        public final b copy(Long canonicalId, String title, String description, String photoHash, Long canonicalTrailId, a location, C0097b metadata) {
            return new b(canonicalId, title, description, photoHash, canonicalTrailId, location, metadata);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof b)) {
                return false;
            }
            b bVar = (b) other;
            return Intrinsics.f(this.canonicalId, bVar.canonicalId) && Intrinsics.f(this.title, bVar.title) && Intrinsics.f(this.description, bVar.description) && Intrinsics.f(this.photoHash, bVar.photoHash) && Intrinsics.f(this.canonicalTrailId, bVar.canonicalTrailId) && Intrinsics.f(this.location, bVar.location) && Intrinsics.f(this.metadata, bVar.metadata);
        }

        public final Long getCanonicalId() {
            return this.canonicalId;
        }

        public final Long getCanonicalTrailId() {
            return this.canonicalTrailId;
        }

        public final String getDescription() {
            return this.description;
        }

        public final a getLocation() {
            return this.location;
        }

        public final C0097b getMetadata() {
            return this.metadata;
        }

        public final String getPhotoHash() {
            return this.photoHash;
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            return ((((((((((((this.canonicalId == null ? 0 : this.canonicalId.hashCode()) * 31) + (this.title == null ? 0 : this.title.hashCode())) * 31) + (this.description == null ? 0 : this.description.hashCode())) * 31) + (this.photoHash == null ? 0 : this.photoHash.hashCode())) * 31) + (this.canonicalTrailId == null ? 0 : this.canonicalTrailId.hashCode())) * 31) + (this.location == null ? 0 : this.location.hashCode())) * 31) + (this.metadata != null ? this.metadata.hashCode() : 0);
        }

        public String toString() {
            Long l = this.canonicalId;
            String str = this.title;
            String str2 = this.description;
            String str3 = this.photoHash;
            Long l2 = this.canonicalTrailId;
            a aVar = this.location;
            C0097b c0097b = this.metadata;
            StringBuilder sbG = hza.g("ProfilePhoto(canonicalId=", l, ", title=", str, ", description=");
            rr4.B(sbG, str2, ", photoHash=", str3, ", canonicalTrailId=");
            sbG.append(l2);
            sbG.append(", location=");
            sbG.append(aVar);
            sbG.append(", metadata=");
            sbG.append(c0097b);
            sbG.append(")");
            return sbG.toString();
        }
    }

    public t620(Boolean bool, String str, Boolean bool2, Boolean bool3, String str2, Long l, Boolean bool4, Boolean bool5, String str3, a aVar, String str4, Boolean bool6, Boolean bool7, Boolean bool8, b bVar, String str5, String str6, String str7) {
        this.admin = bool;
        this.created = str;
        this.displaySpeed = bool2;
        this.emailNone = bool3;
        this.firstName = str2;
        this.id = l;
        this.isGarminConnected = bool4;
        this.isPromoEligible = bool5;
        this.lastName = str3;
        this.location = aVar;
        this.marketingLangPreference = str4;
        this.metric = bool6;
        this.isPrivate = bool7;
        this.pro = bool8;
        this.profilePhoto = bVar;
        this.slug = str5;
        this.username = str6;
        this.uuid = str7;
    }

    public static /* synthetic */ t620 copy$default(t620 t620Var, Boolean bool, String str, Boolean bool2, Boolean bool3, String str2, Long l, Boolean bool4, Boolean bool5, String str3, a aVar, String str4, Boolean bool6, Boolean bool7, Boolean bool8, b bVar, String str5, String str6, String str7, int i, Object obj) {
        String str8;
        String str9;
        Boolean bool9 = (i & 1) != 0 ? t620Var.admin : bool;
        String str10 = (i & 2) != 0 ? t620Var.created : str;
        Boolean bool10 = (i & 4) != 0 ? t620Var.displaySpeed : bool2;
        Boolean bool11 = (i & 8) != 0 ? t620Var.emailNone : bool3;
        String str11 = (i & 16) != 0 ? t620Var.firstName : str2;
        Long l2 = (i & 32) != 0 ? t620Var.id : l;
        Boolean bool12 = (i & 64) != 0 ? t620Var.isGarminConnected : bool4;
        Boolean bool13 = (i & 128) != 0 ? t620Var.isPromoEligible : bool5;
        String str12 = (i & 256) != 0 ? t620Var.lastName : str3;
        a aVar2 = (i & 512) != 0 ? t620Var.location : aVar;
        String str13 = (i & 1024) != 0 ? t620Var.marketingLangPreference : str4;
        Boolean bool14 = (i & 2048) != 0 ? t620Var.metric : bool6;
        Boolean bool15 = (i & 4096) != 0 ? t620Var.isPrivate : bool7;
        Boolean bool16 = (i & 8192) != 0 ? t620Var.pro : bool8;
        Boolean bool17 = bool9;
        b bVar2 = (i & 16384) != 0 ? t620Var.profilePhoto : bVar;
        String str14 = (i & 32768) != 0 ? t620Var.slug : str5;
        String str15 = (i & AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) != 0 ? t620Var.username : str6;
        if ((i & 131072) != 0) {
            str9 = str15;
            str8 = t620Var.uuid;
        } else {
            str8 = str7;
            str9 = str15;
        }
        return t620Var.copy(bool17, str10, bool10, bool11, str11, l2, bool12, bool13, str12, aVar2, str13, bool14, bool15, bool16, bVar2, str14, str9, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getAdmin() {
        return this.admin;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final a getLocation() {
        return this.location;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getMarketingLangPreference() {
        return this.marketingLangPreference;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Boolean getMetric() {
        return this.metric;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Boolean getIsPrivate() {
        return this.isPrivate;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Boolean getPro() {
        return this.pro;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final b getProfilePhoto() {
        return this.profilePhoto;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getSlug() {
        return this.slug;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getUsername() {
        return this.username;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getUuid() {
        return this.uuid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCreated() {
        return this.created;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getDisplaySpeed() {
        return this.displaySpeed;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getEmailNone() {
        return this.emailNone;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getIsGarminConnected() {
        return this.isGarminConnected;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Boolean getIsPromoEligible() {
        return this.isPromoEligible;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    public final t620 copy(Boolean admin, String created, Boolean displaySpeed, Boolean emailNone, String firstName, Long id, Boolean isGarminConnected, Boolean isPromoEligible, String lastName, a location, String marketingLangPreference, Boolean metric, Boolean isPrivate, Boolean pro, b profilePhoto, String slug, String username, String uuid) {
        return new t620(admin, created, displaySpeed, emailNone, firstName, id, isGarminConnected, isPromoEligible, lastName, location, marketingLangPreference, metric, isPrivate, pro, profilePhoto, slug, username, uuid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof t620)) {
            return false;
        }
        t620 t620Var = (t620) other;
        return Intrinsics.f(this.admin, t620Var.admin) && Intrinsics.f(this.created, t620Var.created) && Intrinsics.f(this.displaySpeed, t620Var.displaySpeed) && Intrinsics.f(this.emailNone, t620Var.emailNone) && Intrinsics.f(this.firstName, t620Var.firstName) && Intrinsics.f(this.id, t620Var.id) && Intrinsics.f(this.isGarminConnected, t620Var.isGarminConnected) && Intrinsics.f(this.isPromoEligible, t620Var.isPromoEligible) && Intrinsics.f(this.lastName, t620Var.lastName) && Intrinsics.f(this.location, t620Var.location) && Intrinsics.f(this.marketingLangPreference, t620Var.marketingLangPreference) && Intrinsics.f(this.metric, t620Var.metric) && Intrinsics.f(this.isPrivate, t620Var.isPrivate) && Intrinsics.f(this.pro, t620Var.pro) && Intrinsics.f(this.profilePhoto, t620Var.profilePhoto) && Intrinsics.f(this.slug, t620Var.slug) && Intrinsics.f(this.username, t620Var.username) && Intrinsics.f(this.uuid, t620Var.uuid);
    }

    public final Boolean getAdmin() {
        return this.admin;
    }

    public final String getCreated() {
        return this.created;
    }

    public final Boolean getDisplaySpeed() {
        return this.displaySpeed;
    }

    public final Boolean getEmailNone() {
        return this.emailNone;
    }

    public final String getFirstName() {
        return this.firstName;
    }

    public final Long getId() {
        return this.id;
    }

    public final String getLastName() {
        return this.lastName;
    }

    public final a getLocation() {
        return this.location;
    }

    public final String getMarketingLangPreference() {
        return this.marketingLangPreference;
    }

    public final Boolean getMetric() {
        return this.metric;
    }

    public final Boolean getPro() {
        return this.pro;
    }

    public final b getProfilePhoto() {
        return this.profilePhoto;
    }

    public final String getSlug() {
        return this.slug;
    }

    public final String getUsername() {
        return this.username;
    }

    public final String getUuid() {
        return this.uuid;
    }

    public int hashCode() {
        return ((((((((((((((((((((((((((((((((((this.admin == null ? 0 : this.admin.hashCode()) * 31) + (this.created == null ? 0 : this.created.hashCode())) * 31) + (this.displaySpeed == null ? 0 : this.displaySpeed.hashCode())) * 31) + (this.emailNone == null ? 0 : this.emailNone.hashCode())) * 31) + (this.firstName == null ? 0 : this.firstName.hashCode())) * 31) + (this.id == null ? 0 : this.id.hashCode())) * 31) + (this.isGarminConnected == null ? 0 : this.isGarminConnected.hashCode())) * 31) + (this.isPromoEligible == null ? 0 : this.isPromoEligible.hashCode())) * 31) + (this.lastName == null ? 0 : this.lastName.hashCode())) * 31) + (this.location == null ? 0 : this.location.hashCode())) * 31) + (this.marketingLangPreference == null ? 0 : this.marketingLangPreference.hashCode())) * 31) + (this.metric == null ? 0 : this.metric.hashCode())) * 31) + (this.isPrivate == null ? 0 : this.isPrivate.hashCode())) * 31) + (this.pro == null ? 0 : this.pro.hashCode())) * 31) + (this.profilePhoto == null ? 0 : this.profilePhoto.hashCode())) * 31) + (this.slug == null ? 0 : this.slug.hashCode())) * 31) + (this.username == null ? 0 : this.username.hashCode())) * 31) + (this.uuid != null ? this.uuid.hashCode() : 0);
    }

    public final Boolean isGarminConnected() {
        return this.isGarminConnected;
    }

    public final Boolean isPrivate() {
        return this.isPrivate;
    }

    public final Boolean isPromoEligible() {
        return this.isPromoEligible;
    }

    public String toString() {
        Boolean bool = this.admin;
        String str = this.created;
        Boolean bool2 = this.displaySpeed;
        Boolean bool3 = this.emailNone;
        String str2 = this.firstName;
        Long l = this.id;
        Boolean bool4 = this.isGarminConnected;
        Boolean bool5 = this.isPromoEligible;
        String str3 = this.lastName;
        a aVar = this.location;
        String str4 = this.marketingLangPreference;
        Boolean bool6 = this.metric;
        Boolean bool7 = this.isPrivate;
        Boolean bool8 = this.pro;
        b bVar = this.profilePhoto;
        String str5 = this.slug;
        String str6 = this.username;
        String str7 = this.uuid;
        StringBuilder sb = new StringBuilder("UserSlim(admin=");
        sb.append(bool);
        sb.append(", created=");
        sb.append(str);
        sb.append(", displaySpeed=");
        coi.s(sb, bool2, ", emailNone=", bool3, ", firstName=");
        sb.append(str2);
        sb.append(", id=");
        sb.append(l);
        sb.append(", isGarminConnected=");
        coi.s(sb, bool4, ", isPromoEligible=", bool5, ", lastName=");
        sb.append(str3);
        sb.append(", location=");
        sb.append(aVar);
        sb.append(", marketingLangPreference=");
        sb.append(str4);
        sb.append(", metric=");
        sb.append(bool6);
        sb.append(", isPrivate=");
        coi.s(sb, bool7, ", pro=", bool8, ", profilePhoto=");
        sb.append(bVar);
        sb.append(", slug=");
        sb.append(str5);
        sb.append(", username=");
        return rr4.r(sb, str6, ", uuid=", str7, ")");
    }
}
