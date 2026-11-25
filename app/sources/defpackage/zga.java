package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.appsflyer.AdRevenueScheme;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\u0007J \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lzga;", "", "Lzga$a;", "request", "Llbt;", DateTokenConverter.CONVERTER_KEY, "(Lzga$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "infra-network-service-oauth"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface zga {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u001e\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0004\u001a\u0004\b\u0015\u0010\u0006R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0004\u001a\u0004\b\u0018\u0010\u0006R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0004\u001a\u0004\b\u001b\u0010\u0006R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0004\u001a\u0004\b\u001e\u0010\u0006¨\u0006 "}, d2 = {"Lzga$a;", "", "", "a", "Ljava/lang/String;", "getAppsflyerId", "()Ljava/lang/String;", "appsflyerId", "b", "getClientId", "clientId", "c", "getCode", "code", DateTokenConverter.CONVERTER_KEY, "getCodeVerifier", "codeVerifier", "e", "getCountry", AdRevenueScheme.COUNTRY, "f", "getGrantType", "grantType", "g", "getLatitude", "latitude", "h", "getLongitude", "longitude", IntegerTokenConverter.CONVERTER_KEY, "getRedirectUri", "redirectUri", "infra-network-service-oauth"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("appsflyer_id")
        private final String appsflyerId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("client_id")
        private final String clientId;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @SerializedName("code")
        private final String code;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @SerializedName("code_verifier")
        private final String codeVerifier;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @SerializedName(AdRevenueScheme.COUNTRY)
        private final String country;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @SerializedName("grant_type")
        private final String grantType;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        @SerializedName("latitude")
        private final String latitude;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        @SerializedName("longitude")
        private final String longitude;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        @SerializedName("redirect_uri")
        private final String redirectUri;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.f(this.appsflyerId, aVar.appsflyerId) && Intrinsics.f(this.clientId, aVar.clientId) && Intrinsics.f(this.code, aVar.code) && Intrinsics.f(this.codeVerifier, aVar.codeVerifier) && Intrinsics.f(this.country, aVar.country) && Intrinsics.f(this.grantType, aVar.grantType) && Intrinsics.f(this.latitude, aVar.latitude) && Intrinsics.f(this.longitude, aVar.longitude) && Intrinsics.f(this.redirectUri, aVar.redirectUri);
        }

        public final int hashCode() {
            return ((((((((((((((((this.appsflyerId == null ? 0 : this.appsflyerId.hashCode()) * 31) + (this.clientId == null ? 0 : this.clientId.hashCode())) * 31) + (this.code == null ? 0 : this.code.hashCode())) * 31) + (this.codeVerifier == null ? 0 : this.codeVerifier.hashCode())) * 31) + (this.country == null ? 0 : this.country.hashCode())) * 31) + (this.grantType == null ? 0 : this.grantType.hashCode())) * 31) + (this.latitude == null ? 0 : this.latitude.hashCode())) * 31) + (this.longitude == null ? 0 : this.longitude.hashCode())) * 31) + (this.redirectUri != null ? this.redirectUri.hashCode() : 0);
        }

        public final String toString() {
            String str = this.appsflyerId;
            String str2 = this.clientId;
            String str3 = this.code;
            String str4 = this.codeVerifier;
            String str5 = this.country;
            String str6 = this.grantType;
            String str7 = this.latitude;
            String str8 = this.longitude;
            String str9 = this.redirectUri;
            StringBuilder sbW = rr4.w("Request(appsflyerId=", str, ", clientId=", str2, ", code=");
            rr4.B(sbW, str3, ", codeVerifier=", str4, ", country=");
            rr4.B(sbW, str5, ", grantType=", str6, ", latitude=");
            rr4.B(sbW, str7, ", longitude=", str8, ", redirectUri=");
            return u.p(sbW, str9, ")");
        }
    }

    @lro("/identity/oauth/token")
    @wkf({"Content-Type: application/json", "Accept: application/json"})
    Object d(@sf3 a aVar, Continuation<? super lbt<Object>> continuation);
}
