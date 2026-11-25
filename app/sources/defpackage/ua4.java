package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ua4 {
    public final String a;
    public final String b;
    public final String c;
    public final tfg d;
    public final h8x e;
    public final String f;
    public final tfg g;

    public ua4(String str, String str2, String str3, tfg tfgVar, h8x h8xVar, String str4, tfg tfgVar2) {
        str.getClass();
        str2.getClass();
        h8xVar.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = tfgVar;
        this.e = h8xVar;
        this.f = str4;
        this.g = tfgVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ua4)) {
            return false;
        }
        ua4 ua4Var = (ua4) obj;
        return Intrinsics.f(this.a, ua4Var.a) && Intrinsics.f(this.b, ua4Var.b) && Intrinsics.f(this.c, ua4Var.c) && Intrinsics.f(this.d, ua4Var.d) && this.e == ua4Var.e && Intrinsics.f(this.f, ua4Var.f) && Intrinsics.f(this.g, ua4Var.g);
    }

    public final int hashCode() {
        int iA = fbu.a(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (this.e.hashCode() + fbu.b((iA + (str == null ? 0 : str.hashCode())) * 31, 31, this.d.b)) * 31;
        String str2 = this.f;
        return this.g.b.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("CardUi(title=", this.a, ", subtitle=", this.b, ", badge=");
        sbW.append(this.c);
        sbW.append(", details=");
        sbW.append(this.d);
        sbW.append(", status=");
        sbW.append(this.e);
        sbW.append(", subtitleLabel=");
        sbW.append(this.f);
        sbW.append(", copyableNames=");
        sbW.append(this.g);
        sbW.append(")");
        return sbW.toString();
    }

    public /* synthetic */ ua4(String str, String str2, String str3, tfg tfgVar, h8x h8xVar) {
        this(str, str2, str3, tfgVar, h8xVar, "id", isg.H(new String[0]));
    }
}
