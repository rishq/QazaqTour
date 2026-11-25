package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vzz {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;

    public vzz(boolean z, boolean z2, int i) {
        boolean z3 = (i & 4) == 0;
        boolean z4 = (i & 8) == 0;
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vzz)) {
            return false;
        }
        vzz vzzVar = (vzz) obj;
        return this.a == vzzVar.a && this.b == vzzVar.b && this.c == vzzVar.c && this.d == vzzVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + jg3.b(jg3.b(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        return rr4.m(", gateSearchResults=", ")", phd.e("TrailDetailsReviewsSectionStyle(showAiSummary=", this.a, ", showSearchAndFilter=", this.b, ", showPremiumInsightTag="), this.c, this.d);
    }
}
