package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class g210 {
    public final f210 a;
    public final tfg b;
    public final boolean c;
    public final boolean d;
    public final a210 e;

    public /* synthetic */ g210() {
        this(null, isg.H(new z110[0]), false, false, null);
    }

    public static g210 a(g210 g210Var, f210 f210Var, tfg tfgVar, boolean z, boolean z2, a210 a210Var, int i) {
        if ((i & 1) != 0) {
            f210Var = g210Var.a;
        }
        f210 f210Var2 = f210Var;
        if ((i & 2) != 0) {
            tfgVar = g210Var.b;
        }
        tfg tfgVar2 = tfgVar;
        if ((i & 4) != 0) {
            z = g210Var.c;
        }
        boolean z3 = z;
        if ((i & 8) != 0) {
            z2 = g210Var.d;
        }
        boolean z4 = z2;
        if ((i & 16) != 0) {
            a210Var = g210Var.e;
        }
        g210Var.getClass();
        tfgVar2.getClass();
        return new g210(f210Var2, tfgVar2, z3, z4, a210Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g210)) {
            return false;
        }
        g210 g210Var = (g210) obj;
        return Intrinsics.f(this.a, g210Var.a) && Intrinsics.f(this.b, g210Var.b) && this.c == g210Var.c && this.d == g210Var.d && Intrinsics.f(this.e, g210Var.e);
    }

    public final int hashCode() {
        f210 f210Var = this.a;
        int iB = jg3.b(jg3.b(fbu.b((f210Var == null ? 0 : f210Var.hashCode()) * 31, 31, this.b.b), 31, this.c), 31, this.d);
        a210 a210Var = this.e;
        return iB + (a210Var != null ? a210Var.a.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TurnByTurnViewState(banner=");
        sb.append(this.a);
        sb.append(", cueSheet=");
        sb.append(this.b);
        sb.append(", forceHideBanner=");
        cy3.r(", showTurnOffBannerDialog=", ", freePreviewToast=", sb, this.c, this.d);
        sb.append(this.e);
        sb.append(")");
        return sb.toString();
    }

    public g210(f210 f210Var, tfg tfgVar, boolean z, boolean z2, a210 a210Var) {
        this.a = f210Var;
        this.b = tfgVar;
        this.c = z;
        this.d = z2;
        this.e = a210Var;
    }
}
