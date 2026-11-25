package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class mi1 {
    public static final li1 Companion = new li1();
    public final String a;
    public final Long b;
    public final String c;
    public final Double d;

    public /* synthetic */ mi1(int i, String str, Long l, String str2, Double d) {
        if (1 != (i & 1)) {
            waj.j0(i, 1, ki1.a.getDescriptor());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = l;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = d;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mi1)) {
            return false;
        }
        mi1 mi1Var = (mi1) obj;
        return Intrinsics.f(this.a, mi1Var.a) && Intrinsics.f(this.b, mi1Var.b) && Intrinsics.f(this.c, mi1Var.c) && Intrinsics.f(this.d, mi1Var.d);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Long l = this.b;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Double d = this.d;
        return iHashCode3 + (d != null ? d.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbH = hza.h("ApiCoupon(code=", this.a, ", discountPercentage=", this.b, ", discountSource=");
        sbH.append(this.c);
        sbH.append(", discountedPricePerYear=");
        sbH.append(this.d);
        sbH.append(")");
        return sbH.toString();
    }
}
