package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class erw {
    private final Boolean followRequestsRequired;

    public erw(Boolean bool) {
        this.followRequestsRequired = bool;
    }

    public static /* synthetic */ erw copy$default(erw erwVar, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = erwVar.followRequestsRequired;
        }
        return erwVar.copy(bool);
    }

    public final Boolean component1() {
        return this.followRequestsRequired;
    }

    public final erw copy(Boolean bool) {
        return new erw(bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof erw) && Intrinsics.f(this.followRequestsRequired, ((erw) obj).followRequestsRequired);
    }

    public final Boolean getFollowRequestsRequired() {
        return this.followRequestsRequired;
    }

    public int hashCode() {
        Boolean bool = this.followRequestsRequired;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    public String toString() {
        return "SocialNetworkPolicy(followRequestsRequired=" + this.followRequestsRequired + ")";
    }
}
