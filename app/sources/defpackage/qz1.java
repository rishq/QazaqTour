package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qz1 {
    public final long a;
    public final String b;
    public final String c;
    public final int d;
    public final pm9 e;

    public qz1(long j, String str, String str2, int i, pm9 pm9Var) {
        str.getClass();
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = pm9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qz1)) {
            return false;
        }
        qz1 qz1Var = (qz1) obj;
        return this.a == qz1Var.a && Intrinsics.f(this.b, qz1Var.b) && Intrinsics.f(this.c, qz1Var.c) && this.d == qz1Var.d && this.e.equals(qz1Var.e);
    }

    public final int hashCode() {
        int iA = fbu.a(Long.hashCode(this.a) * 31, 31, this.b);
        String str = this.c;
        return this.e.hashCode() + d6e.a(this.d, (iA + (str == null ? 0 : str.hashCode())) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "AreaCardViewState(areaId=", ", areaNameText=", this.b);
        sbS.append(", areaImageUrl=");
        sbS.append(this.c);
        sbS.append(", trailCount=");
        sbS.append(this.d);
        sbS.append(", downloadIndicatorViewState=");
        sbS.append(this.e);
        sbS.append(")");
        return sbS.toString();
    }
}
