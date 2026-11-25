package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class k70 {
    public final long a;
    public final long b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;

    public k70(long j, long j2, String str, String str2, String str3, String str4) {
        d6e.y(str, str2, str3);
        this.a = j;
        this.b = j2;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k70)) {
            return false;
        }
        k70 k70Var = (k70) obj;
        return this.a == k70Var.a && this.b == k70Var.b && Intrinsics.f(this.c, k70Var.c) && Intrinsics.f(this.d, k70Var.d) && Intrinsics.f(this.e, k70Var.e) && Intrinsics.f(this.f, k70Var.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + fbu.a(fbu.a(fbu.a(u.b(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
    }

    public final String toString() {
        String strJ = d6e.j(this.a, "RowId(id=", ")");
        String strJ2 = d6e.j(this.b, "CanonicalId(id=", ")");
        String strB = d6e.B("PhotoTitle(title=", this.c, ")");
        String strB2 = d6e.B("PhotoDescription(description=", this.d, ")");
        String strB3 = d6e.B("PhotoHash(hash=", this.e, ")");
        String strB4 = d6e.B("PhotoRawUrl(url=", this.f, ")");
        StringBuilder sbW = rr4.w("Photo(localId=", strJ, ", canonicalId=", strJ2, ", title=");
        rr4.B(sbW, strB, ", description=", strB2, ", photoHash=");
        return rr4.r(sbW, strB3, ", rawUrl=", strB4, ")");
    }

    public /* synthetic */ k70(String str) {
        this(0L, 0L, "", "", "", str);
    }
}
