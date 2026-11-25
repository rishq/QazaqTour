package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class p9u {
    public static final o9u Companion = new o9u();
    public final String a;
    public final String b;
    public final String c;

    public /* synthetic */ p9u(String str, int i, String str2, String str3) {
        if (7 != (i & 7)) {
            waj.j0(i, 7, n9u.a.getDescriptor());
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
        if (!(obj instanceof p9u)) {
            return false;
        }
        p9u p9uVar = (p9u) obj;
        return Intrinsics.f(this.a, p9uVar.a) && Intrinsics.f(this.b, p9uVar.b) && Intrinsics.f(this.c, p9uVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return u.p(rr4.w("RouteError(message=", this.a, ", errorType=", this.b, ", iconCode="), this.c, ")");
    }
}
