package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class ub7 extends yb7 {
    public static final tb7 Companion = new tb7();
    public final long c;
    public final boolean d;
    public final boolean e;

    public /* synthetic */ ub7(long j, boolean z, int i, boolean z2) {
        if (1 != (i & 1)) {
            waj.j0(i, 1, sb7.a.getDescriptor());
            throw null;
        }
        this.c = j;
        if ((i & 2) == 0) {
            this.d = false;
        } else {
            this.d = z;
        }
        if ((i & 4) == 0) {
            this.e = false;
        } else {
            this.e = z2;
        }
    }

    @Override // defpackage.yb7
    public final boolean a() {
        return this.d;
    }

    @Override // defpackage.yb7
    public final boolean b() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ub7)) {
            return false;
        }
        ub7 ub7Var = (ub7) obj;
        return this.c == ub7Var.c && this.d == ub7Var.d && this.e == ub7Var.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + jg3.b(Long.hashCode(this.c) * 31, 31, this.d);
    }

    public final String toString() {
        return coi.m(rr4.v("VerifiedRoute(trailRemoteId=", this.c, ", openRouteAssistantMenu=", this.d), ", withRouteAssistantGtmModal=", this.e, ")");
    }

    public ub7(int i, long j, boolean z) {
        z = (i & 2) != 0 ? false : z;
        this.c = j;
        this.d = z;
        this.e = false;
    }
}
