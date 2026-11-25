package defpackage;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001a\u0010\b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\u0007\u0010\u0005R\u001a\u0010\r\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f¨\u0006\u000e"}, d2 = {"Ldde;", "", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "consumerKey", "b", "consumerSecret", "", "c", "Z", "()Z", "usesTokenSecret", "infra-garmin-connect-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class dde {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("consumerKey")
    private final String consumerKey;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("consumerSecret")
    private final String consumerSecret;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @SerializedName("usesTokenSecret")
    private final boolean usesTokenSecret;

    public dde(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.consumerKey = str;
        this.consumerSecret = str2;
        this.usesTokenSecret = false;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getConsumerKey() {
        return this.consumerKey;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getConsumerSecret() {
        return this.consumerSecret;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getUsesTokenSecret() {
        return this.usesTokenSecret;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dde)) {
            return false;
        }
        dde ddeVar = (dde) obj;
        return Intrinsics.f(this.consumerKey, ddeVar.consumerKey) && Intrinsics.f(this.consumerSecret, ddeVar.consumerSecret) && this.usesTokenSecret == ddeVar.usesTokenSecret;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.usesTokenSecret) + fbu.a(this.consumerKey.hashCode() * 31, 31, this.consumerSecret);
    }

    public final String toString() {
        String str = this.consumerKey;
        String str2 = this.consumerSecret;
        return u.m(")", rr4.w("GarminConnectConfiguration(consumerKey=", str, ", consumerSecret=", str2, ", usesTokenSecret="), this.usesTokenSecret);
    }
}
