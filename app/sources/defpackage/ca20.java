package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ca20 {
    public String A;
    public boolean B;
    public boolean C;
    public String D;
    public String E;
    public int F;
    public String G;
    public String H;
    public long a;
    public long b;
    public String c;
    public String d;
    public String e;
    public boolean f;
    public boolean g;
    public String h;
    public String i;
    public String j;
    public boolean k;
    public boolean l;
    public Long m;
    public String n;
    public int o;
    public int p;
    public int q;
    public Integer r;
    public Integer s;
    public int t;
    public int u;
    public int v;
    public int w;
    public long x;
    public boolean y;
    public boolean z;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && (obj instanceof ca20) && this.b == ((ca20) obj).b;
    }

    public final int hashCode() {
        long j = this.b;
        return 31 + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UserDb [_id=");
        sb.append(this.a);
        sb.append(", remoteId=");
        sb.append(this.b);
        sb.append(", createdAt=null, updatedAt=null, username=");
        sb.append(this.c);
        sb.append(", firstName=");
        sb.append(this.d);
        sb.append(", lastName=");
        sb.append(this.e);
        sb.append(", reputationScore=");
        sb.append(this.o);
        sb.append(", reviewCount=");
        sb.append(this.p);
        sb.append(", completedCount=");
        sb.append(this.q);
        sb.append(", followerCount=");
        sb.append(this.r);
        sb.append(", followingCount=");
        sb.append(this.s);
        sb.append(", trackCount=");
        sb.append(this.t);
        sb.append(", mapCount=");
        sb.append(this.u);
        sb.append(", listCount=");
        sb.append(this.v);
        sb.append(", photoCount=");
        sb.append(this.w);
        sb.append(", pro=");
        sb.append(this.f);
        sb.append(", locationLocalId=");
        sb.append(this.x);
        sb.append(", referralLink=");
        sb.append(this.E);
        sb.append(", treesPlanted=");
        sb.append(this.F);
        sb.append(", isPromoEligible=");
        sb.append(this.g);
        sb.append(", featureAudiences=");
        sb.append(this.G);
        sb.append(", referralCode=");
        sb.append(this.H);
        sb.append(", subscriptionTier=");
        sb.append(this.h);
        sb.append(", featureEntitlements=");
        sb.append(this.i);
        sb.append(", serverFeaturePreviews=");
        sb.append(this.j);
        sb.append(", canPurchaseNewSubscription=");
        sb.append(this.k);
        sb.append(", isPlusToPeakDiscountEligible=");
        sb.append(this.l);
        sb.append(", reiMemberId=");
        sb.append(this.m);
        sb.append(", hasPhoneNumber=");
        String str = this.n;
        return u.m("]", sb, (str == null || str.isEmpty()) ? false : true);
    }
}
