package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.alltrails.greylock.infra.environment.NetworkEnvironment$AlphaAlltrails;
import com.alltrails.greylock.infra.environment.NetworkEnvironment$AlphaMostpaths;
import com.alltrails.greylock.infra.environment.NetworkEnvironment$Invalid;
import com.alltrails.greylock.infra.environment.NetworkEnvironment$Other;
import com.alltrails.greylock.infra.environment.NetworkEnvironment$Production;
import com.appsflyer.AdRevenueScheme;
import com.google.gson.annotations.SerializedName;
import com.mapbox.common.HttpHeaders;
import com.mapbox.common.MapboxServices;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0002\b\tJ \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\nÀ\u0006\u0003"}, d2 = {"Laha;", "", "Laha$a;", "request", "Llbt;", "Laha$b;", "e", "(Laha$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "b", "infra-network-service-oauth"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface aha {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001a\u0010\r\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006R\u001a\u0010\u0016\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0004\u001a\u0004\b\u0015\u0010\u0006R\u001a\u0010\u0019\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0004\u001a\u0004\b\u0018\u0010\u0006¨\u0006\u001a"}, d2 = {"Laha$a;", "", "", "a", "Ljava/lang/String;", "getAppsflyerId", "()Ljava/lang/String;", "appsflyerId", "b", "getClientId", "clientId", "c", "getGrantType", "grantType", DateTokenConverter.CONVERTER_KEY, "getLatitude", "latitude", "e", "getLongitude", "longitude", "f", "getPassword", "password", "g", "getUsername", "username", "infra-network-service-oauth"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("appsflyer_id")
        private final String appsflyerId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("client_id")
        private final String clientId;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @SerializedName("grant_type")
        private final String grantType;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @SerializedName("latitude")
        private final String latitude;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @SerializedName("longitude")
        private final String longitude;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @SerializedName("password")
        private final String password;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        @SerializedName("username")
        private final String username;

        /* JADX WARN: Code duplicated, block: B:13:0x0028  */
        public a(String str, String str2, String str3) {
            String str4;
            com.alltrails.greylock.infra.environment.a aVarC = ri1.a.c();
            if (Intrinsics.f(aVarC, NetworkEnvironment$AlphaAlltrails.INSTANCE) || Intrinsics.f(aVarC, NetworkEnvironment$AlphaMostpaths.INSTANCE)) {
                str4 = "1uVTEMqJXNO1ycCqSNk6EYRiPtrme925F7DFntRPfMA";
            } else if (Intrinsics.f(aVarC, NetworkEnvironment$Production.INSTANCE)) {
                str4 = "UUyjIKRMwm9dKsgSX9dILJo74EfxEEGHjLInD5uOP1Y";
            } else if (aVarC instanceof NetworkEnvironment$Other) {
                str4 = "1uVTEMqJXNO1ycCqSNk6EYRiPtrme925F7DFntRPfMA";
            } else {
                if (!Intrinsics.f(aVarC, NetworkEnvironment$Invalid.INSTANCE)) {
                    k530.a();
                    throw null;
                }
                str4 = "";
            }
            str2.getClass();
            str3.getClass();
            this.appsflyerId = str;
            this.clientId = str4;
            this.grantType = "password";
            this.latitude = null;
            this.longitude = null;
            this.password = str2;
            this.username = str3;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.f(this.appsflyerId, aVar.appsflyerId) && Intrinsics.f(this.clientId, aVar.clientId) && Intrinsics.f(this.grantType, aVar.grantType) && Intrinsics.f(this.latitude, aVar.latitude) && Intrinsics.f(this.longitude, aVar.longitude) && Intrinsics.f(this.password, aVar.password) && Intrinsics.f(this.username, aVar.username);
        }

        public final int hashCode() {
            return this.username.hashCode() + fbu.a((((fbu.a(fbu.a((this.appsflyerId == null ? 0 : this.appsflyerId.hashCode()) * 31, 31, this.clientId), 31, this.grantType) + (this.latitude == null ? 0 : this.latitude.hashCode())) * 31) + (this.longitude != null ? this.longitude.hashCode() : 0)) * 31, 31, this.password);
        }

        public final String toString() {
            String str = this.appsflyerId;
            String str2 = this.clientId;
            String str3 = this.grantType;
            String str4 = this.latitude;
            String str5 = this.longitude;
            String str6 = this.password;
            String str7 = this.username;
            StringBuilder sbW = rr4.w("Request(appsflyerId=", str, ", clientId=", str2, ", grantType=");
            rr4.B(sbW, str3, ", latitude=", str4, ", longitude=");
            rr4.B(sbW, str5, ", password=", str6, ", username=");
            return u.p(sbW, str7, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001:\u0003\u0003\b\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\t\u001a\u0004\b\b\u0010\u000bR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0005R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0013\u0010\u0016R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u001c\u0010 \u001a\u0004\u0018\u00010\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010&\u001a\u0004\u0018\u00010!8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001c\u0010(\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010\u0004\u001a\u0004\b\r\u0010\u0005R\u001c\u0010+\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010\u0004\u001a\u0004\b*\u0010\u0005R\u001c\u00100\u001a\u0004\u0018\u00010,8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b\u000f\u0010/R\u001c\u00105\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104¨\u00066"}, d2 = {"Laha$b;", "", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "accessToken", "", "b", "Ljava/lang/Long;", "getCreatedAt", "()Ljava/lang/Long;", "createdAt", "c", "expiresIn", DateTokenConverter.CONVERTER_KEY, "getFormAuthenticityToken", "formAuthenticityToken", "", "e", "Ljava/lang/Boolean;", "isCollabListInvite", "()Ljava/lang/Boolean;", "f", "isReferralCompletion", "g", "isSignUp", "Laha$b$a;", "h", "Laha$b$a;", "getMeta", "()Laha$b$a;", "meta", "Laha$b$b;", IntegerTokenConverter.CONVERTER_KEY, "Laha$b$b;", "getPermissions", "()Laha$b$b;", "permissions", "j", "refreshToken", "k", "getTokenType", "tokenType", "Laha$b$c;", "l", "Laha$b$c;", "()Laha$b$c;", "user", "m", "Ljava/lang/Object;", "getWelcomeNotice", "()Ljava/lang/Object;", "welcomeNotice", "infra-network-service-oauth"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("access_token")
        private final String accessToken;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("created_at")
        private final Long createdAt;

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
        @SerializedName("meta")
        private final a meta;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        @SerializedName("permissions")
        private final C0002b permissions;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        @SerializedName("refresh_token")
        private final String refreshToken;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        @SerializedName("token_type")
        private final String tokenType;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        @SerializedName("user")
        private final c user;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        @SerializedName("welcome_notice")
        private final Object welcomeNotice;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Laha$b$a;", "", "", "a", "Ljava/lang/Integer;", "getItems", "()Ljava/lang/Integer;", "items", "", "b", "Ljava/lang/String;", "getStatus", "()Ljava/lang/String;", "status", "infra-network-service-oauth"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class a {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @SerializedName("items")
            private final Integer items;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            @SerializedName("status")
            private final String status;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return Intrinsics.f(this.items, aVar.items) && Intrinsics.f(this.status, aVar.status);
            }

            public final int hashCode() {
                return ((this.items == null ? 0 : this.items.hashCode()) * 31) + (this.status != null ? this.status.hashCode() : 0);
            }

            public final String toString() {
                return "Meta(items=" + this.items + ", status=" + this.status + ")";
            }
        }

        /* JADX INFO: renamed from: aha$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0017\u0010\u0014R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0012\u001a\u0004\b\u001a\u0010\u0014R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0004\u001a\u0004\b\u001d\u0010\u0006R\u001c\u0010$\u001a\u0004\u0018\u00010\u001f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001c\u0010'\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010\u0004\u001a\u0004\b&\u0010\u0006R\u001c\u0010*\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b(\u0010\u0004\u001a\u0004\b)\u0010\u0006R\u001c\u0010-\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010\u0012\u001a\u0004\b,\u0010\u0014R\u001c\u00100\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b.\u0010\u0004\u001a\u0004\b/\u0010\u0006¨\u00061"}, d2 = {"Laha$b$b;", "", "", "a", "Ljava/lang/String;", "getEmail", "()Ljava/lang/String;", "email", "b", "getExpires", "expires", "c", "Ljava/lang/Object;", "getFacebookId", "()Ljava/lang/Object;", "facebookId", "", DateTokenConverter.CONVERTER_KEY, "Ljava/lang/Boolean;", "getFacebookOfflineAccess", "()Ljava/lang/Boolean;", "facebookOfflineAccess", "e", "getFacebookPublishCheckins", "facebookPublishCheckins", "f", "getFacebookPublishStream", "facebookPublishStream", "g", "getFirstName", "firstName", "", "h", "Ljava/lang/Integer;", "getId", "()Ljava/lang/Integer;", "id", IntegerTokenConverter.CONVERTER_KEY, "getLastName", "lastName", "j", "getToken", "token", "k", "getTwitterUpdate", "twitterUpdate", "l", "getUsername", "username", "infra-network-service-oauth"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class C0002b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @SerializedName("email")
            private final String email;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            @SerializedName("expires")
            private final String expires;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            @SerializedName("facebook_id")
            private final Object facebookId;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            @SerializedName("facebook_offline_access")
            private final Boolean facebookOfflineAccess;

            /* JADX INFO: renamed from: e, reason: from kotlin metadata */
            @SerializedName("facebook_publish_checkins")
            private final Boolean facebookPublishCheckins;

            /* JADX INFO: renamed from: f, reason: from kotlin metadata */
            @SerializedName("facebook_publish_stream")
            private final Boolean facebookPublishStream;

            /* JADX INFO: renamed from: g, reason: from kotlin metadata */
            @SerializedName("first_name")
            private final String firstName;

            /* JADX INFO: renamed from: h, reason: from kotlin metadata */
            @SerializedName("id")
            private final Integer id;

            /* JADX INFO: renamed from: i, reason: from kotlin metadata */
            @SerializedName("last_name")
            private final String lastName;

            /* JADX INFO: renamed from: j, reason: from kotlin metadata */
            @SerializedName("token")
            private final String token;

            /* JADX INFO: renamed from: k, reason: from kotlin metadata */
            @SerializedName("twitter_update")
            private final Boolean twitterUpdate;

            /* JADX INFO: renamed from: l, reason: from kotlin metadata */
            @SerializedName("username")
            private final String username;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0002b)) {
                    return false;
                }
                C0002b c0002b = (C0002b) obj;
                return Intrinsics.f(this.email, c0002b.email) && Intrinsics.f(this.expires, c0002b.expires) && Intrinsics.f(this.facebookId, c0002b.facebookId) && Intrinsics.f(this.facebookOfflineAccess, c0002b.facebookOfflineAccess) && Intrinsics.f(this.facebookPublishCheckins, c0002b.facebookPublishCheckins) && Intrinsics.f(this.facebookPublishStream, c0002b.facebookPublishStream) && Intrinsics.f(this.firstName, c0002b.firstName) && Intrinsics.f(this.id, c0002b.id) && Intrinsics.f(this.lastName, c0002b.lastName) && Intrinsics.f(this.token, c0002b.token) && Intrinsics.f(this.twitterUpdate, c0002b.twitterUpdate) && Intrinsics.f(this.username, c0002b.username);
            }

            public final int hashCode() {
                return ((((((((((((((((((((((this.email == null ? 0 : this.email.hashCode()) * 31) + (this.expires == null ? 0 : this.expires.hashCode())) * 31) + (this.facebookId == null ? 0 : this.facebookId.hashCode())) * 31) + (this.facebookOfflineAccess == null ? 0 : this.facebookOfflineAccess.hashCode())) * 31) + (this.facebookPublishCheckins == null ? 0 : this.facebookPublishCheckins.hashCode())) * 31) + (this.facebookPublishStream == null ? 0 : this.facebookPublishStream.hashCode())) * 31) + (this.firstName == null ? 0 : this.firstName.hashCode())) * 31) + (this.id == null ? 0 : this.id.hashCode())) * 31) + (this.lastName == null ? 0 : this.lastName.hashCode())) * 31) + (this.token == null ? 0 : this.token.hashCode())) * 31) + (this.twitterUpdate == null ? 0 : this.twitterUpdate.hashCode())) * 31) + (this.username != null ? this.username.hashCode() : 0);
            }

            public final String toString() {
                String str = this.email;
                String str2 = this.expires;
                Object obj = this.facebookId;
                Boolean bool = this.facebookOfflineAccess;
                Boolean bool2 = this.facebookPublishCheckins;
                Boolean bool3 = this.facebookPublishStream;
                String str3 = this.firstName;
                Integer num = this.id;
                String str4 = this.lastName;
                String str5 = this.token;
                Boolean bool4 = this.twitterUpdate;
                String str6 = this.username;
                StringBuilder sbW = rr4.w("Permissions(email=", str, ", expires=", str2, ", facebookId=");
                sbW.append(obj);
                sbW.append(", facebookOfflineAccess=");
                sbW.append(bool);
                sbW.append(", facebookPublishCheckins=");
                coi.s(sbW, bool2, ", facebookPublishStream=", bool3, ", firstName=");
                h18.u(sbW, str3, ", id=", num, ", lastName=");
                rr4.B(sbW, str4, ", token=", str5, ", twitterUpdate=");
                sbW.append(bool4);
                sbW.append(", username=");
                sbW.append(str6);
                sbW.append(")");
                return sbW.toString();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b=\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001:\u0004\u0002\b\u000e\u0013R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005R$\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u0014\u0010\u0011R$\u0010\u0019\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\t\u001a\u0004\b\u0018\u0010\u000bR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010%\u001a\u0004\u0018\u00010 8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001c\u0010*\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001c\u0010-\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010\u000f\u001a\u0004\b,\u0010\u0011R\u001c\u00100\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b.\u0010'\u001a\u0004\b/\u0010)R\u001c\u00103\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b1\u0010\u000f\u001a\u0004\b2\u0010\u0011R\u001c\u00106\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b4\u0010'\u001a\u0004\b5\u0010)R\u001c\u00109\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b7\u0010\u000f\u001a\u0004\b8\u0010\u0011R\u001c\u0010<\u001a\u0004\u0018\u00010 8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b:\u0010\"\u001a\u0004\b;\u0010$R\u001c\u0010?\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b=\u0010'\u001a\u0004\b>\u0010)R\u001c\u0010B\u001a\u0004\u0018\u00010 8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b@\u0010\"\u001a\u0004\bA\u0010$R\u001c\u0010E\u001a\u0004\u0018\u00010 8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bC\u0010\"\u001a\u0004\bD\u0010$R\u001c\u0010H\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\bF\u0010'\u001a\u0004\bG\u0010)R\u001c\u0010K\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bI\u0010\u000f\u001a\u0004\bJ\u0010\u0011R\u001c\u0010N\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bL\u0010\u000f\u001a\u0004\bM\u0010\u0011R\u001c\u0010P\u001a\u0004\u0018\u00010 8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bO\u0010\"\u001a\u0004\b\u0002\u0010$R\u001c\u0010R\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bQ\u0010\u000f\u001a\u0004\bR\u0010\u0011R\u001c\u0010U\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\bS\u0010'\u001a\u0004\bT\u0010)R\u001c\u0010W\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\bV\u0010'\u001a\u0004\b\b\u0010)R\u001c\u0010Z\u001a\u0004\u0018\u00010 8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bX\u0010\"\u001a\u0004\bY\u0010$R\u001c\u0010]\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b[\u0010'\u001a\u0004\b\\\u0010)R\u001c\u0010c\u001a\u0004\u0018\u00010^8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b_\u0010`\u001a\u0004\ba\u0010bR\u001c\u0010f\u001a\u0004\u0018\u00010 8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bd\u0010\"\u001a\u0004\be\u0010$R\u001c\u0010i\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\bg\u0010'\u001a\u0004\bh\u0010)R\u001c\u0010l\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bj\u0010\u000f\u001a\u0004\bk\u0010\u0011R\u001c\u0010o\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\f\n\u0004\bm\u0010\u0003\u001a\u0004\bn\u0010\u0005R\u001c\u0010r\u001a\u0004\u0018\u00010 8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bp\u0010\"\u001a\u0004\bq\u0010$R\u001c\u0010x\u001a\u0004\u0018\u00010s8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bt\u0010u\u001a\u0004\bv\u0010wR\u001c\u0010{\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\f\n\u0004\by\u0010\u0003\u001a\u0004\bz\u0010\u0005R\u001c\u0010~\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b|\u0010\u000f\u001a\u0004\b}\u0010\u0011R\u001e\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\u007f\u0010\u0003\u001a\u0005\b\u0080\u0001\u0010\u0005R\u001f\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0082\u0001\u0010'\u001a\u0005\b\u0083\u0001\u0010)R\u001f\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0085\u0001\u0010'\u001a\u0005\b\u0086\u0001\u0010)R\u001f\u0010\u008a\u0001\u001a\u0004\u0018\u00010 8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0088\u0001\u0010\"\u001a\u0005\b\u0089\u0001\u0010$R\u001f\u0010\u008d\u0001\u001a\u0004\u0018\u00010 8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u008b\u0001\u0010\"\u001a\u0005\b\u008c\u0001\u0010$R\u001f\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u008e\u0001\u0010'\u001a\u0005\b\u008f\u0001\u0010)R\"\u0010\u0096\u0001\u001a\u0005\u0018\u00010\u0091\u00018\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\b\u0092\u0001\u0010\u0093\u0001\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001R\u001f\u0010\u0099\u0001\u001a\u0004\u0018\u00010 8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0097\u0001\u0010\"\u001a\u0005\b\u0098\u0001\u0010$R\u001f\u0010\u009c\u0001\u001a\u0004\u0018\u00010 8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u009a\u0001\u0010\"\u001a\u0005\b\u009b\u0001\u0010$R\u001f\u0010\u009f\u0001\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u009d\u0001\u0010'\u001a\u0005\b\u009e\u0001\u0010)¨\u0006 \u0001"}, d2 = {"Laha$b$c;", "", "a", "Ljava/lang/Object;", "getAboutMe", "()Ljava/lang/Object;", "aboutMe", "", "b", "Ljava/util/List;", "getActivities", "()Ljava/util/List;", "activities", "", "c", "Ljava/lang/Boolean;", "getAdmin", "()Ljava/lang/Boolean;", "admin", DateTokenConverter.CONVERTER_KEY, "getAppleConnected", "appleConnected", "", "e", "getAudiences", "audiences", "Laha$b$c$a;", "f", "Laha$b$c$a;", "getCalorieInfo", "()Laha$b$c$a;", "calorieInfo", "", "g", "Ljava/lang/Integer;", "getCompleted", "()Ljava/lang/Integer;", "completed", "h", "Ljava/lang/String;", "getCreated", "()Ljava/lang/String;", "created", IntegerTokenConverter.CONVERTER_KEY, "getDisplaySpeed", "displaySpeed", "j", "getEmail", "email", "k", "getEmailNone", "emailNone", "l", "getExpirationDate", "expirationDate", "m", "getFacebookConnected", "facebookConnected", "n", "getFavorites", "favorites", "o", "getFirstName", "firstName", "p", "getFollowers", "followers", "q", "getFollowing", "following", "r", "getFormattedLocation", "formattedLocation", "s", "getGarminConnected", "garminConnected", "t", "getGoogleConnected", "googleConnected", "u", "id", "v", "isPromoEligible", "w", "getLastName", "lastName", "x", "legacyAuthToken", "y", "getLists", "lists", "z", "getLocale", "locale", "Laha$b$c$b;", "A", "Laha$b$c$b;", "getLocation", "()Laha$b$c$b;", "location", "B", "getMaps", MapboxServices.MAPS, "C", "getMarketingLangPreference", "marketingLangPreference", "D", "getMetric", "metric", "E", "getPhone", "phone", "F", "getPhotos", "photos", "Laha$b$c$c;", "G", "Laha$b$c$c;", "getPrivacyPolicy", "()Laha$b$c$c;", "privacyPolicy", "H", "getGetPrivate", "getPrivate", "I", "getPro", "pro", "J", "getProfilePhoto", "profilePhoto", "K", "getReferralCode", "referralCode", "L", "getReferralLink", "referralLink", "M", "getReputation", "reputation", "N", "getReviews", "reviews", "O", "getSlug", "slug", "Laha$b$c$d;", "P", "Laha$b$c$d;", "getSubscription", "()Laha$b$c$d;", "subscription", "Q", "getTracks", "tracks", "R", "getTreesPlanted", "treesPlanted", "S", "getUsername", "username", "infra-network-service-oauth"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class c {

            /* JADX INFO: renamed from: A, reason: from kotlin metadata */
            @SerializedName("location")
            private final C0003b location;

            /* JADX INFO: renamed from: B, reason: from kotlin metadata */
            @SerializedName(MapboxServices.MAPS)
            private final Integer maps;

            /* JADX INFO: renamed from: C, reason: from kotlin metadata */
            @SerializedName("marketingLangPreference")
            private final String marketingLangPreference;

            /* JADX INFO: renamed from: D, reason: from kotlin metadata */
            @SerializedName("metric")
            private final Boolean metric;

            /* JADX INFO: renamed from: E, reason: from kotlin metadata */
            @SerializedName("phone")
            private final Object phone;

            /* JADX INFO: renamed from: F, reason: from kotlin metadata */
            @SerializedName("photos")
            private final Integer photos;

            /* JADX INFO: renamed from: G, reason: from kotlin metadata */
            @SerializedName("privacyPolicy")
            private final C0004c privacyPolicy;

            /* JADX INFO: renamed from: H, reason: from kotlin metadata */
            @SerializedName("private")
            private final Object getPrivate;

            /* JADX INFO: renamed from: I, reason: from kotlin metadata */
            @SerializedName("pro")
            private final Boolean pro;

            /* JADX INFO: renamed from: J, reason: from kotlin metadata */
            @SerializedName("profilePhoto")
            private final Object profilePhoto;

            /* JADX INFO: renamed from: K, reason: from kotlin metadata */
            @SerializedName("referralCode")
            private final String referralCode;

            /* JADX INFO: renamed from: L, reason: from kotlin metadata */
            @SerializedName("referral_link")
            private final String referralLink;

            /* JADX INFO: renamed from: M, reason: from kotlin metadata */
            @SerializedName("reputation")
            private final Integer reputation;

            /* JADX INFO: renamed from: N, reason: from kotlin metadata */
            @SerializedName("reviews")
            private final Integer reviews;

            /* JADX INFO: renamed from: O, reason: from kotlin metadata */
            @SerializedName("slug")
            private final String slug;

            /* JADX INFO: renamed from: P, reason: from kotlin metadata */
            @SerializedName("subscription")
            private final d subscription;

            /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
            @SerializedName("tracks")
            private final Integer tracks;

            /* JADX INFO: renamed from: R, reason: from kotlin metadata */
            @SerializedName("trees_planted")
            private final Integer treesPlanted;

            /* JADX INFO: renamed from: S, reason: from kotlin metadata */
            @SerializedName("username")
            private final String username;

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @SerializedName("aboutMe")
            private final Object aboutMe;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            @SerializedName("activities")
            private final List<Object> activities;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            @SerializedName("admin")
            private final Boolean admin;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            @SerializedName("appleConnected")
            private final Boolean appleConnected;

            /* JADX INFO: renamed from: e, reason: from kotlin metadata */
            @SerializedName("audiences")
            private final List<String> audiences;

            /* JADX INFO: renamed from: f, reason: from kotlin metadata */
            @SerializedName("calorieInfo")
            private final a calorieInfo;

            /* JADX INFO: renamed from: g, reason: from kotlin metadata */
            @SerializedName("completed")
            private final Integer completed;

            /* JADX INFO: renamed from: h, reason: from kotlin metadata */
            @SerializedName("created")
            private final String created;

            /* JADX INFO: renamed from: i, reason: from kotlin metadata */
            @SerializedName("displaySpeed")
            private final Boolean displaySpeed;

            /* JADX INFO: renamed from: j, reason: from kotlin metadata */
            @SerializedName("email")
            private final String email;

            /* JADX INFO: renamed from: k, reason: from kotlin metadata */
            @SerializedName("email_none")
            private final Boolean emailNone;

            /* JADX INFO: renamed from: l, reason: from kotlin metadata */
            @SerializedName("expirationDate")
            private final String expirationDate;

            /* JADX INFO: renamed from: m, reason: from kotlin metadata */
            @SerializedName("facebookConnected")
            private final Boolean facebookConnected;

            /* JADX INFO: renamed from: n, reason: from kotlin metadata */
            @SerializedName("favorites")
            private final Integer favorites;

            /* JADX INFO: renamed from: o, reason: from kotlin metadata */
            @SerializedName("firstName")
            private final String firstName;

            /* JADX INFO: renamed from: p, reason: from kotlin metadata */
            @SerializedName("followers")
            private final Integer followers;

            /* JADX INFO: renamed from: q, reason: from kotlin metadata */
            @SerializedName("following")
            private final Integer following;

            /* JADX INFO: renamed from: r, reason: from kotlin metadata */
            @SerializedName("formattedLocation")
            private final String formattedLocation;

            /* JADX INFO: renamed from: s, reason: from kotlin metadata */
            @SerializedName("garminConnected")
            private final Boolean garminConnected;

            /* JADX INFO: renamed from: t, reason: from kotlin metadata */
            @SerializedName("googleConnected")
            private final Boolean googleConnected;

            /* JADX INFO: renamed from: u, reason: from kotlin metadata */
            @SerializedName("id")
            private final Integer id;

            /* JADX INFO: renamed from: v, reason: from kotlin metadata */
            @SerializedName("isPromoEligible")
            private final Boolean isPromoEligible;

            /* JADX INFO: renamed from: w, reason: from kotlin metadata */
            @SerializedName("lastName")
            private final String lastName;

            /* JADX INFO: renamed from: x, reason: from kotlin metadata */
            @SerializedName("legacy_auth_token")
            private final String legacyAuthToken;

            /* JADX INFO: renamed from: y, reason: from kotlin metadata */
            @SerializedName("lists")
            private final Integer lists;

            /* JADX INFO: renamed from: z, reason: from kotlin metadata */
            @SerializedName("locale")
            private final String locale;

            /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0003\u001a\u0004\b\b\u0010\u0005R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0003\u001a\u0004\b\u000b\u0010\u0005R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0003\u001a\u0004\b\u000e\u0010\u0005R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0003\u001a\u0004\b\u0011\u0010\u0005¨\u0006\u0013"}, d2 = {"Laha$b$c$a;", "", "a", "Ljava/lang/Object;", "getAge", "()Ljava/lang/Object;", HttpHeaders.AGE, "b", "getBirthday", "birthday", "c", "getHeight", "height", DateTokenConverter.CONVERTER_KEY, "getSex", "sex", "e", "getWeight", "weight", "infra-network-service-oauth"}, k = 1, mv = {2, 4, 0}, xi = 48)
            public static final /* data */ class a {

                /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                @SerializedName(HttpHeaders.AGE)
                private final Object age;

                /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                @SerializedName("birthday")
                private final Object birthday;

                /* JADX INFO: renamed from: c, reason: from kotlin metadata */
                @SerializedName("height")
                private final Object height;

                /* JADX INFO: renamed from: d, reason: from kotlin metadata */
                @SerializedName("sex")
                private final Object sex;

                /* JADX INFO: renamed from: e, reason: from kotlin metadata */
                @SerializedName("weight")
                private final Object weight;

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof a)) {
                        return false;
                    }
                    a aVar = (a) obj;
                    return Intrinsics.f(this.age, aVar.age) && Intrinsics.f(this.birthday, aVar.birthday) && Intrinsics.f(this.height, aVar.height) && Intrinsics.f(this.sex, aVar.sex) && Intrinsics.f(this.weight, aVar.weight);
                }

                public final int hashCode() {
                    return ((((((((this.age == null ? 0 : this.age.hashCode()) * 31) + (this.birthday == null ? 0 : this.birthday.hashCode())) * 31) + (this.height == null ? 0 : this.height.hashCode())) * 31) + (this.sex == null ? 0 : this.sex.hashCode())) * 31) + (this.weight != null ? this.weight.hashCode() : 0);
                }

                public final String toString() {
                    Object obj = this.age;
                    Object obj2 = this.birthday;
                    Object obj3 = this.height;
                    Object obj4 = this.sex;
                    Object obj5 = this.weight;
                    StringBuilder sb = new StringBuilder("CalorieInfo(age=");
                    sb.append(obj);
                    sb.append(", birthday=");
                    sb.append(obj2);
                    sb.append(", height=");
                    sb.append(obj3);
                    sb.append(", sex=");
                    sb.append(obj4);
                    sb.append(", weight=");
                    return cy3.n(sb, ")", obj5);
                }
            }

            /* JADX INFO: renamed from: aha$b$c$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b#\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\n\u001a\u0004\b\u0012\u0010\fR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0004\u001a\u0004\b\u0015\u0010\u0006R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u001aR\u001c\u0010!\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u0004\u001a\u0004\b \u0010\u0006R\u001c\u0010$\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010\u0004\u001a\u0004\b#\u0010\u0006R\u001c\u0010'\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010\n\u001a\u0004\b&\u0010\fR\u001c\u0010*\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b(\u0010\u0004\u001a\u0004\b)\u0010\u0006¨\u0006+"}, d2 = {"Laha$b$c$b;", "", "", "a", "Ljava/lang/String;", "getCity", "()Ljava/lang/String;", "city", "", "b", "Ljava/lang/Integer;", "getCityId", "()Ljava/lang/Integer;", "cityId", "c", "getCountry", AdRevenueScheme.COUNTRY, DateTokenConverter.CONVERTER_KEY, "getCountryId", "countryId", "e", "getCountryName", "countryName", "f", "Ljava/lang/Object;", "getLatitude", "()Ljava/lang/Object;", "latitude", "g", "getLongitude", "longitude", "h", "getPostalCode", "postalCode", IntegerTokenConverter.CONVERTER_KEY, "getRegion", "region", "j", "getRegionId", "regionId", "k", "getRegionName", "regionName", "infra-network-service-oauth"}, k = 1, mv = {2, 4, 0}, xi = 48)
            public static final /* data */ class C0003b {

                /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                @SerializedName("city")
                private final String city;

                /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                @SerializedName("cityId")
                private final Integer cityId;

                /* JADX INFO: renamed from: c, reason: from kotlin metadata */
                @SerializedName(AdRevenueScheme.COUNTRY)
                private final String country;

                /* JADX INFO: renamed from: d, reason: from kotlin metadata */
                @SerializedName("countryId")
                private final Integer countryId;

                /* JADX INFO: renamed from: e, reason: from kotlin metadata */
                @SerializedName("countryName")
                private final String countryName;

                /* JADX INFO: renamed from: f, reason: from kotlin metadata */
                @SerializedName("latitude")
                private final Object latitude;

                /* JADX INFO: renamed from: g, reason: from kotlin metadata */
                @SerializedName("longitude")
                private final Object longitude;

                /* JADX INFO: renamed from: h, reason: from kotlin metadata */
                @SerializedName("postalCode")
                private final String postalCode;

                /* JADX INFO: renamed from: i, reason: from kotlin metadata */
                @SerializedName("region")
                private final String region;

                /* JADX INFO: renamed from: j, reason: from kotlin metadata */
                @SerializedName("regionId")
                private final Integer regionId;

                /* JADX INFO: renamed from: k, reason: from kotlin metadata */
                @SerializedName("regionName")
                private final String regionName;

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof C0003b)) {
                        return false;
                    }
                    C0003b c0003b = (C0003b) obj;
                    return Intrinsics.f(this.city, c0003b.city) && Intrinsics.f(this.cityId, c0003b.cityId) && Intrinsics.f(this.country, c0003b.country) && Intrinsics.f(this.countryId, c0003b.countryId) && Intrinsics.f(this.countryName, c0003b.countryName) && Intrinsics.f(this.latitude, c0003b.latitude) && Intrinsics.f(this.longitude, c0003b.longitude) && Intrinsics.f(this.postalCode, c0003b.postalCode) && Intrinsics.f(this.region, c0003b.region) && Intrinsics.f(this.regionId, c0003b.regionId) && Intrinsics.f(this.regionName, c0003b.regionName);
                }

                public final int hashCode() {
                    return ((((((((((((((((((((this.city == null ? 0 : this.city.hashCode()) * 31) + (this.cityId == null ? 0 : this.cityId.hashCode())) * 31) + (this.country == null ? 0 : this.country.hashCode())) * 31) + (this.countryId == null ? 0 : this.countryId.hashCode())) * 31) + (this.countryName == null ? 0 : this.countryName.hashCode())) * 31) + (this.latitude == null ? 0 : this.latitude.hashCode())) * 31) + (this.longitude == null ? 0 : this.longitude.hashCode())) * 31) + (this.postalCode == null ? 0 : this.postalCode.hashCode())) * 31) + (this.region == null ? 0 : this.region.hashCode())) * 31) + (this.regionId == null ? 0 : this.regionId.hashCode())) * 31) + (this.regionName != null ? this.regionName.hashCode() : 0);
                }

                public final String toString() {
                    String str = this.city;
                    Integer num = this.cityId;
                    String str2 = this.country;
                    Integer num2 = this.countryId;
                    String str3 = this.countryName;
                    Object obj = this.latitude;
                    Object obj2 = this.longitude;
                    String str4 = this.postalCode;
                    String str5 = this.region;
                    Integer num3 = this.regionId;
                    String str6 = this.regionName;
                    StringBuilder sb = new StringBuilder("Location(city=");
                    sb.append(str);
                    sb.append(", cityId=");
                    sb.append(num);
                    sb.append(", country=");
                    h18.u(sb, str2, ", countryId=", num2, ", countryName=");
                    sb.append(str3);
                    sb.append(", latitude=");
                    sb.append(obj);
                    sb.append(", longitude=");
                    sb.append(obj2);
                    sb.append(", postalCode=");
                    sb.append(str4);
                    sb.append(", region=");
                    h18.u(sb, str5, ", regionId=", num3, ", regionName=");
                    return u.p(sb, str6, ")");
                }
            }

            /* JADX INFO: renamed from: aha$b$c$c, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
            @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001:\u0003\u0003\t\u000fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0010\u001a\u0004\b\u001b\u0010\u0012¨\u0006\u001d"}, d2 = {"Laha$b$c$c;", "", "Laha$b$c$c$a;", "a", "Laha$b$c$c$a;", "getContent", "()Laha$b$c$c$a;", "content", "Laha$b$c$c$b;", "b", "Laha$b$c$c$b;", "getProfile", "()Laha$b$c$c$b;", "profile", "", "c", "Ljava/lang/String;", "getSchemaVersion", "()Ljava/lang/String;", "schemaVersion", "Laha$b$c$c$c;", DateTokenConverter.CONVERTER_KEY, "Laha$b$c$c$c;", "getSocialNetwork", "()Laha$b$c$c$c;", "socialNetwork", "e", "getVersion", "version", "infra-network-service-oauth"}, k = 1, mv = {2, 4, 0}, xi = 48)
            public static final /* data */ class C0004c {

                /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                @SerializedName("content")
                private final a content;

                /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                @SerializedName("profile")
                private final C0008b profile;

                /* JADX INFO: renamed from: c, reason: from kotlin metadata */
                @SerializedName("schemaVersion")
                private final String schemaVersion;

                /* JADX INFO: renamed from: d, reason: from kotlin metadata */
                @SerializedName("socialNetwork")
                private final C0009c socialNetwork;

                /* JADX INFO: renamed from: e, reason: from kotlin metadata */
                @SerializedName("version")
                private final String version;

                /* JADX INFO: renamed from: aha$b$c$c$a */
                /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
                @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0005\u0003\t\u000f\u0015\u001bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Laha$b$c$c$a;", "", "Laha$b$c$c$a$a;", "a", "Laha$b$c$c$a$a;", "getActivities", "()Laha$b$c$c$a$a;", "activities", "Laha$b$c$c$a$b;", "b", "Laha$b$c$c$a$b;", "getCompletedTrails", "()Laha$b$c$c$a$b;", "completedTrails", "Laha$b$c$c$a$c;", "c", "Laha$b$c$c$a$c;", "getCustomMaps", "()Laha$b$c$c$a$c;", "customMaps", "Laha$b$c$c$a$d;", DateTokenConverter.CONVERTER_KEY, "Laha$b$c$c$a$d;", "getFavoriteTrails", "()Laha$b$c$c$a$d;", "favoriteTrails", "Laha$b$c$c$a$e;", "e", "Laha$b$c$c$a$e;", "getLists", "()Laha$b$c$c$a$e;", "lists", "infra-network-service-oauth"}, k = 1, mv = {2, 4, 0}, xi = 48)
                public static final /* data */ class a {

                    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                    @SerializedName("activities")
                    private final C0005a activities;

                    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                    @SerializedName("completedTrails")
                    private final C0006b completedTrails;

                    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
                    @SerializedName("customMaps")
                    private final C0007c customMaps;

                    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
                    @SerializedName("favoriteTrails")
                    private final d favoriteTrails;

                    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
                    @SerializedName("lists")
                    private final e lists;

                    /* JADX INFO: renamed from: aha$b$c$c$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
                    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Laha$b$c$c$a$a;", "", "", "a", "Ljava/lang/String;", "getVisibility", "()Ljava/lang/String;", "visibility", "infra-network-service-oauth"}, k = 1, mv = {2, 4, 0}, xi = 48)
                    public static final /* data */ class C0005a {

                        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                        @SerializedName("visibility")
                        private final String visibility;

                        public final boolean equals(Object obj) {
                            if (this == obj) {
                                return true;
                            }
                            return (obj instanceof C0005a) && Intrinsics.f(this.visibility, ((C0005a) obj).visibility);
                        }

                        public final int hashCode() {
                            if (this.visibility == null) {
                                return 0;
                            }
                            return this.visibility.hashCode();
                        }

                        public final String toString() {
                            return d6e.B("Activities(visibility=", this.visibility, ")");
                        }
                    }

                    /* JADX INFO: renamed from: aha$b$c$c$a$b, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
                    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Laha$b$c$c$a$b;", "", "", "a", "Ljava/lang/String;", "getVisibility", "()Ljava/lang/String;", "visibility", "infra-network-service-oauth"}, k = 1, mv = {2, 4, 0}, xi = 48)
                    public static final /* data */ class C0006b {

                        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                        @SerializedName("visibility")
                        private final String visibility;

                        public final boolean equals(Object obj) {
                            if (this == obj) {
                                return true;
                            }
                            return (obj instanceof C0006b) && Intrinsics.f(this.visibility, ((C0006b) obj).visibility);
                        }

                        public final int hashCode() {
                            if (this.visibility == null) {
                                return 0;
                            }
                            return this.visibility.hashCode();
                        }

                        public final String toString() {
                            return d6e.B("CompletedTrails(visibility=", this.visibility, ")");
                        }
                    }

                    /* JADX INFO: renamed from: aha$b$c$c$a$c, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
                    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Laha$b$c$c$a$c;", "", "", "a", "Ljava/lang/String;", "getVisibility", "()Ljava/lang/String;", "visibility", "infra-network-service-oauth"}, k = 1, mv = {2, 4, 0}, xi = 48)
                    public static final /* data */ class C0007c {

                        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                        @SerializedName("visibility")
                        private final String visibility;

                        public final boolean equals(Object obj) {
                            if (this == obj) {
                                return true;
                            }
                            return (obj instanceof C0007c) && Intrinsics.f(this.visibility, ((C0007c) obj).visibility);
                        }

                        public final int hashCode() {
                            if (this.visibility == null) {
                                return 0;
                            }
                            return this.visibility.hashCode();
                        }

                        public final String toString() {
                            return d6e.B("CustomMaps(visibility=", this.visibility, ")");
                        }
                    }

                    /* JADX INFO: renamed from: aha$b$c$c$a$d */
                    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
                    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Laha$b$c$c$a$d;", "", "", "a", "Ljava/lang/String;", "getVisibility", "()Ljava/lang/String;", "visibility", "infra-network-service-oauth"}, k = 1, mv = {2, 4, 0}, xi = 48)
                    public static final /* data */ class d {

                        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                        @SerializedName("visibility")
                        private final String visibility;

                        public final boolean equals(Object obj) {
                            if (this == obj) {
                                return true;
                            }
                            return (obj instanceof d) && Intrinsics.f(this.visibility, ((d) obj).visibility);
                        }

                        public final int hashCode() {
                            if (this.visibility == null) {
                                return 0;
                            }
                            return this.visibility.hashCode();
                        }

                        public final String toString() {
                            return d6e.B("FavoriteTrails(visibility=", this.visibility, ")");
                        }
                    }

                    /* JADX INFO: renamed from: aha$b$c$c$a$e */
                    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
                    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Laha$b$c$c$a$e;", "", "", "a", "Ljava/lang/String;", "getVisibility", "()Ljava/lang/String;", "visibility", "infra-network-service-oauth"}, k = 1, mv = {2, 4, 0}, xi = 48)
                    public static final /* data */ class e {

                        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                        @SerializedName("visibility")
                        private final String visibility;

                        public final boolean equals(Object obj) {
                            if (this == obj) {
                                return true;
                            }
                            return (obj instanceof e) && Intrinsics.f(this.visibility, ((e) obj).visibility);
                        }

                        public final int hashCode() {
                            if (this.visibility == null) {
                                return 0;
                            }
                            return this.visibility.hashCode();
                        }

                        public final String toString() {
                            return d6e.B("Lists(visibility=", this.visibility, ")");
                        }
                    }

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (!(obj instanceof a)) {
                            return false;
                        }
                        a aVar = (a) obj;
                        return Intrinsics.f(this.activities, aVar.activities) && Intrinsics.f(this.completedTrails, aVar.completedTrails) && Intrinsics.f(this.customMaps, aVar.customMaps) && Intrinsics.f(this.favoriteTrails, aVar.favoriteTrails) && Intrinsics.f(this.lists, aVar.lists);
                    }

                    public final int hashCode() {
                        return ((((((((this.activities == null ? 0 : this.activities.hashCode()) * 31) + (this.completedTrails == null ? 0 : this.completedTrails.hashCode())) * 31) + (this.customMaps == null ? 0 : this.customMaps.hashCode())) * 31) + (this.favoriteTrails == null ? 0 : this.favoriteTrails.hashCode())) * 31) + (this.lists != null ? this.lists.hashCode() : 0);
                    }

                    public final String toString() {
                        return "Content(activities=" + this.activities + ", completedTrails=" + this.completedTrails + ", customMaps=" + this.customMaps + ", favoriteTrails=" + this.favoriteTrails + ", lists=" + this.lists + ")";
                    }
                }

                /* JADX INFO: renamed from: aha$b$c$c$b, reason: collision with other inner class name */
                /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
                @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0003R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Laha$b$c$c$b;", "", "Laha$b$c$c$b$a;", "a", "Laha$b$c$c$b$a;", "getSocialNetwork", "()Laha$b$c$c$b$a;", "socialNetwork", "infra-network-service-oauth"}, k = 1, mv = {2, 4, 0}, xi = 48)
                public static final /* data */ class C0008b {

                    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                    @SerializedName("socialNetwork")
                    private final a socialNetwork;

                    /* JADX INFO: renamed from: aha$b$c$c$b$a */
                    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
                    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Laha$b$c$c$b$a;", "", "", "a", "Ljava/lang/String;", "getVisibility", "()Ljava/lang/String;", "visibility", "infra-network-service-oauth"}, k = 1, mv = {2, 4, 0}, xi = 48)
                    public static final /* data */ class a {

                        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                        @SerializedName("visibility")
                        private final String visibility;

                        public final boolean equals(Object obj) {
                            if (this == obj) {
                                return true;
                            }
                            return (obj instanceof a) && Intrinsics.f(this.visibility, ((a) obj).visibility);
                        }

                        public final int hashCode() {
                            if (this.visibility == null) {
                                return 0;
                            }
                            return this.visibility.hashCode();
                        }

                        public final String toString() {
                            return d6e.B("SocialNetwork(visibility=", this.visibility, ")");
                        }
                    }

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof C0008b) && Intrinsics.f(this.socialNetwork, ((C0008b) obj).socialNetwork);
                    }

                    public final int hashCode() {
                        if (this.socialNetwork == null) {
                            return 0;
                        }
                        return this.socialNetwork.hashCode();
                    }

                    public final String toString() {
                        return "Profile(socialNetwork=" + this.socialNetwork + ")";
                    }
                }

                /* JADX INFO: renamed from: aha$b$c$c$c, reason: collision with other inner class name */
                /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
                @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Laha$b$c$c$c;", "", "", "a", "Ljava/lang/Boolean;", "getFollowRequestsRequired", "()Ljava/lang/Boolean;", "followRequestsRequired", "infra-network-service-oauth"}, k = 1, mv = {2, 4, 0}, xi = 48)
                public static final /* data */ class C0009c {

                    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                    @SerializedName("followRequestsRequired")
                    private final Boolean followRequestsRequired;

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        return (obj instanceof C0009c) && Intrinsics.f(this.followRequestsRequired, ((C0009c) obj).followRequestsRequired);
                    }

                    public final int hashCode() {
                        if (this.followRequestsRequired == null) {
                            return 0;
                        }
                        return this.followRequestsRequired.hashCode();
                    }

                    public final String toString() {
                        return "SocialNetwork(followRequestsRequired=" + this.followRequestsRequired + ")";
                    }
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof C0004c)) {
                        return false;
                    }
                    C0004c c0004c = (C0004c) obj;
                    return Intrinsics.f(this.content, c0004c.content) && Intrinsics.f(this.profile, c0004c.profile) && Intrinsics.f(this.schemaVersion, c0004c.schemaVersion) && Intrinsics.f(this.socialNetwork, c0004c.socialNetwork) && Intrinsics.f(this.version, c0004c.version);
                }

                public final int hashCode() {
                    return ((((((((this.content == null ? 0 : this.content.hashCode()) * 31) + (this.profile == null ? 0 : this.profile.hashCode())) * 31) + (this.schemaVersion == null ? 0 : this.schemaVersion.hashCode())) * 31) + (this.socialNetwork == null ? 0 : this.socialNetwork.hashCode())) * 31) + (this.version != null ? this.version.hashCode() : 0);
                }

                public final String toString() {
                    a aVar = this.content;
                    C0008b c0008b = this.profile;
                    String str = this.schemaVersion;
                    C0009c c0009c = this.socialNetwork;
                    String str2 = this.version;
                    StringBuilder sb = new StringBuilder("PrivacyPolicy(content=");
                    sb.append(aVar);
                    sb.append(", profile=");
                    sb.append(c0008b);
                    sb.append(", schemaVersion=");
                    sb.append(str);
                    sb.append(", socialNetwork=");
                    sb.append(c0009c);
                    sb.append(", version=");
                    return u.p(sb, str2, ")");
                }
            }

            /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Laha$b$c$d;", "", "", "a", "Ljava/lang/String;", "getPlan", "()Ljava/lang/String;", "plan", "b", "getProStatus", "proStatus", "c", "getProvider", "provider", DateTokenConverter.CONVERTER_KEY, "getStartDate", "startDate", "", "e", "Ljava/lang/Boolean;", "getTrial", "()Ljava/lang/Boolean;", "trial", "infra-network-service-oauth"}, k = 1, mv = {2, 4, 0}, xi = 48)
            public static final /* data */ class d {

                /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                @SerializedName("plan")
                private final String plan;

                /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                @SerializedName("proStatus")
                private final String proStatus;

                /* JADX INFO: renamed from: c, reason: from kotlin metadata */
                @SerializedName("provider")
                private final String provider;

                /* JADX INFO: renamed from: d, reason: from kotlin metadata */
                @SerializedName("startDate")
                private final String startDate;

                /* JADX INFO: renamed from: e, reason: from kotlin metadata */
                @SerializedName("trial")
                private final Boolean trial;

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof d)) {
                        return false;
                    }
                    d dVar = (d) obj;
                    return Intrinsics.f(this.plan, dVar.plan) && Intrinsics.f(this.proStatus, dVar.proStatus) && Intrinsics.f(this.provider, dVar.provider) && Intrinsics.f(this.startDate, dVar.startDate) && Intrinsics.f(this.trial, dVar.trial);
                }

                public final int hashCode() {
                    return ((((((((this.plan == null ? 0 : this.plan.hashCode()) * 31) + (this.proStatus == null ? 0 : this.proStatus.hashCode())) * 31) + (this.provider == null ? 0 : this.provider.hashCode())) * 31) + (this.startDate == null ? 0 : this.startDate.hashCode())) * 31) + (this.trial != null ? this.trial.hashCode() : 0);
                }

                public final String toString() {
                    String str = this.plan;
                    String str2 = this.proStatus;
                    String str3 = this.provider;
                    String str4 = this.startDate;
                    Boolean bool = this.trial;
                    StringBuilder sbW = rr4.w("Subscription(plan=", str, ", proStatus=", str2, ", provider=");
                    rr4.B(sbW, str3, ", startDate=", str4, ", trial=");
                    sbW.append(bool);
                    sbW.append(")");
                    return sbW.toString();
                }
            }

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
                if (!(obj instanceof c)) {
                    return false;
                }
                c cVar = (c) obj;
                return Intrinsics.f(this.aboutMe, cVar.aboutMe) && Intrinsics.f(this.activities, cVar.activities) && Intrinsics.f(this.admin, cVar.admin) && Intrinsics.f(this.appleConnected, cVar.appleConnected) && Intrinsics.f(this.audiences, cVar.audiences) && Intrinsics.f(this.calorieInfo, cVar.calorieInfo) && Intrinsics.f(this.completed, cVar.completed) && Intrinsics.f(this.created, cVar.created) && Intrinsics.f(this.displaySpeed, cVar.displaySpeed) && Intrinsics.f(this.email, cVar.email) && Intrinsics.f(this.emailNone, cVar.emailNone) && Intrinsics.f(this.expirationDate, cVar.expirationDate) && Intrinsics.f(this.facebookConnected, cVar.facebookConnected) && Intrinsics.f(this.favorites, cVar.favorites) && Intrinsics.f(this.firstName, cVar.firstName) && Intrinsics.f(this.followers, cVar.followers) && Intrinsics.f(this.following, cVar.following) && Intrinsics.f(this.formattedLocation, cVar.formattedLocation) && Intrinsics.f(this.garminConnected, cVar.garminConnected) && Intrinsics.f(this.googleConnected, cVar.googleConnected) && Intrinsics.f(this.id, cVar.id) && Intrinsics.f(this.isPromoEligible, cVar.isPromoEligible) && Intrinsics.f(this.lastName, cVar.lastName) && Intrinsics.f(this.legacyAuthToken, cVar.legacyAuthToken) && Intrinsics.f(this.lists, cVar.lists) && Intrinsics.f(this.locale, cVar.locale) && Intrinsics.f(this.location, cVar.location) && Intrinsics.f(this.maps, cVar.maps) && Intrinsics.f(this.marketingLangPreference, cVar.marketingLangPreference) && Intrinsics.f(this.metric, cVar.metric) && Intrinsics.f(this.phone, cVar.phone) && Intrinsics.f(this.photos, cVar.photos) && Intrinsics.f(this.privacyPolicy, cVar.privacyPolicy) && Intrinsics.f(this.getPrivate, cVar.getPrivate) && Intrinsics.f(this.pro, cVar.pro) && Intrinsics.f(this.profilePhoto, cVar.profilePhoto) && Intrinsics.f(this.referralCode, cVar.referralCode) && Intrinsics.f(this.referralLink, cVar.referralLink) && Intrinsics.f(this.reputation, cVar.reputation) && Intrinsics.f(this.reviews, cVar.reviews) && Intrinsics.f(this.slug, cVar.slug) && Intrinsics.f(this.subscription, cVar.subscription) && Intrinsics.f(this.tracks, cVar.tracks) && Intrinsics.f(this.treesPlanted, cVar.treesPlanted) && Intrinsics.f(this.username, cVar.username);
            }

            public final int hashCode() {
                return ((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((this.aboutMe == null ? 0 : this.aboutMe.hashCode()) * 31) + (this.activities == null ? 0 : this.activities.hashCode())) * 31) + (this.admin == null ? 0 : this.admin.hashCode())) * 31) + (this.appleConnected == null ? 0 : this.appleConnected.hashCode())) * 31) + (this.audiences == null ? 0 : this.audiences.hashCode())) * 31) + (this.calorieInfo == null ? 0 : this.calorieInfo.hashCode())) * 31) + (this.completed == null ? 0 : this.completed.hashCode())) * 31) + (this.created == null ? 0 : this.created.hashCode())) * 31) + (this.displaySpeed == null ? 0 : this.displaySpeed.hashCode())) * 31) + (this.email == null ? 0 : this.email.hashCode())) * 31) + (this.emailNone == null ? 0 : this.emailNone.hashCode())) * 31) + (this.expirationDate == null ? 0 : this.expirationDate.hashCode())) * 31) + (this.facebookConnected == null ? 0 : this.facebookConnected.hashCode())) * 31) + (this.favorites == null ? 0 : this.favorites.hashCode())) * 31) + (this.firstName == null ? 0 : this.firstName.hashCode())) * 31) + (this.followers == null ? 0 : this.followers.hashCode())) * 31) + (this.following == null ? 0 : this.following.hashCode())) * 31) + (this.formattedLocation == null ? 0 : this.formattedLocation.hashCode())) * 31) + (this.garminConnected == null ? 0 : this.garminConnected.hashCode())) * 31) + (this.googleConnected == null ? 0 : this.googleConnected.hashCode())) * 31) + (this.id == null ? 0 : this.id.hashCode())) * 31) + (this.isPromoEligible == null ? 0 : this.isPromoEligible.hashCode())) * 31) + (this.lastName == null ? 0 : this.lastName.hashCode())) * 31) + (this.legacyAuthToken == null ? 0 : this.legacyAuthToken.hashCode())) * 31) + (this.lists == null ? 0 : this.lists.hashCode())) * 31) + (this.locale == null ? 0 : this.locale.hashCode())) * 31) + (this.location == null ? 0 : this.location.hashCode())) * 31) + (this.maps == null ? 0 : this.maps.hashCode())) * 31) + (this.marketingLangPreference == null ? 0 : this.marketingLangPreference.hashCode())) * 31) + (this.metric == null ? 0 : this.metric.hashCode())) * 31) + (this.phone == null ? 0 : this.phone.hashCode())) * 31) + (this.photos == null ? 0 : this.photos.hashCode())) * 31) + (this.privacyPolicy == null ? 0 : this.privacyPolicy.hashCode())) * 31) + (this.getPrivate == null ? 0 : this.getPrivate.hashCode())) * 31) + (this.pro == null ? 0 : this.pro.hashCode())) * 31) + (this.profilePhoto == null ? 0 : this.profilePhoto.hashCode())) * 31) + (this.referralCode == null ? 0 : this.referralCode.hashCode())) * 31) + (this.referralLink == null ? 0 : this.referralLink.hashCode())) * 31) + (this.reputation == null ? 0 : this.reputation.hashCode())) * 31) + (this.reviews == null ? 0 : this.reviews.hashCode())) * 31) + (this.slug == null ? 0 : this.slug.hashCode())) * 31) + (this.subscription == null ? 0 : this.subscription.hashCode())) * 31) + (this.tracks == null ? 0 : this.tracks.hashCode())) * 31) + (this.treesPlanted == null ? 0 : this.treesPlanted.hashCode())) * 31) + (this.username != null ? this.username.hashCode() : 0);
            }

            public final String toString() {
                Object obj = this.aboutMe;
                List<Object> list = this.activities;
                Boolean bool = this.admin;
                Boolean bool2 = this.appleConnected;
                List<String> list2 = this.audiences;
                a aVar = this.calorieInfo;
                Integer num = this.completed;
                String str = this.created;
                Boolean bool3 = this.displaySpeed;
                String str2 = this.email;
                Boolean bool4 = this.emailNone;
                String str3 = this.expirationDate;
                Boolean bool5 = this.facebookConnected;
                Integer num2 = this.favorites;
                String str4 = this.firstName;
                Integer num3 = this.followers;
                Integer num4 = this.following;
                String str5 = this.formattedLocation;
                Boolean bool6 = this.garminConnected;
                Boolean bool7 = this.googleConnected;
                Integer num5 = this.id;
                Boolean bool8 = this.isPromoEligible;
                String str6 = this.lastName;
                String str7 = this.legacyAuthToken;
                Integer num6 = this.lists;
                String str8 = this.locale;
                C0003b c0003b = this.location;
                Integer num7 = this.maps;
                String str9 = this.marketingLangPreference;
                Boolean bool9 = this.metric;
                Object obj2 = this.phone;
                Integer num8 = this.photos;
                C0004c c0004c = this.privacyPolicy;
                Object obj3 = this.getPrivate;
                Boolean bool10 = this.pro;
                Object obj4 = this.profilePhoto;
                String str10 = this.referralCode;
                String str11 = this.referralLink;
                Integer num9 = this.reputation;
                Integer num10 = this.reviews;
                String str12 = this.slug;
                d dVar = this.subscription;
                Integer num11 = this.tracks;
                Integer num12 = this.treesPlanted;
                String str13 = this.username;
                StringBuilder sb = new StringBuilder("User(aboutMe=");
                sb.append(obj);
                sb.append(", activities=");
                sb.append(list);
                sb.append(", admin=");
                coi.s(sb, bool, ", appleConnected=", bool2, ", audiences=");
                sb.append(list2);
                sb.append(", calorieInfo=");
                sb.append(aVar);
                sb.append(", completed=");
                h18.r(sb, num, ", created=", str, ", displaySpeed=");
                phd.m(sb, bool3, ", email=", str2, ", emailNone=");
                phd.m(sb, bool4, ", expirationDate=", str3, ", facebookConnected=");
                sb.append(bool5);
                sb.append(", favorites=");
                sb.append(num2);
                sb.append(", firstName=");
                h18.u(sb, str4, ", followers=", num3, ", following=");
                h18.r(sb, num4, ", formattedLocation=", str5, ", garminConnected=");
                coi.s(sb, bool6, ", googleConnected=", bool7, ", id=");
                sb.append(num5);
                sb.append(", isPromoEligible=");
                sb.append(bool8);
                sb.append(", lastName=");
                rr4.B(sb, str6, ", legacyAuthToken=", str7, ", lists=");
                h18.r(sb, num6, ", locale=", str8, ", location=");
                sb.append(c0003b);
                sb.append(", maps=");
                sb.append(num7);
                sb.append(", marketingLangPreference=");
                sb.append(str9);
                sb.append(", metric=");
                sb.append(bool9);
                sb.append(", phone=");
                sb.append(obj2);
                sb.append(", photos=");
                sb.append(num8);
                sb.append(", privacyPolicy=");
                sb.append(c0004c);
                sb.append(", getPrivate=");
                sb.append(obj3);
                sb.append(", pro=");
                sb.append(bool10);
                sb.append(", profilePhoto=");
                sb.append(obj4);
                sb.append(", referralCode=");
                rr4.B(sb, str10, ", referralLink=", str11, ", reputation=");
                sh5.x(sb, num9, ", reviews=", num10, ", slug=");
                sb.append(str12);
                sb.append(", subscription=");
                sb.append(dVar);
                sb.append(", tracks=");
                sh5.x(sb, num11, ", treesPlanted=", num12, ", username=");
                return u.p(sb, str13, ")");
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
        public final c getUser() {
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
            return Intrinsics.f(this.accessToken, bVar.accessToken) && Intrinsics.f(this.createdAt, bVar.createdAt) && Intrinsics.f(this.expiresIn, bVar.expiresIn) && Intrinsics.f(this.formAuthenticityToken, bVar.formAuthenticityToken) && Intrinsics.f(this.isCollabListInvite, bVar.isCollabListInvite) && Intrinsics.f(this.isReferralCompletion, bVar.isReferralCompletion) && Intrinsics.f(this.isSignUp, bVar.isSignUp) && Intrinsics.f(this.meta, bVar.meta) && Intrinsics.f(this.permissions, bVar.permissions) && Intrinsics.f(this.refreshToken, bVar.refreshToken) && Intrinsics.f(this.tokenType, bVar.tokenType) && Intrinsics.f(this.user, bVar.user) && Intrinsics.f(this.welcomeNotice, bVar.welcomeNotice);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final Boolean getIsSignUp() {
            return this.isSignUp;
        }

        public final int hashCode() {
            return ((((((((((((((((((((((((this.accessToken == null ? 0 : this.accessToken.hashCode()) * 31) + (this.createdAt == null ? 0 : this.createdAt.hashCode())) * 31) + (this.expiresIn == null ? 0 : this.expiresIn.hashCode())) * 31) + (this.formAuthenticityToken == null ? 0 : this.formAuthenticityToken.hashCode())) * 31) + (this.isCollabListInvite == null ? 0 : this.isCollabListInvite.hashCode())) * 31) + (this.isReferralCompletion == null ? 0 : this.isReferralCompletion.hashCode())) * 31) + (this.isSignUp == null ? 0 : this.isSignUp.hashCode())) * 31) + (this.meta == null ? 0 : this.meta.hashCode())) * 31) + (this.permissions == null ? 0 : this.permissions.hashCode())) * 31) + (this.refreshToken == null ? 0 : this.refreshToken.hashCode())) * 31) + (this.tokenType == null ? 0 : this.tokenType.hashCode())) * 31) + (this.user == null ? 0 : this.user.hashCode())) * 31) + (this.welcomeNotice != null ? this.welcomeNotice.hashCode() : 0);
        }

        public final String toString() {
            String str = this.accessToken;
            Long l = this.createdAt;
            Long l2 = this.expiresIn;
            String str2 = this.formAuthenticityToken;
            Boolean bool = this.isCollabListInvite;
            Boolean bool2 = this.isReferralCompletion;
            Boolean bool3 = this.isSignUp;
            a aVar = this.meta;
            C0002b c0002b = this.permissions;
            String str3 = this.refreshToken;
            String str4 = this.tokenType;
            c cVar = this.user;
            Object obj = this.welcomeNotice;
            StringBuilder sbH = hza.h("Response(accessToken=", str, ", createdAt=", l, ", expiresIn=");
            h18.s(sbH, l2, ", formAuthenticityToken=", str2, ", isCollabListInvite=");
            coi.s(sbH, bool, ", isReferralCompletion=", bool2, ", isSignUp=");
            sbH.append(bool3);
            sbH.append(", meta=");
            sbH.append(aVar);
            sbH.append(", permissions=");
            sbH.append(c0002b);
            sbH.append(", refreshToken=");
            sbH.append(str3);
            sbH.append(", tokenType=");
            sbH.append(str4);
            sbH.append(", user=");
            sbH.append(cVar);
            sbH.append(", welcomeNotice=");
            return cy3.n(sbH, ")", obj);
        }
    }

    @lro("/identity/oauth/token")
    @wkf({"Content-Type: application/json", "Accept: application/json"})
    Object e(@sf3 a aVar, Continuation<? super lbt<b>> continuation);
}
