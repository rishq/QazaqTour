package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class mu1 {
    public static final lu1 Companion = new lu1();
    public final Integer a;
    public final Integer b;
    public final Integer c;

    public /* synthetic */ mu1(int i, Integer num, Integer num2, Integer num3) {
        if (7 != (i & 7)) {
            waj.j0(i, 7, ku1.a.getDescriptor());
            throw null;
        }
        this.a = num;
        this.b = num2;
        this.c = num3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mu1)) {
            return false;
        }
        mu1 mu1Var = (mu1) obj;
        return Intrinsics.f(this.a, mu1Var.a) && Intrinsics.f(this.b, mu1Var.b) && Intrinsics.f(this.c, mu1Var.c);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.b;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.c;
        return iHashCode2 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Pagination(page=");
        sb.append(this.a);
        sb.append(", perPage=");
        sb.append(this.b);
        sb.append(", total=");
        return jwo.l(sb, this.c, ")");
    }
}
