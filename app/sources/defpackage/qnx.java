package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0080\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006¨\u0006\u0014"}, d2 = {"Lqnx;", "", "", "a", "Ljava/lang/String;", "getPackageName", "()Ljava/lang/String;", "packageName", "b", "getPurchaseToken", "purchaseToken", "c", "getAppFlyerId", "appFlyerId", DateTokenConverter.CONVERTER_KEY, "getCampaignId", "campaignId", "e", "getUpsellTrigger", "upsellTrigger", "infra-purchases-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class qnx {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("packageName")
    private final String packageName;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("purchaseToken")
    private final String purchaseToken;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @SerializedName("appsflyerId")
    private final String appFlyerId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @SerializedName("campaignId")
    private final String campaignId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @SerializedName("upsellTrigger")
    private final String upsellTrigger;

    public qnx(String str, String str2, String str3, String str4, String str5) {
        str.getClass();
        str2.getClass();
        this.packageName = str;
        this.purchaseToken = str2;
        this.appFlyerId = str3;
        this.campaignId = str4;
        this.upsellTrigger = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qnx)) {
            return false;
        }
        qnx qnxVar = (qnx) obj;
        return Intrinsics.f(this.packageName, qnxVar.packageName) && Intrinsics.f(this.purchaseToken, qnxVar.purchaseToken) && Intrinsics.f(this.appFlyerId, qnxVar.appFlyerId) && Intrinsics.f(this.campaignId, qnxVar.campaignId) && Intrinsics.f(this.upsellTrigger, qnxVar.upsellTrigger);
    }

    public final int hashCode() {
        return ((((fbu.a(this.packageName.hashCode() * 31, 31, this.purchaseToken) + (this.appFlyerId == null ? 0 : this.appFlyerId.hashCode())) * 31) + (this.campaignId == null ? 0 : this.campaignId.hashCode())) * 31) + (this.upsellTrigger != null ? this.upsellTrigger.hashCode() : 0);
    }

    public final String toString() {
        String str = this.packageName;
        String str2 = this.purchaseToken;
        String str3 = this.appFlyerId;
        String str4 = this.campaignId;
        String str5 = this.upsellTrigger;
        StringBuilder sbW = rr4.w("SubscriptionUpgradeRequest(packageName=", str, ", purchaseToken=", str2, ", appFlyerId=");
        rr4.B(sbW, str3, ", campaignId=", str4, ", upsellTrigger=");
        return u.p(sbW, str5, ")");
    }
}
