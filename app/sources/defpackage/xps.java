package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.google.gson.annotations.SerializedName;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\b\u0080\b\u0018\u00002\u00020\u0001:\u0001\u0003R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001a\u0010\f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\u000b\u0010\u0006R\u001a\u0010\u0012\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0018\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001a\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R\u001a\u0010\u001d\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0004\u001a\u0004\b\u001c\u0010\u0006R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006R\u001c\u0010!\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010'\u001a\u0004\u0018\u00010\"8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001c\u0010)\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b(\u0010\u0004\u001a\u0004\b\u0014\u0010\u0006¨\u0006*"}, d2 = {"Lxps;", "", "", "a", "Ljava/lang/String;", "getOrderId", "()Ljava/lang/String;", "orderId", "b", "c", "packageName", "getProductId", "productId", "", DateTokenConverter.CONVERTER_KEY, "J", "getPurchaseTime", "()J", "purchaseTime", "", "e", "I", "getPurchaseState", "()I", "purchaseState", "f", "purchaseToken", "g", "getDataSignature", "dataSignature", "h", "appFlyerId", IntegerTokenConverter.CONVERTER_KEY, "campaignId", "Lxps$a;", "j", "Lxps$a;", "getClientMetadata", "()Lxps$a;", "clientMetadata", "k", "upsellTrigger", "infra-purchases-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class xps {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("order_id")
    private final String orderId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("package_name")
    private final String packageName;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @SerializedName("product_id")
    private final String productId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @SerializedName("purchase_time")
    private final long purchaseTime;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @SerializedName("purchase_state")
    private final int purchaseState;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @SerializedName("purchase_token")
    private final String purchaseToken;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @SerializedName("data_signature")
    private final String dataSignature;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @SerializedName("appsflyer_id")
    private final String appFlyerId;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @SerializedName("campaign_id")
    private final String campaignId;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @SerializedName("client_metadata")
    private final a clientMetadata;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @SerializedName("upsell_trigger")
    private final String upsellTrigger;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\r\u001a\u0004\b\u0015\u0010\u000fR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0004\u001a\u0004\b\u0018\u0010\u0006R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0004\u001a\u0004\b\u001b\u0010\u0006¨\u0006\u001d"}, d2 = {"Lxps$a;", "", "", "a", "Ljava/lang/String;", "getDeviceLocale", "()Ljava/lang/String;", "deviceLocale", "b", "getTrialPeriod", "trialPeriod", "", "c", "Ljava/lang/Long;", "getIntroductoryPriceMicros", "()Ljava/lang/Long;", "introductoryPriceMicros", DateTokenConverter.CONVERTER_KEY, "getIntroductoryPricePeriod", "introductoryPricePeriod", "e", "getPriceAmountMicros", "priceAmountMicros", "f", "getSubscriptionPeriod", "subscriptionPeriod", "g", "getPriceCurrencyCode", "priceCurrencyCode", "infra-purchases-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("device_locale")
        private final String deviceLocale;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("trial_period")
        private final String trialPeriod;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @SerializedName("introductory_price_micros")
        private final Long introductoryPriceMicros;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @SerializedName("introductory_price_period")
        private final String introductoryPricePeriod;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @SerializedName("price_amount_micros")
        private final Long priceAmountMicros;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @SerializedName("subscription_period")
        private final String subscriptionPeriod;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        @SerializedName("price_currency_code")
        private final String priceCurrencyCode;

        public a(lps lpsVar, Locale locale) {
            String string = locale.toString();
            string.getClass();
            String str = lpsVar != null ? lpsVar.a : null;
            Long l = lpsVar != null ? lpsVar.b : null;
            String str2 = lpsVar != null ? lpsVar.c : null;
            Long lValueOf = lpsVar != null ? Long.valueOf(lpsVar.d) : null;
            String str3 = lpsVar != null ? lpsVar.e : null;
            String str4 = lpsVar != null ? lpsVar.f : null;
            this.deviceLocale = string;
            this.trialPeriod = str;
            this.introductoryPriceMicros = l;
            this.introductoryPricePeriod = str2;
            this.priceAmountMicros = lValueOf;
            this.subscriptionPeriod = str3;
            this.priceCurrencyCode = str4;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.f(this.deviceLocale, aVar.deviceLocale) && Intrinsics.f(this.trialPeriod, aVar.trialPeriod) && Intrinsics.f(this.introductoryPriceMicros, aVar.introductoryPriceMicros) && Intrinsics.f(this.introductoryPricePeriod, aVar.introductoryPricePeriod) && Intrinsics.f(this.priceAmountMicros, aVar.priceAmountMicros) && Intrinsics.f(this.subscriptionPeriod, aVar.subscriptionPeriod) && Intrinsics.f(this.priceCurrencyCode, aVar.priceCurrencyCode);
        }

        public final int hashCode() {
            return (((((((((((this.deviceLocale.hashCode() * 31) + (this.trialPeriod == null ? 0 : this.trialPeriod.hashCode())) * 31) + (this.introductoryPriceMicros == null ? 0 : this.introductoryPriceMicros.hashCode())) * 31) + (this.introductoryPricePeriod == null ? 0 : this.introductoryPricePeriod.hashCode())) * 31) + (this.priceAmountMicros == null ? 0 : this.priceAmountMicros.hashCode())) * 31) + (this.subscriptionPeriod == null ? 0 : this.subscriptionPeriod.hashCode())) * 31) + (this.priceCurrencyCode != null ? this.priceCurrencyCode.hashCode() : 0);
        }

        public final String toString() {
            String str = this.deviceLocale;
            String str2 = this.trialPeriod;
            Long l = this.introductoryPriceMicros;
            String str3 = this.introductoryPricePeriod;
            Long l2 = this.priceAmountMicros;
            String str4 = this.subscriptionPeriod;
            String str5 = this.priceCurrencyCode;
            StringBuilder sbW = rr4.w("ClientMetadata(deviceLocale=", str, ", trialPeriod=", str2, ", introductoryPriceMicros=");
            h18.s(sbW, l, ", introductoryPricePeriod=", str3, ", priceAmountMicros=");
            h18.s(sbW, l2, ", subscriptionPeriod=", str4, ", priceCurrencyCode=");
            return u.p(sbW, str5, ")");
        }
    }

    public xps(String str, String str2, String str3, long j, String str4, String str5, String str6, String str7, a aVar, String str8) {
        d6e.z(str2, str3, str4, str5);
        this.orderId = str;
        this.packageName = str2;
        this.productId = str3;
        this.purchaseTime = j;
        this.purchaseState = 0;
        this.purchaseToken = str4;
        this.dataSignature = str5;
        this.appFlyerId = str6;
        this.campaignId = str7;
        this.clientMetadata = aVar;
        this.upsellTrigger = str8;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAppFlyerId() {
        return this.appFlyerId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getCampaignId() {
        return this.campaignId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getPurchaseToken() {
        return this.purchaseToken;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getUpsellTrigger() {
        return this.upsellTrigger;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xps)) {
            return false;
        }
        xps xpsVar = (xps) obj;
        return Intrinsics.f(this.orderId, xpsVar.orderId) && Intrinsics.f(this.packageName, xpsVar.packageName) && Intrinsics.f(this.productId, xpsVar.productId) && this.purchaseTime == xpsVar.purchaseTime && this.purchaseState == xpsVar.purchaseState && Intrinsics.f(this.purchaseToken, xpsVar.purchaseToken) && Intrinsics.f(this.dataSignature, xpsVar.dataSignature) && Intrinsics.f(this.appFlyerId, xpsVar.appFlyerId) && Intrinsics.f(this.campaignId, xpsVar.campaignId) && Intrinsics.f(this.clientMetadata, xpsVar.clientMetadata) && Intrinsics.f(this.upsellTrigger, xpsVar.upsellTrigger);
    }

    public final int hashCode() {
        return ((((((fbu.a(fbu.a(d6e.a(this.purchaseState, u.b(fbu.a(fbu.a(this.orderId.hashCode() * 31, 31, this.packageName), 31, this.productId), 31, this.purchaseTime), 31), 31, this.purchaseToken), 31, this.dataSignature) + (this.appFlyerId == null ? 0 : this.appFlyerId.hashCode())) * 31) + (this.campaignId == null ? 0 : this.campaignId.hashCode())) * 31) + (this.clientMetadata == null ? 0 : this.clientMetadata.hashCode())) * 31) + (this.upsellTrigger != null ? this.upsellTrigger.hashCode() : 0);
    }

    public final String toString() {
        String str = this.orderId;
        String str2 = this.packageName;
        String str3 = this.productId;
        long j = this.purchaseTime;
        int i = this.purchaseState;
        String str4 = this.purchaseToken;
        String str5 = this.dataSignature;
        String str6 = this.appFlyerId;
        String str7 = this.campaignId;
        a aVar = this.clientMetadata;
        String str8 = this.upsellTrigger;
        StringBuilder sbW = rr4.w("RegisterPurchaseRequest(orderId=", str, ", packageName=", str2, ", productId=");
        sh5.t(j, str3, ", purchaseTime=", sbW);
        sbW.append(", purchaseState=");
        sbW.append(i);
        sbW.append(", purchaseToken=");
        sbW.append(str4);
        rr4.B(sbW, ", dataSignature=", str5, ", appFlyerId=", str6);
        sbW.append(", campaignId=");
        sbW.append(str7);
        sbW.append(", clientMetadata=");
        sbW.append(aVar);
        return u.q(sbW, ", upsellTrigger=", str8, ")");
    }
}
