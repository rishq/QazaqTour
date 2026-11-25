package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qk00 implements rk00 {
    public final String a;
    public final String b;
    public final tfg c;
    public final fyv d;
    public final boolean e;
    public final lk00 f;
    public final zj00 g;

    public qk00(String str, String str2, tfg tfgVar, fyv fyvVar, boolean z, lk00 lk00Var, zj00 zj00Var) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = tfgVar;
        this.d = fyvVar;
        this.e = z;
        this.f = lk00Var;
        this.g = zj00Var;
    }

    public static qk00 a(qk00 qk00Var, tfg tfgVar, fyv fyvVar, boolean z, lk00 lk00Var, zj00 zj00Var, int i) {
        String str = qk00Var.a;
        String str2 = qk00Var.b;
        if ((i & 4) != 0) {
            tfgVar = qk00Var.c;
        }
        tfg tfgVar2 = tfgVar;
        if ((i & 8) != 0) {
            fyvVar = qk00Var.d;
        }
        fyv fyvVar2 = fyvVar;
        if ((i & 16) != 0) {
            z = qk00Var.e;
        }
        boolean z2 = z;
        if ((i & 32) != 0) {
            lk00Var = qk00Var.f;
        }
        lk00 lk00Var2 = lk00Var;
        if ((i & 64) != 0) {
            zj00Var = qk00Var.g;
        }
        zj00 zj00Var2 = zj00Var;
        qk00Var.getClass();
        str.getClass();
        zj00Var2.getClass();
        return new qk00(str, str2, tfgVar2, fyvVar2, z2, lk00Var2, zj00Var2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qk00)) {
            return false;
        }
        qk00 qk00Var = (qk00) obj;
        return Intrinsics.f(this.a, qk00Var.a) && this.b.equals(qk00Var.b) && this.c.equals(qk00Var.c) && Intrinsics.f(this.d, qk00Var.d) && this.e == qk00Var.e && this.f == qk00Var.f && this.g.equals(qk00Var.g);
    }

    public final int hashCode() {
        int iB = fbu.b(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c.b);
        fyv fyvVar = this.d;
        int iB2 = jg3.b((iB + (fyvVar == null ? 0 : fyvVar.hashCode())) * 31, 31, this.e);
        lk00 lk00Var = this.f;
        return this.g.hashCode() + ((iB2 + (lk00Var != null ? lk00Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("Ready(shareText=", this.a, ", shareUrl=", this.b, ", carouselItems=");
        sbW.append(this.c);
        sbW.append(", assetCaptureRequest=");
        sbW.append(this.d);
        sbW.append(", showShareLoading=");
        sbW.append(this.e);
        sbW.append(", toast=");
        sbW.append(this.f);
        sbW.append(", header=");
        sbW.append(this.g);
        sbW.append(")");
        return sbW.toString();
    }
}
