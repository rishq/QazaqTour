package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class o500 {
    public final b200 a;
    public final boolean b;
    public final oxz c;
    public final tfg d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final i1r j;
    public final boolean k;
    public final hel l;
    public final boolean m;
    public final boolean n;
    public final j6a o;

    public /* synthetic */ o500(oxz oxzVar, tfg tfgVar, boolean z, boolean z2, boolean z3, boolean z4, i1r i1rVar, hel helVar, boolean z5, int i) {
        this(null, false, oxzVar, tfgVar, false, (i & 32) != 0 ? false : z, (i & 64) != 0 ? false : z2, (i & 256) != 0 ? false : z3, (i & 512) != 0 ? false : z4, (i & 1024) != 0 ? null : i1rVar, false, (i & 4096) != 0 ? zdl.a : helVar, (i & 8192) != 0 ? false : z5);
    }

    public static o500 a(o500 o500Var, b200 b200Var, boolean z, boolean z2, boolean z3, int i) {
        b200 b200Var2 = (i & 1) != 0 ? o500Var.a : b200Var;
        boolean z4 = (i & 2) != 0 ? o500Var.b : z;
        oxz oxzVar = o500Var.c;
        tfg tfgVar = o500Var.d;
        boolean z5 = (i & 16) != 0 ? o500Var.e : z2;
        boolean z6 = o500Var.f;
        boolean z7 = o500Var.g;
        o500Var.getClass();
        boolean z8 = o500Var.h;
        boolean z9 = (i & 512) != 0 ? o500Var.i : false;
        i1r i1rVar = o500Var.j;
        boolean z10 = (i & 2048) != 0 ? o500Var.k : z3;
        hel helVar = o500Var.l;
        boolean z11 = o500Var.m;
        o500Var.getClass();
        oxzVar.getClass();
        tfgVar.getClass();
        helVar.getClass();
        return new o500(b200Var2, z4, oxzVar, tfgVar, z5, z6, z7, z8, z9, i1rVar, z10, helVar, z11);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o500)) {
            return false;
        }
        o500 o500Var = (o500) obj;
        return Intrinsics.f(this.a, o500Var.a) && this.b == o500Var.b && Intrinsics.f(this.c, o500Var.c) && Intrinsics.f(this.d, o500Var.d) && this.e == o500Var.e && this.f == o500Var.f && this.g == o500Var.g && this.h == o500Var.h && this.i == o500Var.i && this.j == o500Var.j && this.k == o500Var.k && Intrinsics.f(this.l, o500Var.l) && this.m == o500Var.m;
    }

    public final int hashCode() {
        b200 b200Var = this.a;
        int iB = jg3.b(jg3.b(jg3.b(jg3.b(jg3.b(jg3.b(fbu.b((this.c.hashCode() + jg3.b((b200Var == null ? 0 : b200Var.hashCode()) * 31, 31, this.b)) * 31, 31, this.d.b), 31, this.e), 31, this.f), 31, this.g), 31, false), 31, this.h), 31, this.i);
        i1r i1rVar = this.j;
        return Boolean.hashCode(this.m) + ((this.l.hashCode() + jg3.b((iB + (i1rVar != null ? i1rVar.hashCode() : 0)) * 31, 31, this.k)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TrailDetailsViewState(snackbar=");
        sb.append(this.a);
        sb.append(", showVerifiedCompleted=");
        sb.append(this.b);
        sb.append(", pageVariant=");
        sb.append(this.c);
        sb.append(", sections=");
        sb.append(this.d);
        sb.append(", isTransition=");
        cy3.r(", forceOpaqueStatusBar=", ", galleryHasTour=", sb, this.e, this.f);
        cy3.r(", isTourAutoScrolling=false, isInOfflineMode=", ", showOfflineBanner=", sb, this.g, this.h);
        sb.append(this.i);
        sb.append(", userTierBadge=");
        sb.append(this.j);
        sb.append(", showReportIssueSuccessToast=");
        sb.append(this.k);
        sb.append(", multiDayViewState=");
        sb.append(this.l);
        sb.append(", showMultiDayDownloadConfirmation=");
        return u.m(")", sb, this.m);
    }

    public o500(b200 b200Var, boolean z, oxz oxzVar, tfg tfgVar, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, i1r i1rVar, boolean z7, hel helVar, boolean z8) {
        tfgVar.getClass();
        helVar.getClass();
        this.a = b200Var;
        this.b = z;
        this.c = oxzVar;
        this.d = tfgVar;
        this.e = z2;
        this.f = z3;
        this.g = z4;
        this.h = z5;
        this.i = z6;
        this.j = i1rVar;
        this.k = z7;
        this.l = helVar;
        this.m = z8;
        this.n = tfgVar.b.contains(y000.a);
        this.o = oxzVar instanceof nxz ? p500.a : null;
    }
}
