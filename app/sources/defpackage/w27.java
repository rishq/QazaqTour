package defpackage;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class w27 {
    public static final v27 Companion = new v27();
    public static final xvh[] i = {null, null, null, null, null, myh.a(f2i.PUBLICATION, new nj5(27)), null, null};
    public final double a;
    public final String b;
    public final double c;
    public final String d;
    public final String e;
    public final t27 f;
    public final long g;
    public final mi1 h;

    public /* synthetic */ w27(int i2, double d, String str, double d2, String str2, String str3, t27 t27Var, long j, mi1 mi1Var) {
        if (127 != (i2 & ModuleDescriptor.MODULE_VERSION)) {
            waj.j0(i2, ModuleDescriptor.MODULE_VERSION, u27.a.getDescriptor());
            throw null;
        }
        this.a = d;
        this.b = str;
        this.c = d2;
        this.d = str2;
        this.e = str3;
        this.f = t27Var;
        this.g = j;
        if ((i2 & 128) == 0) {
            this.h = null;
        } else {
            this.h = mi1Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w27)) {
            return false;
        }
        w27 w27Var = (w27) obj;
        return Double.compare(this.a, w27Var.a) == 0 && Intrinsics.f(this.b, w27Var.b) && Double.compare(this.c, w27Var.c) == 0 && Intrinsics.f(this.d, w27Var.d) && Intrinsics.f(this.e, w27Var.e) && this.f == w27Var.f && this.g == w27Var.g && Intrinsics.f(this.h, w27Var.h);
    }

    public final int hashCode() {
        int iB = u.b((this.f.hashCode() + fbu.a(fbu.a(jg3.a(this.c, fbu.a(Double.hashCode(this.a) * 31, 31, this.b), 31), 31, this.d), 31, this.e)) * 31, 31, this.g);
        mi1 mi1Var = this.h;
        return iB + (mi1Var == null ? 0 : mi1Var.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RenewalInfo(price=");
        sb.append(this.a);
        sb.append(", currency=");
        sb.append(this.b);
        jg3.o(sb, ", unitAmount=", this.c, ", subscriptionTier=");
        rr4.B(sb, this.d, ", renewalDate=", this.e, ", periodLengthUnit=");
        sb.append(this.f);
        sb.append(", periodLengthAmount=");
        sb.append(this.g);
        sb.append(", coupon=");
        sb.append(this.h);
        sb.append(")");
        return sb.toString();
    }
}
