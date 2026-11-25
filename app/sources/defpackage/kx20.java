package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class kx20 {
    public static final jx20 Companion = new jx20();
    public final String a;
    public final long b;
    public final String c;
    public final String d;
    public final boolean e;
    public final int f;

    public /* synthetic */ kx20(int i, String str, long j, String str2, String str3, boolean z, int i2) {
        if (1 != (i & 1)) {
            waj.j0(i, 1, ix20.a.getDescriptor());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = 0L;
        } else {
            this.b = j;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str3;
        }
        if ((i & 16) == 0) {
            this.e = false;
        } else {
            this.e = z;
        }
        if ((i & 32) == 0) {
            this.f = 0;
        } else {
            this.f = i2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kx20)) {
            return false;
        }
        kx20 kx20Var = (kx20) obj;
        return Intrinsics.f(this.a, kx20Var.a) && this.b == kx20Var.b && Intrinsics.f(this.c, kx20Var.c) && Intrinsics.f(this.d, kx20Var.d) && this.e == kx20Var.e && this.f == kx20Var.f;
    }

    public final int hashCode() {
        int iB = u.b(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        return Integer.hashCode(this.f) + jg3.b((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.e);
    }

    public final String toString() {
        StringBuilder sbT = u.t(this.b, "WearSchemaTrailAttribute(attributeType=", this.a, ", rowId=");
        rr4.B(sbT, ", uid=", this.c, ", name=", this.d);
        sbT.append(", isActive=");
        sbT.append(this.e);
        sbT.append(", sortOrder=");
        sbT.append(this.f);
        sbT.append(")");
        return sbT.toString();
    }

    public kx20(int i, long j, String str, String str2, String str3, boolean z) {
        str.getClass();
        this.a = str;
        this.b = j;
        this.c = str2;
        this.d = str3;
        this.e = z;
        this.f = i;
    }
}
