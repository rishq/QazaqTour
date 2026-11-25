package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class bc0 {
    public static final xb0 Companion = new xb0();
    public final ac0 a;
    public final ac0 b;
    public final ac0 c;

    public /* synthetic */ bc0(int i, ac0 ac0Var, ac0 ac0Var2, ac0 ac0Var3) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = ac0Var;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = ac0Var2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = ac0Var3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bc0)) {
            return false;
        }
        bc0 bc0Var = (bc0) obj;
        return Intrinsics.f(this.a, bc0Var.a) && Intrinsics.f(this.b, bc0Var.b) && Intrinsics.f(this.c, bc0Var.c);
    }

    public final int hashCode() {
        ac0 ac0Var = this.a;
        int iHashCode = (ac0Var == null ? 0 : ac0Var.hashCode()) * 31;
        ac0 ac0Var2 = this.b;
        int iHashCode2 = (iHashCode + (ac0Var2 == null ? 0 : ac0Var2.hashCode())) * 31;
        ac0 ac0Var3 = this.c;
        return iHashCode2 + (ac0Var3 != null ? ac0Var3.hashCode() : 0);
    }

    public final String toString() {
        return "Footer(standard=" + this.a + ", trialEligible=" + this.b + ", promo=" + this.c + ")";
    }
}
