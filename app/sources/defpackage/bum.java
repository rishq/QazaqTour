package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class bum {
    public final p90 a;
    public final qq4 b;
    public final jom c;
    public final boolean d;
    public final z4t e;

    public /* synthetic */ bum() {
        this(new p90(), null, gom.a, false, x4t.a);
    }

    public static bum a(bum bumVar, p90 p90Var, qq4 qq4Var, jom jomVar, boolean z, z4t z4tVar, int i) {
        if ((i & 1) != 0) {
            p90Var = bumVar.a;
        }
        p90 p90Var2 = p90Var;
        if ((i & 2) != 0) {
            qq4Var = bumVar.b;
        }
        qq4 qq4Var2 = qq4Var;
        if ((i & 4) != 0) {
            jomVar = bumVar.c;
        }
        jom jomVar2 = jomVar;
        if ((i & 8) != 0) {
            z = bumVar.d;
        }
        boolean z2 = z;
        if ((i & 16) != 0) {
            z4tVar = bumVar.e;
        }
        z4t z4tVar2 = z4tVar;
        p90Var2.getClass();
        jomVar2.getClass();
        z4tVar2.getClass();
        return new bum(p90Var2, qq4Var2, jomVar2, z2, z4tVar2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bum)) {
            return false;
        }
        bum bumVar = (bum) obj;
        return Intrinsics.f(this.a, bumVar.a) && Intrinsics.f(this.b, bumVar.b) && Intrinsics.f(this.c, bumVar.c) && this.d == bumVar.d && Intrinsics.f(this.e, bumVar.e);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        qq4 qq4Var = this.b;
        return this.e.hashCode() + jg3.b((this.c.hashCode() + ((iHashCode + (qq4Var == null ? 0 : qq4Var.hashCode())) * 31)) * 31, 31, this.d);
    }

    public final String toString() {
        return "NavigatorViewState(alongTheTrail=" + this.a + ", climbPill=" + this.b + ", navigatorSegments=" + this.c + ", isGroundReportButtonVisible=" + this.d + ", reportConditionsSheet=" + this.e + ")";
    }

    public bum(p90 p90Var, qq4 qq4Var, jom jomVar, boolean z, z4t z4tVar) {
        this.a = p90Var;
        this.b = qq4Var;
        this.c = jomVar;
        this.d = z;
        this.e = z4tVar;
    }
}
