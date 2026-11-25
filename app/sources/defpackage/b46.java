package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b46 extends g46 {
    public final long b;
    public final boolean c;

    public b46(long j, boolean z) {
        this.b = j;
        this.c = z;
    }

    @Override // defpackage.g46
    public final x16 a() {
        return this.c ? x16.FirstPartyFollowing : x16.ThirdPartyFollowing;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b46)) {
            return false;
        }
        b46 b46Var = (b46) obj;
        return this.b == b46Var.b && this.c == b46Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + (Long.hashCode(this.b) * 31);
    }

    public final String toString() {
        StringBuilder sbV = rr4.v("FollowingListConfig(userRemoteId=", this.b, ", isFirstParty=", this.c);
        sbV.append(")");
        return sbV.toString();
    }
}
