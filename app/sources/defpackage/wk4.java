package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wk4 {
    public final long a;
    public final String b;
    public final r30 c;

    public wk4(long j, String str, r30 r30Var) {
        str.getClass();
        this.a = j;
        this.b = str;
        this.c = r30Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wk4)) {
            return false;
        }
        wk4 wk4Var = (wk4) obj;
        return v30.b(this.a, wk4Var.a) && Intrinsics.f(this.b, wk4Var.b) && Intrinsics.f(this.c, wk4Var.c);
    }

    public final int hashCode() {
        int iA = fbu.a(Long.hashCode(this.a) * 31, 31, this.b);
        r30 r30Var = this.c;
        return iA + (r30Var == null ? 0 : Long.hashCode(r30Var.a));
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("ChildTrail(id=", v30.d(this.a), ", slug=", eg4.V(this.b), ", verifiedMapId=");
        sbW.append(this.c);
        sbW.append(")");
        return sbW.toString();
    }
}
