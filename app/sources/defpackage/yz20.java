package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class yz20 implements b030 {
    public final boolean a;
    public final Integer b;
    public final String c;

    public yz20(Integer num, String str, boolean z) {
        this.a = z;
        this.b = num;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yz20)) {
            return false;
        }
        yz20 yz20Var = (yz20) obj;
        return this.a == yz20Var.a && Intrinsics.f(this.b, yz20Var.b) && Intrinsics.f(this.c, yz20Var.c);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.c;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WebServerError(erroredOnPurchaseScreen=");
        sb.append(this.a);
        sb.append(", httpCode=");
        sb.append(this.b);
        sb.append(", message=");
        return u.p(sb, this.c, ")");
    }
}
