package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class j3s {
    public final g3s a;
    public final String b;
    public final Integer c;
    public final boolean d;
    public final boolean e;
    public final List f;
    public final h3s g;
    public final i3s h;
    public final long i;

    public j3s(g3s g3sVar, String str, Integer num, boolean z, boolean z2, List list, h3s h3sVar, i3s i3sVar, long j) {
        list.getClass();
        i3sVar.getClass();
        this.a = g3sVar;
        this.b = str;
        this.c = num;
        this.d = z;
        this.e = z2;
        this.f = list;
        this.g = h3sVar;
        this.h = i3sVar;
        this.i = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j3s)) {
            return false;
        }
        j3s j3sVar = (j3s) obj;
        return this.a.equals(j3sVar.a) && Intrinsics.f(this.b, j3sVar.b) && Intrinsics.f(this.c, j3sVar.c) && this.d == j3sVar.d && this.e == j3sVar.e && Intrinsics.f(this.f, j3sVar.f) && Intrinsics.f(this.g, j3sVar.g) && this.h == j3sVar.h && this.i == j3sVar.i;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.c;
        int iB = fbu.b(jg3.b(jg3.b((iHashCode2 + (num == null ? 0 : num.hashCode())) * 31, 31, this.d), 31, this.e), 31, this.f);
        h3s h3sVar = this.g;
        return Long.hashCode(this.i) + ((this.h.hashCode() + ((iB + (h3sVar != null ? h3sVar.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RecentExploreSearch(locationAnchors=");
        sb.append(this.a);
        sb.append(", exploreLocationName=");
        sb.append(this.b);
        sb.append(", distanceAway=");
        sb.append(this.c);
        sb.append(", hasDistanceAwayIsochrone=");
        sb.append(this.d);
        sb.append(", expandSearch=");
        sb.append(this.e);
        sb.append(", systemListTrailIds=");
        sb.append(this.f);
        sb.append(", resultCounts=");
        sb.append(this.g);
        sb.append(", resultState=");
        sb.append(this.h);
        sb.append(", capturedAtMillis=");
        return d6e.r(sb, ")", this.i);
    }
}
