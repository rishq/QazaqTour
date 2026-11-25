package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class ad20 {
    public static final zc20 Companion = new zc20();
    public final String a;
    public final String b;
    public final bah c;
    public final String d;
    public final int e;

    public /* synthetic */ ad20(int i, int i2, bah bahVar, String str, String str2, String str3) {
        if (31 != (i & 31)) {
            waj.j0(i, 31, yc20.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = bahVar;
        this.d = str3;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ad20)) {
            return false;
        }
        ad20 ad20Var = (ad20) obj;
        return Intrinsics.f(this.a, ad20Var.a) && Intrinsics.f(this.b, ad20Var.b) && Intrinsics.f(this.c, ad20Var.c) && Intrinsics.f(this.d, ad20Var.d) && this.e == ad20Var.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + fbu.a(yjx.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c.b), 31, this.d);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("VariantListItem(key=", this.a, ", name=", this.b, ", payload=");
        sbW.append(this.c);
        sbW.append(", description=");
        sbW.append(this.d);
        sbW.append(", rolloutWeight=");
        return d6e.q(sbW, ")", this.e);
    }
}
