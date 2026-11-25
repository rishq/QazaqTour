package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class cxz implements fxz {
    public final bf5 a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final bb9 e;
    public final boolean f;

    public /* synthetic */ cxz(bf5 bf5Var, boolean z, boolean z2, bb9 bb9Var, boolean z3, int i) {
        this((i & 1) != 0 ? ze5.a : bf5Var, (i & 2) != 0 ? true : z, (i & 4) != 0 ? false : z2, false, (i & 32) != 0 ? new bb9(false, false) : bb9Var, (i & 64) != 0 ? false : z3);
    }

    public static cxz a(cxz cxzVar, boolean z) {
        bf5 bf5Var = cxzVar.a;
        boolean z2 = cxzVar.b;
        boolean z3 = cxzVar.c;
        cxzVar.getClass();
        bb9 bb9Var = cxzVar.e;
        boolean z4 = cxzVar.f;
        cxzVar.getClass();
        bf5Var.getClass();
        bb9Var.getClass();
        return new cxz(bf5Var, z2, z3, z, bb9Var, z4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cxz)) {
            return false;
        }
        cxz cxzVar = (cxz) obj;
        return Intrinsics.f(this.a, cxzVar.a) && this.b == cxzVar.b && this.c == cxzVar.c && this.d == cxzVar.d && Intrinsics.f(this.e, cxzVar.e) && this.f == cxzVar.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + ((this.e.hashCode() + jg3.b(jg3.b(jg3.b(jg3.b(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, false)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CtaViewState(completedBadge=");
        sb.append(this.a);
        sb.append(", showOnlyOnline=");
        sb.append(this.b);
        sb.append(", isFavorite=");
        cy3.r(", showShareLoading=", ", isGarminConnected=false, deviceIntegrationState=", sb, this.c, this.d);
        sb.append(this.e);
        sb.append(", showInviteFriends=");
        sb.append(this.f);
        sb.append(")");
        return sb.toString();
    }

    public cxz(bf5 bf5Var, boolean z, boolean z2, boolean z3, bb9 bb9Var, boolean z4) {
        bf5Var.getClass();
        bb9Var.getClass();
        this.a = bf5Var;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = bb9Var;
        this.f = z4;
    }
}
