package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class a030 implements b030 {
    public final boolean a;
    public final Integer b;
    public final String c;

    public a030(Integer num, String str, boolean z) {
        this.a = z;
        this.b = num;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a030)) {
            return false;
        }
        a030 a030Var = (a030) obj;
        return this.a == a030Var.a && Intrinsics.f(this.b, a030Var.b) && this.c.equals(a030Var.c);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        Integer num = this.b;
        return this.c.hashCode() + ((iHashCode + (num == null ? 0 : num.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WebviewInternalError(erroredOnPurchaseScreen=");
        sb.append(this.a);
        sb.append(", errorCode=");
        sb.append(this.b);
        sb.append(", message=");
        return u.p(sb, this.c, ")");
    }
}
