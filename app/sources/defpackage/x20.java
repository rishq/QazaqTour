package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class x20 implements y20 {
    public static final w20 Companion = new w20();
    public final String a;
    public final m10 b;
    public final n20 c;
    public final String d;

    public /* synthetic */ x20(int i, String str, m10 m10Var, n20 n20Var, String str2) {
        if (15 != (i & 15)) {
            waj.j0(i, 15, v20.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = m10Var;
        this.c = n20Var;
        this.d = str2;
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
        if (!(obj instanceof x20)) {
            return false;
        }
        x20 x20Var = (x20) obj;
        return Intrinsics.f(this.a, x20Var.a) && Intrinsics.f(this.b, x20Var.b) && Intrinsics.f(this.c, x20Var.c) && Intrinsics.f(this.d, x20Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "TrialOffer(productId=" + q20.a(this.a) + ", basePlan=" + this.b + ", trialPricingDetails=" + this.c + ", offerId=" + h20.a(this.d) + ")";
    }

    public x20(String str, m10 m10Var, n20 n20Var, String str2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = m10Var;
        this.c = n20Var;
        this.d = str2;
    }
}
