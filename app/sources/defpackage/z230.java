package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class z230 {
    public static final y230 Companion = new y230();
    public final String a;
    public final String b;
    public final String c;

    public /* synthetic */ z230(String str, int i, String str2, String str3) {
        if (7 != (i & 7)) {
            waj.j0(i, 7, x230.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z230)) {
            return false;
        }
        z230 z230Var = (z230) obj;
        return Intrinsics.f(this.a, z230Var.a) && Intrinsics.f(this.b, z230Var.b) && Intrinsics.f(this.c, z230Var.c);
    }

    public final int hashCode() {
        int iA = fbu.a(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        return iA + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return u.p(rr4.w("Precipitation(day=", this.a, ", value=", this.b, ", valueHtml="), this.c, ")");
    }
}
