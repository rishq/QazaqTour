package defpackage;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0002\b\tJ \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lbha;", "", "Lbha$a;", "request", "Llbt;", "Lbha$b;", IntegerTokenConverter.CONVERTER_KEY, "(Lbha$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "b", "infra-network-service-oauth"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface bha {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006¨\u0006\u000e"}, d2 = {"Lbha$a;", "", "", "a", "Ljava/lang/String;", "getClientId", "()Ljava/lang/String;", "clientId", "b", "getGrantType", "grantType", "c", "getRefreshToken", "refreshToken", "infra-network-service-oauth"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("client_id")
        private final String clientId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("grant_type")
        private final String grantType = "refresh_token";

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @SerializedName("refresh_token")
        private final String refreshToken;

        public a(String str, String str2) {
            this.clientId = str;
            this.refreshToken = str2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.f(this.clientId, aVar.clientId) && Intrinsics.f(this.grantType, aVar.grantType) && Intrinsics.f(this.refreshToken, aVar.refreshToken);
        }

        public final int hashCode() {
            return ((((this.clientId == null ? 0 : this.clientId.hashCode()) * 31) + (this.grantType == null ? 0 : this.grantType.hashCode())) * 31) + (this.refreshToken != null ? this.refreshToken.hashCode() : 0);
        }

        public final String toString() {
            String str = this.clientId;
            String str2 = this.grantType;
            return u.p(rr4.w("Request(clientId=", str, ", grantType=", str2, ", refreshToken="), this.refreshToken, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0003R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\b\u0010\u0010R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0004\u001a\u0004\b\u000e\u0010\u0005R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0004\u001a\u0004\b\u001c\u0010\u0005R\u001c\u0010 \u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u0004\u001a\u0004\b\u001f\u0010\u0005R\u001c\u0010&\u001a\u0004\u0018\u00010!8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lbha$b;", "", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "accessToken", "", "b", "Ljava/lang/Integer;", "getCreatedAt", "()Ljava/lang/Integer;", "createdAt", "", "c", "Ljava/lang/Long;", "()Ljava/lang/Long;", "expiresIn", "", DateTokenConverter.CONVERTER_KEY, "Ljava/lang/Boolean;", "isReferralCompletion", "()Ljava/lang/Boolean;", "e", "isSignUp", "f", "refreshToken", "g", "getScope", Action.SCOPE_ATTRIBUTE, "h", "getTokenType", "tokenType", "Lbha$b$a;", IntegerTokenConverter.CONVERTER_KEY, "Lbha$b$a;", "getUser", "()Lbha$b$a;", "user", "infra-network-service-oauth"}, k = 1, mv = {2, 4, 0}, xi = 48)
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
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006¨\u0006\u0011"}, d2 = {"Lbha$b$a;", "", "", "a", "Ljava/lang/String;", "getEmail", "()Ljava/lang/String;", "email", "", "b", "Ljava/lang/Integer;", "getId", "()Ljava/lang/Integer;", "id", "c", "getLegacyAuthToken", "legacyAuthToken", "infra-network-service-oauth"}, k = 1, mv = {2, 4, 0}, xi = 48)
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

    @lro("/identity/oauth/token")
    Object i(@sf3 a aVar, Continuation<? super lbt<b>> continuation);
}
