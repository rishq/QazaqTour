package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class lg10 {
    public static final kg10 Companion = new kg10();
    public final long a;
    public final String b;
    public final String c;
    public final String d;

    public /* synthetic */ lg10(int i, long j, String str, String str2, String str3) {
        if (15 != (i & 15)) {
            waj.j0(i, 15, jg10.a.getDescriptor());
            throw null;
        }
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lg10)) {
            return false;
        }
        lg10 lg10Var = (lg10) obj;
        return this.a == lg10Var.a && Intrinsics.f(this.b, lg10Var.b) && Intrinsics.f(this.c, lg10Var.c) && Intrinsics.f(this.d, lg10Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + fbu.a(fbu.a(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "MapsApiResponse(id=", ", slug=", this.b);
        rr4.B(sbS, ", name=", this.c, ", presentationType=", this.d);
        sbS.append(")");
        return sbS.toString();
    }
}
