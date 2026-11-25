package defpackage;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0080\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006¨\u0006\u000b"}, d2 = {"Lmjx;", "", "", "a", "Ljava/lang/String;", "getPackageName", "()Ljava/lang/String;", "packageName", "b", "getPurchaseToken", "purchaseToken", "infra-purchases-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class mjx {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("packageName")
    private final String packageName;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("purchaseToken")
    private final String purchaseToken;

    public mjx(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.packageName = str;
        this.purchaseToken = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mjx)) {
            return false;
        }
        mjx mjxVar = (mjx) obj;
        return Intrinsics.f(this.packageName, mjxVar.packageName) && Intrinsics.f(this.purchaseToken, mjxVar.purchaseToken);
    }

    public final int hashCode() {
        return this.purchaseToken.hashCode() + (this.packageName.hashCode() * 31);
    }

    public final String toString() {
        return u.k("SubscriptionChangeRequest(packageName=", this.packageName, ", purchaseToken=", this.purchaseToken, ")");
    }
}
