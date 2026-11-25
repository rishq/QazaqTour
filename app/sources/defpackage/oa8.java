package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class oa8 {
    public final long a;
    public final Long b;
    public final String c;
    public final String d;
    public final String e;

    public oa8(long j, Long l, String str, String str2, String str3) {
        d6e.y(str, str2, str3);
        this.a = j;
        this.b = l;
        this.c = str;
        this.d = str2;
        this.e = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oa8)) {
            return false;
        }
        oa8 oa8Var = (oa8) obj;
        return this.a == oa8Var.a && Intrinsics.f(this.b, oa8Var.b) && Intrinsics.f(this.c, oa8Var.c) && Intrinsics.f(this.d, oa8Var.d) && Intrinsics.f(this.e, oa8Var.e);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        Long l = this.b;
        return this.e.hashCode() + fbu.a(fbu.a((iHashCode + (l == null ? 0 : l.hashCode())) * 31, 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sbU = d6e.u("EntityPhoto(_photoId=", this.a, ", canonicalPhotoId=", this.b);
        rr4.B(sbU, ", title=", this.c, ", description=", this.d);
        return u.q(sbU, ", photoHash=", this.e, ")");
    }
}
