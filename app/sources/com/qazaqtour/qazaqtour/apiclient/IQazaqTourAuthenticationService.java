package com.qazaqtour.qazaqtour.apiclient;

import com.qazaqtour.model.rpc.response.EmailAvailableResponse;
import com.qazaqtour.model.rpc.response.LoginResponse;
import com.qazaqtour.model.rpc.response.RegisterResponse;
import com.qazaqtour.model.rpc.response.ThirdPartyAuthResponse;
import com.appsflyer.AdRevenueScheme;
import com.google.gson.annotations.SerializedName;
import defpackage.cx7;
import defpackage.d6e;
import defpackage.fbu;
import defpackage.itr;
import defpackage.jg3;
import defpackage.lbt;
import defpackage.lro;
import defpackage.pbt;
import defpackage.phd;
import defpackage.qgn;
import defpackage.rr4;
import defpackage.sf3;
import defpackage.u;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001:\u0004\u001d\u001e\u001f J%\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tH§@¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00050\u00042\b\b\u0001\u0010\r\u001a\u00020\fH'¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0011H'¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0015H'¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\b\u0001\u0010\u0019\u001a\u00020\u0018H§@¢\u0006\u0004\b\u001b\u0010\u001cø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006!À\u0006\u0001"}, d2 = {"Lcom/qazaqtour/qazaqtour/apiclient/IQazaqTourAuthenticationService;", "", "Lcom/qazaqtour/qazaqtour/apiclient/IQazaqTourAuthenticationService$LoginRequest;", "loginRequest", "Lqgn;", "Llbt;", "Lcom/qazaqtour/model/rpc/response/LoginResponse;", "login", "(Lcom/qazaqtour/qazaqtour/apiclient/IQazaqTourAuthenticationService$LoginRequest;)Lqgn;", "Lpbt;", "logout", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/qazaqtour/qazaqtour/apiclient/IQazaqTourAuthenticationService$RegisterRequest;", "registerRequest", "Lcom/qazaqtour/model/rpc/response/RegisterResponse;", "register", "(Lcom/qazaqtour/qazaqtour/apiclient/IQazaqTourAuthenticationService$RegisterRequest;)Lqgn;", "Lcom/qazaqtour/qazaqtour/apiclient/IQazaqTourAuthenticationService$GoogleLoginRequest;", "Lcom/qazaqtour/model/rpc/response/ThirdPartyAuthResponse;", "loginWithGoogle", "(Lcom/qazaqtour/qazaqtour/apiclient/IQazaqTourAuthenticationService$GoogleLoginRequest;)Lqgn;", "Lcom/qazaqtour/qazaqtour/apiclient/IQazaqTourAuthenticationService$FacebookLoginRequest;", "loginWithFacebook", "(Lcom/qazaqtour/qazaqtour/apiclient/IQazaqTourAuthenticationService$FacebookLoginRequest;)Lqgn;", "", "email", "Lcom/qazaqtour/model/rpc/response/EmailAvailableResponse;", "checkEmailAvailability", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LoginRequest", "RegisterRequest", "GoogleLoginRequest", "FacebookLoginRequest", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface IQazaqTourAuthenticationService {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\u0010\u0010*\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u0010+\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u0010,\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0010\u0010-\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u001fJ\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0080\u0001\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u00102J\u0014\u00103\u001a\u00020\n2\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00105\u001a\u000206HÖ\u0081\u0004J\n\u00107\u001a\u00020\u0003HÖ\u0081\u0004R%\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R%\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R%\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001d\u0010\u001bR\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u0015\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010 \u001a\u0004\b!\u0010\u001fR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0012R'\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b($¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0012R'\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(&¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0012Ê\u0001\f\b9\u0012\b\b:\u0012\u0004\b\u0003\u0010\u0002¨\u00068"}, d2 = {"Lcom/qazaqtour/qazaqtour/apiclient/IQazaqTourAuthenticationService$FacebookLoginRequest;", "", "facebookId", "", "facebookToken", "facebookExpires", "latitude", "", "longitude", "subscribed", "", "metric", AdRevenueScheme.COUNTRY, "appsFlyerId", "billingCountry", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFacebookId", "()Ljava/lang/String;", "Lcom/google/gson/annotations/SerializedName;", "value", "facebook_id", "getFacebookToken", "facebook_token", "getFacebookExpires", "facebook_expires", "getLatitude", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getLongitude", "getSubscribed", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getMetric", "getCountry", "getAppsFlyerId", "appsflyer_id", "getBillingCountry", "storefront_country", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/qazaqtour/qazaqtour/apiclient/IQazaqTourAuthenticationService$FacebookLoginRequest;", "equals", "other", "hashCode", "", "toString", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class FacebookLoginRequest {
        public static final int $stable = 0;

        @SerializedName("appsflyer_id")
        private final String appsFlyerId;

        @SerializedName("storefront_country")
        private final String billingCountry;
        private final String country;

        @SerializedName("facebook_expires")
        private final String facebookExpires;

        @SerializedName("facebook_id")
        private final String facebookId;

        @SerializedName("facebook_token")
        private final String facebookToken;
        private final Double latitude;
        private final Double longitude;
        private final Boolean metric;
        private final Boolean subscribed;

        public FacebookLoginRequest(String str, String str2, String str3, Double d, Double d2, Boolean bool, Boolean bool2, String str4, String str5, String str6) {
            d6e.y(str, str2, str3);
            this.facebookId = str;
            this.facebookToken = str2;
            this.facebookExpires = str3;
            this.latitude = d;
            this.longitude = d2;
            this.subscribed = bool;
            this.metric = bool2;
            this.country = str4;
            this.appsFlyerId = str5;
            this.billingCountry = str6;
        }

        public static /* synthetic */ FacebookLoginRequest copy$default(FacebookLoginRequest facebookLoginRequest, String str, String str2, String str3, Double d, Double d2, Boolean bool, Boolean bool2, String str4, String str5, String str6, int i, Object obj) {
            if ((i & 1) != 0) {
                str = facebookLoginRequest.facebookId;
            }
            if ((i & 2) != 0) {
                str2 = facebookLoginRequest.facebookToken;
            }
            if ((i & 4) != 0) {
                str3 = facebookLoginRequest.facebookExpires;
            }
            if ((i & 8) != 0) {
                d = facebookLoginRequest.latitude;
            }
            if ((i & 16) != 0) {
                d2 = facebookLoginRequest.longitude;
            }
            if ((i & 32) != 0) {
                bool = facebookLoginRequest.subscribed;
            }
            if ((i & 64) != 0) {
                bool2 = facebookLoginRequest.metric;
            }
            if ((i & 128) != 0) {
                str4 = facebookLoginRequest.country;
            }
            if ((i & 256) != 0) {
                str5 = facebookLoginRequest.appsFlyerId;
            }
            if ((i & 512) != 0) {
                str6 = facebookLoginRequest.billingCountry;
            }
            String str7 = str5;
            String str8 = str6;
            Boolean bool3 = bool2;
            String str9 = str4;
            Double d3 = d2;
            Boolean bool4 = bool;
            return facebookLoginRequest.copy(str, str2, str3, d, d3, bool4, bool3, str9, str7, str8);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getFacebookId() {
            return this.facebookId;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getBillingCountry() {
            return this.billingCountry;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getFacebookToken() {
            return this.facebookToken;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getFacebookExpires() {
            return this.facebookExpires;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Double getLatitude() {
            return this.latitude;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Double getLongitude() {
            return this.longitude;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Boolean getSubscribed() {
            return this.subscribed;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final Boolean getMetric() {
            return this.metric;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getCountry() {
            return this.country;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getAppsFlyerId() {
            return this.appsFlyerId;
        }

        public final FacebookLoginRequest copy(String facebookId, String facebookToken, String facebookExpires, Double latitude, Double longitude, Boolean subscribed, Boolean metric, String country, String appsFlyerId, String billingCountry) {
            facebookId.getClass();
            facebookToken.getClass();
            facebookExpires.getClass();
            return new FacebookLoginRequest(facebookId, facebookToken, facebookExpires, latitude, longitude, subscribed, metric, country, appsFlyerId, billingCountry);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FacebookLoginRequest)) {
                return false;
            }
            FacebookLoginRequest facebookLoginRequest = (FacebookLoginRequest) other;
            return Intrinsics.f(this.facebookId, facebookLoginRequest.facebookId) && Intrinsics.f(this.facebookToken, facebookLoginRequest.facebookToken) && Intrinsics.f(this.facebookExpires, facebookLoginRequest.facebookExpires) && Intrinsics.f(this.latitude, facebookLoginRequest.latitude) && Intrinsics.f(this.longitude, facebookLoginRequest.longitude) && Intrinsics.f(this.subscribed, facebookLoginRequest.subscribed) && Intrinsics.f(this.metric, facebookLoginRequest.metric) && Intrinsics.f(this.country, facebookLoginRequest.country) && Intrinsics.f(this.appsFlyerId, facebookLoginRequest.appsFlyerId) && Intrinsics.f(this.billingCountry, facebookLoginRequest.billingCountry);
        }

        public final String getAppsFlyerId() {
            return this.appsFlyerId;
        }

        public final String getBillingCountry() {
            return this.billingCountry;
        }

        public final String getCountry() {
            return this.country;
        }

        public final String getFacebookExpires() {
            return this.facebookExpires;
        }

        public final String getFacebookId() {
            return this.facebookId;
        }

        public final String getFacebookToken() {
            return this.facebookToken;
        }

        public final Double getLatitude() {
            return this.latitude;
        }

        public final Double getLongitude() {
            return this.longitude;
        }

        public final Boolean getMetric() {
            return this.metric;
        }

        public final Boolean getSubscribed() {
            return this.subscribed;
        }

        public int hashCode() {
            int iA = fbu.a(fbu.a(this.facebookId.hashCode() * 31, 31, this.facebookToken), 31, this.facebookExpires);
            Double d = this.latitude;
            int iHashCode = (iA + (d == null ? 0 : d.hashCode())) * 31;
            Double d2 = this.longitude;
            int iHashCode2 = (iHashCode + (d2 == null ? 0 : d2.hashCode())) * 31;
            Boolean bool = this.subscribed;
            int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
            Boolean bool2 = this.metric;
            int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
            String str = this.country;
            return ((((iHashCode4 + (str == null ? 0 : str.hashCode())) * 31) + (this.appsFlyerId == null ? 0 : this.appsFlyerId.hashCode())) * 31) + (this.billingCountry != null ? this.billingCountry.hashCode() : 0);
        }

        public String toString() {
            String str = this.facebookId;
            String str2 = this.facebookToken;
            String str3 = this.facebookExpires;
            Double d = this.latitude;
            Double d2 = this.longitude;
            Boolean bool = this.subscribed;
            Boolean bool2 = this.metric;
            String str4 = this.country;
            String str5 = this.appsFlyerId;
            String str6 = this.billingCountry;
            StringBuilder sbW = rr4.w("FacebookLoginRequest(facebookId=", str, ", facebookToken=", str2, ", facebookExpires=");
            phd.o(sbW, str3, ", latitude=", d, ", longitude=");
            sbW.append(d2);
            sbW.append(", subscribed=");
            sbW.append(bool);
            sbW.append(", metric=");
            phd.m(sbW, bool2, ", country=", str4, ", appsFlyerId=");
            return rr4.r(sbW, str5, ", billingCountry=", str6, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003JA\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR'\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR'\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000bÊ\u0001\f\b!\u0012\b\b\"\u0012\u0004\b\u0003\u0010\u0002¨\u0006 "}, d2 = {"Lcom/qazaqtour/qazaqtour/apiclient/IQazaqTourAuthenticationService$LoginRequest;", "", "email", "", "password", AdRevenueScheme.COUNTRY, "appsFlyerId", "billingCountry", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEmail", "()Ljava/lang/String;", "getPassword", "getCountry", "getAppsFlyerId", "Lcom/google/gson/annotations/SerializedName;", "value", "appsflyer_id", "getBillingCountry", "storefront_country", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class LoginRequest {
        public static final int $stable = 0;

        @SerializedName("appsflyer_id")
        private final String appsFlyerId;

        @SerializedName("storefront_country")
        private final String billingCountry;
        private final String country;
        private final String email;
        private final String password;

        public LoginRequest(String str, String str2, String str3, String str4, String str5) {
            str.getClass();
            str2.getClass();
            this.email = str;
            this.password = str2;
            this.country = str3;
            this.appsFlyerId = str4;
            this.billingCountry = str5;
        }

        public static /* synthetic */ LoginRequest copy$default(LoginRequest loginRequest, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = loginRequest.email;
            }
            if ((i & 2) != 0) {
                str2 = loginRequest.password;
            }
            if ((i & 4) != 0) {
                str3 = loginRequest.country;
            }
            if ((i & 8) != 0) {
                str4 = loginRequest.appsFlyerId;
            }
            if ((i & 16) != 0) {
                str5 = loginRequest.billingCountry;
            }
            String str6 = str5;
            String str7 = str3;
            return loginRequest.copy(str, str2, str7, str4, str6);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getEmail() {
            return this.email;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPassword() {
            return this.password;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getCountry() {
            return this.country;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getAppsFlyerId() {
            return this.appsFlyerId;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getBillingCountry() {
            return this.billingCountry;
        }

        public final LoginRequest copy(String email, String password, String country, String appsFlyerId, String billingCountry) {
            email.getClass();
            password.getClass();
            return new LoginRequest(email, password, country, appsFlyerId, billingCountry);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LoginRequest)) {
                return false;
            }
            LoginRequest loginRequest = (LoginRequest) other;
            return Intrinsics.f(this.email, loginRequest.email) && Intrinsics.f(this.password, loginRequest.password) && Intrinsics.f(this.country, loginRequest.country) && Intrinsics.f(this.appsFlyerId, loginRequest.appsFlyerId) && Intrinsics.f(this.billingCountry, loginRequest.billingCountry);
        }

        public final String getAppsFlyerId() {
            return this.appsFlyerId;
        }

        public final String getBillingCountry() {
            return this.billingCountry;
        }

        public final String getCountry() {
            return this.country;
        }

        public final String getEmail() {
            return this.email;
        }

        public final String getPassword() {
            return this.password;
        }

        public int hashCode() {
            int iA = fbu.a(this.email.hashCode() * 31, 31, this.password);
            String str = this.country;
            return ((((iA + (str == null ? 0 : str.hashCode())) * 31) + (this.appsFlyerId == null ? 0 : this.appsFlyerId.hashCode())) * 31) + (this.billingCountry != null ? this.billingCountry.hashCode() : 0);
        }

        public String toString() {
            String str = this.email;
            String str2 = this.password;
            String str3 = this.country;
            String str4 = this.appsFlyerId;
            String str5 = this.billingCountry;
            StringBuilder sbW = rr4.w("LoginRequest(email=", str, ", password=", str2, ", country=");
            rr4.B(sbW, str3, ", appsFlyerId=", str4, ", billingCountry=");
            return u.p(sbW, str5, ")");
        }
    }

    @lro("emails/available")
    Object checkEmailAvailability(@itr("email") String str, Continuation<? super EmailAvailableResponse> continuation);

    @lro("login")
    qgn<lbt<LoginResponse>> login(@sf3 LoginRequest loginRequest);

    @lro("facebook/login")
    qgn<lbt<ThirdPartyAuthResponse>> loginWithFacebook(@sf3 FacebookLoginRequest loginRequest);

    @lro("google/login")
    qgn<lbt<ThirdPartyAuthResponse>> loginWithGoogle(@sf3 GoogleLoginRequest loginRequest);

    @cx7("login")
    Object logout(Continuation<? super pbt> continuation);

    @lro("register")
    qgn<lbt<RegisterResponse>> register(@sf3 RegisterRequest registerRequest);

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010&\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0016J\t\u0010'\u001a\u00020\bHÆ\u0003J\u0010\u0010(\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u001cJ\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jt\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010.J\u0014\u0010/\u001a\u00020\b2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00101\u001a\u000202HÖ\u0081\u0004J\n\u00103\u001a\u00020\u0003HÖ\u0081\u0004R%\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0015\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0011R'\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b( ¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0011R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0011R'\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(#¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0011Ê\u0001\f\b5\u0012\b\b6\u0012\u0004\b\u0003\u0010\u0002¨\u00064"}, d2 = {"Lcom/qazaqtour/qazaqtour/apiclient/IQazaqTourAuthenticationService$GoogleLoginRequest;", "", "googleToken", "", "latitude", "", "longitude", "subscribed", "", "metric", AdRevenueScheme.COUNTRY, "appsFlyerId", "packageName", "billingCountry", "<init>", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;ZLjava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getGoogleToken", "()Ljava/lang/String;", "Lcom/google/gson/annotations/SerializedName;", "value", "google_token", "getLatitude", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getLongitude", "getSubscribed", "()Z", "getMetric", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getCountry", "getAppsFlyerId", "appsflyer_id", "getPackageName", "getBillingCountry", "storefront_country", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;ZLjava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/qazaqtour/qazaqtour/apiclient/IQazaqTourAuthenticationService$GoogleLoginRequest;", "equals", "other", "hashCode", "", "toString", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class GoogleLoginRequest {
        public static final int $stable = 0;

        @SerializedName("appsflyer_id")
        private final String appsFlyerId;

        @SerializedName("storefront_country")
        private final String billingCountry;
        private final String country;

        @SerializedName("google_token")
        private final String googleToken;
        private final Double latitude;
        private final Double longitude;
        private final Boolean metric;
        private final String packageName;
        private final boolean subscribed;

        public /* synthetic */ GoogleLoginRequest(String str, Double d, Double d2, boolean z, Boolean bool, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, d, d2, z, bool, str2, str3, (i & 128) != 0 ? "com.qazaqtour.qazaqtour" : str4, str5);
        }

        public static /* synthetic */ GoogleLoginRequest copy$default(GoogleLoginRequest googleLoginRequest, String str, Double d, Double d2, boolean z, Boolean bool, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = googleLoginRequest.googleToken;
            }
            if ((i & 2) != 0) {
                d = googleLoginRequest.latitude;
            }
            if ((i & 4) != 0) {
                d2 = googleLoginRequest.longitude;
            }
            if ((i & 8) != 0) {
                z = googleLoginRequest.subscribed;
            }
            if ((i & 16) != 0) {
                bool = googleLoginRequest.metric;
            }
            if ((i & 32) != 0) {
                str2 = googleLoginRequest.country;
            }
            if ((i & 64) != 0) {
                str3 = googleLoginRequest.appsFlyerId;
            }
            if ((i & 128) != 0) {
                str4 = googleLoginRequest.packageName;
            }
            if ((i & 256) != 0) {
                str5 = googleLoginRequest.billingCountry;
            }
            String str6 = str4;
            String str7 = str5;
            String str8 = str2;
            String str9 = str3;
            Boolean bool2 = bool;
            Double d3 = d2;
            return googleLoginRequest.copy(str, d, d3, z, bool2, str8, str9, str6, str7);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getGoogleToken() {
            return this.googleToken;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Double getLatitude() {
            return this.latitude;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Double getLongitude() {
            return this.longitude;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getSubscribed() {
            return this.subscribed;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Boolean getMetric() {
            return this.metric;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getCountry() {
            return this.country;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getAppsFlyerId() {
            return this.appsFlyerId;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getBillingCountry() {
            return this.billingCountry;
        }

        public final GoogleLoginRequest copy(String googleToken, Double latitude, Double longitude, boolean subscribed, Boolean metric, String country, String appsFlyerId, String packageName, String billingCountry) {
            googleToken.getClass();
            packageName.getClass();
            return new GoogleLoginRequest(googleToken, latitude, longitude, subscribed, metric, country, appsFlyerId, packageName, billingCountry);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GoogleLoginRequest)) {
                return false;
            }
            GoogleLoginRequest googleLoginRequest = (GoogleLoginRequest) other;
            return Intrinsics.f(this.googleToken, googleLoginRequest.googleToken) && Intrinsics.f(this.latitude, googleLoginRequest.latitude) && Intrinsics.f(this.longitude, googleLoginRequest.longitude) && this.subscribed == googleLoginRequest.subscribed && Intrinsics.f(this.metric, googleLoginRequest.metric) && Intrinsics.f(this.country, googleLoginRequest.country) && Intrinsics.f(this.appsFlyerId, googleLoginRequest.appsFlyerId) && Intrinsics.f(this.packageName, googleLoginRequest.packageName) && Intrinsics.f(this.billingCountry, googleLoginRequest.billingCountry);
        }

        public final String getAppsFlyerId() {
            return this.appsFlyerId;
        }

        public final String getBillingCountry() {
            return this.billingCountry;
        }

        public final String getCountry() {
            return this.country;
        }

        public final String getGoogleToken() {
            return this.googleToken;
        }

        public final Double getLatitude() {
            return this.latitude;
        }

        public final Double getLongitude() {
            return this.longitude;
        }

        public final Boolean getMetric() {
            return this.metric;
        }

        public final String getPackageName() {
            return this.packageName;
        }

        public final boolean getSubscribed() {
            return this.subscribed;
        }

        public int hashCode() {
            int iHashCode = this.googleToken.hashCode() * 31;
            Double d = this.latitude;
            int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
            Double d2 = this.longitude;
            int iB = jg3.b((iHashCode2 + (d2 == null ? 0 : d2.hashCode())) * 31, 31, this.subscribed);
            Boolean bool = this.metric;
            int iHashCode3 = (iB + (bool == null ? 0 : bool.hashCode())) * 31;
            String str = this.country;
            return fbu.a((((iHashCode3 + (str == null ? 0 : str.hashCode())) * 31) + (this.appsFlyerId == null ? 0 : this.appsFlyerId.hashCode())) * 31, 31, this.packageName) + (this.billingCountry != null ? this.billingCountry.hashCode() : 0);
        }

        public String toString() {
            String str = this.googleToken;
            Double d = this.latitude;
            Double d2 = this.longitude;
            boolean z = this.subscribed;
            Boolean bool = this.metric;
            String str2 = this.country;
            String str3 = this.appsFlyerId;
            String str4 = this.packageName;
            String str5 = this.billingCountry;
            StringBuilder sb = new StringBuilder("GoogleLoginRequest(googleToken=");
            sb.append(str);
            sb.append(", latitude=");
            sb.append(d);
            sb.append(", longitude=");
            sb.append(d2);
            sb.append(", subscribed=");
            sb.append(z);
            sb.append(", metric=");
            phd.m(sb, bool, ", country=", str2, ", appsFlyerId=");
            rr4.B(sb, str3, ", packageName=", str4, ", billingCountry=");
            return u.p(sb, str5, ")");
        }

        public GoogleLoginRequest(String str, Double d, Double d2, boolean z, Boolean bool, String str2, String str3, String str4, String str5) {
            str.getClass();
            str4.getClass();
            this.googleToken = str;
            this.latitude = d;
            this.longitude = d2;
            this.subscribed = z;
            this.metric = bool;
            this.country = str2;
            this.appsFlyerId = str3;
            this.packageName = str4;
            this.billingCountry = str5;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001Bw\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\u0010\u0010/\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u00100\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u001dJ\t\u00101\u001a\u00020\u000bHÆ\u0003J\u0010\u00102\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010#J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0094\u0001\u00107\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u00108J\u0014\u00109\u001a\u00020\u000b2\b\u0010:\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010;\u001a\u00020<HÖ\u0081\u0004J\n\u0010=\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R%\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R%\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001dR\u0015\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001f\u0010\u001dR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0015\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0014R'\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b('¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0014R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0014R'\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(*¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0014Ê\u0001\f\b?\u0012\b\b@\u0012\u0004\b\u0003\u0010\u0002¨\u0006>"}, d2 = {"Lcom/qazaqtour/qazaqtour/apiclient/IQazaqTourAuthenticationService$RegisterRequest;", "", "email", "", "password", "firstName", "lastName", "latitude", "", "longitude", "subscribed", "", "metric", AdRevenueScheme.COUNTRY, "appsFlyerId", "userName", "billingCountry", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;ZLjava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEmail", "()Ljava/lang/String;", "getPassword", "getFirstName", "Lcom/google/gson/annotations/SerializedName;", "value", "first_name", "getLastName", "last_name", "getLatitude", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getLongitude", "getSubscribed", "()Z", "getMetric", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getCountry", "getAppsFlyerId", "appsflyer_id", "getUserName", "getBillingCountry", "storefront_country", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;ZLjava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/qazaqtour/qazaqtour/apiclient/IQazaqTourAuthenticationService$RegisterRequest;", "equals", "other", "hashCode", "", "toString", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class RegisterRequest {
        public static final int $stable = 0;

        @SerializedName("appsflyer_id")
        private final String appsFlyerId;

        @SerializedName("storefront_country")
        private final String billingCountry;
        private final String country;
        private final String email;

        @SerializedName("first_name")
        private final String firstName;

        @SerializedName("last_name")
        private final String lastName;
        private final Double latitude;
        private final Double longitude;
        private final Boolean metric;
        private final String password;
        private final boolean subscribed;
        private final String userName;

        public /* synthetic */ RegisterRequest(String str, String str2, String str3, String str4, Double d, Double d2, boolean z, Boolean bool, String str5, String str6, String str7, String str8, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, str4, d, d2, z, bool, str5, str6, (i & 1024) != 0 ? null : str7, str8);
        }

        public static /* synthetic */ RegisterRequest copy$default(RegisterRequest registerRequest, String str, String str2, String str3, String str4, Double d, Double d2, boolean z, Boolean bool, String str5, String str6, String str7, String str8, int i, Object obj) {
            if ((i & 1) != 0) {
                str = registerRequest.email;
            }
            if ((i & 2) != 0) {
                str2 = registerRequest.password;
            }
            if ((i & 4) != 0) {
                str3 = registerRequest.firstName;
            }
            if ((i & 8) != 0) {
                str4 = registerRequest.lastName;
            }
            if ((i & 16) != 0) {
                d = registerRequest.latitude;
            }
            if ((i & 32) != 0) {
                d2 = registerRequest.longitude;
            }
            if ((i & 64) != 0) {
                z = registerRequest.subscribed;
            }
            if ((i & 128) != 0) {
                bool = registerRequest.metric;
            }
            if ((i & 256) != 0) {
                str5 = registerRequest.country;
            }
            if ((i & 512) != 0) {
                str6 = registerRequest.appsFlyerId;
            }
            if ((i & 1024) != 0) {
                str7 = registerRequest.userName;
            }
            if ((i & 2048) != 0) {
                str8 = registerRequest.billingCountry;
            }
            String str9 = str7;
            String str10 = str8;
            String str11 = str5;
            String str12 = str6;
            boolean z2 = z;
            Boolean bool2 = bool;
            Double d3 = d;
            Double d4 = d2;
            return registerRequest.copy(str, str2, str3, str4, d3, d4, z2, bool2, str11, str12, str9, str10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getEmail() {
            return this.email;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getAppsFlyerId() {
            return this.appsFlyerId;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getUserName() {
            return this.userName;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getBillingCountry() {
            return this.billingCountry;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPassword() {
            return this.password;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getFirstName() {
            return this.firstName;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getLastName() {
            return this.lastName;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Double getLatitude() {
            return this.latitude;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Double getLongitude() {
            return this.longitude;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getSubscribed() {
            return this.subscribed;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final Boolean getMetric() {
            return this.metric;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getCountry() {
            return this.country;
        }

        public final RegisterRequest copy(String email, String password, String firstName, String lastName, Double latitude, Double longitude, boolean subscribed, Boolean metric, String country, String appsFlyerId, String userName, String billingCountry) {
            email.getClass();
            password.getClass();
            firstName.getClass();
            lastName.getClass();
            return new RegisterRequest(email, password, firstName, lastName, latitude, longitude, subscribed, metric, country, appsFlyerId, userName, billingCountry);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RegisterRequest)) {
                return false;
            }
            RegisterRequest registerRequest = (RegisterRequest) other;
            return Intrinsics.f(this.email, registerRequest.email) && Intrinsics.f(this.password, registerRequest.password) && Intrinsics.f(this.firstName, registerRequest.firstName) && Intrinsics.f(this.lastName, registerRequest.lastName) && Intrinsics.f(this.latitude, registerRequest.latitude) && Intrinsics.f(this.longitude, registerRequest.longitude) && this.subscribed == registerRequest.subscribed && Intrinsics.f(this.metric, registerRequest.metric) && Intrinsics.f(this.country, registerRequest.country) && Intrinsics.f(this.appsFlyerId, registerRequest.appsFlyerId) && Intrinsics.f(this.userName, registerRequest.userName) && Intrinsics.f(this.billingCountry, registerRequest.billingCountry);
        }

        public final String getAppsFlyerId() {
            return this.appsFlyerId;
        }

        public final String getBillingCountry() {
            return this.billingCountry;
        }

        public final String getCountry() {
            return this.country;
        }

        public final String getEmail() {
            return this.email;
        }

        public final String getFirstName() {
            return this.firstName;
        }

        public final String getLastName() {
            return this.lastName;
        }

        public final Double getLatitude() {
            return this.latitude;
        }

        public final Double getLongitude() {
            return this.longitude;
        }

        public final Boolean getMetric() {
            return this.metric;
        }

        public final String getPassword() {
            return this.password;
        }

        public final boolean getSubscribed() {
            return this.subscribed;
        }

        public final String getUserName() {
            return this.userName;
        }

        public int hashCode() {
            int iA = fbu.a(fbu.a(fbu.a(this.email.hashCode() * 31, 31, this.password), 31, this.firstName), 31, this.lastName);
            Double d = this.latitude;
            int iHashCode = (iA + (d == null ? 0 : d.hashCode())) * 31;
            Double d2 = this.longitude;
            int iB = jg3.b((iHashCode + (d2 == null ? 0 : d2.hashCode())) * 31, 31, this.subscribed);
            Boolean bool = this.metric;
            int iHashCode2 = (iB + (bool == null ? 0 : bool.hashCode())) * 31;
            String str = this.country;
            int iHashCode3 = (((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + (this.appsFlyerId == null ? 0 : this.appsFlyerId.hashCode())) * 31;
            String str2 = this.userName;
            return ((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.billingCountry != null ? this.billingCountry.hashCode() : 0);
        }

        public String toString() {
            String str = this.email;
            String str2 = this.password;
            String str3 = this.firstName;
            String str4 = this.lastName;
            Double d = this.latitude;
            Double d2 = this.longitude;
            boolean z = this.subscribed;
            Boolean bool = this.metric;
            String str5 = this.country;
            String str6 = this.appsFlyerId;
            String str7 = this.userName;
            String str8 = this.billingCountry;
            StringBuilder sbW = rr4.w("RegisterRequest(email=", str, ", password=", str2, ", firstName=");
            rr4.B(sbW, str3, ", lastName=", str4, ", latitude=");
            phd.n(sbW, d, ", longitude=", d2, ", subscribed=");
            sbW.append(z);
            sbW.append(", metric=");
            sbW.append(bool);
            sbW.append(", country=");
            rr4.B(sbW, str5, ", appsFlyerId=", str6, ", userName=");
            return rr4.r(sbW, str7, ", billingCountry=", str8, ")");
        }

        public RegisterRequest(String str, String str2, String str3, String str4, Double d, Double d2, boolean z, Boolean bool, String str5, String str6, String str7, String str8) {
            d6e.z(str, str2, str3, str4);
            this.email = str;
            this.password = str2;
            this.firstName = str3;
            this.lastName = str4;
            this.latitude = d;
            this.longitude = d2;
            this.subscribed = z;
            this.metric = bool;
            this.country = str5;
            this.appsFlyerId = str6;
            this.userName = str7;
            this.billingCountry = str8;
        }
    }
}
