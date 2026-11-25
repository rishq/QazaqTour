package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class xc20 {
    public static final wc20 Companion = new wc20();
    public final String a;
    public final String b;
    public final int c;
    public final bah d;
    public final String e;

    public /* synthetic */ xc20(int i, int i2, bah bahVar, String str, String str2, String str3) {
        if (31 != (i & 31)) {
            waj.j0(i, 31, vc20.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = i2;
        this.d = bahVar;
        this.e = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xc20)) {
            return false;
        }
        xc20 xc20Var = (xc20) obj;
        return Intrinsics.f(this.a, xc20Var.a) && Intrinsics.f(this.b, xc20Var.b) && this.c == xc20Var.c && Intrinsics.f(this.d, xc20Var.d) && Intrinsics.f(this.e, xc20Var.e);
    }

    public final int hashCode() {
        int iA = d6e.a(this.c, fbu.a(this.a.hashCode() * 31, 31, this.b), 31);
        bah bahVar = this.d;
        int iHashCode = (iA + (bahVar == null ? 0 : bahVar.b.hashCode())) * 31;
        String str = this.e;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("VariantDetails(key=", this.a, ", name=", this.b, ", rolloutWeight=");
        sbW.append(this.c);
        sbW.append(", payload=");
        sbW.append(this.d);
        sbW.append(", description=");
        return u.p(sbW, this.e, ")");
    }

    public xc20(String str, String str2, int i, bah bahVar, String str3) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = bahVar;
        this.e = str3;
    }
}
