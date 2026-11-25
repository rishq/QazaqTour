package defpackage;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005¨\u0006\u0007"}, d2 = {"Lnjx;", "", "Lwq10;", "a", "Lwq10;", "()Lwq10;", "user", "infra-purchases-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class njx {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("user")
    private final wq10 user;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final wq10 getUser() {
        return this.user;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof njx) && Intrinsics.f(this.user, ((njx) obj).user);
    }

    public final int hashCode() {
        return this.user.hashCode();
    }

    public final String toString() {
        return "SubscriptionChangeResponse(user=" + this.user + ")";
    }
}
