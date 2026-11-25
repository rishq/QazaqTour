package defpackage;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gzb {
    public final tfg a;
    public final bgg b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final fzb g;
    public final String h;
    public final String i;
    public final ArrayList j;

    public gzb(tfg tfgVar, bgg bggVar, String str, String str2, String str3, String str4, fzb fzbVar, String str5, String str6, ArrayList arrayList) {
        d6e.y(str3, str4, str6);
        this.a = tfgVar;
        this.b = bggVar;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = fzbVar;
        this.h = str5;
        this.i = str6;
        this.j = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gzb)) {
            return false;
        }
        gzb gzbVar = (gzb) obj;
        return this.a.equals(gzbVar.a) && this.b.equals(gzbVar.b) && Intrinsics.f(this.c, gzbVar.c) && this.d.equals(gzbVar.d) && Intrinsics.f(this.e, gzbVar.e) && Intrinsics.f(this.f, gzbVar.f) && this.g.equals(gzbVar.g) && this.h.equals(gzbVar.h) && Intrinsics.f(this.i, gzbVar.i) && this.j.equals(gzbVar.j);
    }

    public final int hashCode() {
        int iC = fbu.c(this.b.b, this.a.b.hashCode() * 31, 31);
        String str = this.c;
        return this.j.hashCode() + fbu.a(fbu.a((this.g.hashCode() + fbu.a(fbu.a(fbu.a((iC + (str == null ? 0 : str.hashCode())) * 31, 31, this.d), 31, this.e), 31, this.f)) * 31, 31, this.h), 31, this.i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ExploreToolboxViewState(anchorChips=");
        sb.append(this.a);
        sb.append(", selectedAnchorChips=");
        sb.append(this.b);
        sb.append(", exploreLocationName=");
        rr4.B(sb, this.c, ", distanceAway=", this.d, ", hasDistanceAwayIsochrone=");
        rr4.B(sb, this.e, ", expandSearch=", this.f, ", resultCounts=");
        sb.append(this.g);
        sb.append(", resultState=");
        sb.append(this.h);
        sb.append(", capturedAt=");
        sb.append(this.i);
        sb.append(", trailIds=");
        sb.append(this.j);
        sb.append(")");
        return sb.toString();
    }
}
