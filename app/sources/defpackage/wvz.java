package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wvz {
    public final cpy a;
    public final cpy b;
    public final cpy c;
    public final f5w d;
    public final c5w e;

    public wvz(cpy cpyVar, cpy cpyVar2, cpy cpyVar3, e5w e5wVar, c5w c5wVar, int i) {
        e5wVar = (i & 8) != 0 ? null : e5wVar;
        c5wVar = (i & 16) != 0 ? null : c5wVar;
        this.a = cpyVar;
        this.b = cpyVar2;
        this.c = cpyVar3;
        this.d = e5wVar;
        this.e = c5wVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wvz)) {
            return false;
        }
        wvz wvzVar = (wvz) obj;
        return this.a.equals(wvzVar.a) && this.b.equals(wvzVar.b) && Intrinsics.f(this.c, wvzVar.c) && Intrinsics.f(this.d, wvzVar.d) && Intrinsics.f(this.e, wvzVar.e);
    }

    public final int hashCode() {
        int iB = rr4.b(this.b, this.a.hashCode() * 31, 31);
        cpy cpyVar = this.c;
        int iHashCode = (iB + (cpyVar == null ? 0 : cpyVar.hashCode())) * 31;
        f5w f5wVar = this.d;
        int iHashCode2 = (iHashCode + (f5wVar == null ? 0 : f5wVar.hashCode())) * 31;
        c5w c5wVar = this.e;
        return iHashCode2 + (c5wVar != null ? Integer.hashCode(c5wVar.a.a) : 0);
    }

    public final String toString() {
        return "TdpResolvedOfferParams(headline=" + this.a + ", ctaText=" + this.b + ", pricingSubtext=" + this.c + ", timeline=" + this.d + ", limitedTimeBadge=" + this.e + ")";
    }
}
