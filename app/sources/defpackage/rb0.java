package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class rb0 implements sb0 {
    public static final nb0 Companion = new nb0();
    public final String a;
    public final qb0 b;
    public final qb0 c;
    public final qb0 d;

    public /* synthetic */ rb0(int i, String str, qb0 qb0Var, qb0 qb0Var2, qb0 qb0Var3) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = qb0Var;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = qb0Var2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = qb0Var3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rb0)) {
            return false;
        }
        rb0 rb0Var = (rb0) obj;
        return Intrinsics.f(this.a, rb0Var.a) && Intrinsics.f(this.b, rb0Var.b) && Intrinsics.f(this.c, rb0Var.c) && Intrinsics.f(this.d, rb0Var.d);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        qb0 qb0Var = this.b;
        int iHashCode2 = (iHashCode + (qb0Var == null ? 0 : qb0Var.hashCode())) * 31;
        qb0 qb0Var2 = this.c;
        int iHashCode3 = (iHashCode2 + (qb0Var2 == null ? 0 : qb0Var2.hashCode())) * 31;
        qb0 qb0Var3 = this.d;
        return iHashCode3 + (qb0Var3 != null ? qb0Var3.hashCode() : 0);
    }

    public final String toString() {
        return "Header(type=" + this.a + ", standard=" + this.b + ", trialEligible=" + this.c + ", promo=" + this.d + ")";
    }
}
