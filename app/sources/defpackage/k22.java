package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class k22 {
    public final long a;
    public final String b;
    public final String c;
    public final int d;

    public k22(long j, String str, String str2, int i) {
        str.getClass();
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k22)) {
            return false;
        }
        k22 k22Var = (k22) obj;
        return this.a == k22Var.a && Intrinsics.f(this.b, k22Var.b) && Intrinsics.f(this.c, k22Var.c) && this.d == k22Var.d;
    }

    public final int hashCode() {
        int iA = fbu.a(Long.hashCode(this.a) * 31, 31, this.b);
        String str = this.c;
        return Integer.hashCode(this.d) + ((iA + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "AreaSummary(areaId=", ", areaNameText=", this.b);
        sbS.append(", areaImageUrl=");
        sbS.append(this.c);
        sbS.append(", trailCount=");
        sbS.append(this.d);
        sbS.append(")");
        return sbS.toString();
    }
}
