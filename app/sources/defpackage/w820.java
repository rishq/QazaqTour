package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class w820 implements p73 {
    public static final w820 l = new w820(new o05("#FFFFFF"), sb.b, jnh.a, null, false, 0, null, fb.a, xow.None, null);
    public final o05 b;
    public final ub c;
    public final lnh d;
    public final ce8 e;
    public final boolean f;
    public final int g;
    public final Integer h;
    public final jb i;
    public final xow j;
    public final i1r k;

    public w820(o05 o05Var, ub ubVar, lnh lnhVar, ce8 ce8Var, boolean z, int i, Integer num, jb jbVar, xow xowVar, i1r i1rVar) {
        xowVar.getClass();
        this.b = o05Var;
        this.c = ubVar;
        this.d = lnhVar;
        this.e = ce8Var;
        this.f = z;
        this.g = i;
        this.h = num;
        this.i = jbVar;
        this.j = xowVar;
        this.k = i1rVar;
    }

    public static w820 c(w820 w820Var, o05 o05Var, ub ubVar, lnh lnhVar, ce8 ce8Var, boolean z, int i, Integer num, jb jbVar, xow xowVar, i1r i1rVar, int i2) {
        if ((i2 & 1) != 0) {
            o05Var = w820Var.b;
        }
        o05 o05Var2 = o05Var;
        if ((i2 & 2) != 0) {
            ubVar = w820Var.c;
        }
        ub ubVar2 = ubVar;
        if ((i2 & 4) != 0) {
            lnhVar = w820Var.d;
        }
        lnh lnhVar2 = lnhVar;
        if ((i2 & 8) != 0) {
            ce8Var = w820Var.e;
        }
        ce8 ce8Var2 = ce8Var;
        boolean z2 = (i2 & 16) != 0 ? w820Var.f : z;
        int i3 = (i2 & 32) != 0 ? w820Var.g : i;
        Integer num2 = (i2 & 64) != 0 ? w820Var.h : num;
        jb jbVar2 = (i2 & 128) != 0 ? w820Var.i : jbVar;
        xow xowVar2 = (i2 & 256) != 0 ? w820Var.j : xowVar;
        i1r i1rVar2 = (i2 & 512) != 0 ? w820Var.k : i1rVar;
        w820Var.getClass();
        xowVar2.getClass();
        return new w820(o05Var2, ubVar2, lnhVar2, ce8Var2, z2, i3, num2, jbVar2, xowVar2, i1rVar2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w820)) {
            return false;
        }
        w820 w820Var = (w820) obj;
        return this.b.equals(w820Var.b) && this.c.equals(w820Var.c) && this.d.equals(w820Var.d) && Intrinsics.f(this.e, w820Var.e) && this.f == w820Var.f && this.g == w820Var.g && Intrinsics.f(this.h, w820Var.h) && this.i.equals(w820Var.i) && this.j == w820Var.j && this.k == w820Var.k;
    }

    public final int hashCode() {
        int iHashCode = (this.d.hashCode() + ((this.c.hashCode() + (this.b.b.hashCode() * 31)) * 31)) * 31;
        ce8 ce8Var = this.e;
        int iA = d6e.a(this.g, jg3.b((iHashCode + (ce8Var == null ? 0 : ce8Var.hashCode())) * 31, 31, this.f), 31);
        Integer num = this.h;
        int iHashCode2 = (this.j.hashCode() + ((this.i.hashCode() + ((iA + (num == null ? 0 : num.hashCode())) * 31)) * 31)) * 31;
        i1r i1rVar = this.k;
        return iHashCode2 + (i1rVar != null ? i1rVar.hashCode() : 0);
    }

    public final String toString() {
        return "UserStatsV2ViewState(backgroundColor=" + this.b + ", achievementsViewState=" + this.c + ", progressViewState=" + this.d + ", dateSelectionViewState=" + this.e + ", useInverseText=" + this.f + ", currentPage=" + this.g + ", activeProgressBar=" + this.h + ", bottomSheetModel=" + this.i + ", snackbarState=" + this.j + ", userTierBadge=" + this.k + ")";
    }
}
