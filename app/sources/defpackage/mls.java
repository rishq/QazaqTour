package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mls implements p73 {
    public final boolean b;
    public final int c;
    public final int d;

    public mls(boolean z, int i, int i2) {
        this.b = z;
        this.c = i;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mls)) {
            return false;
        }
        mls mlsVar = (mls) obj;
        return this.b == mlsVar.b && this.c == mlsVar.c && this.d == mlsVar.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + d6e.a(this.c, Boolean.hashCode(this.b) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReferralBannerViewState(visible=");
        sb.append(this.b);
        sb.append(", bannerLayout=");
        sb.append(this.c);
        sb.append(", shimmerLayout=");
        return d6e.q(sb, ")", this.d);
    }
}
