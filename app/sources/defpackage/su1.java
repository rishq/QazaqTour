package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class su1 {
    public static final ou1 Companion = new ou1();
    public final Long a;
    public final String b;
    public final Double c;
    public final Double d;
    public final Double e;
    public final String f;
    public final String g;
    public final Double h;
    public final ru1 i;

    public /* synthetic */ su1(int i, Long l, String str, Double d, Double d2, Double d3, String str2, String str3, Double d4, ru1 ru1Var) {
        if (511 != (i & 511)) {
            waj.j0(i, 511, nu1.a.getDescriptor());
            throw null;
        }
        this.a = l;
        this.b = str;
        this.c = d;
        this.d = d2;
        this.e = d3;
        this.f = str2;
        this.g = str3;
        this.h = d4;
        this.i = ru1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof su1)) {
            return false;
        }
        su1 su1Var = (su1) obj;
        return Intrinsics.f(this.a, su1Var.a) && Intrinsics.f(this.b, su1Var.b) && Intrinsics.f(this.c, su1Var.c) && Intrinsics.f(this.d, su1Var.d) && Intrinsics.f(this.e, su1Var.e) && Intrinsics.f(this.f, su1Var.f) && Intrinsics.f(this.g, su1Var.g) && Intrinsics.f(this.h, su1Var.h) && Intrinsics.f(this.i, su1Var.i);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Double d = this.c;
        int iHashCode3 = (iHashCode2 + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.d;
        int iHashCode4 = (iHashCode3 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.e;
        int iHashCode5 = (iHashCode4 + (d3 == null ? 0 : d3.hashCode())) * 31;
        String str2 = this.f;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.g;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Double d4 = this.h;
        int iHashCode8 = (iHashCode7 + (d4 == null ? 0 : d4.hashCode())) * 31;
        ru1 ru1Var = this.i;
        return iHashCode8 + (ru1Var != null ? ru1Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbG = hza.g("Poi(id=", this.a, ", name=", this.b, ", elevation=");
        phd.n(sbG, this.c, ", latitude=", this.d, ", longitude=");
        sbG.append(this.e);
        sbG.append(", poiType=");
        sbG.append(this.f);
        sbG.append(", poiTypeLabel=");
        phd.o(sbG, this.g, ", popularity=", this.h, ", parent=");
        sbG.append(this.i);
        sbG.append(")");
        return sbG.toString();
    }
}
