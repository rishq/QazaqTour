package defpackage;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class la0 {
    public static final la0 j;
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Set e;
    public final Set f;
    public final boolean g;
    public final boolean h;
    public final boolean i;

    static {
        jaa jaaVar = jaa.b;
        j = new la0(false, false, false, false, jaaVar, jaaVar);
    }

    public la0(boolean z, boolean z2, boolean z3, boolean z4, Set set, Set set2) {
        set.getClass();
        set2.getClass();
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = set;
        this.f = set2;
        this.g = z && z2;
        this.h = !Intrinsics.f(set2, set);
        this.i = !set.isEmpty();
    }

    public static la0 a(la0 la0Var, boolean z, boolean z2, boolean z3, boolean z4, Set set, Set set2, int i) {
        if ((i & 1) != 0) {
            z = la0Var.a;
        }
        boolean z5 = z;
        if ((i & 2) != 0) {
            z2 = la0Var.b;
        }
        boolean z6 = z2;
        if ((i & 4) != 0) {
            z3 = la0Var.c;
        }
        boolean z7 = z3;
        if ((i & 8) != 0) {
            z4 = la0Var.d;
        }
        boolean z8 = z4;
        if ((i & 16) != 0) {
            set = la0Var.e;
        }
        Set set3 = set;
        if ((i & 32) != 0) {
            set2 = la0Var.f;
        }
        Set set4 = set2;
        la0Var.getClass();
        set3.getClass();
        set4.getClass();
        return new la0(z5, z6, z7, z8, set3, set4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof la0)) {
            return false;
        }
        la0 la0Var = (la0) obj;
        return this.a == la0Var.a && this.b == la0Var.b && this.c == la0Var.c && this.d == la0Var.d && Intrinsics.f(this.e, la0Var.e) && Intrinsics.f(this.f, la0Var.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + fbu.c(this.e, jg3.b(jg3.b(jg3.b(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31);
    }

    public final String toString() {
        StringBuilder sbE = phd.e("AmenitySearchViewState(isFeatureEnabled=", this.a, ", isLayerSupported=", this.b, ", hasFeatureAccess=");
        cy3.r(", isSheetVisible=", ", appliedCategories=", sbE, this.c, this.d);
        sbE.append(this.e);
        sbE.append(", pendingCategories=");
        sbE.append(this.f);
        sbE.append(")");
        return sbE.toString();
    }
}
