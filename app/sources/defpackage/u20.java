package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class u20 implements y20 {
    public static final t20 Companion = new t20();
    public final String a;
    public final m10 b;

    public /* synthetic */ u20(int i, String str, m10 m10Var) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, s20.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = m10Var;
    }

    @Override // defpackage.y20
    public final String a() {
        return this.a;
    }

    @Override // defpackage.y20
    public final m10 b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u20)) {
            return false;
        }
        u20 u20Var = (u20) obj;
        return Intrinsics.f(this.a, u20Var.a) && Intrinsics.f(this.b, u20Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "StandardOffer(productId=" + q20.a(this.a) + ", basePlan=" + this.b + ")";
    }

    public u20(String str, m10 m10Var) {
        str.getClass();
        this.a = str;
        this.b = m10Var;
    }
}
