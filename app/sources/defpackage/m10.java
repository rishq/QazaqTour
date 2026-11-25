package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class m10 {
    public static final l10 Companion = new l10();
    public final String a;
    public final n20 b;

    public /* synthetic */ m10(int i, String str, n20 n20Var) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, k10.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = n20Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m10)) {
            return false;
        }
        m10 m10Var = (m10) obj;
        return Intrinsics.f(this.a, m10Var.a) && Intrinsics.f(this.b, m10Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "BasePlan(basePlanId=" + this.a + ", pricingDetails=" + this.b + ")";
    }

    public m10(String str, n20 n20Var) {
        str.getClass();
        this.a = str;
        this.b = n20Var;
    }
}
