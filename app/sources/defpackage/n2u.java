package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class n2u {
    public static final m2u Companion = new m2u();
    public final long a;
    public final String b;
    public final String c;

    public /* synthetic */ n2u(long j, String str, String str2, int i) {
        if (7 != (i & 7)) {
            waj.j0(i, 7, l2u.a.getDescriptor());
            throw null;
        }
        this.a = j;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n2u)) {
            return false;
        }
        n2u n2uVar = (n2u) obj;
        return this.a == n2uVar.a && Intrinsics.f(this.b, n2uVar.b) && Intrinsics.f(this.c, n2uVar.c);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return u.q(rr4.s(this.a, "UserResponseApiModel(id=", ", firstName=", this.b), ", lastName=", this.c, ")");
    }
}
