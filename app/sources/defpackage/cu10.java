package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cu10 {
    public final x0 a;
    public final sdi b;
    public final boolean c;
    public final sdi d;
    public final sdi e;
    public final sdi f;

    public cu10(x0 x0Var, sdi sdiVar, boolean z, sdi sdiVar2, sdi sdiVar3, sdi sdiVar4) {
        this.a = x0Var;
        this.b = sdiVar;
        this.c = z;
        this.d = sdiVar2;
        this.e = sdiVar3;
        this.f = sdiVar4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cu10)) {
            return false;
        }
        cu10 cu10Var = (cu10) obj;
        return this.a.equals(cu10Var.a) && Intrinsics.f(this.b, cu10Var.b) && this.c == cu10Var.c && Intrinsics.f(this.d, cu10Var.d) && Intrinsics.f(this.e, cu10Var.e) && Intrinsics.f(this.f, cu10Var.f);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        sdi sdiVar = this.b;
        int iB = jg3.b((iHashCode + (sdiVar == null ? 0 : sdiVar.hashCode())) * 31, 31, this.c);
        sdi sdiVar2 = this.d;
        int iHashCode2 = (iB + (sdiVar2 == null ? 0 : sdiVar2.hashCode())) * 31;
        sdi sdiVar3 = this.e;
        int iHashCode3 = (iHashCode2 + (sdiVar3 == null ? 0 : sdiVar3.hashCode())) * 31;
        sdi sdiVar4 = this.f;
        return iHashCode3 + (sdiVar4 != null ? sdiVar4.hashCode() : 0);
    }

    public final String toString() {
        return "UserDetailsFollowViewState(connectionButtonStatus=" + this.a + ", actionLink=" + this.b + ", isLoading=" + this.c + ", dismissAction=" + this.d + ", blockLink=" + this.e + ", removeFollowerLinkModel=" + this.f + ")";
    }
}
