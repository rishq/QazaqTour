package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class np10 {
    public final yi10 a;
    public final boolean b;
    public final boolean c;
    public final ufx d;
    public final float e;

    /* JADX WARN: Illegal instructions before constructor call */
    public np10(float f, int i, boolean z) {
        py8 py8Var = py8.d;
        boolean z2 = (i & 8) != 0 ? true : z;
        if ((i & 16) != 0) {
            mx8 mx8Var = zfx.a;
        }
        if ((i & 32) != 0) {
            zfx.b.getClass();
            f = y29.G;
        }
        this(null, false, z2, py8Var, f);
    }

    public static np10 a(np10 np10Var, yi10 yi10Var, boolean z, int i) {
        if ((i & 1) != 0) {
            yi10Var = np10Var.a;
        }
        yi10 yi10Var2 = yi10Var;
        if ((i & 2) != 0) {
            z = np10Var.b;
        }
        boolean z2 = np10Var.c;
        ufx ufxVar = np10Var.d;
        float f = np10Var.e;
        ufxVar.getClass();
        return new np10(yi10Var2, z, z2, ufxVar, f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof np10)) {
            return false;
        }
        np10 np10Var = (np10) obj;
        return Intrinsics.f(this.a, np10Var.a) && this.b == np10Var.b && this.c == np10Var.c && Intrinsics.f(this.d, np10Var.d) && fp9.b(this.e, np10Var.e);
    }

    public final int hashCode() {
        yi10 yi10Var = this.a;
        return Float.hashCode(this.e) + h18.c(this.d, jg3.b(jg3.b(jg3.b((yi10Var == null ? 0 : yi10Var.hashCode()) * 31, 31, this.b), 31, false), 31, this.c), 31);
    }

    public final String toString() {
        String strC = fp9.c(this.e);
        StringBuilder sb = new StringBuilder("DisplayOptions(upsellAlert=");
        sb.append(this.a);
        sb.append(", showPaymentOptions=");
        sb.append(this.b);
        sb.append(", forceDarkMode=false, useSystemBarPadding=");
        sb.append(this.c);
        sb.append(", contentBackgroundColor=");
        sb.append(this.d);
        sb.append(", defaultSpacerSize=");
        return u.p(sb, strC, ")");
    }

    public np10(yi10 yi10Var, boolean z, boolean z2, ufx ufxVar, float f) {
        ufxVar.getClass();
        this.a = yi10Var;
        this.b = z;
        this.c = z2;
        this.d = ufxVar;
        this.e = f;
    }
}
