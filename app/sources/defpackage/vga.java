package defpackage;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.appsflyer.AdRevenueScheme;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0002\u0006\bJ \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lvga;", "", "Lvga$a;", "request", "Llbt;", "Lvga$b;", "a", "(Lvga$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "infra-network-service-oauth"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface vga {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0003R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lvga$a;", "", "", "a", "Ljava/lang/String;", "getClientId", "()Ljava/lang/String;", "clientId", "Lvga$a$a;", "b", "Lvga$a$a;", "getUser", "()Lvga$a$a;", "user", "infra-network-service-oauth"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("client_id")
        private final String clientId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("user")
        private final C0098a user;

        /* JADX INFO: renamed from: vga$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        /* JADX INFO: loaded from: classes3.dex */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018R\u001c\u0010\"\u001a\u0004\u0018\u00010\u001d8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001c\u0010%\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010\u0004\u001a\u0004\b$\u0010\u0006R\u001c\u0010(\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010\u0004\u001a\u0004\b'\u0010\u0006R\u001c\u0010+\u001a\u0004\u0018\u00010\u001d8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010\u001f\u001a\u0004\b*\u0010!R\u001c\u0010.\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b,\u0010\u0004\u001a\u0004\b-\u0010\u0006R\u001c\u00101\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b/\u0010\u0004\u001a\u0004\b0\u0010\u0006R\u001c\u00104\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b2\u0010\u0004\u001a\u0004\b3\u0010\u0006¨\u00065"}, d2 = {"Lvga$a$a;", "", "", "a", "Ljava/lang/String;", "getAppsflyerId", "()Ljava/lang/String;", "appsflyerId", "b", "getCountry", AdRevenueScheme.COUNTRY, "c", "getEmail", "email", DateTokenConverter.CONVERTER_KEY, "getFirstName", "firstName", "e", "getLastName", "lastName", "", "f", "Ljava/lang/Double;", "getLatitude", "()Ljava/lang/Double;", "latitude", "g", "getLongitude", "longitude", "", "h", "Ljava/lang/Boolean;", "getMetric", "()Ljava/lang/Boolean;", "metric", IntegerTokenConverter.CONVERTER_KEY, "getPassword", "password", "j", "getReferralCode", "referralCode", "k", "getSubscribed", "subscribed", "l", "getUsername", "username", "m", "getZip", "zip", "n", "getBillingCountry", "billingCountry", "infra-network-service-oauth"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class C0098a {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @SerializedName("appsflyer_id")
            private final String appsflyerId;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            @SerializedName(AdRevenueScheme.COUNTRY)
            private final String country;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            @SerializedName("email")
            private final String email;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            @SerializedName("first_name")
            private final String firstName;

            /* JADX INFO: renamed from: e, reason: from kotlin metadata */
            @SerializedName("last_name")
            private final String lastName;

            /* JADX INFO: renamed from: f, reason: from kotlin metadata */
            @SerializedName("latitude")
            private final Double latitude;

            /* JADX INFO: renamed from: g, reason: from kotlin metadata */
            @SerializedName("longitude")
            private final Double longitude;

            /* JADX INFO: renamed from: h, reason: from kotlin metadata */
            @SerializedName("metric")
            private final Boolean metric;

            /* JADX INFO: renamed from: i, reason: from kotlin metadata */
            @SerializedName("password")
            private final String password;

            /* JADX INFO: renamed from: k, reason: from kotlin metadata */
            @SerializedName("subscribed")
            private final Boolean subscribed;

            /* JADX INFO: renamed from: n, reason: from kotlin metadata */
            @SerializedName("storefront_country")
            private final String billingCountry;

            /* JADX INFO: renamed from: j, reason: from kotlin metadata */
            @SerializedName("referral_code")
            private final String referralCode = null;

            /* JADX INFO: renamed from: l, reason: from kotlin metadata */
            @SerializedName("username")
            private final String username = null;

            /* JADX INFO: renamed from: m, reason: from kotlin metadata */
            @SerializedName("zip")
            private final String zip = null;

            public C0098a(String str, String str2, String str3, String str4, String str5, Double d, Double d2, Boolean bool, String str6, Boolean bool2, String str7) {
                this.appsflyerId = str;
                this.country = str2;
                this.email = str3;
                this.firstName = str4;
                this.lastName = str5;
                this.latitude = d;
                this.longitude = d2;
                this.metric = bool;
                this.password = str6;
                this.subscribed = bool2;
                this.billingCountry = str7;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0098a)) {
                    return false;
                }
                C0098a c0098a = (C0098a) obj;
                return Intrinsics.f(this.appsflyerId, c0098a.appsflyerId) && Intrinsics.f(this.country, c0098a.country) && Intrinsics.f(this.email, c0098a.email) && Intrinsics.f(this.firstName, c0098a.firstName) && Intrinsics.f(this.lastName, c0098a.lastName) && Intrinsics.f(this.latitude, c0098a.latitude) && Intrinsics.f(this.longitude, c0098a.longitude) && Intrinsics.f(this.metric, c0098a.metric) && Intrinsics.f(this.password, c0098a.password) && Intrinsics.f(this.referralCode, c0098a.referralCode) && Intrinsics.f(this.subscribed, c0098a.subscribed) && Intrinsics.f(this.username, c0098a.username) && Intrinsics.f(this.zip, c0098a.zip) && Intrinsics.f(this.billingCountry, c0098a.billingCountry);
            }

            public final int hashCode() {
                return ((((((((((((((((((((((((((this.appsflyerId == null ? 0 : this.appsflyerId.hashCode()) * 31) + (this.country == null ? 0 : this.country.hashCode())) * 31) + (this.email == null ? 0 : this.email.hashCode())) * 31) + (this.firstName == null ? 0 : this.firstName.hashCode())) * 31) + (this.lastName == null ? 0 : this.lastName.hashCode())) * 31) + (this.latitude == null ? 0 : this.latitude.hashCode())) * 31) + (this.longitude == null ? 0 : this.longitude.hashCode())) * 31) + (this.metric == null ? 0 : this.metric.hashCode())) * 31) + (this.password == null ? 0 : this.password.hashCode())) * 31) + (this.referralCode == null ? 0 : this.referralCode.hashCode())) * 31) + (this.subscribed == null ? 0 : this.subscribed.hashCode())) * 31) + (this.username == null ? 0 : this.username.hashCode())) * 31) + (this.zip == null ? 0 : this.zip.hashCode())) * 31) + (this.billingCountry != null ? this.billingCountry.hashCode() : 0);
            }

            public final String toString() {
                String str = this.appsflyerId;
                String str2 = this.country;
                String str3 = this.email;
                String str4 = this.firstName;
                String str5 = this.lastName;
                Double d = this.latitude;
                Double d2 = this.longitude;
                Boolean bool = this.metric;
                String str6 = this.password;
                String str7 = this.referralCode;
                Boolean bool2 = this.subscribed;
                String str8 = this.username;
                String str9 = this.zip;
                String str10 = this.billingCountry;
                StringBuilder sbW = rr4.w("User(appsflyerId=", str, ", country=", str2, ", email=");
                rr4.B(sbW, str3, ", firstName=", str4, ", lastName=");
                phd.o(sbW, str5, ", latitude=", d, ", longitude=");
                sbW.append(d2);
                sbW.append(", metric=");
                sbW.append(bool);
                sbW.append(", password=");
                rr4.B(sbW, str6, ", referralCode=", str7, ", subscribed=");
                phd.m(sbW, bool2, ", username=", str8, ", zip=");
                return rr4.r(sbW, str9, ", billingCountry=", str10, ")");
            }
        }

        public a(String str, C0098a c0098a) {
            this.clientId = str;
            this.user = c0098a;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.f(this.clientId, aVar.clientId) && Intrinsics.f(this.user, aVar.user);
        }

        public final int hashCode() {
            return ((this.clientId == null ? 0 : this.clientId.hashCode()) * 31) + (this.user != null ? this.user.hashCode() : 0);
        }

        public final String toString() {
            return "Request(clientId=" + this.clientId + ", user=" + this.user + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0003R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\b\u0010\u0010R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0005R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u0016\u0010\u0019R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u0004\u001a\u0004\b\u000e\u0010\u0005R\u001c\u0010\"\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010\u0004\u001a\u0004\b!\u0010\u0005R\u001c\u0010%\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010\u0004\u001a\u0004\b$\u0010\u0005R\u001c\u0010*\u001a\u0004\u0018\u00010&8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b\u0012\u0010)R\u001c\u0010-\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010\u0004\u001a\u0004\b,\u0010\u0005¨\u0006."}, d2 = {"Lvga$b;", "", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "accessToken", "", "b", "Ljava/lang/Integer;", "getCreatedAt", "()Ljava/lang/Integer;", "createdAt", "", "c", "Ljava/lang/Long;", "()Ljava/lang/Long;", "expiresIn", DateTokenConverter.CONVERTER_KEY, "getFormAuthenticityToken", "formAuthenticityToken", "", "e", "Ljava/lang/Boolean;", "isCollabListInvite", "()Ljava/lang/Boolean;", "f", "isReferralCompletion", "g", "isSignUp", "h", "refreshToken", IntegerTokenConverter.CONVERTER_KEY, "getScope", Action.SCOPE_ATTRIBUTE, "j", "getTokenType", "tokenType", "Lvga$b$a;", "k", "Lvga$b$a;", "()Lvga$b$a;", "user", "l", "getWelcomeNotice", "welcomeNotice", "infra-network-service-oauth"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("access_token")
        private final String accessToken;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("created_at")
        private final Integer createdAt;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @SerializedName("expires_in")
        private final Long expiresIn;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @SerializedName("form_authenticity_token")
        private final String formAuthenticityToken;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @SerializedName("is_collab_list_invite")
        private final Boolean isCollabListInvite;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @SerializedName("is_referral_completion")
        private final Boolean isReferralCompletion;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        @SerializedName("is_sign_up")
        private final Boolean isSignUp;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        @SerializedName("refresh_token")
        private final String refreshToken;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        @SerializedName(Action.SCOPE_ATTRIBUTE)
        private final String scope;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        @SerializedName("token_type")
        private final String tokenType;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        @SerializedName("user")
        private final a user;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        @SerializedName("welcome_notice")
        private final String welcomeNotice;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0003\u0010\u000bR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\t\u0010\u0006¨\u0006\u000f"}, d2 = {"Lvga$b$a;", "", "", "a", "Ljava/lang/String;", "getEmail", "()Ljava/lang/String;", "email", "", "b", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "id", "c", "legacyAuthToken", "infra-network-service-oauth"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class a {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @SerializedName("email")
            private final String email;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            @SerializedName("id")
            private final Integer id;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            @SerializedName("legacy_auth_token")
            private final String legacyAuthToken;

            /* JADX INFO: renamed from: a, reason: from getter */
            public final Integer getId() {
                return this.id;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final String getLegacyAuthToken() {
                return this.legacyAuthToken;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return Intrinsics.f(this.email, aVar.email) && Intrinsics.f(this.id, aVar.id) && Intrinsics.f(this.legacyAuthToken, aVar.legacyAuthToken);
            }

            public final int hashCode() {
                return ((((this.email == null ? 0 : this.email.hashCode()) * 31) + (this.id == null ? 0 : this.id.hashCode())) * 31) + (this.legacyAuthToken != null ? this.legacyAuthToken.hashCode() : 0);
            }

            public final String toString() {
                String str = this.email;
                Integer num = this.id;
                String str2 = this.legacyAuthToken;
                StringBuilder sb = new StringBuilder("User(email=");
                sb.append(str);
                sb.append(", id=");
                sb.append(num);
                sb.append(", legacyAuthToken=");
                return u.p(sb, str2, ")");
            }
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getAccessToken() {
            return this.accessToken;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Long getExpiresIn() {
            return this.expiresIn;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getRefreshToken() {
            return this.refreshToken;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final a getUser() {
            return this.user;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final Boolean getIsReferralCompletion() {
            return this.isReferralCompletion;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.f(this.accessToken, bVar.accessToken) && Intrinsics.f(this.createdAt, bVar.createdAt) && Intrinsics.f(this.expiresIn, bVar.expiresIn) && Intrinsics.f(this.formAuthenticityToken, bVar.formAuthenticityToken) && Intrinsics.f(this.isCollabListInvite, bVar.isCollabListInvite) && Intrinsics.f(this.isReferralCompletion, bVar.isReferralCompletion) && Intrinsics.f(this.isSignUp, bVar.isSignUp) && Intrinsics.f(this.refreshToken, bVar.refreshToken) && Intrinsics.f(this.scope, bVar.scope) && Intrinsics.f(this.tokenType, bVar.tokenType) && Intrinsics.f(this.user, bVar.user) && Intrinsics.f(this.welcomeNotice, bVar.welcomeNotice);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final Boolean getIsSignUp() {
            return this.isSignUp;
        }

        public final int hashCode() {
            return ((((((((((((((((((((((this.accessToken == null ? 0 : this.accessToken.hashCode()) * 31) + (this.createdAt == null ? 0 : this.createdAt.hashCode())) * 31) + (this.expiresIn == null ? 0 : this.expiresIn.hashCode())) * 31) + (this.formAuthenticityToken == null ? 0 : this.formAuthenticityToken.hashCode())) * 31) + (this.isCollabListInvite == null ? 0 : this.isCollabListInvite.hashCode())) * 31) + (this.isReferralCompletion == null ? 0 : this.isReferralCompletion.hashCode())) * 31) + (this.isSignUp == null ? 0 : this.isSignUp.hashCode())) * 31) + (this.refreshToken == null ? 0 : this.refreshToken.hashCode())) * 31) + (this.scope == null ? 0 : this.scope.hashCode())) * 31) + (this.tokenType == null ? 0 : this.tokenType.hashCode())) * 31) + (this.user == null ? 0 : this.user.hashCode())) * 31) + (this.welcomeNotice != null ? this.welcomeNotice.hashCode() : 0);
        }

        public final String toString() {
            String str = this.accessToken;
            Integer num = this.createdAt;
            Long l = this.expiresIn;
            String str2 = this.formAuthenticityToken;
            Boolean bool = this.isCollabListInvite;
            Boolean bool2 = this.isReferralCompletion;
            Boolean bool3 = this.isSignUp;
            String str3 = this.refreshToken;
            String str4 = this.scope;
            String str5 = this.tokenType;
            a aVar = this.user;
            String str6 = this.welcomeNotice;
            StringBuilder sb = new StringBuilder("Response(accessToken=");
            sb.append(str);
            sb.append(", createdAt=");
            sb.append(num);
            sb.append(", expiresIn=");
            h18.s(sb, l, ", formAuthenticityToken=", str2, ", isCollabListInvite=");
            coi.s(sb, bool, ", isReferralCompletion=", bool2, ", isSignUp=");
            phd.m(sb, bool3, ", refreshToken=", str3, ", scope=");
            rr4.B(sb, str4, ", tokenType=", str5, ", user=");
            sb.append(aVar);
            sb.append(", welcomeNotice=");
            sb.append(str6);
            sb.append(")");
            return sb.toString();
        }
    }

    @lro("/identity/auth/register")
    Object a(@sf3 a aVar, Continuation<? super lbt<b>> continuation);
}
