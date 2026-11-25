package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a46 extends g46 {
    public final long b;
    public final boolean c;

    public a46(long j, boolean z) {
        this.b = j;
        this.c = z;
    }

    @Override // defpackage.g46
    public final x16 a() {
        return this.c ? x16.FirstPartyFollowers : x16.ThirdPartyFollowers;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a46)) {
            return false;
        }
        a46 a46Var = (a46) obj;
        return this.b == a46Var.b && this.c == a46Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + (Long.hashCode(this.b) * 31);
    }

    public final String toString() {
        StringBuilder sbV = rr4.v("FollowersListConfig(userRemoteId=", this.b, ", isFirstParty=", this.c);
        sbV.append(")");
        return sbV.toString();
    }
}
