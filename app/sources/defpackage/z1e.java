package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class z1e {
    public final long a;
    public final nfa.a b;
    public final mfa.a c;
    public final pfa.a d;
    public final pfa.a e;
    public final pfa.a f;
    public final ofa.a g;
    public final ofa.a h;

    public z1e(long j, nfa.a aVar, mfa.a aVar2, pfa.a aVar3, pfa.a aVar4, pfa.a aVar5, ofa.a aVar6, ofa.a aVar7) {
        aVar.getClass();
        aVar6.getClass();
        aVar7.getClass();
        this.a = j;
        this.b = aVar;
        this.c = aVar2;
        this.d = aVar3;
        this.e = aVar4;
        this.f = aVar5;
        this.g = aVar6;
        this.h = aVar7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z1e)) {
            return false;
        }
        z1e z1eVar = (z1e) obj;
        return this.a == z1eVar.a && Intrinsics.f(this.b, z1eVar.b) && Intrinsics.f(this.c, z1eVar.c) && Intrinsics.f(this.d, z1eVar.d) && Intrinsics.f(this.e, z1eVar.e) && Intrinsics.f(this.f, z1eVar.f) && Intrinsics.f(this.g, z1eVar.g) && Intrinsics.f(this.h, z1eVar.h);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31;
        mfa.a aVar = this.c;
        int iHashCode2 = (iHashCode + (aVar == null ? 0 : aVar.hashCode())) * 31;
        pfa.a aVar2 = this.d;
        int iHashCode3 = (iHashCode2 + (aVar2 == null ? 0 : aVar2.hashCode())) * 31;
        pfa.a aVar3 = this.e;
        int iHashCode4 = (iHashCode3 + (aVar3 == null ? 0 : aVar3.hashCode())) * 31;
        pfa.a aVar4 = this.f;
        return this.h.hashCode() + ((this.g.hashCode() + ((iHashCode4 + (aVar4 != null ? aVar4.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        return "FullParkNetworkMetadata(parkCanonicalId=" + this.a + ", parkPage=" + this.b + ", parkAlertsPage=" + this.c + ", parkAccessibilityPage=" + this.d + ", parkHoursPage=" + this.e + ", parkFeesPage=" + this.f + ", parkGalleryPhotos=" + this.g + ", parkTopSightPhotos=" + this.h + ")";
    }
}
