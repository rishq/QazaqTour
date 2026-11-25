package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zl2 implements p73 {
    public final ol2 b;
    public final boolean c;
    public final boolean d;
    public final am2 e;
    public final bm2 f;

    public zl2(ol2 ol2Var, boolean z, boolean z2, am2 am2Var, bm2 bm2Var) {
        ol2Var.getClass();
        this.b = ol2Var;
        this.c = z;
        this.d = z2;
        this.e = am2Var;
        this.f = bm2Var;
    }

    public static zl2 c(zl2 zl2Var, ol2 ol2Var, boolean z, boolean z2, am2 am2Var, bm2 bm2Var, int i) {
        if ((i & 1) != 0) {
            ol2Var = zl2Var.b;
        }
        ol2 ol2Var2 = ol2Var;
        if ((i & 2) != 0) {
            z = zl2Var.c;
        }
        boolean z3 = z;
        if ((i & 4) != 0) {
            z2 = zl2Var.d;
        }
        boolean z4 = z2;
        if ((i & 8) != 0) {
            am2Var = zl2Var.e;
        }
        am2 am2Var2 = am2Var;
        if ((i & 16) != 0) {
            bm2Var = zl2Var.f;
        }
        zl2Var.getClass();
        ol2Var2.getClass();
        return new zl2(ol2Var2, z3, z4, am2Var2, bm2Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zl2)) {
            return false;
        }
        zl2 zl2Var = (zl2) obj;
        return Intrinsics.f(this.b, zl2Var.b) && this.c == zl2Var.c && this.d == zl2Var.d && Intrinsics.f(this.e, zl2Var.e) && Intrinsics.f(this.f, zl2Var.f);
    }

    public final int hashCode() {
        int iB = jg3.b(jg3.b(this.b.hashCode() * 31, 31, this.c), 31, this.d);
        am2 am2Var = this.e;
        int iHashCode = (iB + (am2Var == null ? 0 : am2Var.hashCode())) * 31;
        bm2 bm2Var = this.f;
        return iHashCode + (bm2Var != null ? Integer.hashCode(bm2Var.a) : 0);
    }

    public final String toString() {
        return "AuthState(authTrigger=" + this.b + ", show3pLoading=" + this.c + ", isSignUp=" + this.d + ", errorDialog=" + this.e + ", snackBar=" + this.f + ")";
    }
}
