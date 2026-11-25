package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nj00 {
    public final long a;
    public final String b;
    public final String c;

    public nj00(long j, String str, String str2) {
        str.getClass();
        this.a = j;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nj00)) {
            return false;
        }
        nj00 nj00Var = (nj00) obj;
        return v30.b(this.a, nj00Var.a) && Intrinsics.f(this.b, nj00Var.b) && this.c.equals(nj00Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.a(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return u.p(rr4.w("TrailSearchData(canonicalId=", v30.d(this.a), ", name=", this.b, ", location="), this.c, ")");
    }
}
