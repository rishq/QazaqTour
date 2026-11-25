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
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0002\b\tJ \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\nÀ\u0006\u0003"}, d2 = {"Luga;", "", "Luga$a;", "request", "Llbt;", "Luga$b;", "f", "(Luga$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "b", "infra-network-service-oauth"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface uga {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0006\n\u0002\b!\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0004\u001a\u0004\b\u0015\u0010\u0006R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\u001bR\u001c\u0010\"\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010\r\u001a\u0004\b!\u0010\u000fR\u001c\u0010%\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010\r\u001a\u0004\b$\u0010\u000fR\u001c\u0010(\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010\u0004\u001a\u0004\b'\u0010\u0006R\u001c\u0010+\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010\u0004\u001a\u0004\b*\u0010\u0006R\u001c\u0010.\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b,\u0010\u0004\u001a\u0004\b-\u0010\u0006R\u001c\u00101\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b/\u0010\r\u001a\u0004\b0\u0010\u000fR\u001c\u00104\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b2\u0010\u0004\u001a\u0004\b3\u0010\u0006R\u001c\u00107\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b5\u0010\u0004\u001a\u0004\b6\u0010\u0006¨\u00068"}, d2 = {"Luga$a;", "", "", "a", "Ljava/lang/String;", "getAppsflyerId", "()Ljava/lang/String;", "appsflyerId", "b", "getCountry", AdRevenueScheme.COUNTRY, "", "c", "Ljava/lang/Boolean;", "getCreateSession", "()Ljava/lang/Boolean;", "createSession", DateTokenConverter.CONVERTER_KEY, "getClientId", "clientId", "e", "getGoogleToken", "googleToken", "", "f", "Ljava/lang/Double;", "getLatitude", "()Ljava/lang/Double;", "latitude", "g", "getLongitude", "longitude", "h", "getMetric", "metric", IntegerTokenConverter.CONVERTER_KEY, "getOneTap", "oneTap", "j", "getPackageName", "packageName", "k", "getReferralCode", "referralCode", "l", "getSig", "sig", "m", "getSubscribed", "subscribed", "n", "getZip", "zip", "o", "getBillingCountry", "billingCountry", "infra-network-service-oauth"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("appsflyer_id")
        private final String appsflyerId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName(AdRevenueScheme.COUNTRY)
        private final String country;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @SerializedName("client_id")
        private final String clientId;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @SerializedName("google_token")
        private final String googleToken;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @SerializedName("latitude")
        private final Double latitude;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        @SerializedName("longitude")
        private final Double longitude;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        @SerializedName("metric")
        private final Boolean metric;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        @SerializedName("subscribed")
        private final Boolean subscribed;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata */
        @SerializedName("storefront_country")
        private final String billingCountry;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @SerializedName("create_session")
        private final Boolean createSession = null;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        @SerializedName("one_tap")
        private final Boolean oneTap = null;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        @SerializedName("packageName")
        private final String packageName = "com.qazaqtour.qazaqtour";

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        @SerializedName("referral_code")
        private final String referralCode = null;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        @SerializedName("sig")
        private final String sig = null;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        @SerializedName("zip")
        private final String zip = null;

        public a(String str, String str2, String str3, String str4, Double d, Double d2, Boolean bool, Boolean bool2, String str5) {
            this.appsflyerId = str;
            this.country = str2;
            this.clientId = str3;
            this.googleToken = str4;
            this.latitude = d;
            this.longitude = d2;
            this.metric = bool;
            this.subscribed = bool2;
            this.billingCountry = str5;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.f(this.appsflyerId, aVar.appsflyerId) && Intrinsics.f(this.country, aVar.country) && Intrinsics.f(this.createSession, aVar.createSession) && Intrinsics.f(this.clientId, aVar.clientId) && Intrinsics.f(this.googleToken, aVar.googleToken) && Intrinsics.f(this.latitude, aVar.latitude) && Intrinsics.f(this.longitude, aVar.longitude) && Intrinsics.f(this.metric, aVar.metric) && Intrinsics.f(this.oneTap, aVar.oneTap) && Intrinsics.f(this.packageName, aVar.packageName) && Intrinsics.f(this.referralCode, aVar.referralCode) && Intrinsics.f(this.sig, aVar.sig) && Intrinsics.f(this.subscribed, aVar.subscribed) && Intrinsics.f(this.zip, aVar.zip) && Intrinsics.f(this.billingCountry, aVar.billingCountry);
        }

        public final int hashCode() {
            return ((((((((((((((((((((((((((((this.appsflyerId == null ? 0 : this.appsflyerId.hashCode()) * 31) + (this.country == null ? 0 : this.country.hashCode())) * 31) + (this.createSession == null ? 0 : this.createSession.hashCode())) * 31) + (this.clientId == null ? 0 : this.clientId.hashCode())) * 31) + (this.googleToken == null ? 0 : this.googleToken.hashCode())) * 31) + (this.latitude == null ? 0 : this.latitude.hashCode())) * 31) + (this.longitude == null ? 0 : this.longitude.hashCode())) * 31) + (this.metric == null ? 0 : this.metric.hashCode())) * 31) + (this.oneTap == null ? 0 : this.oneTap.hashCode())) * 31) + (this.packageName == null ? 0 : this.packageName.hashCode())) * 31) + (this.referralCode == null ? 0 : this.referralCode.hashCode())) * 31) + (this.sig == null ? 0 : this.sig.hashCode())) * 31) + (this.subscribed == null ? 0 : this.subscribed.hashCode())) * 31) + (this.zip == null ? 0 : this.zip.hashCode())) * 31) + (this.billingCountry != null ? this.billingCountry.hashCode() : 0);
        }

        public final String toString() {
            String str = this.appsflyerId;
            String str2 = this.country;
            Boolean bool = this.createSession;
            String str3 = this.clientId;
            String str4 = this.googleToken;
            Double d = this.latitude;
            Double d2 = this.longitude;
            Boolean bool2 = this.metric;
            Boolean bool3 = this.oneTap;
            String str5 = this.packageName;
            String str6 = this.referralCode;
            String str7 = this.sig;
            Boolean bool4 = this.subscribed;
            String str8 = this.zip;
            String str9 = this.billingCountry;
            StringBuilder sbW = rr4.w("Request(appsflyerId=", str, ", country=", str2, ", createSession=");
            phd.m(sbW, bool, ", clientId=", str3, ", googleToken=");
            phd.o(sbW, str4, ", latitude=", d, ", longitude=");
            sbW.append(d2);
            sbW.append(", metric=");
            sbW.append(bool2);
            sbW.append(", oneTap=");
            phd.m(sbW, bool3, ", packageName=", str5, ", referralCode=");
            rr4.B(sbW, str6, ", sig=", str7, ", subscribed=");
            phd.m(sbW, bool4, ", zip=", str8, ", billingCountry=");
            return u.p(sbW, str9, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0003R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\b\u0010\u0010R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0004\u001a\u0004\b\u000e\u0010\u0005R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0004\u001a\u0004\b\u001c\u0010\u0005R\u001c\u0010 \u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u0004\u001a\u0004\b\u001f\u0010\u0005R\u001c\u0010%\u001a\u0004\u0018\u00010!8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u0013\u0010$¨\u0006&"}, d2 = {"Luga$b;", "", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "accessToken", "", "b", "Ljava/lang/Integer;", "getCreatedAt", "()Ljava/lang/Integer;", "createdAt", "", "c", "Ljava/lang/Long;", "()Ljava/lang/Long;", "expiresIn", "", DateTokenConverter.CONVERTER_KEY, "Ljava/lang/Boolean;", "e", "()Ljava/lang/Boolean;", "isReferralCompletion", "f", "isSignUp", "refreshToken", "g", "getScope", Action.SCOPE_ATTRIBUTE, "h", "getTokenType", "tokenType", "Luga$b$a;", IntegerTokenConverter.CONVERTER_KEY, "Luga$b$a;", "()Luga$b$a;", "user", "infra-network-service-oauth"}, k = 1, mv = {2, 4, 0}, xi = 48)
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
        @SerializedName("is_referral_completion")
        private final Boolean isReferralCompletion;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @SerializedName("is_sign_up")
        private final Boolean isSignUp;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @SerializedName("refresh_token")
        private final String refreshToken;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        @SerializedName(Action.SCOPE_ATTRIBUTE)
        private final String scope;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        @SerializedName("token_type")
        private final String tokenType;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        @SerializedName("user")
        private final a user;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0003\u0010\u000bR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\t\u0010\u0006¨\u0006\u000f"}, d2 = {"Luga$b$a;", "", "", "a", "Ljava/lang/String;", "getEmail", "()Ljava/lang/String;", "email", "", "b", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "id", "c", "legacyAuthToken", "infra-network-service-oauth"}, k = 1, mv = {2, 4, 0}, xi = 48)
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
            return Intrinsics.f(this.accessToken, bVar.accessToken) && Intrinsics.f(this.createdAt, bVar.createdAt) && Intrinsics.f(this.expiresIn, bVar.expiresIn) && Intrinsics.f(this.isReferralCompletion, bVar.isReferralCompletion) && Intrinsics.f(this.isSignUp, bVar.isSignUp) && Intrinsics.f(this.refreshToken, bVar.refreshToken) && Intrinsics.f(this.scope, bVar.scope) && Intrinsics.f(this.tokenType, bVar.tokenType) && Intrinsics.f(this.user, bVar.user);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final Boolean getIsSignUp() {
            return this.isSignUp;
        }

        public final int hashCode() {
            return ((((((((((((((((this.accessToken == null ? 0 : this.accessToken.hashCode()) * 31) + (this.createdAt == null ? 0 : this.createdAt.hashCode())) * 31) + (this.expiresIn == null ? 0 : this.expiresIn.hashCode())) * 31) + (this.isReferralCompletion == null ? 0 : this.isReferralCompletion.hashCode())) * 31) + (this.isSignUp == null ? 0 : this.isSignUp.hashCode())) * 31) + (this.refreshToken == null ? 0 : this.refreshToken.hashCode())) * 31) + (this.scope == null ? 0 : this.scope.hashCode())) * 31) + (this.tokenType == null ? 0 : this.tokenType.hashCode())) * 31) + (this.user != null ? this.user.hashCode() : 0);
        }

        public final String toString() {
            String str = this.accessToken;
            Integer num = this.createdAt;
            Long l = this.expiresIn;
            Boolean bool = this.isReferralCompletion;
            Boolean bool2 = this.isSignUp;
            String str2 = this.refreshToken;
            String str3 = this.scope;
            String str4 = this.tokenType;
            a aVar = this.user;
            StringBuilder sb = new StringBuilder("Response(accessToken=");
            sb.append(str);
            sb.append(", createdAt=");
            sb.append(num);
            sb.append(", expiresIn=");
            sb.append(l);
            sb.append(", isReferralCompletion=");
            sb.append(bool);
            sb.append(", isSignUp=");
            phd.m(sb, bool2, ", refreshToken=", str2, ", scope=");
            rr4.B(sb, str3, ", tokenType=", str4, ", user=");
            sb.append(aVar);
            sb.append(")");
            return sb.toString();
        }
    }

    @lro("/identity/auth/google")
    Object f(@sf3 a aVar, Continuation<? super lbt<b>> continuation);
}
